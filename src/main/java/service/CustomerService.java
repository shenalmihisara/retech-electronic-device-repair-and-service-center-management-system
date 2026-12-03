package service;

import model.dto.CustomerDto;

import java.util.List;

public interface CustomerService {
    boolean registerCustomer(CustomerDto customerDto);

    String genarateMemberId();

    List<CustomerDto> getAllCustomer();

    Long customerCount();

    CustomerDto updateCustomerData(String text);

    boolean updateCustomer(String id, String name, String email, String phoneNum, String address);

    boolean customerIsExist(String id);

    CustomerDto getDeleteCustomerDetails(String id);

    boolean deleteCustomer(String id);

    List<CustomerDto> search(String searchText);
}
