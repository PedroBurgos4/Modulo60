package com.ebac.modulo59.model;

import com.ebac.modulo59.dto.Telefonos;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import java.util.List;

public class TelefonosModel {
    private final EntityManager entityManager;

    public TelefonosModel(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    public void save(Telefonos telefono) {
        EntityTransaction transaction = entityManager.getTransaction();
        try{
            transaction.begin();
            entityManager.persist(telefono);
            transaction.commit();
        }catch(Exception e){
            transaction.rollback();
        }

    }
    public void update(Telefonos telefono) {
        EntityTransaction transaction = entityManager.getTransaction();
        try {
            transaction.begin();
            entityManager.merge(telefono);
            transaction.commit();
        }catch(Exception e){
            transaction.rollback();
        }

    }
    public void delete(Telefonos telefono) {
           EntityTransaction transaction = entityManager.getTransaction();
       try {
           transaction.begin();
           entityManager.remove(telefono);
           transaction.commit();
       }catch(Exception e){
           transaction.rollback();
       }
    }
    public Telefonos findById(int id) {
        return entityManager.find(Telefonos.class, id);
    }
    public List<Telefonos> findTelephones() {
        String sql = "SELECT * FROM telefonos ";
        return entityManager.createNativeQuery(sql,Telefonos.class).getResultList();
    }

}
