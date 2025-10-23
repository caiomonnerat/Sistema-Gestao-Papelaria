package com.sistemamvc.config;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import java.net.URL;
import java.util.Enumeration;

public class HibernateUtil {

    private static final String PERSISTENCE_UNIT_NAME = "papelariaPU";
    private static EntityManagerFactory factory;

    static {
        try {
            Enumeration<URL> resources = Thread.currentThread()
                    .getContextClassLoader()
                    .getResources("META-INF/persistence.xml");
            System.out.println("Arquivos persistence.xml encontrados no classpath:");
            while (resources.hasMoreElements()) {
                System.out.println(resources.nextElement());
            }

            factory = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT_NAME);
            System.out.println("Hibernate iniciado com sucesso!");
        } catch (Throwable ex) {
            System.err.println("Erro ao inicializar o Hibernate: " + ex);
            throw new ExceptionInInitializerError(ex);
        }
    }

    public static EntityManager getEntityManager() {
        return factory.createEntityManager();
    }

    public static void close() {
        if (factory != null && factory.isOpen()) {
            factory.close();
            System.out.println("Hibernate encerrado.");
        }
    }
}

