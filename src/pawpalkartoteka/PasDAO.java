package pawpalkartoteka;

//Biblioteke
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoCursor;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import java.util.ArrayList;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import org.bson.conversions.Bson;

public class PasDAO {
    private final MongoCollection<Document> collection;

    //Konstruktor za povezivanje sa kolekcijom Psi u MongoDB bazi
    public PasDAO(){
        MongoDatabase db = MongoDBConnection.getDatabase();
        collection = db.getCollection("Psi");
    }

    //Metod za dodavanje novog psa
    public void dodajPsa(Pas pas){
        collection.insertOne(pas.toDocument());
    }

    //Metod za dohvatanje pasa iz baze
    public ArrayList<Pas> dohvatiPse(){
        ArrayList<Pas> lista = new ArrayList<>();
        MongoCursor<Document> cursor = collection.find().iterator();

        while(cursor.hasNext()){
            Document d = cursor.next();
            lista.add(new Pas(
                    d.getObjectId("_id"),
                    d.getString("Ime"),
                    d.getInteger("Dob"),
                    d.getString("Pasmina"),
                    d.getString("Status"),
                    d.getString("Velicina")

                    ));
        }
        return lista;
    }

    //Metod za ažuriranje kartona psa
    public void azurirajPsa(Pas pas){
        Bson filter = Filters.eq("_id", pas.getId());
        Bson update = Updates.combine(
                Updates.set("Ime", pas.getIme()),
                Updates.set("Dob", pas.getDob()),
                Updates.set("Pasmina", pas.getPasmina()),
                Updates.set("Status", pas.getStatus()),
                Updates.set("Velicina", pas.getVelicina())
        );
        collection.updateOne(filter, update);

    }


    //Metod za brisanje kartona psa
    public void izbrisiPsa(Pas pas){
        Bson filter = Filters.eq("_id", pas.getId());
        collection.deleteOne(filter);
}


    //Metod za udomljavanje psa
    public void udomiPsa(Pas pas){
        Bson filter = Filters.eq("_id", pas.getId());
        Bson update = Updates.set("Status", "Udomljen");
        collection.updateOne(filter, update);
}



}
