package pawpalkartoteka;

//Biblioteke
import java.util.ArrayList;

public class PocetniPodaci {

    //Metod za unos pocetnik podataka u bazu, ako je baza pri pokretanju programa prazna
    public static void ubaciPocetnePodatke(){
        PasDAO pasDAO = new PasDAO();
        ArrayList<Pas> psi = pasDAO.dohvatiPse();
        if(psi.isEmpty()){
            Pas rex = new Pas("Rex", 3, "Mjesanac", "U sklonistu", "Veliki");
            Pas luna = new Pas("Luna", 2, "Labrador", "U sklonistu", "Srednji");
            Pas boris = new Pas("Boris", 7, "Mjesanac", "Na lijecenju", "Mali");
            Pas zara = new Pas("Zara", 1, "Husky", "U sklonistu", "Srednji");
            pasDAO.dodajPsa(rex);
            pasDAO.dodajPsa(luna);
            pasDAO.dodajPsa(boris);
            pasDAO.dodajPsa(zara);
        }

    }


}
