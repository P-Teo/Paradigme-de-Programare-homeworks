package com.sd.laborator;//import libraria principala polyglot din graalvm
import org.graalvm.polyglot.*;
import java.util.*;
//clasa principala - aplicatie JAVA
class Polyglot {
    //metoda privata pentru conversie low-case -> up-case folosind functia toupper() din R
    private static String RToUpper(String token){
        //construim un context care ne permite sa folosim elemente din R
        Context polyglot = Context.newBuilder().allowAllAccess(true).build();
        //folosim o variabila generica care va captura rezultatul excutiei funcitiei R, toupper(String)
        //pentru aexecuta instructiunea I din limbajul X, folosim functia graalvm polyglot.eval("X", "I");
        // R IS NOT AVAILABLE ANYMORE
        // Value result = polyglot.eval("R", "toupper(\""+token+"\");");

        //utilizam metoda asString() din variabila incarcata cu output-ul executiei pentru a mapa valoarea generica la un String
        String resultString = token .toUpperCase();
        // inchidem contextul Polyglot
        polyglot.close();

        return resultString;
    }

    //metoda privata pentru evaluarea unei sume de control simple a literelor unui text ASCII, folosind PYTHON
    private static int SumCRC(String token) {
        //eliminam primul si ultimul element
        if(token.length()>2)
        {
            token=token.substring(1,token.length()-1);
        }
        else
        {
            return 0;
        }
        //construim un context care ne permite sa folosim elemente din PYTHON
        Context polyglot = Context.newBuilder().allowAllAccess(true).build();
        //folosim o variabila generica care va captura rezultatul excutiei functiei PYTHON, sum()
        String python_s =
                        "def calc_crc(token):\n" +
                        "   suma_de_control=0\n" +
                        "   a,b,c,d=1,1,1,1\n" +
                        "   for ch in token:\n"+
                        "       n=ord(ch)\n"+
                        "       suma_de_control+=a*(n**3)+b*(n**2)+c*n+d\n"+
                        "   return suma_de_control\n"+
                        "calc_crc('"+ token + "')";
        Value result = polyglot.eval("python", python_s);
        //utilizam metoda asInt() din variabila incarcata cu output-ul executiei, pentru a mapa valoarea generica la un Int
        int suma_de_control = result.asInt();
        // inchidem contextul Polyglot
        polyglot.close();

        return suma_de_control;
    }

    //functia MAIN
    public static void main(String[] args) {
        //construim un context pentru evaluare elemente JS
        Context polyglot = Context.create("js", "Python");
        //construim un array de string-uri, folosind cuvinte din pagina web:  https://chrisseaton.com/truffleruby/tenthings/
        Value array = polyglot.eval("js", "[\"If\",\"we\",\"run\",\"the\",\"java\",\"command\",\"included\",\"in\",\"GraalVM\",\"we\",\"will\",\"be\",\"automatically\",\"using\",\"the\",\"Graal\",\"JIT\",\"compiler\",\"no\",\"extra\",\"configuration\",\"is\",\"needed\",\"I\",\"will\",\"use\",\"the\",\"time\",\"command\",\"to\",\"get\",\"the\",\"real\",\"wall\",\"clock\",\"elapsed\",\"time\",\"it\",\"takes\",\"to\",\"run\",\"the\",\"entire\",\"program\",\"from\",\"start\",\"to\",\"finish\",\"rather\",\"than\",\"setting\",\"up\",\"a\",\"complicated\",\"micro\",\"benchmark\",\"and\",\"I\",\"will\",\"use\",\"a\",\"large\",\"input\",\"so\",\"that\",\"we\",\"arent\",\"quibbling\",\"about\",\"a\",\"few\",\"seconds\",\"here\",\"or\",\"there\",\"The\",\"large.txt\",\"file\",\"is\",\"150\",\"MB\"];");
        //pentru fiecare cuvant, convertim la upcase folosind R si calculam suma de control folosind PYTHON
        //creez un map pt a stoca cuv dupa suma
        Map<Integer,List<String>> cuvinte=new HashMap<>();
        for (int i = 0; i < array.getArraySize();i++){
            String element = array.getArrayElement(i).asString();
            String upper = RToUpper(element);
            int crc = SumCRC(upper);
            //adaug cuvintele in map
            cuvinte.putIfAbsent(crc,new ArrayList<>());
            cuvinte.get(crc).add(element);
        }
        //afisam cuvintele
        for(Map.Entry<Integer, List<String>> entry :cuvinte.entrySet())
        {
            List<String> word=entry.getValue();
            if(word.size()>1)
            {
                System.out.println("cuv cu suma de control "+entry.getKey()+": "+word);
            }
        }
        // inchhidem contextul Polyglot
        polyglot.close();
    }
}

