package com.Sethu.CodeClash.db;

import org.hibernate.HibernateException;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {
    private static final SessionFactory sessionFactory = buildSessionFactory();

    private static SessionFactory buildSessionFactory() {
        try {
            Configuration configuration = new Configuration().configure("/Configurations/hibernate.cfg.xml");

            // Override from environment variables if set (for Docker)
            String dbUrl = System.getenv("SPRING_DATASOURCE_URL");
            String dbUser = System.getenv("SPRING_DATASOURCE_USERNAME");
            String dbPass = System.getenv("SPRING_DATASOURCE_PASSWORD");

            if (dbUrl != null) configuration.setProperty("hibernate.connection.url", dbUrl);
            if (dbUser != null) configuration.setProperty("hibernate.connection.username", dbUser);
            if (dbPass != null) configuration.setProperty("hibernate.connection.password", dbPass);

            return configuration.buildSessionFactory();
        } catch (HibernateException ex) {
            System.err.println("Initial SessionFactory creation failed." + ex);
            throw new ExceptionInInitializerError(ex);
        }
    }

    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }

    public static void shutdown() {
        getSessionFactory().close();
    }
}

