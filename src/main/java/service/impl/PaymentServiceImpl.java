package service.impl;

import model.dto.RepairDto;
import model.entity.RepairEntity;
import repository.PaymentRepository;
import service.PaymentService;

import java.util.ArrayList;
import java.util.List;

public class PaymentServiceImpl implements PaymentService {

    PaymentRepository repository = new PaymentRepository();

    @Override
    public List<String> loadRepairs() {
        return repository.loadRepairs();
    }

    @Override
    public RepairDto getRepairDetails(String repairId) {
        RepairEntity repair = repository.getRepairDetails(repairId);

        if (repair == null) {
            return null;
        }
        RepairDto repairDto = new RepairDto();

        repairDto.setId(repair.getId());
        repairDto.setCustomer(repair.getCustomer());
        repairDto.setDeviceType(repair.getDeviceType());
        repairDto.setBrand(repair.getBrand());
        repairDto.setDeviceModel(repair.getDeviceModel());
        repairDto.setReceivedDate(repair.getReceivedDate());
        repairDto.setAssignedTechnion(repair.getAssignedTechnion());
        repairDto.setServiceCharge(repair.getServiceCharge());
        repairDto.setRepairStatus(repair.getRepairStatus());

        return repairDto;
    }

    @Override
    public String getCustomerPhone(String customerName) {
        Integer phone = repository.getCustomerPhone(customerName);

        return phone == null ? "—" : "0" + phone;
    }
}
