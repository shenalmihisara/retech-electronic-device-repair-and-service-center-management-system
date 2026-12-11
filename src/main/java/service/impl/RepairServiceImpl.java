package service.impl;

import model.dto.RepairDto;
import model.entity.RepairEntity;
import repository.CustomerRepository;
import repository.RepairRepository;
import repository.SparePartsRepository;
import service.RepairService;

import java.util.ArrayList;
import java.util.List;

public class RepairServiceImpl implements RepairService {

    RepairRepository repairRepository = new RepairRepository();
    CustomerRepository customerRepository = new CustomerRepository();
    SparePartsRepository sparePartsRepository = new SparePartsRepository();


    @Override
    public boolean registerRepairs(RepairDto repairDto) {
        return repairRepository.registerRepairs(repairDto);
    }

    @Override
    public String genarateRepairId() {
        return repairRepository.generateRepairId();
    }

    @Override
    public List<String> searchCustomer(String newValue) {
        return customerRepository.searchCustomer(newValue);
    }

    @Override
    public List<String> searchSpareParts(String newValue) {
        return sparePartsRepository.searchSpareparts(newValue);
    }

    @Override
    public List<RepairDto> getAllCustomer() {
        List<RepairEntity> allRepairs = repairRepository.getAllCustomer();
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
        return repairRepository.getRepairCount();
    }

    @Override
    public RepairDto searchRepairDetails(String id) {
        RepairEntity repair = repairRepository.searchRepairDetails(id);
        RepairDto repairDto = new RepairDto();

        repairDto.setCustomer(repair.getCustomer());
        repairDto.setDeviceType(repair.getDeviceType());
        repairDto.setDeviceModel(repair.getDeviceModel());
        repairDto.setRepairStatus(repair.getRepairStatus());

        return repairDto;
    }

    @Override
    public boolean repairIsExist(String id) {
        return repairRepository.repairIsExist(id);
    }

    @Override
    public boolean updateStatus(String status, String RepairId) {
        return repairRepository.updateStatus(status, RepairId);
    }

    @Override
    public Long getRecivedRepairCount() {
        return repairRepository.getRecivedRepairCount();
    }

    @Override
    public Long getInProgressRepairCount() {
        return repairRepository.getInProgressRepairCount();
    }

    @Override
    public Long getCompleatedRepairCount() {
        return repairRepository.getCompleatedRepairCount();
    }
}
