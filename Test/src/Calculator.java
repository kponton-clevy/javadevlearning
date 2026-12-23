import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Calculator extends JFrame {
    JPanel panel = new JPanel();
    JLabel label = new JLabel();
    String[] stringTab = {"1","2","3","4","5","6","7","8","9","0","C","=","+","-","/","*"};
    JButton[] buttonsTab = new JButton[stringTab.length];
    String firstNum;
    String secundNum;
    String operation;
    String resulte;
    Calculator(){
       initiateComponente();
    }
    void initiateComponente(){
        this.add(panel);
        panel.add(label);
        this.setSize(240, 260);
        this.setTitle("calculator");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        this.setVisible(true);
        //
        for(int a = 0; a < stringTab.length; a++){
            System.out.println(stringTab[a] + " initiate");
            buttonsTab[a] = new JButton(stringTab[a]);
            if(stringTab[a] == "C"){
                buttonsTab[a].addActionListener(new clearLisner());
            }else if (stringTab[a] == "=") {
                buttonsTab[a].addActionListener(new equalLisner());
            }else if (stringTab[a] == "+") {
                buttonsTab[a].addActionListener(new additionLisner());
            }else if (stringTab[a] == "-") {
                buttonsTab[a].addActionListener(new soustractionLisner());
            }else if (stringTab[a] == "/") {
                buttonsTab[a].addActionListener(new multiplicationLisner());
            }else if (stringTab[a] == "*") {
                buttonsTab[a].addActionListener(new divisionLisner());
            }else{
                buttonsTab[a].addActionListener(new numLisner());
            }
            panel.add(buttonsTab[a]);
        }
    }
    class numLisner implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent e) {
            JButton bouton = (JButton) e.getSource();
            String texte = bouton.getText();
            if(operation == null){
                if(firstNum == null){
                    firstNum = texte;
                }else {
                    firstNum = firstNum + texte;
                }
            }else{
                if(secundNum == null){
                    secundNum = texte;
                }else {
                    secundNum = secundNum + texte;
                }
            }
            System.out.println(firstNum + operation + secundNum);
        }
    }
    class clearLisner implements ActionListener{

        @Override
        public void actionPerformed(ActionEvent e) {
            firstNum = null;
            secundNum = null;
            operation = null;
            resulte = null;
        }
    }
    class equalLisner implements ActionListener{

        @Override
        public void actionPerformed(ActionEvent e) {
            int num1 = Integer.parseInt(firstNum);
            int num2 = Integer.parseInt(secundNum);
            switch (operation){
                case("+"):
                    resulte = Integer.toString(num1+num2);
                    label.setText(resulte);
                    break;
                case("-"):
                    resulte = Integer.toString(num1-num2);
                    label.setText(resulte);
                    break;
                case("*"):
                    resulte = Integer.toString(num1*num2);
                    label.setText(resulte);
                    break;
                case("/"):
                    resulte = Integer.toString(num1/num2);
                    label.setText(resulte);
                    break;
            }
            System.out.println(resulte);
        }
    }
    class additionLisner implements ActionListener{

        @Override
        public void actionPerformed(ActionEvent e) {
            operation = "+";
        }
    }
    class soustractionLisner implements ActionListener{

        @Override
        public void actionPerformed(ActionEvent e) {
            operation = "-";
        }
    }
    class multiplicationLisner implements ActionListener{

        @Override
        public void actionPerformed(ActionEvent e) {
            operation = "*";
        }
    }
    class divisionLisner implements ActionListener{

        @Override
        public void actionPerformed(ActionEvent e) {
            operation = "/";
        }
    }
}
