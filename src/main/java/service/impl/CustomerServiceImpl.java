package service.impl;

import model.dto.CustomerDto;
import model.entity.CustomerEntity;
import repository.CustomerRepository;
import service.CustomerService;

import java.util.ArrayList;
import java.util.List;

public class CustomerServiceImpl implements CustomerService {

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

    @Override
    public CustomerDto updateCustomerData(String id) {
        CustomerEntity customer = customerRepository.updateCustomerData(id);
        CustomerDto customerDto = new CustomerDto(
                customer.getId(),
                customer.getName(),
                customer.getEmail(),
                customer.getPhoneNum(),
                customer.getAddress()
        );

        return customerDto;
    }

    @Override
    public boolean updateCustomer(String id, String name, String email, String phoneNum, String address) {
        return customerRepository.updateCustomer(id, name, email, phoneNum, address);
    }

    @Override
    public boolean customerIsExist(String id) {
        boolean customerFound = customerRepository.isCustomerExists(id);
        if (customerFound){
            return true;
        }
        return false;
    }

    @Override
    public CustomerDto getDeleteCustomerDetails(String id) {
        CustomerEntity deleteCustomerDetails = customerRepository.getDeleteCustomerDetails(id);
        CustomerDto customerDto = new CustomerDto(
                deleteCustomerDetails.getId(),
                deleteCustomerDetails.getName(),
                deleteCustomerDetails.getEmail(),
                deleteCustomerDetails.getPhoneNum(),
                deleteCustomerDetails.getAddress()
        );
        return customerDto;
    }

    @Override
    public boolean deleteCustomer(String id) {
        return customerRepository.deleteCustomer(id);
    }

    @Override
    public List<CustomerDto> search(String searchText) {
        List<CustomerEntity> search = customerRepository.search(searchText);
        List<CustomerDto> customerDtoList = new ArrayList<>();

        for (CustomerEntity customer : search){
            CustomerDto customerDto = new CustomerDto();

            customerDto.setId(customer.getId());
            customerDto.setName(customer.getName());
            customerDto.setEmail(customer.getEmail());
            customerDto.setPhoneNum(customer.getPhoneNum());
            customerDto.setAddress(customer.getAddress());

            customerDtoList.add(customerDto);
        }
        return customerDtoList;
    }
}
