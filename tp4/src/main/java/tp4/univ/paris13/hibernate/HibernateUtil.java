package tp4.univ.paris13.hibernate;

import org.hibernate.SessionFactory;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import tp4.univ.paris13.model.Adresse;
import tp4.univ.paris13.model.Personne;

public class HibernateUtil {
    private static SessionFactory sessionFactory;

    public static SessionFactory getSessionFactory() {
        if (sessionFactory == null) {
            StandardServiceRegistry registry = new StandardServiceRegistryBuilder()
                    .configure() // Charge hibernate.cfg.xml
                    .build();
            
            Metadata metadata = new MetadataSources(registry)
                    .addAnnotatedClass(Personne.class)
                    .addAnnotatedClass(Adresse.class)
                    .getMetadataBuilder()
                    .build();
            
            sessionFactory = metadata.getSessionFactoryBuilder().build();
        }
        return sessionFactory;
    }
}