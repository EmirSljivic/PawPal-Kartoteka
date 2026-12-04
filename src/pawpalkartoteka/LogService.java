package pawpalkartoteka;

//Biblioteke
import java.io.FileWriter;
import java.io.IOException;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;

public class LogService {

    //Metod za zapisivanje logova
    public void zapisiAktivnost(String opis){

        //Zapisivanje vremena promjena
        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss");
        String vrijeme = LocalDateTime.now().format(format);
        //try catch blok
        try(FileWriter write = new FileWriter("aktivnosti.log", true)){
            write.write(vrijeme + " - " + opis + "\n");
        }catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
}

