package controller.repair;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import scean.SceanManager;

public class RepairRegistationPageController {

    @FXML
    private Button btnClear;

    @FXML
    private Button btnCustomer;

    @FXML
    private Button btnDashboard;

    @FXML
    private Button btnDevices;

    @FXML
    private Button btnHistory;

    @FXML
    private Button btnLogout;

    @FXML
    private Button btnPayment;

    @FXML
    private Button btnRegisterRepair;

    @FXML
    private Button btnRepairs;

    @FXML
    private Button btnReports;

    @FXML
    private Button btnSpearParts;

    @FXML
    private ComboBox<?> cmbCustomer;

    @FXML
    private ComboBox<?> cmbDeviceType;

    @FXML
    private ComboBox<?> cmbTechnician;

    @FXML
    private DatePicker dpEstimatedDate;

    @FXML
    private DatePicker dpReceivedDate;

    @FXML
    private Label lblRepairStatus;

    @FXML
    private TextField txtBrand;

    @FXML
    private TextField txtModel;

    @FXML
    private TextField txtRepairId;

    @FXML
    private TextArea txtReportedFault;

    @FXML
    private TextField txtSerialNumber;

    @FXML
    private TextField txtServiceCharge;

    @FXML
    void btnClearOnAction(ActionEvent event) {
    }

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
    void btnNewRepairOnAction(ActionEvent event) {

    }

    @FXML
    void btnPaymentOnAction(ActionEvent event) {
        SceanManager.switchPage("/view/payment/payment_page.fxml");
    }

    @FXML
    void btnRegisterRepairOnAction(ActionEvent event) {

    }

    @FXML
    void btnRepairOnAction(ActionEvent event) {
        SceanManager.switchPage("/view/repair/repair_management_page.fxml");
    }

    @FXML
    void btnReportsOnAction(ActionEvent event) {

    }

    @FXML
    void btnSpearPartsOnAction(ActionEvent event) {
        SceanManager.switchPage("/view/spareParts/spare_parts_management_page.fxml");
    }

}
