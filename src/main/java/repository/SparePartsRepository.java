package repository;

import db.HibernateUtill;
import org.hibernate.Session;

import java.util.List;

public class SparePartsRepository {


    public List<String> searchSpareparts(String name) {
        Session session = HibernateUtill.getSession();

        return session.createQuery("SELECT s.name FROM SparePartsEntity s WHERE LOWER(s.name) LIKE :name",
                String.class)
                .setParameter("name", "%" + name.toLowerCase() + "%")
                .getResultList();
    }
}
