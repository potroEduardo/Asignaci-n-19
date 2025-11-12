/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package config;

import com.mongodb.ConnectionString;
import com.mongodb.MongoClientSettings;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import static org.bson.codecs.configuration.CodecRegistries.fromProviders;
import static org.bson.codecs.configuration.CodecRegistries.fromRegistries;
import org.bson.codecs.configuration.CodecRegistry;
import org.bson.codecs.pojo.PojoCodecProvider;

/**
 *
 * @author Laptop
 */
public class MongoClientProvider {
    
    private static MongoClientProvider instance;
    private final MongoClient mongoClient;
    private final MongoDatabase database;

    private MongoClientProvider() {
       
        PojoCodecProvider pojoCodecProvider = PojoCodecProvider.builder()
                .automatic(true) 
                .build();


        CodecRegistry pojoCodecRegistry = fromRegistries(
                MongoClientSettings.getDefaultCodecRegistry(),
                fromProviders(pojoCodecProvider)
        );

  
        MongoClientSettings settings = MongoClientSettings.builder()
                .applyConnectionString(new ConnectionString(MongoConfig.URI))
                .codecRegistry(pojoCodecRegistry) // Aplicar el registro de codecs
                .build();

     
        this.mongoClient = MongoClients.create(settings);
        this.database = mongoClient.getDatabase(MongoConfig.DB_NAME);
    }

    
    public static synchronized MongoClientProvider getInstance() {
        if (instance == null) {
            instance = new MongoClientProvider();
        }
        return instance;
    }

 
    public MongoDatabase getDefaultDatabase() {
        return database;
    }

    public <T> MongoCollection<T> getCollection(String collectionName, Class<T> documentClass) {
        return database.getCollection(collectionName, documentClass);
    }

   
    public void close() {
        if (mongoClient != null) {
            mongoClient.close();
        }
    }
}
