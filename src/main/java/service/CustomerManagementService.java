package service;

import model.dto.CustomerDto;

import java.util.List;

public interface CustomerManagementService {
    boolean registerCustomer(CustomerDto customerDto);

    String genarateMemberId();

    List<CustomerDto> getAllCustomer();

    Long customerCount();
}
