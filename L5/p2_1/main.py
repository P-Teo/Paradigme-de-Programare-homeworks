import tkinter as tk
from tkinter import messagebox
import sqlite3
import sysv_ipc
import threading
import time

MESSAGE_QUEUE_KEY = 1234


def init_db():
    conn = sqlite3.connect('scores.db')
    c = conn.cursor()
    c.execute('''CREATE TABLE IF NOT EXISTS scores
                 (player1 TEXT, player2 TEXT, score1 INTEGER, score2 INTEGER)''')
    conn.commit()
    conn.close()


def save_score(player1, player2, score1, score2):
    conn = sqlite3.connect('scores.db')
    c = conn.cursor()
    c.execute('''SELECT score1, score2 FROM scores WHERE player1=? AND player2=?''',
              (player1, player2))
    existing_scores = c.fetchone()

    if existing_scores:
        new_score1 = existing_scores[0] + score1
        new_score2 = existing_scores[1] + score2
        c.execute('''UPDATE scores SET score1=?, score2=? WHERE player1=? AND player2=?''',
                  (new_score1, new_score2, player1, player2))
    else:
        c.execute('''INSERT INTO scores (player1, player2, score1, score2) VALUES (?, ?, ?, ?)''',
                  (player1, player2, score1, score2))

    conn.commit()
    conn.close()


def get_score(player1, player2):
    conn = sqlite3.connect('scores.db')
    c = conn.cursor()
    c.execute('''SELECT score1, score2 FROM scores WHERE player1=? AND player2=?''',
              (player1, player2))
    scores = c.fetchone()
    conn.close()
    return scores if scores else (0, 0)


