package repository;

import db.HibernateUtill;
import model.dto.RepairDto;
import model.entity.RepairEntity;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class RepairRepository {

    RepairEntity repair = new RepairEntity();

    public boolean registerRepairs(RepairDto repairDto) {

        Session session = HibernateUtill.getSession();

        Transaction transaction = session.beginTransaction();

        repair.setId(repairDto.getId());
        repair.setBrand(repairDto.getBrand());
        repair.setCustomer(repairDto.getCustomer());
        repair.setAssignedTechnion(repairDto.getAssignedTechnion());
        repair.setDeviceModel(repairDto.getDeviceModel());
        repair.setDeviceType(repairDto.getDeviceType());
        repair.setFault(repairDto.getFault());
        repair.setReceivedDate(repairDto.getReceivedDate());
        repair.setSerialNo(repairDto.getSerialNo());
        repair.setEstimatedDate(repairDto.getEstimatedDate());
        repair.setSpareParts(repairDto.getSpareParts());
        repair.setTechnician(repairDto.getAssignedTechnion());
        repair.setServiceCharge(repairDto.getServiceCharge());
        repair.setRepairStatus(repairDto.getRepairStatus());

        session.persist(repair);
        transaction.commit();

        return true;
    }

    public String generateRepairId() {
        Session session = HibernateUtill.getSession();

        String lastId = session.createQuery("SELECT r.id FROM RepairEntity r ORDER BY r.id DESC", String.class)
                .setMaxResults(1)
                .uniqueResult();

        if (lastId == null) {
            return "R001";
        }
        if (!lastId.matches("R\\d+")) {
            throw new IllegalStateException("Invalide customer id in database: " + lastId);
        }
        int number = Integer.parseInt(lastId.substring(1));

        return String.format("R%03d", number + 1);

    }

    public List<RepairEntity> getAllCustomer() {
        Session session = HibernateUtill.getSession();

        String HQL = "FROM RepairEntity";

        return session.createQuery(HQL, RepairEntity.class).list();
    }

    public Long getRepairCount() {
        Session session = HibernateUtill.getSession();

        return session.createQuery("SELECT COUNT(r) FROM RepairEntity r", Long.class)
                .getSingleResult();

    }

    public RepairEntity searchRepairDetails(String id) {
        Session session = HibernateUtill.getSession();

        return session.createQuery("FROM RepairEntity WHERE id = :id", RepairEntity.class)
                .setParameter("id", id)
                .uniqueResult();
    }

    public boolean repairIsExist(String id) {
        Session session = HibernateUtill.getSession();

        RepairEntity repair = session.find(RepairEntity.class, id);

        return repair != null;
    }

    public boolean updateStatus(String status, String repairId) {
        Session session = HibernateUtill.getSession();
        Transaction transaction = session.beginTransaction();

        RepairEntity findId = session.find(RepairEntity.class, repairId);

        if (findId != null) {
            findId.setRepairStatus(String.valueOf(status));
        }

        transaction.commit();
        return true;
    }

    public Long getRecivedRepairCount() {
        Session session = HibernateUtill.getSession();

        return session.createQuery("SELECT COUNT(r) FROM RepairEntity r WHERE r.repairStatus = 'Received'", Long.class)
                .getSingleResult();
    }

    public Long getInProgressRepairCount() {
        Session session = HibernateUtill.getSession();

        return session.createQuery("SELECT COUNT(r) FROM RepairEntity r WHERE r.repairStatus = 'In progress'", Long.class)
                .getSingleResult();
    }

    public Long getCompleatedRepairCount() {
        Session session = HibernateUtill.getSession();

        return session.createQuery("SELECT COUNT(r) FROM RepairEntity r WHERE r.repairStatus = 'Completed'", Long.class)
                .getSingleResult();
    }

    public List<String> searchCustomer(String name) {
        Session session = HibernateUtill.getSession();

        return session.createQuery("SELECT c.name FROM CustomerEntity c WHERE LOWER(c.name) LIKE :name",
                        String.class)
                .setParameter("name", "%" + name.toLowerCase() + "%")
                .getResultList();

    }

    public List<String> searchSpareparts(String name) {
        Session session = HibernateUtill.getSession();

        return session.createQuery("SELECT s.name FROM SparePartsEntity s WHERE LOWER(s.name) LIKE :name",
                        String.class)
                .setParameter("name", "%" + name.toLowerCase() + "%")
                .getResultList();
    }
}
