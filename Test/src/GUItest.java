import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.Color;

public class GUItest extends JFrame{
    GUItest(){
        //Set up la fenetre
        this.setTitle("Test 1 2 1 2");
        this.setSize(400,400);//Taille fenetre
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setVisible(true);

        //Set up le bouton
        JButton winbutton = new JButton("TKT");
        winbutton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new GUItest();
            }
        });

        //Set up le panel
        JPanel winpanel = new JPanel();
        winpanel.add(winbutton);
        this.setContentPane(winpanel);
        winpanel.setBackground(Color.pink);//change la couleur (new color(r,g,b) pour RGB)

        //Set up logo //HS
        //ImageIcon imageicon = new ImageIcon("images.jpg");
        //this.setIconImage(imageicon.getImage());

        //set up le Label
        JLabel testlabel = new JLabel();
        testlabel.setText("hello world");
        this.add(testlabel);


    }
}