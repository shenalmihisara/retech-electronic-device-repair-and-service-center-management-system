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
}
