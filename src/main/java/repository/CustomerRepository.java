package repository;

import db.HibernateUtill;
import model.dto.CustomerDto;
import model.entity.CustomerEntity;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class CustomerRepository {

    CustomerEntity customer = new CustomerEntity();

    public boolean registerCustomer(CustomerDto customerDto) {

        Session session = HibernateUtill.getSession();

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

    public String genarateId() {

        Session session = HibernateUtill.getSession();

            String lastId = session.createQuery(
                            "SELECT c.id FROM CustomerEntity c ORDER BY c.id DESC",
                            String.class
                    )
                    .setMaxResults(1)
                    .uniqueResult();

            if (lastId == null){
                return "C001";
            }

            if (!lastId.matches("C\\d+")){
                throw new IllegalStateException("Invalide customer id in database: " + lastId);
            }

            int number = Integer.parseInt(lastId.substring(1));

            return String.format("C%03d", number + 1);
    }

    public List<CustomerEntity> getAllCustomer() {

        Session session = HibernateUtill.getSession();

        String HQL = "FROM CustomerEntity";

        return session.createQuery(HQL, CustomerEntity.class).list();
    }

    public Long customerCount() {
        Session session = HibernateUtill.getSession();

        String HQL = "SELECT COUNT(c) FROM CustomerEntity c";

        return session.createQuery(HQL, Long.class).uniqueResult();

    }

    public CustomerEntity updateCustomerData(String id) {
        Session session = HibernateUtill.getSession();

        String HQL = "FROM CustomerEntity WHERE id = :id";

        return session.createQuery(HQL, CustomerEntity.class)
                .setParameter("id", id)
                .uniqueResult();
    }

    public boolean updateCustomer(String id, String name, String email, String phoneNum, String address) {
        Session session = HibernateUtill.getSession();

        Transaction transaction = session.beginTransaction();

        String HQL = "UPDATE CustomerEntity SET " +
                "name = :name, " +
                "email = :email, " +
                "phoneNum = :phoneNum, " +
                "address = :address " +
                "WHERE id = :id";

        int row = session.createMutationQuery(HQL)
                .setParameter("id", id)
                .setParameter("name", name)
                .setParameter("email", email)
                .setParameter("phoneNum", phoneNum)
                .setParameter("address", address)
                .executeUpdate();

        transaction.commit();

        return row > 0;
    }

    public boolean isCustomerExists(String id) {
        Session session = HibernateUtill.getSession();

        CustomerEntity customer = session.find(CustomerEntity.class, id);

        return customer != null;
    }

    public boolean deleteCustomer(String id) {
        Session session = HibernateUtill.getSession();

        Transaction transaction = session.beginTransaction();

        String HQL = "DELETE FROM CustomerEntity WHERE id = :id";

        int row = session.createMutationQuery(HQL)
                .setParameter("id", id)
                .executeUpdate();
        transaction.commit();

        return row>0;
    }

    public CustomerEntity getDeleteCustomerDetails(String id) {
        Session session = HibernateUtill.getSession();

        String HQL = "FROM CustomerEntity WHERE id = :id";

        return session.createQuery(HQL, CustomerEntity.class)
                .setParameter("id", id)
                .uniqueResult();

    }

    public List<CustomerEntity> search(String searchText) {
        Session session = HibernateUtill.getSession();

        return session.createQuery("FROM CustomerEntity c WHERE " +
                        "CAST(c.id AS string) LIKE :search OR " +
                        "LOWER(c.name) LIKE :search OR " +
                        "LOWER(c.email) LIKE :search OR " +
                        "CAST(c.phoneNum AS string) LIKE :search OR " +
                        "LOWER(c.address) LIKE :search", CustomerEntity.class)
                .setParameter("search", "%" + searchText.toLowerCase() + "%")
                .getResultList();

    }

    public List<String> searchCustomer(String name) {
        Session session = HibernateUtill.getSession();

        return session.createQuery("SELECT c.name FROM CustomerEntity c WHERE LOWER(c.name) LIKE :name",
                        String.class)
                .setParameter("name", "%" + name.toLowerCase() + "%")
                .getResultList();

    }
}
