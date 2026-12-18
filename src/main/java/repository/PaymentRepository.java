package repository;

import db.HibernateUtill;
import model.entity.RepairEntity;
import org.hibernate.Session;

import java.util.List;

public class PaymentRepository {

    public List<String> loadRepairs() {
        Session session = HibernateUtill.getSession();

        String HQL = "SELECT r.id || ' - ' || r.customer FROM RepairEntity r " +
                "WHERE r.repairStatus = :repairStatus " +
                "AND r.id NOT IN (SELECT p.repairId FROM PaymentEntity p)";

        return session.createQuery(HQL, String.class)
                .setParameter("repairStatus", "Completed")
                .getResultList();
    }
}