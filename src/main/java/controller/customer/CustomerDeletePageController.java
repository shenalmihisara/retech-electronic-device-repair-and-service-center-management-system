package controller.customer;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.dto.CustomerDto;
import service.CustomerService;
import service.impl.CustomerServiceImpl;

public class CustomerDeletePageController {

    CustomerService service = new CustomerServiceImpl();

    @FXML
    private Button btnCancel;

    @FXML
    private Button btnDelete;

    @FXML
    private Button btnGetDetails;

    @FXML
    private VBox customerDetailsBox;

    @FXML
    private Label lblAddress;

    @FXML
    private Label lblEmail;

    @FXML
    private Label lblId;

    @FXML
    private Label lblName;

    @FXML
    private Label lblPhoneNumber;

    @FXML
    private TextField txtId;

    @FXML
    void btnCancelDeleteOnAction(ActionEvent event) {
        Stage stage = (Stage) btnCancel.getScene().getWindow();
        stage.close();
    }

    @FXML
    void btnDeleteCustomerOnAction(ActionEvent event) {
        boolean deleted = service.deleteCustomer(txtId.getText());

        if (deleted){
            new Alert(Alert.AlertType.INFORMATION, "Sucesfully delete customer").show();

            txtId.clear();
            lblId.setText(null);
            lblName.setText(null);
            lblPhoneNumber.setText(null);
            lblEmail.setText(null);
            lblAddress.setText(null);
        } else {
            new Alert(Alert.AlertType.ERROR, "Failed to delete customer").show();
        }

    }

    @FXML
    void btnGetDetailsOnAction(ActionEvent event) {

        if (txtId.getText() == null || txtId.getText().isEmpty()){
            new Alert(Alert.AlertType.ERROR,"Enter your customer id").show();
            return;
        }
        if (service.customerIsExist(txtId.getText())){

            CustomerDto deleteCustomerDto = service.getDeleteCustomerDetails(txtId.getText());

            lblId.setText(deleteCustomerDto.getId());
            lblName.setText(deleteCustomerDto.getName());
            lblPhoneNumber.setText(String.valueOf(deleteCustomerDto.getPhoneNum()));
            lblEmail.setText(deleteCustomerDto.getEmail());
            lblAddress.setText(deleteCustomerDto.getAddress());
        } else {
            new Alert(Alert.AlertType.ERROR,"Canot find customer. Check again your id").show();
        }
    }

}
