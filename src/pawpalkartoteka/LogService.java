package pawpalkartoteka;

import java.io.FileWriter;
import java.io.IOException;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;

public class LogService {
    public void zapisiAktivnost(String opis){
        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss");
        String vrijeme = LocalDateTime.now().format(format);
        try(FileWriter write = new FileWriter("aktivnosti.log", true)){
            write.write(vrijeme + " - " + opis + "\n");
        }catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
}

