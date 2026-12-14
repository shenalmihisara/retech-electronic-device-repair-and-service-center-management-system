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
    public Long getLowStockCCount() {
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
}
