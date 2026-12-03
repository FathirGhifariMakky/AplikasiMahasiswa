package config;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import model.ModelMahasiswa;

public class HibernateUtil {
    private static final SessionFactory SESSION_FACTORY = buildSessionFactory();

    private static SessionFactory buildSessionFactory() {
        try {
            return new Configuration()
                    .configure("hibernate.cfg.xml")
                    .addAnnotatedClass(ModelMahasiswa.class)
                    .buildSessionFactory();
        } catch (Throwable ex) {
            System.err.println("Gagal membuat SessionFactory: " + ex.getMessage());
            throw new ExceptionInInitializerError(ex);
        }
    }

    public static SessionFactory getSessionFactory() {
        return SESSION_FACTORY;
    }

    public static void shutdown() {
        if (SESSION_FACTORY != null) {
            SESSION_FACTORY.close();
        }
    }
}
