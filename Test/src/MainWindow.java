import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainWindow extends JFrame {
    MainWindow() {
        createMainWindow();//Set up la fenetre
        Border border = BorderFactory.createLineBorder(Color.MAGENTA,10);
        //
        JLabel label = new JLabel();//cree un label
        label.setText("NIGGY!!!");//ajoute du text au label
        this.add(label);
        ImageIcon image = new ImageIcon("Test/images.png");// assigne image a mon image
        label.setIcon(image);//ajoute un image au label
        label.setHorizontalTextPosition(JLabel.CENTER);//change la position horisontal du text dans le label
        label.setVerticalTextPosition(JLabel.CENTER);//change la position verticale du text dans le label
        label.setForeground(Color.YELLOW);//choisi la couleur du text
        label.setFont(new Font("MV Boli",Font.PLAIN,60));//choisi le style du text
        label.setBackground(Color.pink);//change la couleur du background
        label.setOpaque(true);//rande la couleur du background visible
        label.setBorder(border);//cree un bordure a notre label
        label.setVerticalAlignment(JLabel.CENTER);//position vertical des composent dans le label
        label.setHorizontalAlignment(JLabel.CENTER);//position horisontal des composent dans le label
        //label.setBounds(0,0,250,250);//change la position du label si le layout est =null
        //
        this.setVisible(true);//rande la fenetre visible
    }

    void createMainWindow() {
        this.setTitle("Main window");//nom de la fenetre
        this.setSize(700, 700);//Taille de la fenetre
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //this.setLayout(null);
    }

    JButton createButton() {
        JButton button = new JButton();
        button.setText("hello world");
        return button;
    }
}