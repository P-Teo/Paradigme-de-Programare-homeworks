import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.*;
import java.util.Stack;


public class Calculator extends JFrame {
    JButton digits[] = {
            new JButton("0"),
            new JButton("1"),
            new JButton("2"),
            new JButton("3"),
            new JButton("4"),
            new JButton("5"),
            new JButton("6"),
            new JButton("7"),
            new JButton("8"),
            new JButton("9")
    };


    JButton operators[] = {
            new JButton("("),
            new JButton(")"),
            new JButton("+"),
            new JButton("-"),
            new JButton("*"),
            new JButton("/"),
            new JButton("="),
            new JButton("C")
    };


    String oper_values[] = {"(",")","+", "-", "*", "/", "=", ""};


    String value;
    char operator;


    JTextArea area = new JTextArea(3, 5);


    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        calculator.setSize(230, 260);
        calculator.setTitle(" Java-Calc, PP Lab1 ");
        calculator.setResizable(false);
        calculator.setVisible(true);
        calculator.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }


    public Calculator() {
        add(new JScrollPane(area), BorderLayout.NORTH);
        JPanel buttonpanel = new JPanel();
        buttonpanel.setLayout(new FlowLayout());


        for (int i=0;i<10;i++)
            buttonpanel.add(digits[i]);


        for (int i=0;i<8;i++)
            buttonpanel.add(operators[i]);


        add(buttonpanel, BorderLayout.CENTER);
        area.setForeground(Color.BLACK);
        area.setBackground(Color.WHITE);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setEditable(false);


        for (int i=0;i<10;i++) {
            int finalI = i;
            digits[i].addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent actionEvent) {
                    area.append(Integer.toString(finalI));
                }
            });
        }


        for (int i=0;i<8;i++){
            int finalI = i;
            operators[i].addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent actionEvent) {
                    if (finalI == 7)
                        area.setText("");
                    else
                    if (finalI == 6)
                    {
                        try {
                            String f_infixata = area.getText();
                            String f_postfixata = construire_postfixata(f_infixata);
                            double rez = calculare_postfixata(f_postfixata);
                            area.append(" = " + rez);
                        }
                        catch (Exception e)
                        {
                            area.setText(" !!!Probleme!!! ");
                        }
                    }
                    else {
                        area.append(oper_values[finalI]);
                        operator = oper_values[finalI].charAt(0);
                    }
                }
            });
        }
    }
    private int prioritate(char x) {
        switch (x) {
            case '+':
                return 1;
            case '-':
                return 1;
            case '*':
                return 2;
            case '/':
                return 2;
            default:
                return 0;
        }
    }
    private String construire_postfixata(String f_infixata) {
        StringBuilder rez = new StringBuilder();
        Stack<Character> s = new Stack<Character>();
        if(f_infixata.charAt(0)=='-')
        {
            rez.append('-');
        }
        for (int i = 0; i < f_infixata.length(); i++)
        {
            char c = f_infixata.charAt(i);
            if (Character.isDigit(c))//daca avem cifra il adaugam la rezultat
            {
                rez.append(c);
            }
            else if (c == '(')//daca avem paranteza deschisa o punem pe stiva
            {
                s.push(c);
            }
            else if (c == ')')//daca avem paranteza inchisa adaugam toti operatorii pana la paranteza deschisa la rezultat
            {
                while (!s.isEmpty() && s.peek() != '(')
                {
                    rez.append(' ');
                    rez.append(s.pop());
                }
                s.pop();
            }
            else//daca avem operator il adaugam la rezultat in ordinea de prioritate
            {
                rez.append(' ');
                while (!s.isEmpty() && prioritate(s.peek()) >= prioritate(c))
                {
                    rez.append(s.pop());
                    rez.append(' ');
                }
                s.push(c);
            }
        }
        while (!s.isEmpty())
        {
            rez.append(' ');
            rez.append(s.pop());
        }
        return rez.toString();
    }






    private double calculare_postfixata(String postfix) {
        Stack<Double> s = new Stack<Double>();
        for (String token : postfix.split(" "))
        {
            if (token.isEmpty()) continue;
            if (Character.isDigit(token.charAt(0))) //dacă e număr, îl punem pe stivă
            {
                s.push(Double.parseDouble(token));
            }
            else //Dacă avem operator, scoatem două valori, aplicam operatorul si punem rezultatul inapoi pe stiva
            {
                double b = s.pop();
                double a = s.pop();
                switch (token.charAt(0)) {
                    case '+':
                        s.push(a + b);
                        break;
                    case '-':
                        s.push(a - b);
                        break;
                    case '*':
                        s.push(a * b);
                        break;
                    case '/':
                        s.push(a / b);
                        break;
                }
            }
        }
        return s.pop();
    }
}

