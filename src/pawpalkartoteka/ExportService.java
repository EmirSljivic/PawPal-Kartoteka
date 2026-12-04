package pawpalkartoteka;

import java.util.ArrayList;
import java.io.IOException;
import java.io.FileWriter;

public class ExportService {

    public void exportujPse(ArrayList<Pas> listaPasa, String putanja){
        int uSklonistu = 0;
        int udomljeni = 0;
        int naLijecenju = 0;
        int mali = 0;
        int srednji = 0;
        int veliki = 0;

        try(FileWriter write = new FileWriter(putanja)){
            write.write("Ime,Dob,Pasmina,Status,Velicina\n");

            for(Pas pas : listaPasa){
                write.write(pas.getIme() + "," + pas.getDob() + "," + pas.getPasmina() + "," + pas.getStatus() + "," + pas.getVelicina() + "\n");
                if(pas.getStatus().equals("U sklonistu")){
                    uSklonistu ++;
                }
                if(pas.getStatus().equals("Udomljen")){
                    udomljeni ++;
                }
                if(pas.getStatus().equals("Na lijecenju")){
                    naLijecenju ++;
                }
                if(pas.getVelicina().equals("Mali")){
                    mali ++;
                }
                if(pas.getVelicina().equals("Srednji")){
                    srednji ++;
                }
                if(pas.getVelicina().equals("Veliki")){
                    veliki ++;
                }

            }

            write.write("\nStatistika po statusu\n");
            write.write("U sklonistu, " + uSklonistu + "\n");
            write.write("Udomljeni, " + udomljeni + "\n");
            write.write("Na lijecenju, " + naLijecenju + "\n");

            write.write("\nStatistika po velicini\n");
            write.write("Mali, " + mali + "\n");
            write.write("Srednji, " + srednji + "\n");
            write.write("Veliki, " + veliki + "\n");


        }catch (IOException e){
            System.out.println(e.getMessage());
        }

    }

}
