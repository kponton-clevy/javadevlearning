import javax.swing.*;
import java.awt.*;

public class GUItest extends JFrame {

    public static void main(String[] args) {
        new GUItest();
    }
    //\\
    private JTextField testfield = new JTextField(20);
    public GUItest() {
        initialise();
    }
    public void initialise() {
        this.setTitle("Project manageur");
        this.setBounds(0, 0, 1000, 500);
        this.setLocationRelativeTo(null);
        this.setVisible(true);
        this.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        //\\
        this.setLayout(new BorderLayout());
    }
}
