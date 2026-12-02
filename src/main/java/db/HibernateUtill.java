package db;

import model.entity.CustomerEntity;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtill {

    private static final SessionFactory sessionFactory =
            new Configuration().configure()
                    .addAnnotatedClass(CustomerEntity.class)
                    .buildSessionFactory();

    public static Session getSession() {
        return sessionFactory.openSession();
    }
}