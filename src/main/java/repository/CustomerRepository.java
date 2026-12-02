package repository;

import db.HibernateUtill;
import model.dto.CustomerDto;
import model.entity.CustomerEntity;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class CustomerRepository {

    Session session = HibernateUtill.getSession();
    CustomerEntity customer = new CustomerEntity();

    public boolean registerCustomer(CustomerDto customerDto) {

        Transaction transaction = session.beginTransaction();

        customer.setId(customerDto.getId());
        customer.setName(customerDto.getName());
        customer.setEmail(customerDto.getEmail());
        customer.setPhoneNum(customerDto.getPhoneNum());
        customer.setAddress(customerDto.getAddress());

        session.persist(customer);
        transaction.commit();

        return true;

    }
}
