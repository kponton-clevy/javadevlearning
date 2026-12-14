import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainWindow extends JFrame implements ActionListener{
    JButton butt;
    ImageIcon image = new ImageIcon("Test/images.png");
    MainWindow() {
        createMainWindow();//Set up la fenetre
        //
        butt = new JButton();
        butt.setBounds(100,100,320,120);
        butt.setText("button");
        butt.setFocusable(false);
        //butt.setEnabled(false);
        //butt.addActionListener(e -> System.out.println("ngy!"));
        butt.addActionListener(this);
        //
        this.add(butt);
        this.setVisible(true);//rande la fenetre visible
    }
    void createMainWindow() {
        this.setTitle("Main window");//nom de la fenetre
        this.setSize(700, 775);//Taille de la fenetre
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(true);
        this.setLayout(null);
    }
    void createPanel(){
        JLabel label = new JLabel();
        label.setIcon(image);
        label.setVerticalAlignment(JLabel.CENTER);
        label.setHorizontalAlignment(JLabel.CENTER);
        //
        JPanel magentaPanel = new JPanel();
        magentaPanel.setBackground(Color.magenta);
        magentaPanel.setBounds(0,0, 350,350);
        JLabel a = new  JLabel("negga!");
        magentaPanel.add(a);
        magentaPanel.setLayout(null);
        a.setBounds(0,0,500,50);
        a.setFont(new Font("MV Boli",Font.PLAIN,25));
        //
        JPanel bluePanel = new JPanel();
        bluePanel.setBackground(Color.blue);
        bluePanel.setBounds(350,0,350,350);
        bluePanel.setLayout(new BorderLayout());
        bluePanel.add(label);
        //
        JPanel pinkPanel = new JPanel();
        pinkPanel.setBackground(Color.pink);
        pinkPanel.setBounds(0,350,700,350);
        JButton button = new JButton();
        button.setText("hello world!!");
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("Hello world!!");
            }
        });
        pinkPanel.add(button);
        this.add(magentaPanel);
        this.add(bluePanel);
        this.add(pinkPanel);
    }
    void createLabel(){
        Border border = BorderFactory.createLineBorder(Color.MAGENTA,10);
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
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==butt){
            System.out.println("hello world");
        }
    }
}