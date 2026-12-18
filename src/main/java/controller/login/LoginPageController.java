package controller.login;

import javafx.event.ActionEvent;
import scean.SceanManager;

public class LoginPageController {
    public void btnLoginOnAction(ActionEvent actionEvent) {
        SceanManager.switchPage("/view/mainDashboard/Main_Dashboard_Page.fxml");
    }
}
