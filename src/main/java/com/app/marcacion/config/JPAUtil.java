package com.app.marcacion.config;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JPAUtil {

    private static final EntityManagerFactory emf
            = Persistence.createEntityManagerFactory("marcacionPU");

    public static EntityManager getEntityManager() {
        return emf.createEntityManager();
    }
}
