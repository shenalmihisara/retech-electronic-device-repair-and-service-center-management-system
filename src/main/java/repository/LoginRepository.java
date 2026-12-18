
package repository;

import db.HibernateUtill;
import model.dto.LoginDTO;
import model.entity.LoginEntity;
import org.hibernate.Session;

public class LoginRepository {

    public LoginEntity CheckUserNameAndPassword(LoginDTO loginDTO) {

        Session session = HibernateUtill.getSession();

        String HQL = "FROM LoginEntity WHERE userName = :userName AND password = :password";

        LoginEntity userEntity = session.createQuery(HQL, LoginEntity.class)
                .setParameter("userName", loginDTO.getUserName())
                .setParameter("password", loginDTO.getPassword())
                .uniqueResult();

        return userEntity;
    }
}
