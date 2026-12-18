package controller.customer;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import model.dto.CustomerDto;
import scean.SceanManager;
import service.CustomerService;
import service.impl.CustomerServiceImpl;

import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class CustomerManagementPageController implements Initializable {

    CustomerService customer = new CustomerServiceImpl();

    @FXML
    public Button btnAddCustomer;

    @FXML
    private Button btnClear;

    @FXML
    private Button btnCustomer;

    @FXML
    private Button btnDashboard;

    @FXML
    private Button btnDelete;

    @FXML
    private Button btnDevices;

    @FXML
    private Button btnHistory;

    @FXML
    private Button btnLogout;

    @FXML
    private Button btnPayment;

    @FXML
    private Button btnRepairs;

    @FXML
    private Button btnReports;

    @FXML
    private Button btnSpearParts;

    @FXML
    private Button btnUpdate;

    @FXML
    private TableColumn<CustomerDto, String> colAddress;

    @FXML
    private TableColumn<CustomerDto, String> colCustomerId;

    @FXML
    private TableColumn<CustomerDto, String> colEmail;

    @FXML
    private TableColumn<CustomerDto, String> colFullName;

    @FXML
    private TableColumn<CustomerDto, Integer> colPhone;

    @FXML
    private Label lblCustomerCount;

    @FXML
    private TableView<CustomerDto> tblCustomers;

    @FXML
    private TextField txtAddress;

    @FXML
    private TextField txtCustomerId;

    @FXML
    private TextField txtEmail;

    @FXML
    private TextField txtFullName;

    @FXML
    private TextField txtPhone;

    @FXML
    private TextField txtSearch;

    @FXML
    void btnCustomerOnAction(ActionEvent event) {
        SceanManager.switchPage("/view/customer/Customer_Management_page.fxml");
    }

    @FXML
    void btnDashboardOnAction(ActionEvent event) {
        SceanManager.switchPage("/view/mainDashboard/Main_Dashboard_Page.fxml");
    }

    @FXML
    void btnDevicesOnAction(ActionEvent event) {
        SceanManager.switchPage("/view/repair/repair_registation_page.fxml");
    }

    @FXML
    void btnHistoryOnAction(ActionEvent event) {
        SceanManager.switchPage("/view/repair/repair_history_page.fxml");
    }

    @FXML
    void btnLogoutOnAction(ActionEvent event) {
        SceanManager.switchPage("/view/login/Login_page.fxml");
    }

    @FXML
    void btnPaymentOnAction(ActionEvent event) {
        SceanManager.switchPage("/view/payment/payment_page.fxml");
    }

    @FXML
    void btnRepairOnAction(ActionEvent event) {
        SceanManager.switchPage("/view/repair/repair_management_page.fxml");
    }

    @FXML
    void btnReportsOnAction(ActionEvent event) {
        SceanManager.switchPage("/view/report/report_page.fxml");
    }

    @FXML
    void btnSpearPartsOnAction(ActionEvent event) {
        SceanManager.switchPage("/view/spareParts/spare_parts_management_page.fxml");
    }


    public void btnClearOnAction(ActionEvent actionEvent) {
        txtFullName.clear();
        txtEmail.clear();
        txtAddress.clear();
        txtPhone.clear();
    }

    public void btnAddCustomerOnAction(ActionEvent actionEvent) {

        CustomerDto customerDto = new CustomerDto();

        customerDto.setId(txtCustomerId.getText());
        customerDto.setName(txtFullName.getText());
        customerDto.setEmail(txtEmail.getText());
        customerDto.setPhoneNum(Integer.valueOf(txtPhone.getText()));
        customerDto.setAddress(txtAddress.getText());

        if (customerDto.getId() == null || customerDto.getId().trim().isEmpty() ||
            customerDto.getName() == null || customerDto.getName().trim().isEmpty() ||
            customerDto.getEmail() == null || customerDto.getEmail().trim().isEmpty()||
            customerDto.getPhoneNum() == null ||
            customerDto.getAddress() == null || customerDto.getAddress().trim().isEmpty()
        ){
            new Alert(Alert.AlertType.WARNING,"Fill all requird fields");
        }

        boolean registerCustomer = customer.registerCustomer(customerDto);

        if (registerCustomer){
            new Alert(Alert.AlertType.INFORMATION,"Sucess").show();

            txtFullName.clear();
            txtEmail.clear();
            txtAddress.clear();
            txtPhone.clear();
            txtCustomerId.setText(customer.genarateMemberId());

        }else {
            new Alert(Alert.AlertType.ERROR,"Error").show();
        }
    }

    public void loadCustomer(){
        colCustomerId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colFullName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colPhone.setCellValueFactory(new PropertyValueFactory<>("phoneNum"));
        colAddress.setCellValueFactory(new PropertyValueFactory<>("address"));

        tblCustomers.setItems(FXCollections.observableList(customer.getAllCustomer()));
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        txtCustomerId.setEditable(false);
        txtCustomerId.setText(customer.genarateMemberId());
        loadCustomer();
        lblCustomerCount.setText("Customer count : " + String.valueOf(customer.customerCount()));
    }

    public void btnRefreshOnAction(ActionEvent actionEvent) {
        loadCustomer();
        lblCustomerCount.setText("Customer count : " + String.valueOf(customer.customerCount()));
        txtCustomerId.setText(customer.genarateMemberId());
    }

    public void btnUpdateOnAction(ActionEvent actionEvent) {
        Stage stage = new Stage();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/customer/update_customer_form.fxml"))));
            stage.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void btnDeleteOnAction(ActionEvent actionEvent) {
        Stage stage = new Stage();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/customer/delete_customer_form.fxml"))));
            stage.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void btnSearchOnAction(ActionEvent actionEvent) {
        List<CustomerDto> searchCustomer = customer.search(txtSearch.getText().trim());

        tblCustomers.setItems(FXCollections.observableList(searchCustomer));
    }
}
