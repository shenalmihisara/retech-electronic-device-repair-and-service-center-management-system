package service;

import model.dto.SparePartsDto;

import java.util.List;

public interface SparePartsService {
    boolean addSpareParts(SparePartsDto sparePartsDto);

    List<SparePartsDto> getAllSpareParts();

    Long getAllPartsCount();

    Long getAvailableStockCount();

    Long getLowStockCount();

    Long getOutOfStockCount();

    String generateSparePartId();;

    SparePartsDto getDetails(String id);

    boolean SparePartIsExist(String id);

    boolean deleteSparePart(String id);

    boolean updateSparePart(String id, String name, String category, String compatibleDevice, String unitPrice, String stockQty);
}