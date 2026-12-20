package controller.customer;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.dto.CustomerDto;
import service.CustomerService;
import service.impl.CustomerServiceImpl;

public class CustomerUpdatePageController {

    CustomerService service = new CustomerServiceImpl();

    @FXML
    private Button btnCancel;

    @FXML
    private Button btnUpdate;

    @FXML
    private VBox customerDetailsBox;

    @FXML
    private VBox editDetailsBox;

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
    private TextArea txtAddress;

    @FXML
    private TextField txtEmail;

    @FXML
    private TextField txtId;

    @FXML
    private TextField txtName;

    @FXML
    private TextField txtPhoneNumber;

    @FXML
    void cancelUpdate(ActionEvent event) {
        Stage stage = (Stage) btnCancel.getScene().getWindow();
        stage.close();
    }

    public void btnGetDetailsOnAction(ActionEvent actionEvent) {

        if (txtId.getText() == null || txtId.getText().isEmpty()){
            new Alert(Alert.AlertType.ERROR,"Enter your customer id").show();
            return;
        }
        if (service.customerIsExist(txtId.getText())) {
            CustomerDto updateCustomerData = service.updateCustomerData(txtId.getText());

            lblId.setText(updateCustomerData.getId());
            lblName.setText(updateCustomerData.getName());
            lblEmail.setText(updateCustomerData.getEmail());
            lblPhoneNumber.setText(String.valueOf(updateCustomerData.getPhoneNum()));
            lblAddress.setText(updateCustomerData.getAddress());

            txtId.setText(updateCustomerData.getId());
            txtId.setEditable(false);
            txtName.setText(updateCustomerData.getName());
            txtPhoneNumber.setText(String.valueOf(updateCustomerData.getPhoneNum()));
            txtEmail.setText(updateCustomerData.getEmail());
            txtAddress.setText(updateCustomerData.getAddress());
        } else {
            new Alert(Alert.AlertType.ERROR,"Canot find customer. Check again your id").show();
        }
    }

    @FXML
    void updateCustomer(ActionEvent event) {
        boolean isUpdate = service.updateCustomer(
                txtId.getText(),
                txtName.getText(),
                txtEmail.getText(),
                txtPhoneNumber.getText(),
                txtAddress.getText()
        );

        if (isUpdate){
            new Alert(Alert.AlertType.INFORMATION, "Successfully update customer").show();

            txtId.clear();
            txtName.clear();
            txtEmail.clear();
            txtPhoneNumber.clear();
            txtEmail.clear();
            lblId.setText(null);
            lblName.setText(null);
            lblEmail.setText(null);
            lblPhoneNumber.setText(null);
            lblAddress.setText(null);
            txtId.setEditable(true);

        }else {
            new Alert(Alert.AlertType.ERROR, "Failed to update customer").show();
        }
    }
}
