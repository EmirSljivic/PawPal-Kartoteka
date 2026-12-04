package pawpalkartoteka;
import javax.swing.*;

public class Main {

    public static void main(String[] args) {
        //Poziv metode za provjeru da li je baza podataka prazna i dodavanje pocetnik kartona
        PocetniPodaci.ubaciPocetnePodatke();
        //Definicija glavnog frame-a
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
