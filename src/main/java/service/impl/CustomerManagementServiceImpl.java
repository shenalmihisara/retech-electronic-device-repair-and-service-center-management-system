package service.impl;

import model.dto.CustomerDto;
import repository.CustomerRepository;
import service.CustomerManagementService;

public class CustomerManagementServiceImpl implements CustomerManagementService {

    CustomerRepository customerRepository = new CustomerRepository();

    @Override
    public boolean registerCustomer(CustomerDto customerDto) {
        return customerRepository.registerCustomer(customerDto);
    }

    @Override
    public String genarateMemberId() {
        return customerRepository.genarateId();
    }
}
