package pawpalkartoteka;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;

public class PawPalForm {
    private JPanel mainPanel;
    private JTable tabela;
    private JLabel labelIme;
    private JTextField unosIme;
    private JLabel labelDob;
    private JTextField unosDob;
    private JLabel labelPasmina;
    private JTextField unosPasmina;
    private JLabel labelStatus;
    private JLabel labelVelicina;
    private JButton dodajPsaButton;
    private JButton azurirajPsaButton;
    private JButton udomiPsaButton;
    private JButton izbrisiPsaButton;
    private JComboBox comboStatus;
    private JComboBox comboVelicina;
    private JButton exportButton;
    private PasDAO pasDAO = new PasDAO();
    private DefaultTableModel model;

   public PawPalForm(){
       model = new DefaultTableModel(
               new String[]{"Ime", "Dob", "Pasmina", "Status", "Velicina"}, 0
       );
       tabela.setModel(model);
       ucitajPse();
   }

   public void ucitajPse(){
       model.setRowCount(0);
       ArrayList<Pas> psi = pasDAO.dohvatiPse();
       for(Pas pas : psi){
           model.addRow(new Object[]{
                   pas.getIme(),
                   pas.getDob(),
                   pas.getPasmina(),
                   pas.getStatus(),
                   pas.getVelicina()
           });
       }
   }

    public JPanel getMainPanel(){
        return mainPanel;
    }

}
