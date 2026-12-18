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

    public RepairEntity getRepairDetails(String repairId) {
        Session session = HibernateUtill.getSession();

        return session.find(RepairEntity.class, repairId);
    }

    public Integer getCustomerPhone(String customerName) {
        Session session = HibernateUtill.getSession();

        return session.createQuery("SELECT c.phoneNum FROM CustomerEntity c WHERE c.name = :name", Integer.class)
                .setParameter("name", customerName)
                .setMaxResults(1)
                .uniqueResult();
    }
}