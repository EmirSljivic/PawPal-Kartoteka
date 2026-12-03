package pawpalkartoteka;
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
    public PasDAO(){
        MongoDatabase db = MongoDBConnection.getDatabase();
        collection = db.getCollection("Psi");
    }

    public void dodajPsa(Pas pas){
        collection.insertOne(pas.toDocument());
    }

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

public void izbrisiPsa(Pas pas){
        Bson filter = Filters.eq("_id", pas.getId());
        collection.deleteOne(filter);
}


public void udomiPsa(Pas pas){
        Bson filter = Filters.eq("_id", pas.getId());
        Bson update = Updates.set("Status", "Udomljen");
        collection.updateOne(filter, update);
}



}
