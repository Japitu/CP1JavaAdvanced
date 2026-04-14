package br.com.fiap.cp1.util;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JPAUtil {


    private static final String PERSISTENCE_UNIT = "cp1-pu";


    private static EntityManagerFactory factory;

    static {
        try {
            factory = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
            System.out.println("[JPA] EntityManagerFactory criada com sucesso.");
        } catch (Exception e) {
            System.err.println("[JPA] Erro ao criar EntityManagerFactory: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }


    public static EntityManager getEntityManager() {
        return factory.createEntityManager();
    }


    public static void close() {
        if (factory != null && factory.isOpen()) {
            factory.close();
            System.out.println("[JPA] EntityManagerFactory encerrada.");
        }
    }
}
