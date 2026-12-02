package service;

import model.dto.CustomerDto;

public interface CustomerManagementService {
    boolean registerCustomer(CustomerDto customerDto);

    String genarateMemberId();
}
