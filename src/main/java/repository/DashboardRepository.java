package repository;

import db.HibernateUtill;
import model.entity.RepairEntity;
import org.hibernate.Session;

import java.util.List;

public class DashboardRepository {

    public Long getTotalRepairCount() {
        Session session = HibernateUtill.getSession();

        return session.createQuery("SELECT COUNT(r) FROM RepairEntity r", Long.class)
                .getSingleResult();
    }

    public Long getRepairCountByStatus(List<String> statusList) {
        Session session = HibernateUtill.getSession();

        return session.createQuery("SELECT COUNT(r) FROM RepairEntity r WHERE r.repairStatus IN :statusList", Long.class)
                .setParameter("statusList", statusList)
                .getSingleResult();
    }

    public Long getCustomerCount() {
        Session session = HibernateUtill.getSession();

        return session.createQuery("SELECT COUNT(c) FROM CustomerEntity c", Long.class)
                .getSingleResult();
    }

    public List<RepairEntity> getRecentRepairs(int limit) {
        Session session = HibernateUtill.getSession();

        return session.createQuery("FROM RepairEntity r ORDER BY r.id DESC", RepairEntity.class)
                .setMaxResults(limit)
                .list();
    }

    public List<String> getAllReceivedDates() {
        Session session = HibernateUtill.getSession();

        return session.createQuery("SELECT r.receivedDate FROM RepairEntity r", String.class)
                .list();
    }
}
