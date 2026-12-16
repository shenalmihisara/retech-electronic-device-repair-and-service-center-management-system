package repository;

import db.HibernateUtill;
import model.dto.SparePartsDto;
import model.entity.SparePartsEntity;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class SparePartsRepository {

    SparePartsEntity spareParts = new SparePartsEntity();


    public List<String> searchSpareparts(String name) {
        Session session = HibernateUtill.getSession();

        return session.createQuery("SELECT s.name FROM SparePartsEntity s WHERE LOWER(s.name) LIKE :name",
                String.class)
                .setParameter("name", "%" + name.toLowerCase() + "%")
                .getResultList();
    }

    public boolean addSpareParts(SparePartsDto sparePartsDto) {

        Session session = HibernateUtill.getSession();

        Transaction transaction = session.beginTransaction();

        spareParts.setId(sparePartsDto.getId());
        spareParts.setName(sparePartsDto.getName());
        spareParts.setCategory(sparePartsDto.getCategory());
        spareParts.setCompatibleDevice(sparePartsDto.getCompatibleDevice());
        spareParts.setUnitPrice(sparePartsDto.getUnitPrice());
        spareParts.setStockQuantity(sparePartsDto.getStockQuantity());

        session.persist(spareParts);
        transaction.commit();

        return true;
    }

    public List<SparePartsEntity> getAllSpareParts() {
        Session session = HibernateUtill.getSession();

            return session.createQuery("FROM SparePartsEntity", SparePartsEntity.class).list();
    }

    public Long getAllPartsCount() {
        Session session = HibernateUtill.getSession();

        return session.createQuery("SELECT COUNT(s) FROM SparePartsEntity s", Long.class)
                .getSingleResult();
    }

    public Long getAvailableStockCount() {
        Session session = HibernateUtill.getSession();

        return session.createQuery("SELECT COUNT(s) FROM SparePartsEntity s WHERE s.stockQuantity >= 5", Long.class)
                .uniqueResult();

    }

    public Long getLowStockCCount() {
        Session session = HibernateUtill.getSession();

        return session.createQuery("SELECT COUNT(s) FROM SparePartsEntity s WHERE s.stockQuantity < 5", Long.class)
                .uniqueResult();
    }

    public Long getOutOfStockCount() {
        Session session = HibernateUtill.getSession();

        return session.createQuery("SELECT COUNT(s) FROM SparePartsEntity s WHERE s.stockQuantity = 0", Long.class)
                .uniqueResult();
    }

    public String generateSparePartId() {
        Session session = HibernateUtill.getSession();

        String lastId = session.createQuery("SELECT s.id FROM SparePartsEntity s ORDER BY s.id DESC", String.class)
                .setMaxResults(1)
                .uniqueResult();

        if (lastId == null){
            return "S001";
        }
        if (lastId.matches("R\\d+")){
            throw new IllegalStateException("Invalide Spare part id in database" + lastId);
        }
        int number = Integer.parseInt(lastId.substring(1));
        return String.format("S%03d", number + 1);
    }

    public SparePartsEntity getDeletedSparePartDetails(String id) {
        Session session = HibernateUtill.getSession();

        return session.createQuery("FROM SparePartsEntity WHERE id = :id", SparePartsEntity.class)
                .setParameter("id", id)
                .uniqueResult();
    }

    public boolean SparePartIsExist(String id) {
        Session session = HibernateUtill.getSession();

        return session.find(SparePartsEntity.class, id) != null;
    }

    public boolean deleteSparePart(String id) {
        Session session = HibernateUtill.getSession();

        Transaction transaction = session.beginTransaction();

        int row = session.createQuery("DELETE FROM SparePartsEntity WHERE id = :id")
                .setParameter("id", id)
                .executeUpdate();
        transaction.commit();

        return row > 0;
    }

    public boolean updateSparePart(
            String id, String name, String category, String compatibleDevice, String unitPrice, String stockQuantity
    ) {
        Session session = HibernateUtill.getSession();

        Transaction transaction = session.beginTransaction();

        String HQL = "UPDATE SparePartsEntity SET " +
                "name = :name, " +
                "category = :category, " +
                "compatibleDevice = :compatibleDevice," +
                "unitPrice = :unitPrice, " +
                "stockQuantity = :stockQuantity " +
                "WHERE id = :id";

        int row = session.createMutationQuery(HQL)
                .setParameter("id", id)
                .setParameter("name", name)
                .setParameter("category", category)
                .setParameter("compatibleDevice", compatibleDevice)
                .setParameter("unitPrice", unitPrice)
                .setParameter("stockQuantity", stockQuantity)
                .executeUpdate();

        transaction.commit();

        return row > 0;
    }
}
