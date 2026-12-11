package service;

import model.dto.RepairDto;

import java.util.List;

public interface RepairService {
    boolean registerRepairs(RepairDto repairDto);

    String genarateRepairId();

    List<String> searchCustomer(String newValue);

    List<String> searchSpareParts(String keyword);;

    List<RepairDto> getAllCustomer();

    Long getRepairCount();
}
