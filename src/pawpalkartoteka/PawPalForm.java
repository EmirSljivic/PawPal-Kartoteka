package pawpalkartoteka;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;
import javax.swing.JFileChooser;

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
    private ArrayList<Pas> listaPasa = new ArrayList<>();
    private Pas odabraniPas;
    private ExportService exportService = new ExportService();
    private LogService logService = new LogService();

   public PawPalForm(){
       model = new DefaultTableModel(
               new String[]{"Ime", "Dob", "Pasmina", "Status", "Velicina"}, 0
       );
       tabela.setModel(model);
       ucitajPse();

       dodajPsaButton.addActionListener(e -> dodajPsa());

       tabela.getSelectionModel().addListSelectionListener(e ->{
           if(!e.getValueIsAdjusting()){
               int red = tabela.getSelectedRow();

               if(red != -1){
                   odabraniPas = listaPasa.get(red);
                   unosIme.setText(odabraniPas.getIme());
                   unosDob.setText(String.valueOf(odabraniPas.getDob()));
                   unosPasmina.setText(odabraniPas.getPasmina());
                   comboStatus.setSelectedItem(odabraniPas.getStatus());
                   comboVelicina.setSelectedItem(odabraniPas.getVelicina());
               }
           }
       });

       azurirajPsaButton.addActionListener(e -> azurirajPsa());

       izbrisiPsaButton.addActionListener(e -> izbrisiPsa());

       udomiPsaButton.addActionListener(e -> udomiPsa());

       exportButton.addActionListener(e -> exportujPodatke());
   }




   private void ucitajPse(){
       model.setRowCount(0);
       listaPasa = pasDAO.dohvatiPse();
       for(Pas pas : listaPasa){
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
       logService.zapisiAktivnost("Dodan je  novi pas: " + pas.getIme());
       ucitajPse();
       unosIme.setText("");
       unosDob.setText("");
       unosPasmina.setText("");
   }

   private void azurirajPsa(){
       if(odabraniPas == null){
           JOptionPane.showMessageDialog(null, "Morate odabrati psa iz tabele!");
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

       odabraniPas.setIme(ime);
       odabraniPas.setDob(godine);
       odabraniPas.setPasmina(pasmina);
       odabraniPas.setStatus(status);
       odabraniPas.setVelicina(velicina);
       pasDAO.azurirajPsa(odabraniPas);
       logService.zapisiAktivnost("Azuriran karton psa: " + odabraniPas.getIme());
       ucitajPse();
       tabela.clearSelection();
       odabraniPas = null;
       unosIme.setText("");
       unosDob.setText("");
       unosPasmina.setText("");
   }

   private void izbrisiPsa(){
       if(odabraniPas == null){
           JOptionPane.showMessageDialog(null, "Morate odabrati psa iz tabele!");
           return;
       }
       int potvrda =JOptionPane.showConfirmDialog(null, "Jeste li sigurni da želite izbrisati ovaj karton?", "Potvrda brisanja",JOptionPane.YES_NO_OPTION);
       if(potvrda == JOptionPane.YES_OPTION){
           pasDAO.izbrisiPsa(odabraniPas);
           logService.zapisiAktivnost("Obrisan je karton psa: " + odabraniPas.getIme());
           ucitajPse();
           odabraniPas = null;
       }
       tabela.clearSelection();

   }

   public void udomiPsa(){
       if(odabraniPas == null){
           JOptionPane.showMessageDialog(null, "Morate odabrati psa iz tabele!");
           return;
       }
       int potvrda = JOptionPane.showConfirmDialog(null, "Jeste li sigurni da želite udomiti ovog psa?", "Potvrda udomljavanja", JOptionPane.YES_NO_OPTION);
       if(potvrda == JOptionPane.YES_OPTION){
           pasDAO.udomiPsa(odabraniPas);
           logService.zapisiAktivnost("Udomljen je pas: " + odabraniPas.getIme());
           ucitajPse();
           odabraniPas = null;
       }
       tabela.clearSelection();

   }

   public void exportujPodatke(){
       JFileChooser fileChooser = new JFileChooser();
       int rezultat = fileChooser.showSaveDialog(mainPanel);
       if(rezultat == JFileChooser.APPROVE_OPTION){
           String putanja = fileChooser.getSelectedFile().getAbsolutePath();
           if(!putanja.endsWith(".csv")){
               putanja += ".csv";
           }
           exportService.exportujPse(listaPasa, putanja);
           JOptionPane.showMessageDialog(mainPanel, "Podaci su uspješno exportovani!");

       }
   }


    public JPanel getMainPanel(){
        return mainPanel;
    }

}
