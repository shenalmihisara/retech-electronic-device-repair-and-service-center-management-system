package db;

import model.entity.CustomerEntity;
import model.entity.PaymentEntity;
import model.entity.RepairEntity;
import model.entity.SparePartsEntity;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtill {

    private static final SessionFactory sessionFactory = new Configuration().configure()
                    .addAnnotatedClass(CustomerEntity.class)
                    .addAnnotatedClass(RepairEntity.class)
                    .addAnnotatedClass(SparePartsEntity.class)
                    .addAnnotatedClass(PaymentEntity.class)
                    .buildSessionFactory();

    public static Session getSession() {
        return sessionFactory.openSession();
    }
}