import org.bson.BsonDocument;
import org.bson.Document;
import org.bson.conversions.Bson;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.texttechnologylab.data.ParliamentFactory;
import org.texttechnologylab.data.ParliamentService;
import org.texttechnologylab.data.Speaker;
import org.texttechnologylab.data.Speech;

@Nested
public class ExerciseFour {

    private static ParliamentService pService = null;

    @BeforeAll
    public static void init(){
        pService = new ParliamentService(new ParliamentFactory() {
            @Override
            public Speaker getSpeaker(Document bsonDocument) {
                return null;
            }

            @Override
            public Speech getSpeech(Document bsonDocument) {
                return null;
            }
        });
    }

    @Test
    public void testDB(){
        System.out.println("Test!");
    }

    @Test
    public void importData(){

        ParliamentService parliamentService = new ParliamentService(new ParliamentFactory() {
            @Override
            public Speaker getSpeaker(Document bsonDocument) {
                System.out.println(bsonDocument);
                return null;
            }

            @Override
            public Speech getSpeech(Document bsonDocument) {
                System.out.println(bsonDocument);
                return null;
            }
        });

        parliamentService.getSpeeches(BsonDocument.parse("{}"), BsonDocument.parse("{}"), BsonDocument.parse("{\"protocolid\": -1}"));

        

    }



}
