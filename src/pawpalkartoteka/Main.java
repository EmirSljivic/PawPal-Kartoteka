package pawpalkartoteka;
import javax.swing.*;

public class Main {

    public static void main(String[] args) {
        PocetniPodaci.ubaciPocetnePodatke();
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("PawPal Kartoteka");
            frame.setContentPane(new PawPalForm().getMainPanel());
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.pack();
            frame.setSize(1440, 900);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }


}
