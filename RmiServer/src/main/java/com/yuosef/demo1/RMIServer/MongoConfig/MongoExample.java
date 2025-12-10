package com.yuosef.demo1.RMIServer.MongoConfig;


import com.mongodb.client.FindIterable;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import Rmi.User;
import com.yuosef.demo1.RMIServer.Models.ServerUser;
import com.yuosef.demo1.RMIServer.Models.UserRole;
import org.bson.Document;
import org.bson.types.ObjectId;




public class MongoExample {
    private final MongoService mongoService;
    public static MongoExample appMongoExample;
    public MongoExample(MongoService mongoService) {
        this.mongoService = mongoService;
    }

    public void insertPerson(String name, int age) {
        MongoCollection<Document> col = mongoService.getCollection("app_users");
        Document doc = new Document("name", name).append("age", age);
        col.insertOne(doc);
    }
    public void insertPerson(String name, int age, String password, UserRole role) {
        MongoCollection<Document> col = mongoService.getCollection("app_users");
        Document doc = new Document("name", name).append("age", age).append("password", password).append("role", role);
        col.insertOne(doc);
    }
    public String fetchPeople() {
        MongoCollection<Document> col = mongoService.getCollection("app_users");
        StringBuilder sb = new StringBuilder();
        FindIterable<Document> it = col.find();
        for (Document d : it) {
            sb.append(d.toJson()).append("\n");
        }
        return sb.toString();
    }


    public Document getPersonByname(String name) {
        MongoCollection<Document> col = mongoService.getCollection("app_users");
        return col.find(Filters.eq("name", new ObjectId(name))).first();
    }
    public ServerUser getUsernByname(String name) {
        MongoCollection<Document> col = mongoService.getCollection("app_users");
        Document doc = col.find(Filters.eq("name", name)).first();
        if (doc == null) {
            return null;
        }
        ServerUser user = new ServerUser();
        user.setId(doc.getObjectId("_id").toHexString());
        user.setName(doc.getString("name"));
        user.setPassword(doc.getString("password"));
        user.setAge(doc.getInteger("age"));
        String roleStr = doc.getString("role");
        if (roleStr != null) {
            user.setRole(UserRole.valueOf(roleStr));
        }

        return user;
    }




    // READ ONE by ID
    public Document getPersonById(String id) {
        MongoCollection<Document> col = mongoService.getCollection("app_users");
        return col.find(Filters.eq("_id", new ObjectId(id))).first();
    }


    // UPDATE (by ID)

    public boolean updatePerson(String id, String newName, int newAge) {
        MongoCollection<Document> col = mongoService.getCollection("app_users");

        var result = col.updateOne(
                Filters.eq("_id", new ObjectId(id)),
                Updates.combine(
                        Updates.set("name", newName),
                        Updates.set("age", newAge)
                )
        );

        return result.getModifiedCount() > 0;
    }


    // DELETE (by ID)
    public boolean deletePerson(String id) {
        MongoCollection<Document> col = mongoService.getCollection("app_users");

        var result = col.deleteOne(Filters.eq("_id", new ObjectId(id)));
        return result.getDeletedCount() > 0;
    }




    public boolean addPhone(String id, String phone) {
        MongoCollection<Document> col = mongoService.getCollection("app_users");

        var result = col.updateOne(
                Filters.eq("_id", new ObjectId(id)),
                Updates.set("phone", phone)
        );

        return result.getModifiedCount() > 0;
    }
}
