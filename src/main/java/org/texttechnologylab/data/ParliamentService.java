package org.texttechnologylab.data;

import com.mongodb.MongoClientSettings;
import com.mongodb.MongoCredential;
import com.mongodb.ServerAddress;
import com.mongodb.client.*;
import org.bson.Document;
import org.bson.conversions.Bson;

import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

/**
 * A central class for communicating with the database and for querying and creating plenary objects.
 * @author Giuseppe Abrami
 */
public class ParliamentService {

    private final String SPEECH_COLLECTION = "speeches";
    private final String SPEAKER_COLLECTION = "speaker";

    private MongoDatabase pDatabase = null;
    private MongoClient pClient = null;

    private ParliamentFactory pFactory = null;

    /**
     * Constructor
     * @param pFactory
     */
    public ParliamentService(ParliamentFactory pFactory){
        this.pFactory = pFactory;
        init();
    }


    private MongoDBConfig getConfig(){
        return new MongoDBConfig();
    }

    /**
     * Init
     */
    private void init() {

        MongoCredential credential = MongoCredential.createCredential(
                getConfig().getDBUser(),
                getConfig().getDB(), // database to authentificate
                getConfig().getDBPassword().toCharArray()
        );

        MongoClientSettings settings = MongoClientSettings.builder()
                .applyToClusterSettings(builder ->
                        builder.hosts(Arrays.asList(
                                new ServerAddress(getConfig().getDBHost(), getConfig().getDBPort())
                        ))
                )
                .credential(credential)
                .applyToSslSettings(builder -> builder.enabled(false))
                .applyToSocketSettings(builder->{
                    builder.readTimeout(3000, TimeUnit.SECONDS);
                    builder.connectTimeout(3000, TimeUnit.SECONDS);
                })
                .applyToConnectionPoolSettings(builder -> {
                    builder.maxConnecting(5);
                    builder.maxConnectionIdleTime(3600, TimeUnit.SECONDS);
                    builder.maxWaitTime(3600, TimeUnit.SECONDS);
                })
                .build();

        this.pClient = MongoClients.create(settings);

        this.pDatabase = this.pClient.getDatabase(getConfig().getDB());
        System.out.println("Connected successfully to Database " + getConfig().getDB());

    }

    /**
     * Get a collection
     * @param sCollection
     * @return
     */
    private MongoCollection<Document> getCollection(String sCollection){
        return pDatabase.getCollection(sCollection);
    }

    /**
     * Select speeches
     * @param bQuery
     * @param bFilter
     * @param bSort
     * @return
     */
    public List<Speech> getSpeeches(Bson bQuery, Bson bFilter, Bson bSort){

        List<Speech> rList = new ArrayList<>();

        MongoCursor<Document> rSet = getCollection(SPEECH_COLLECTION).find(bQuery).filter(bFilter).sort(bSort).allowDiskUse(true).cursor();

        while(rSet.hasNext()){
            rList.add(pFactory.getSpeech(rSet.next()));
        }

        return rList;

    }

    /**
     * Aggregate with speeches
     * @param bsonList
     * @return
     */
    public List<Speech> getSpeeches(List<Bson> bsonList){

        List<Speech> rList = new ArrayList<>();

        MongoCursor<Document> rSet = getCollection(SPEECH_COLLECTION).aggregate(bsonList).allowDiskUse(true).cursor();

        while(rSet.hasNext()){
            rList.add(this.pFactory.getSpeech(rSet.next()));
        }

        return rList;

    }

    /**
     * Select speakers
     * @param bQuery
     * @param bFilter
     * @param bSort
     * @return
     */
    public List<Speaker> getSpeakers(Bson bQuery, Bson bFilter, Bson bSort){

        List<Speaker> rList = new ArrayList<>();

        MongoCursor<Document> rSet = getCollection(SPEAKER_COLLECTION).find(bQuery).filter(bFilter).sort(bSort).allowDiskUse(true).cursor();

        while(rSet.hasNext()){
            rList.add(pFactory.getSpeaker(rSet.next()));
        }

        return rList;

    }

    /**
     * Aggregate with speakers
     * @param bsonList
     * @return
     */
    public List<Speaker> getSpeakers(List<Bson> bsonList){

        List<Speaker> rList = new ArrayList<>();

        MongoCursor<Document> rSet = getCollection(SPEAKER_COLLECTION).aggregate(bsonList).allowDiskUse(true).cursor();

        while(rSet.hasNext()){
            rList.add(pFactory.getSpeaker(rSet.next()));
        }

        return rList;

    }

}

/**
 * Internal class for the MongoDB Config
 * @author Giuseppe Abrami
 */
class MongoDBConfig extends Properties {

    /**
     * Constructor with a File-Object for the Config-File
     *
     * @param pFile
     * @throws IOException
     */
    public MongoDBConfig(File pFile) {
        this(pFile.getAbsolutePath());
    }

    /**
     * Constructor
     *
     * @throws IOException
     */
    public MongoDBConfig() {
        this(MongoDBConfig.class.getClassLoader().getResourceAsStream("db_connection_ro"));
    }

    /**
     * Constructor with the path of the Config-File
     *
     * @param sPath
     * @throws IOException
     */
    public MongoDBConfig(String sPath) {
        try {
            BufferedReader lReader = new BufferedReader(new InputStreamReader(new FileInputStream(new File(sPath)), "UTF-8"));
            this.load(lReader);
            lReader.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Constructor with the InputStream of the Config-File
     *
     * @param is
     * @throws IOException
     */
    public MongoDBConfig(InputStream is) {
        try {
            this.load(is);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Method to return a value; from a file or from the environment
     *
     * @param sKey     the hashtable key.
     * @param sDefault a default value.
     * @return
     */
    public String getProperty(String sKey, String sDefault) {
        if (this.containsKey(sKey)) {
            return super.getProperty(sKey, sDefault);
        } else {
            if (System.getenv().containsKey(sKey)) {
                return System.getenv().getOrDefault(sKey, sDefault);
            } else {
                return sDefault;
            }
        }
    }

    /**
     * Get DBHost
     *
     * @return
     */
    public String getDBHost() {
        return getProperty("remote_host", "localhost");
    }

    /**
     * Get DBUser
     *
     * @return
     */
    public String getDBUser() {
        return getProperty("remote_user", "user");
    }

    /**
     * Get DBPort
     *
     * @return
     */
    public int getDBPort() {
        return Integer.valueOf(getProperty("remote_port", "20717"));
    }

    /**
     * GetDBPassword
     *
     * @return
     */
    public String getDBPassword() {
        return getProperty("remote_password", "");
    }

    /**
     * Get DB
     *
     * @return
     */
    public String getDB() {
        return getProperty("remote_database", "database");
    }


}
