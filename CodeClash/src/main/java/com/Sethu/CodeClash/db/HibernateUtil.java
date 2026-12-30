package com.Sethu.CodeClash.db;

import jakarta.annotation.PostConstruct;
import lombok.Getter;
import org.hibernate.HibernateException;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class HibernateUtil {
    @Getter
    private static SessionFactory sessionFactory;

    @Value("${spring.datasource.url}")
    String dbUrl;

    @Value("${spring.datasource.username}")
    String dbUser;

    @Value("${spring.datasource.password}")
    String dbPass;

    @PostConstruct
    private void buildSessionFactory() {
        try {
            Configuration configuration = new Configuration().configure("/Configurations/hibernate.cfg.xml");

            System.out.println(dbUrl + " " + dbPass + " " + dbUser);

            // Validate required env vars for production
            boolean hasUrl = dbUrl != null && !dbUrl.isBlank();
            boolean hasUser = dbUser != null && !dbUser.isBlank();
            boolean hasPass = dbPass != null && !dbPass.isBlank();

            if (hasUrl) configuration.setProperty("hibernate.connection.url", dbUrl);
            if (hasUser) configuration.setProperty("hibernate.connection.username", dbUser);
            if (hasPass) configuration.setProperty("hibernate.connection.password", dbPass);

            // Warn if running with defaults (likely local config in production)
            if (!hasUrl || !hasUser || !hasPass) {
                System.err.println("⚠️  WARNING: Database environment variables not fully set!");
                System.err.println("   SPRING_DATASOURCE_URL: " + (hasUrl ? "SET" : "MISSING (using hibernate.cfg.xml default)"));
                System.err.println("   SPRING_DATASOURCE_USERNAME: " + (hasUser ? "SET" : "MISSING (using hibernate.cfg.xml default)"));
                System.err.println("   SPRING_DATASOURCE_PASSWORD: " + (hasPass ? "SET" : "MISSING (using hibernate.cfg.xml default)"));
                System.err.println("   For production (Render), set all three: SPRING_DATASOURCE_URL, SPRING_DATASOURCE_USERNAME, SPRING_DATASOURCE_PASSWORD");
            }

            sessionFactory =  configuration.buildSessionFactory();
        } catch (HibernateException ex) {
            System.err.println("Initial SessionFactory creation failed: " + ex);
            throw new ExceptionInInitializerError(ex);
        }
    }

    public static void shutdown() {
        getSessionFactory().close();
    }
}

