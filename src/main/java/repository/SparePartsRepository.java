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
        sparePartsDto.setStockQuantity(sparePartsDto.getStockQuantity());

        session.persist(spareParts);
        transaction.commit();

        return true;
    }

    public List<SparePartsEntity> getAllSpareParts() {
        Session session = HibernateUtill.getSession();

            return session.createQuery("FROM SparePartsEntity", SparePartsEntity.class).list();
    }
}
