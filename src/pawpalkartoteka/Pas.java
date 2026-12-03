package pawpalkartoteka;

import org.bson.Document;
import org.bson.types.ObjectId;

public class Pas {
    private ObjectId id;
    private String ime;
    private int dob;
    private String pasmina;
    private String status;
    private String velicina;

    public Pas(String ime, int dob, String pasmina, String status, String velicina){
        this.ime = ime;
        this.dob = dob;
        this.pasmina = pasmina;
        this.status = status;
        this.velicina = velicina;
    }

    public Pas(ObjectId id, String ime, int dob, String pasmina, String status, String velicina){
        this.id = id;
        this.ime = ime;
        this.dob = dob;
        this.pasmina = pasmina;
        this.status = status;
        this.velicina = velicina;
    }
    public Document toDocument() {
        if(id == null){
            return new Document ("Ime", ime)
                    .append("Dob", dob)
                    .append("Pasmina", pasmina)
                    .append("Status", status)
                    .append("Velicina", velicina);
        }
        else {
            return new Document("_id", id)
                    .append("Ime", ime)
                    .append("Dob", dob)
                    .append("Pasmina", pasmina)
                    .append("Status", status)
                    .append("Velicina", velicina);
        }
    }

    public ObjectId getId(){ return id; }
    public String getIme(){ return ime; }
    public int getDob(){ return dob; }
    public String getPasmina(){ return pasmina; }
    public String getStatus(){ return status; }
    public String getVelicina(){ return velicina; }

    public void setIme(String ime) {this.ime = ime;}
    public void setDob(int dob) {this.dob = dob;}
    public void setPasmina(String pasmina) {this.pasmina = pasmina;}
    public void setStatus(String status) {this.status = status;}
    public void setVelicina(String velicina) {this.velicina = velicina;}

}
