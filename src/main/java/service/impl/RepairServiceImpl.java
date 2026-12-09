package service.impl;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import model.dto.RepairDto;
import repository.CustomerRepository;
import repository.RepairRepository;
import repository.SparePartsRepository;
import service.RepairService;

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
}
