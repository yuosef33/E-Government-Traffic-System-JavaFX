package com.yuosef.demo1.RMIServer.MongoConfig;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

public class MongoService {
    private final MongoClient client;
    private final MongoDatabase database;

    public MongoService(String uri, String dbName){
        this.client= MongoClients.create(uri);
        this.database= client.getDatabase(dbName);
    }
    public MongoCollection<Document> getCollection(String name) {
        return database.getCollection(name);
    }

    public void close() {
        client.close();
    }
}
