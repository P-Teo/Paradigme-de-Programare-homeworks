import sys
import os
from PyQt5 import QtWidgets
from PyQt5.QtWidgets import QFileDialog, QTextEdit, QPushButton, QVBoxLayout, QWidget, QLabel, QLineEdit
import sysv_ipc


class MainWindow(QWidget):
   def __init__(self):
       super().__init__()   #initializez
       self.initUI()


   def initUI(self):
       #  creez Layout
       layout = QVBoxLayout()


       # casuta pt calea fisierului
       self.file_path_input = QLineEdit(self)
       self.file_path_input.setPlaceholderText('/path/to/a/text/file')
       layout.addWidget(self.file_path_input)


       #adaug buton
       self.browse_button = QPushButton('Browse', self)
       self.browse_button.clicked.connect(self.browse_file)
       layout.addWidget(self.browse_button)


       # fac sa apara rez html
       self.result_text_edit = QTextEdit(self)
       self.result_text_edit.setPlaceholderText('HTML result')
       layout.addWidget(self.result_text_edit)


       # un buton pt a converti textul
       self.convert_button = QPushButton('Convert to HTML', self)
       self.convert_button.clicked.connect(self.convert_to_html)
       layout.addWidget(self.convert_button)


       # buton pt a trimite catre c
       self.send_button = QPushButton('Send to C program', self)
       self.send_button.clicked.connect(self.send_to_c_program)
       layout.addWidget(self.send_button)


       self.setLayout(layout)
       self.setWindowTitle('Text to HTML Converter')


   def browse_file(self):
       #creez fereastra pt a selecta fisierul
       options = QFileDialog.Options()
       fileName, _ = QFileDialog.getOpenFileName(self, "Select Text File", "", "Text Files (*.txt);;All Files (*)", options=options)
       if fileName:
           self.file_path_input.setText(fileName)


   def convert_to_html(self):
       #convertesc fisierul
       file_path = self.file_path_input.text()
       if not os.path.exists(file_path):
           self.result_text_edit.setPlainText("File does not exist.")
           return


       with open(file_path, 'r', encoding='utf-8') as file:
           lines = file.readlines()


       if not lines:
           self.result_text_edit.setPlainText("Empty file.")
           return


       title = lines[0].strip()
       paragraphs = [line.strip() for line in lines[1:] if line.strip()]


       html_content = f"<h1>{title}</h1>\n"
       for para in paragraphs:
           html_content += f"<p>{para}</p>\n"


       self.result_text_edit.setPlainText(html_content)


   def send_to_c_program(self):
       html_text = self.result_text_edit.toPlainText()
       if not html_text:
           self.result_text_edit.setPlainText("No HTML content to send.")
           return


       try:
           # Creare key cu aceleași valori ca în receiver C
           key = sysv_ipc.ftok("message_queue_name", ord('B'))
           message_queue = sysv_ipc.MessageQueue(key)


           # Trimitere mesaj
           message_queue.send(html_text.encode('utf-8'))
           self.result_text_edit.append("\n[INFO] Message sent to C program.")
       except sysv_ipc.ExistentialError:
           self.result_text_edit.append("\n[ERROR] Message queue not initialized. Please start the C program first.")


if __name__ == '__main__':
    #creez aplicatia si ferestra
   app = QtWidgets.QApplication(sys.argv)
   window = MainWindow()
   window.show()
   sys.exit(app.exec_())


