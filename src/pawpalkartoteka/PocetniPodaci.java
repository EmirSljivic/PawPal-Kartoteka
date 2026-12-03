package pawpalkartoteka;
import java.util.ArrayList;

public class PocetniPodaci {

    public static void ubaciPocetnePodatke(){
        PasDAO pasDAO = new PasDAO();
        ArrayList<Pas> psi = pasDAO.dohvatiPse();
        if(psi.isEmpty()){
            Pas rex = new Pas("Rex", 3, "Mješanac", "U skloništu", "Veliki");
            Pas luna = new Pas("Luna", 2, "Labrador", "U skloništu", "Srednji");
            Pas boris = new Pas("Boris", 7, "Mješanac", "Na liječenju", "Mali");
            Pas zara = new Pas("Zara", 1, "Husky", "U skloništu", "Srednji");
            pasDAO.dodajPsa(rex);
            pasDAO.dodajPsa(luna);
            pasDAO.dodajPsa(boris);
            pasDAO.dodajPsa(zara);
        }

    }


}
