package com.ebac.modulo59;

import com.ebac.modulo59.dto.Telefonos;
import com.ebac.modulo59.model.TelefonosModel;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import java.util.List;


public class Contexto {

    public static void main(String[] args)  {
        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("coneccionLocalMySQL");
        EntityManager entityManager = entityManagerFactory.createEntityManager();
       TelefonosModel telefonosModel = new TelefonosModel(entityManager);
        //Crear Telefono
//        Telefonos telefonos = new Telefonos();
//        telefonos.setIdUsuario(8);
//        telefonos.setNumero("123456789");
//        telefonos.setTipo("Celular");
//        telefonosModel.save(telefonos);
        //Buscar Telefono
//        Telefonos telefonos = telefonosModel.findById(6);
//        System.out.println(telefonos);
        //Actualizar Telefono
//        telefonos.setNumero("987654321");
//        telefonosModel.update(telefonos);
//        Telefonos telefonoActualizado = telefonosModel.findById(6);
//        System.out.println(telefonoActualizado);
        //Eliminar Telefono
//        Telefonos telefono = telefonosModel.findById(6);
//        telefonosModel.delete(telefono);
//        //Listar Telefonos
       List<Telefonos> telefonos = telefonosModel.findTelephones();
       for(Telefonos telefono : telefonos){
           System.out.println(telefono.toString());
       }
        //System.out.println(telefonos);
        //Cierre de conexion
        entityManager.close();
        entityManagerFactory.close();

    }
}
