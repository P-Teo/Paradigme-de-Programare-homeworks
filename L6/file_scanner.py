import os
import mimetypes
from collections import defaultdict


# interfata
class GenericFile:
   def __init__(self, path, content):
       self.path = path          # calea către fișier
       self.content = content    # conținutul fișierului


   def get_path(self):
       return self.path


   def get_frequencies(self):
       raise NotImplementedError("Subclasses should implement this!")



# Clasă pentru fișiere binare
class Binary(GenericFile):
   def calculate_frequencies(self):
       freq = defaultdict(int)
       for byte in self.content:
           unsigned_byte = byte & 0xFF  # convertim byte-ul la unsigned (0-255)
           freq[unsigned_byte] += 1
       return freq


# Clasă pentru fișiere text ASCII
class TextASCII(GenericFile):
   def get_frequencies(self):
       return self.calculate_frequencies(self.content)


   def calculate_frequencies(self):
       freq = defaultdict(int)
       for byte in self.content:
           unsigned_byte = byte & 0xFF
           freq[unsigned_byte] += 1
       return freq


# Clasă pentru fișiere text UNICODE (ex: UTF-16)
class TextUNICODE(GenericFile):
   def get_frequencies(self):
       return self.calculate_frequencies(self.content)


   def calculate_frequencies(self):
       freq = defaultdict(int)
       for byte in self.content:
           unsigned_byte = byte & 0xFF
           freq[unsigned_byte] += 1
       return freq


# Clasă pentru fișiere XML
class XMLFile(TextASCII):
   def __init__(self, path, content):
       super().__init__(path, content)
       self.first_tag = self.extract_first_tag(content)  # extrage tag XML


   def extract_first_tag(self, content):
       for i in range(len(content)):
           if content[i] == ord('<'):
               tag = []
               for j in range(i+1, len(content)):
                   if content[j] == ord('>'):
                       break
                   tag.append(chr(content[j]))
               return ''.join(tag)
       return ""


# Clasă pentru fișiere BMP
class BMP(Binary):
   def __init__(self, path, content):
       super().__init__(path, content)
       self.width, self.height, self.bpp = self.parse_bmp_header(content)


   def parse_bmp_header(self, content):
       # extragem lățimea, înălțimea și bpp-ul din BMP
       width = (content[18] & 0xFF) | ((content[19] & 0xFF) << 8) | \
               ((content[20] & 0xFF) << 16) | ((content[21] & 0xFF) << 24)
       height = (content[22] & 0xFF) | ((content[23] & 0xFF) << 8) | \
                ((content[24] & 0xFF) << 16) | ((content[25] & 0xFF) << 24)
       bpp = (content[28] & 0xFF) | ((content[29] & 0xFF) << 8)
       return width, height, bpp


# Verifică dacă fișierul este BMP (primele 2 caractere trebuie să fie 'BM')
def is_bmp_file(content):
   return len(content) > 2 and content[0] == 0x42 and content[1] == 0x4D


# Verifică dacă este fișier XML ASCII (verific începutul  )
def is_xml_ascii_file(content):
   if len(content) < 5:
       return False
   return content[0] == 0x3C and content[1] == 0x3F and \
          content[2] == 0x78 and content[3] == 0x6D and content[4] == 0x6C


# verific fișiere Unicode
def is_unicode_file(content):
   if len(content) < 2 or len(content) % 2 != 0:
       return False

   zero_count = 0
   total_bytes = len(content) // 2  # numărul de caractere

   # nr câte caractere au cel puțin un byte zero
   for i in range(0, len(content), 2):
       if content[i] == 0 or content[i + 1] == 0:
           zero_count += 1


   #  Unicode dacă minim 30% din caractere conțin zero
   return zero_count >= total_bytes * 0.3


# citesc dintr un director și clasific fișierele
def scan_directory(root_path):
   files = []
   for dirpath, dirnames, filenames in os.walk(root_path):
       for filename in filenames:
           file_path = os.path.join(dirpath, filename)
           try:
               with open(file_path, 'rb') as f:
                   content = f.read()
                   if is_bmp_file(content):
                       files.append(BMP(file_path, content))
                   elif is_xml_ascii_file(content):
                       files.append(XMLFile(file_path, content))
                   elif is_unicode_file(content):
                       files.append(TextUNICODE(file_path, content))
                   else:
                       # Dacă toate caracterele sunt ASCII, e fișier ASCII
                       if all(0 <= byte <= 127 for byte in content):
                           files.append(TextASCII(file_path, content))
                       else:
                           files.append(Binary(file_path, content))
           except Exception as e:
               print(f"Error reading file {file_path}: {e}")
   return files



def main():
   import sys
   if len(sys.argv) != 2:
       print("Usage: python file_scanner.py <directory>")
       return

   root_path = sys.argv[1]
   if not os.path.isdir(root_path):
       print("Invalid directory: " + root_path)
       return

   files = scan_directory(root_path)

   print("\nXML ASCII Files:")
   for f in files:
       if isinstance(f, XMLFile):
           print(f.get_path())

   print("\nUNICODE Files:")
   for f in files:
       if isinstance(f, TextUNICODE):
           print(f.get_path())

   print("\nBMP Files:")
   for f in files:
       if isinstance(f, BMP):
           print(f.get_path() + f" - Width: {f.width}, Height: {f.height}, BPP: {f.bpp}")


if __name__ == "__main__":
   main()





