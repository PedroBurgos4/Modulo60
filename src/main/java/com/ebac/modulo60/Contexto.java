package com.ebac.modulo60;

import com.ebac.modulo60.model.DireccionesModel;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import org.bson.types.ObjectId;

import java.util.Optional;


public class Contexto {
    public static void main(String[] args) {
        String coneccionString = "mongodb://root:toor@localhost:27017";
        MongoClient mongoClient = MongoClients.create(coneccionString);
        MongoDatabase database = mongoClient.getDatabase("Modulo60");
       DireccionesModel direccionesModel = new DireccionesModel(database);
        //Insertar una direccion
//        Document document = new Document("calle", "Calle 1").append("numero", 1).append("estado", "Activo");
//        direccionesModel.insert(document);
        //Lista de direcciones
        //direccionesModel.finds();
        //Buscar una direccion
        ObjectId objectId = new ObjectId("68d4a742cb0d0a70e4039299");
        Document documentoABuscar = new Document("_id", objectId);
        Optional<Document> direccionBuscada = direccionesModel.findById(documentoABuscar);
       //Actualizar una direccion
//        direccionBuscada.ifPresent(direccionActual->{
//            Document document=new Document("calle", "Calle 2").append("numero", 2).append("estado", "Inactivo");
//        Document direccionActualizada = new Document("$set",document);
//        direccionesModel.update(direccionActual, direccionActualizada);
//        });
//        direccionesModel.finds();
        //Eliminar una direccion
        direccionesModel.finds();
        direccionBuscada.ifPresent(direccionesModel::delete);
        direccionesModel.finds();




    }
}
