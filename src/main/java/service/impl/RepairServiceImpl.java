package service.impl;

import db.HibernateUtill;
import model.dto.RepairDto;
import model.entity.RepairEntity;
import org.hibernate.Session;
import repository.CustomerRepository;
import repository.RepairRepository;
import repository.SparePartsRepository;
import service.RepairService;

import java.util.ArrayList;
import java.util.List;

public class RepairServiceImpl implements RepairService {

    RepairRepository repository = new RepairRepository();


    @Override
    public boolean registerRepairs(RepairDto repairDto) {
        return repository.registerRepairs(repairDto);
    }

    @Override
    public String genarateRepairId() {
        return repository.generateRepairId();
    }

    @Override
    public List<String> searchCustomer(String newValue) {
        return repository.searchCustomer(newValue);
    }

    @Override
    public List<String> searchSpareParts(String newValue) {
        return repository.searchSpareparts(newValue);
    }

    @Override
    public List<RepairDto> getAllCustomer() {
        List<RepairEntity> allRepairs = repository.getAllCustomer();
        List<RepairDto> repairDtoList = new ArrayList<>();

        for (RepairEntity repair : allRepairs){
            RepairDto repairDto = new RepairDto();

            repairDto.setId(repair.getId());
            repairDto.setCustomer(repair.getCustomer());
            repairDto.setDeviceType(repair.getDeviceType());
            repairDto.setBrand(repair.getBrand());
            repairDto.setReceivedDate(repair.getReceivedDate());
            repairDto.setAssignedTechnion(repair.getAssignedTechnion());
            repairDto.setRepairStatus(repair.getRepairStatus());
            repairDto.setServiceCharge(repair.getServiceCharge());

            repairDtoList.add(repairDto);
        }
        return repairDtoList;
    }

    @Override
    public Long getRepairCount() {
        return repository.getRepairCount();
    }

    @Override
    public RepairDto searchRepairDetails(String id) {
        RepairEntity repair = repository.searchRepairDetails(id);
        RepairDto repairDto = new RepairDto();

        repairDto.setCustomer(repair.getCustomer());
        repairDto.setDeviceType(repair.getDeviceType());
        repairDto.setDeviceModel(repair.getDeviceModel());
        repairDto.setRepairStatus(repair.getRepairStatus());

        return repairDto;
    }

    @Override
    public boolean repairIsExist(String id) {
        return repository.repairIsExist(id);
    }

    @Override
    public boolean updateStatus(String status, String RepairId) {
        return repository.updateStatus(status, RepairId);
    }

    @Override
    public Long getRecivedRepairCount() {
        return repository.getRecivedRepairCount();
    }

    @Override
    public Long getInProgressRepairCount() {
        return repository.getInProgressRepairCount();
    }

    @Override
    public Long getCompleatedRepairCount() {
        return repository.getCompleatedRepairCount();
    }
}
