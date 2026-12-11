package service;

import model.dto.SparePartsDto;

import java.util.List;

public interface SparePartsService {
    boolean addSpareParts(SparePartsDto sparePartsDto);

    List<SparePartsDto> getAllSpareParts();
}