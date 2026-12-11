package service;

import model.dto.RepairDto;

import java.util.List;

public interface RepairService {
    boolean registerRepairs(RepairDto repairDto);

    String genarateRepairId();

    List<String> searchCustomer(String newValue);

    List<String> searchSpareParts(String keyword);

    List<RepairDto> getAllCustomer();

    Long getRepairCount();

    RepairDto searchRepairDetails(String id);

    boolean repairIsExist(String id);

    boolean updateStatus(String status, String txtRepairId);

    Long getRecivedRepairCount();

    Long getInProgressRepairCount();

    Long getCompleatedRepairCount();
}
