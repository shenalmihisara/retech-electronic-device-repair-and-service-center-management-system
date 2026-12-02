package service.impl;

import model.dto.CustomerDto;
import model.entity.CustomerEntity;
import repository.CustomerRepository;
import service.CustomerManagementService;

import java.util.ArrayList;
import java.util.List;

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

    @Override
    public List<CustomerDto> getAllCustomer() {
        List<CustomerEntity> allCustomer = customerRepository.getAllCustomer();
        List<CustomerDto> customerDtoList = new ArrayList<>();

        for (CustomerEntity customer : allCustomer){
            CustomerDto dto = new CustomerDto();

            dto.setId(customer.getId());
            dto.setName(customer.getName());
            dto.setEmail(customer.getEmail());
            dto.setPhoneNum(customer.getPhoneNum());
            dto.setAddress(customer.getAddress());

            customerDtoList.add(dto);
        }
        return customerDtoList;
    }

    @Override
    public Long customerCount() {
        return customerRepository.customerCount();
    }
}
