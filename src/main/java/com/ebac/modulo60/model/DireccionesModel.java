package com.ebac.modulo60.model;

import com.mongodb.client.FindIterable;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.result.DeleteResult;
import com.mongodb.client.result.UpdateResult;
import org.bson.Document;

import java.util.Objects;
import java.util.Optional;

public class DireccionesModel {
    private final MongoCollection<Document> collection;

    public DireccionesModel(MongoDatabase database) {
        collection = database.getCollection("direcciones");
    }
    public void insert(Document document){
        collection.insertOne(document);
    }
    public void finds(){
        FindIterable<Document> documents = collection.find();
        for(Document document : documents){
            System.out.println(document);
        }
    }
    public Optional<Document> findById(Document document){
        Document direccion=collection.find(document).first();
       if(!Objects.isNull(direccion)){
           System.out.println(direccion);
           return Optional.of(direccion);
       }
       return Optional.empty();
    }

    public void update(Document direccionActual, Document direccionNueva){
        UpdateResult updateResult = collection.updateOne(direccionActual,direccionNueva);
        if(updateResult.getModifiedCount() > 0){
            System.out.println("Dirección actualizada");
        }else{
            System.out.println("Dirección no actualizada");
        }
    }
    public void delete(Document document){
        DeleteResult deleteResult = collection.deleteOne(document);
        if(deleteResult.getDeletedCount() > 0){
            System.out.println("Dirección eliminada");
        }else{
            System.out.println("Dirección no eliminada");
        }
    }


}
