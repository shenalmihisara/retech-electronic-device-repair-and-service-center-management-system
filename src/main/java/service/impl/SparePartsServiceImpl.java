package service.impl;

import model.dto.SparePartsDto;
import repository.SparePartsRepository;
import service.SparePartsService;

public class SparePartsServiceImpl implements SparePartsService {

    SparePartsRepository repository = new SparePartsRepository();

    @Override
    public boolean addSpareParts(SparePartsDto sparePartsDto) {
        return repository.addSpareParts(sparePartsDto);
    }
}
