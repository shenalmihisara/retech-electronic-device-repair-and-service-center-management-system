package repository;

import db.HibernateUtill;
import model.dto.RepairDto;
import model.entity.RepairEntity;
import org.hibernate.Session;
import org.hibernate.Transaction;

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
        repair.setServiceCharge(repairDto.getServiceCharge());

        session.persist(repair);
        transaction.commit();

        return true;
    }

    public String generateRepairId() {
        Session session = HibernateUtill.getSession();

        String lastId = session.createQuery("SELECT r.id FROM RepairEntity r ORDER BY r.id DESC", String.class)
                .setMaxResults(1)
                .uniqueResult();

        if (lastId == null){
            return "R001";
        }
        if (!lastId.matches("R\\d+")){
            throw new IllegalStateException("Invalide customer id in database: " + lastId);
        }
        int number = Integer.parseInt(lastId.substring(1));

        return String.format("R%03d", number + 1);

    }
}
