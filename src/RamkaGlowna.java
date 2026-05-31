import javax.swing.*;

public class RamkaGlowna extends JFrame {

    public RamkaGlowna() {
        setTitle("Okno");
        setSize(800,600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    }

    public static void main(String[] args) {
        RamkaGlowna ramka1 = new RamkaGlowna();
        ramka1.setVisible(true);

    }
}