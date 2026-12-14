package service;

import model.dto.SparePartsDto;

import java.util.List;

public interface SparePartsService {
    boolean addSpareParts(SparePartsDto sparePartsDto);

    List<SparePartsDto> getAllSpareParts();

    Long getAllPartsCount();

    Long getAvailableStockCount();

    Long getLowStockCCount();

    Long getOutOfStockCount();

    String generateSparePartId();
}