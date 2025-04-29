import tkinter as tk
from tkinter import messagebox
import sqlite3



# ma conectez la baza de date sau creez daca nu exista deja
def init_db():
   conn = sqlite3.connect('scores.db')
   c = conn.cursor()
   c.execute('''CREATE TABLE IF NOT EXISTS scores (player1 TEXT, player2 TEXT, score1 INTEGER, score2 INTEGER)''')
   conn.commit() #salvez
   conn.close()


def save_score(player1, player2, score1, score2):
   conn = sqlite3.connect('scores.db') #ma conectez la baza de date
   c = conn.cursor()


   # Verificăm dacă deja există  scor
   c.execute('''SELECT score1, score2 FROM scores WHERE player1=? AND player2=?''', (player1, player2))
   existing_scores = c.fetchone()

#adaugam scorurile noi la cele vechi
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


#returnam scorurile
def get_score(player1, player2):
   conn = sqlite3.connect('scores.db')
   c = conn.cursor()
   c.execute('''SELECT score1, score2 FROM scores WHERE player1=? AND player2=?''', (player1, player2))
   scores = c.fetchone()
   conn.close()
   return scores if scores else (0, 0)



class TicTacToe:
   def __init__(self, root):
       self.root = root
       self.root.title("Tic Tac Toe ")

       self.player1 = ""
       self.player2 = ""

       self.create_widgets()
       self.board = [''] * 9 #tabla de joc
       self.current_player = 'X'
       init_db()

   def create_widgets(self):
       # Input pentru numele jucătorilor
       self.player1_entry = tk.Entry(self.root)
       self.player1_entry.pack()
       self.player1_entry.insert(0, "Nume Jucător 1 (X)")


       self.player2_entry = tk.Entry(self.root)
       self.player2_entry.pack()
       self.player2_entry.insert(0, "Nume Jucător 2 (O)")

       self.start_button = tk.Button(self.root, text="Start", command=self.start_game)
       self.start_button.pack()

       self.button_frame = tk.Frame(self.root)
       self.button_frame.pack()

       self.buttons = []
       for i in range(9):
           button = tk.Button(self.button_frame, text='', width=10, height=3,
                              command=lambda idx=i: self.player_move(idx))
           button.grid(row=i // 3, column=i % 3)
           self.buttons.append(button)


   def start_game(self):
       self.player1 = self.player1_entry.get()
       self.player2 = self.player2_entry.get()

       score1, score2 = get_score(self.player1, self.player2)
       messagebox.showinfo("Scoruri Anterioare", f"{self.player1}: {score1} - {self.player2}: {score2}")

       self.board = [''] * 9  #resetez tabla de joc si butoanele
       for button in self.buttons:
           button.config(text='', state=tk.NORMAL)
       self.current_player = 'X'


   def player_move(self, index):
       if self.board[index] == '' and self.current_player:
           self.board[index] = self.current_player  #pun x/o pe buton
           self.buttons[index].config(text=self.current_player, state=tk.DISABLED)
           if self.check_winner(): #verific daca cineva a castigat
               self.end_game()
           else:
               self.current_player = 'O' if self.current_player == 'X' else 'X'


   def check_winner(self):
       for combo in [(0, 1, 2), (3, 4, 5), (6, 7, 8), (0, 3, 6), (1, 4, 7), (2, 5, 8), (0, 4, 8), (2, 4, 6)]:
           if self.board[combo[0]] == self.board[combo[1]] == self.board[combo[2]] and self.board[combo[0]] != '':
               return True
       return False



   def end_game(self):
       scores = {1: 0, 2: 0}
       if self.current_player == 'X':
           scores[1] += 1
           messagebox.showinfo("Câștigător!", f"{self.player1} câștigă!")
       else:
           scores[2] += 1
           messagebox.showinfo("Câștigător!", f"{self.player2} câștigă!")


       # Salvează scorul
       save_score(self.player1, self.player2, scores[1], scores[2])

       # Resetare joc
       self.start_game()



if __name__ == "__main__":
   root = tk.Tk()
   game = TicTacToe(root)
   root.mainloop()



