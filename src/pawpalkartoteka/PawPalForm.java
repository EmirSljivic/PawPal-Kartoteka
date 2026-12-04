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

       dodajPsaButton.addActionListener(e -> dodajPsa());
   }

   private void ucitajPse(){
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

   private void dodajPsa(){
       if(unosIme.getText().isBlank()){
           JOptionPane.showMessageDialog(null, "Unesite ime psa!");
           return;
       }
       if(unosDob.getText().isBlank()){
           JOptionPane.showMessageDialog(null, "Unesite dob psa!");
           return;
       }
       if(unosPasmina.getText().isBlank()){
           JOptionPane.showMessageDialog(null, "Unesite pasminu psa!");
           return;
       }
       String ime = unosIme.getText();
       String dob = unosDob.getText();
       String pasmina = unosPasmina.getText();
       String status = comboStatus.getSelectedItem().toString();
       String velicina = comboVelicina.getSelectedItem().toString();
       int godine;
       try {
           godine = Integer.parseInt(dob);
       } catch(NumberFormatException e){
           JOptionPane.showMessageDialog(null, "Dob mora biti broj!");
           return;
       }
       Pas pas = new Pas(ime, godine, pasmina, status, velicina);
       pasDAO.dodajPsa(pas);
       ucitajPse();
       unosIme.setText("");
       unosDob.setText("");
       unosPasmina.setText("");
   }

    public JPanel getMainPanel(){
        return mainPanel;
    }

}
