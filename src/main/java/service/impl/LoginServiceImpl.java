
package service.impl;

import model.dto.LoginDTO;
import model.entity.LoginEntity;
import repository.LoginRepository;
import service.LoginService;

public class LoginServiceImpl implements LoginService {

    LoginRepository repository = new LoginRepository();

    @Override
    public boolean CheckUserNameAndPassword(LoginDTO loginDTO) {

        LoginEntity userEntity = repository.CheckUserNameAndPassword(loginDTO);

        if (userEntity == null) {
            return false;
        }

        return userEntity.getUserName().equals(loginDTO.getUserName())
                && userEntity.getPassword().equals(loginDTO.getPassword());
    }
}
