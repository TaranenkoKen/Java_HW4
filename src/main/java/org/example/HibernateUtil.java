package org.example;

import org.flywaydb.core.Flyway;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import org.example.entity.Client;
import org.example.entity.Planet;
import org.example.entity.Ticket;

public class HibernateUtil {
    private static final SessionFactory sessionFactory = buildSessionFactory();

    private static SessionFactory buildSessionFactory() {
        try {
            Properties properties = new Properties();
            try (InputStream input = HibernateUtil.class.getClassLoader().getResourceAsStream("hibernate.properties")) {
                if (input == null) {
                    throw new RuntimeException("Unable to find hibernate.properties");
                }
                properties.load(input);
            } catch (IOException ex) {
                throw new RuntimeException("Failed to load hibernate.properties", ex);
            }

            String dbUrl = properties.getProperty("hibernate.connection.url");
            String dbUser = properties.getProperty("hibernate.connection.username");
            String dbPass = properties.getProperty("hibernate.connection.password");

            Flyway flyway = Flyway.configure()
                    .dataSource(dbUrl, dbUser, dbPass)
                    .load();
            flyway.migrate();

            Configuration configuration = new Configuration();
            configuration.addProperties(properties);

            configuration.addAnnotatedClass(Client.class);
            configuration.addAnnotatedClass(Planet.class);
            configuration.addAnnotatedClass(Ticket.class);

            return configuration.buildSessionFactory();
        } catch (Throwable ex) {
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