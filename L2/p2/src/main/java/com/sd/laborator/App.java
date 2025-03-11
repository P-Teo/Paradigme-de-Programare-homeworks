package com.sd.laborator;//import libraria principala polyglot din graalvm
import org.graalvm.polyglot.*;
import java.util.*;
//clasa principala - aplicatie JAVA
class Polyglot {


    //metoda pt a genera 20 de nr intregi, folosind PYTHON
    private static List<Integer> generare_nr() {
        //construim un context care ne permite sa folosim elemente din PYTHON
        Context polyglot = Context.newBuilder().allowAllAccess(true).build();
        //script pt generare
        String python_s =
                        "import random\n"+
                        "nr=[random.randint(1,100) for _ in range(20)]\n"+
                        "nr";

        Value result = polyglot.eval("python", python_s);
        //extragem lista
        List<Integer>nr=new ArrayList<>();
        for(int i=0;i<result.getArraySize();i++)
        {
            nr.add(result.getArrayElement(i).asInt());
        }
        // inchidem contextul Polyglot
        polyglot.close();

        return nr;
    }

    //metoda pt a afisa o lista de nr  intregi javascript
    private static void afisare(List<Integer> nr) {
        //construim un context care ne permite sa folosim elemente din javascript
        Context polyglot = Context.newBuilder().allowAllAccess(true).build();
        //script pt generare
        String jscript_s =
                "function afisare(nr) {\n" +
                "   console.log('Lista nr generate ');\n" +
                "   nr.forEach(function(num){\n" +
                "       console.log(num);\n" +
                "   });\n"+
                "}\n"+
                "afisare("+ nr.toString()+");";

        polyglot.eval("js", jscript_s);

        polyglot.close();

    }

    //o funcție Ruby care să sorteze lista respectivă, să elimine primele și ultimele 20%
    //dintre elemente și să calculeze media aritmetică.
    private static void calculare(List<Integer> nr) {
        // Construim un context Polyglot pentru a evalua cod Ruby
        Context polyglot = Context.newBuilder().allowAllAccess(true).build();

        //convertim
        String num= nr.toString();

        // Scriptul Ruby care va procesa lista de numere
        String ruby_s =
                "def process_numbers(numbers)\n" +
                "  numbers.sort!\n" +
                "  num_to_remove = (numbers.length * 0.2).to_i\n" +
                "  trimmed_numbers = numbers[num_to_remove...(numbers.length - num_to_remove)]\n" +
                "  mean = trimmed_numbers.sum.to_f / trimmed_numbers.length\n" +
                "  puts \"Lista sortată: #{numbers}\"\n" +
                "  puts \"Lista după eliminarea primelor și ultimelor 20%: #{trimmed_numbers}\"\n" +
                "  puts \"Media aritmetică: #{mean}\"\n" +
                "  return mean\n" +
                "end\n" +
                "process_numbers(" + nr.toString() + ")";


        Value result = polyglot.eval("ruby", ruby_s);

        // Închidem contextul Polyglot
        polyglot.close();


    }

    //functia MAIN
    public static void main(String[] args) {
        //construim un context pentru evaluare elemente JS
        Context polyglot = Context.create("js", "Python","Ruby");
        //afisam cuvintele
        List<Integer> nr=generare_nr();
        afisare(nr);
        calculare(nr);
        // inchhidem contextul Polyglot
        polyglot.close();
    }
}

