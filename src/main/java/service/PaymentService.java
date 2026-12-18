package service;

import model.dto.RepairDto;
import model.entity.RepairEntity;

import java.util.List;

public interface PaymentService {
    List<String> loadRepairs();

    RepairDto getRepairDetails(String selectedRepairId);

    String getCustomerPhone(String customer);
}
