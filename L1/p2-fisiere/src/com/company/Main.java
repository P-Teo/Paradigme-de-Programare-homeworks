package com.company;
import java.io.*;
import java.util.*;
import java.util.regex.*;
class Main{
    String buf = "";
    public void citeste(String fisier)//metoda de citire din fisier
    {
        int c;
        FileReader f = null;  //specificatorul pentru fisier
        try {//se utilizeaza pentru a prinde exceptiile de eroare la deschiderea fisierului
            f = new FileReader(fisier);
            while ((c = f.read()) != -1)//cat timp se mai pot citi caractere din fisier
            {
                if((char)c>='A' && (char)c<='Z' )
                    buf = buf + (char)(c+32);//literele mari devin mici
                if((char)c>='a' && (char)c<='z' )
                    buf = buf + (char)(c-32);//literele mici devin mari
                if((char)c>='0' && (char)c<='9')
                    buf=buf+'*'; //punem steluta in loc de cifre
                if((char)c==' '|| (char)c=='\n')
                    buf=buf+(char)c;
                //nu adaugam semneel de punctuatie
            }
            f.close();  // se inchide fisierul
            buf = filtrare_cuvinte(buf, 3); //pastram doar cuvintele mai mari de 2 litere
            System.out.println(buf);
        }
        catch (FileNotFoundException e) {   // exceptie : nu s-a gasit fisierul
            System.out.println("Fisierul nu a fost gasit");
        }
        catch (IOException e)    //eroare la citirea din fisier
        {
            System.out.println("Eroare la citire");
        }
    }
    private static String filtrare_cuvinte(String content, int length) {
        String[] words = content.split(" ");
        StringBuilder s = new StringBuilder();
        for (String word : words) {
            if (word.length() > length)
            {
                s.append(word).append(" ");
            }
        }


        return s.toString().trim();
    }
    public static void main(String argv[])
    {
        Main c = new Main();  // c este un obiect de tip clasa Main
        c.citeste("in.txt");  //se apeleaza metoda de citire din fisier
    }
}