class TicTacToe:
    def __init__(self, root):
        self.root = root
        self.root.title("Tic Tac Toe - Multiplayer")

        # Variabile joc
        self.player_name = ""
        self.opponent_name = "Așteptând adversar..."
        self.my_symbol = None
        self.opponent_symbol = None
        self.board = [''] * 9
        self.my_turn = False
        self.game_active = False

        # Conexiune la coada de mesaje
        try:
            self.queue = sysv_ipc.MessageQueue(MESSAGE_QUEUE_KEY, sysv_ipc.IPC_CREX)
            print("Sunteți gazda (X)")
            self.my_symbol = 'X'
            self.opponent_symbol = 'O'
            self.is_host = True
        except sysv_ipc.ExistentialError:
            self.queue = sysv_ipc.MessageQueue(MESSAGE_QUEUE_KEY)
            print("Sunteți clientul (O)")
            self.my_symbol = 'O'
            self.opponent_symbol = 'X'
            self.is_host = False

        # Interfață
        self.create_widgets()
        init_db()

        # Thread pentru primire mesaje
        self.receive_thread = threading.Thread(target=self.listen_for_moves, daemon=True)
        self.receive_thread.start()

    def create_widgets(self):
        # Frame pentru nume
        name_frame = tk.Frame(self.root)
        name_frame.pack(pady=10)

        tk.Label(name_frame, text="Numele tău:").pack(side=tk.LEFT)
        self.name_entry = tk.Entry(name_frame)
        self.name_entry.pack(side=tk.LEFT, padx=5)

        self.start_button = tk.Button(name_frame, text="Start", command=self.start_game)
        self.start_button.pack(side=tk.LEFT)

        # Afișare status
        self.status_label = tk.Label(self.root, text="Introdu numele și apasă Start")
        self.status_label.pack(pady=5)

        # Tabla de joc
        self.button_frame = tk.Frame(self.root)
        self.button_frame.pack()

        self.buttons = []
        for i in range(9):
            btn = tk.Button(
                self.button_frame,
                text='',
                width=8,
                height=3,
                font=('Arial', 14),
                command=lambda idx=i: self.on_button_click(idx)
            )
            btn.grid(row=i // 3, column=i % 3, padx=2, pady=2)
            self.buttons.append(btn)
            btn.config(state=tk.DISABLED)

    def start_game(self):
        self.player_name = self.name_entry.get().strip()
        if not self.player_name:
            messagebox.showwarning("Eroare", "Introdu un nume!")
            return

        self.start_button.config(state=tk.DISABLED)
        self.name_entry.config(state=tk.DISABLED)

        # Trimite numele adversarului
        self.queue.send(f"NAME:{self.player_name}".encode())

        # Așteaptă ca adversarul să se conecteze
        if not self.is_host:
            self.root.after(0, self.wait_for_opponent)

        # Dacă sunt gazda, încep jocul
        if self.is_host:
            self.my_turn = True
            self.enable_board()

        self.update_status()

    def wait_for_opponent(self):
        # Așteptă numele adversarului să fie primit
        while not hasattr(self, 'opponent_name') and self.is_host:
            time.sleep(0.1)

        if self.opponent_name != "Așteptând adversar...":
            self.enable_board()
            self.update_status()

    def on_button_click(self, index):
        if not self.my_turn or self.board[index] != '':
            return

        # Efectuează mutarea
        self.board[index] = self.my_symbol
        self.buttons[index].config(text=self.my_symbol, state=tk.DISABLED)

        # Trimite mutarea adversarului
        self.queue.send(f"MOVE:{index}".encode())

        # Schimbă rândul
        self.my_turn = False
        self.check_game_state()

    def listen_for_moves(self):
        while True:
            try:
                msg, _ = self.queue.receive(block=False)
                decoded = msg.decode()

                if decoded.startswith("NAME:"):
                    self.opponent_name = decoded[5:]
                    self.root.after(0, self.update_status)

                    # Dacă sunt client, activez tabla după primire nume
                    if not self.is_host and not self.game_active:
                        self.root.after(0, self.enable_board)
                        self.game_active = True
                        self.wait_for_opponent()


                elif decoded.startswith("MOVE:"):
                    move = int(decoded[5:])
                    self.root.after(0, lambda: self.process_opponent_move(move))


            except sysv_ipc.BusyError:
                time.sleep(0.1)
            except Exception as e:
                print(f"Eroare recepție: {e}")
                time.sleep(0.1)

    def process_opponent_move(self, index):
        if self.board[index] == '':
            self.board[index] = self.opponent_symbol
            self.buttons[index].config(text=self.opponent_symbol, state=tk.DISABLED)
            self.my_turn = True
            self.check_game_state()

    def check_game_state(self):
        # Verifică câștigător
        if self.check_winner(self.my_symbol):
            self.end_game(True)
        elif self.check_winner(self.opponent_symbol):
            self.end_game(False)
        elif all(cell != '' for cell in self.board):
            self.end_game(None)  # Remiză

    def check_winner(self, symbol):
        # Linii câștigătoare
        lines = [
            [0, 1, 2], [3, 4, 5], [6, 7, 8],  # Orizontale
            [0, 3, 6], [1, 4, 7], [2, 5, 8],  # Verticale
            [0, 4, 8], [2, 4, 6]  # Diagonale
        ]
        return any(all(self.board[i] == symbol for i in line) for line in lines)

    def end_game(self, won):
        # Dezactivează toate butoanele
        for btn in self.buttons:
            btn.config(state=tk.DISABLED)

        # Actualizează scorul
        if won is True:
            save_score(self.player_name, self.opponent_name, 1, 0)
            messagebox.showinfo("Rezultat", f"Felicitări {self.player_name}! Ai câștigat!")
        elif won is False:
            save_score(self.player_name, self.opponent_name, 0, 1)
            messagebox.showinfo("Rezultat", f"{self.opponent_name} a câștigat!")
        else:
            messagebox.showinfo("Rezultat", "Remiză!")

        # Afișează scorul actual
        score1, score2 = get_score(self.player_name, self.opponent_name)
        messagebox.showinfo("Scor", f"{self.player_name}: {score1} - {self.opponent_name}: {score2}")

        # Resetează jocul
        self.reset_game()

    def reset_game(self):
        # Resetează tabla
        self.board = [''] * 9
        for btn in self.buttons:
            btn.config(text='', state=tk.DISABLED)

        # Gazda începe următorul joc
        self.my_turn = self.is_host
        self.game_active = True

        # Activează tabla dacă e rândul jucătorului
        if self.my_turn:
            self.enable_board()

        self.update_status()

    def enable_board(self):
        for i, btn in enumerate(self.buttons):
            if self.board[i] == '':
                btn.config(state=tk.NORMAL)

    def update_status(self):
        status = f"{self.player_name} ({self.my_symbol}) vs {self.opponent_name} ({self.opponent_symbol})\n"
        if self.my_turn:
            status += "Randul tău!"
        else:
            status += "Așteptând mutarea adversarului..."
        self.status_label.config(text=status)


if __name__ == "__main__":
    root = tk.Tk()
    game = TicTacToe(root)
    root.mainloop()






