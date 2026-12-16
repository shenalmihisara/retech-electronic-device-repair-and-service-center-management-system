package service.impl;

import model.dto.SparePartsDto;
import model.entity.SparePartsEntity;
import repository.SparePartsRepository;
import service.SparePartsService;

import java.util.ArrayList;
import java.util.List;

public class SparePartsServiceImpl implements SparePartsService {

    SparePartsRepository repository = new SparePartsRepository();

    @Override
    public boolean addSpareParts(SparePartsDto sparePartsDto) {
        return repository.addSpareParts(sparePartsDto);
    }

    @Override
    public List<SparePartsDto> getAllSpareParts() {

        List<SparePartsEntity> entities = repository.getAllSpareParts();

        List<SparePartsDto> dtoList = new ArrayList<>();

        for (SparePartsEntity entity : entities) {

            SparePartsDto dto = new SparePartsDto();

            dto.setId(entity.getId());
            dto.setName(entity.getName());
            dto.setCategory(entity.getCategory());
            dto.setCompatibleDevice(entity.getCompatibleDevice());
            dto.setUnitPrice(String.valueOf(entity.getUnitPrice()));
            dto.setStockQuantity(entity.getStockQuantity());

            dtoList.add(dto);
        }

        return dtoList;
    }

    @Override
    public Long getAllPartsCount() {
        return repository.getAllPartsCount();
    }

    @Override
    public Long getAvailableStockCount() {
        return repository.getAvailableStockCount();
    }

    @Override
    public Long getLowStockCount() {
        return repository.getLowStockCCount();
    }

    @Override
    public Long getOutOfStockCount() {
        return repository.getOutOfStockCount();
    }

    @Override
    public String generateSparePartId() {
        return repository.generateSparePartId();
    }

    @Override
    public SparePartsDto getDetails(String id) {
        SparePartsEntity deletedSparePartDetails = repository.getDeletedSparePartDetails(id);

        SparePartsDto sparePartsDto = new SparePartsDto();

        sparePartsDto.setId(deletedSparePartDetails.getId());
        sparePartsDto.setName(deletedSparePartDetails.getName());
        sparePartsDto.setCategory(deletedSparePartDetails.getCategory());
        sparePartsDto.setCompatibleDevice(deletedSparePartDetails.getCompatibleDevice());
        sparePartsDto.setUnitPrice(deletedSparePartDetails.getUnitPrice());
        sparePartsDto.setStockQuantity(deletedSparePartDetails.getStockQuantity());

        return sparePartsDto;

    }

    @Override
    public boolean SparePartIsExist(String id) {
        return repository.SparePartIsExist(id);
    }

    @Override
    public boolean deleteSparePart(String id) {
        return repository.deleteSparePart(id);
    }

    @Override
    public boolean updateSparePart(
            String id, String name, String category, String compatibleDevice, String unitPrice, String stockQty
    ) {
        return repository.updateSparePart(id, name, category, compatibleDevice, unitPrice, stockQty);
    }
}
