package controller.login;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import model.dto.LoginDTO;
import scean.SceanManager;
import service.LoginService;
import service.impl.LoginServiceImpl;

public class LoginPageController {

    @FXML
    public TextField txtUsername;

    @FXML
    public PasswordField txtPassword;

    @FXML
    public CheckBox chkRememberMe;

    @FXML
    public Button btnLogin;

    @FXML
    public Label lblMessage;

    public void btnLoginOnAction(ActionEvent actionEvent) {

        LoginService service = new LoginServiceImpl();

        LoginDTO loginDTO = new LoginDTO();

        if (txtUsername == null || txtUsername.getText().trim().isEmpty() ||
            txtPassword == null || txtPassword.getText().trim().isEmpty()
        ){
            new Alert(Alert.AlertType.ERROR, "Enter username and password").show();
            return;
        }
        loginDTO.setUserName(txtUsername.getText());
        loginDTO.setPassword(txtPassword.getText());

        if (service.CheckUserNameAndPassword(loginDTO)) {
            SceanManager.switchPage("/view/mainDashboard/Main_Dashboard_Page.fxml");
        }else {
            new Alert(Alert.AlertType.ERROR, "Invalid username or password").show();
        }
    }
}
