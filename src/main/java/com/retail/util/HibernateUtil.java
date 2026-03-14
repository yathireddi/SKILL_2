package com.retail.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

/**
 * HibernateUtil
 * -------------
 * Utility class that creates and provides a single shared
 * SessionFactory instance (Singleton pattern).
 *
 * SessionFactory is heavyweight — create it ONCE per application.
 * Session is lightweight   — create it per operation (open/use/close).
 */
public class HibernateUtil {

    // Single shared instance
    private static SessionFactory sessionFactory;

    // Private constructor — prevent instantiation
    private HibernateUtil() {}

    /**
     * Returns the SessionFactory.
     * Reads config from: src/main/resources/hibernate.cfg.xml
     */
    public static SessionFactory getSessionFactory() {
        if (sessionFactory == null) {
            try {
                sessionFactory = new Configuration()
                        .configure("hibernate.cfg.xml")  // loads hibernate.cfg.xml
                        .buildSessionFactory();
                System.out.println("✅ Hibernate SessionFactory created successfully.");
            } catch (Exception e) {
                System.err.println("❌ Failed to create SessionFactory: " + e.getMessage());
                throw new RuntimeException(e);
            }
        }
        return sessionFactory;
    }

    /**
     * Shuts down the SessionFactory when the application exits.
     */
    public static void shutdown() {
        if (sessionFactory != null) {
            sessionFactory.close();
            System.out.println("✅ SessionFactory closed.");
        }
    }
}
