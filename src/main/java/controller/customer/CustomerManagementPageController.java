package controller.customer;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import scean.SceanManager;

public class CustomerManagementPageController {

    @FXML
    private Button btnAdd;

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
    private TableColumn<?, ?> colAddress;

    @FXML
    private TableColumn<?, ?> colCustomerId;

    @FXML
    private TableColumn<?, ?> colEmail;

    @FXML
    private TableColumn<?, ?> colFullName;

    @FXML
    private TableColumn<?, ?> colPhone;

    @FXML
    private Label lblCustomerCount;

    @FXML
    private TableView<?> tblCustomers;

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

}
