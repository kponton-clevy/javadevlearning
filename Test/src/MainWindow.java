import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.plaf.ColorUIResource;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import static java.awt.Color.black;
import static java.awt.SystemColor.text;

public class MainWindow extends JFrame implements ActionListener{
    JButton butt;
    JLabel label;
    JPanel panel1;
    JPanel panel2;
    MainWindow() {
        createMainWindow();//Set up la fenetre
        //
        butt = button("hello world",100,100,150,100,this);
        panel1 = panel(Color.BLACK,10,10,100,100,"black");
        panel2 = panel(Color.gray,120,10,100,100,"gray");
        label = label("clevy",0,0,100,100,Color.pink);
        //
        //this.add(butt);
        this.add(panel1);
        this.add(panel2);
        this.add(label("clevy",0,0,100,100,Color.pink));
        this.setVisible(true);//rande la fenetre visible
    }
    void createMainWindow() {
        this.setTitle("Main window");//nom de la fenetre
        this.setSize(700, 700);//Taille de la fenetre
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(true);
        this.setLayout(new FlowLayout());
    }
    JButton button(String Text,int xPosition,int yPosition,int width,int height,ActionListener actionListener){
        JButton button = new JButton();
        button.setText(Text);
        button.setFocusable(false);
        button.addActionListener(actionListener);
        return button;
    }
    JLabel label(String text,int xPosition,int yPosition,int width,int height,Color color) {
        JLabel label = new JLabel();
        label.setText(text);
        label.setFont(new Font("MV Boli",Font.PLAIN,20));
        label.setBounds(xPosition,yPosition,width,height);
        label.setOpaque(true);
        label.setBackground(color);
        label.setVerticalTextPosition(JLabel.CENTER);
        label.setHorizontalTextPosition(JLabel.CENTER);
        return label;
    }
    JPanel panel(Color backgroundcolor,int xPosition,int yPosition,int wilth,int height,String borderText){
        JPanel panel = new JPanel();
        Border border = BorderFactory.createTitledBorder(borderText);
        //panel.setBounds(xPosition,yPosition,wilth,height);
        panel.setBackground(backgroundcolor);
        panel.setBorder(border);
        panel.setPreferredSize(new Dimension(300,300));
        return panel;
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==butt){
            System.out.println("hello world");
        }
    }
}