package controller.repair;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import scean.SceanManager;

public class RepairManagementPageController {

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
    private Button btnRepairs;

    @FXML
    private Button btnReports;

    @FXML
    private Button btnSpearParts;

    @FXML
    private ComboBox<?> cmbStatusFilter;

    @FXML
    private TableColumn<?, ?> colBrandModel;

    @FXML
    private TableColumn<?, ?> colCharge;

    @FXML
    private TableColumn<?, ?> colCustomer;

    @FXML
    private TableColumn<?, ?> colDevice;

    @FXML
    private TableColumn<?, ?> colReceivedDate;

    @FXML
    private TableColumn<?, ?> colRepairId;

    @FXML
    private TableColumn<?, ?> colStatus;

    @FXML
    private TableColumn<?, ?> colTechnician;

    @FXML
    private Label lblCompletedRepairs;

    @FXML
    private Label lblInProgressRepairs;

    @FXML
    private Label lblReceivedRepairs;

    @FXML
    private Label lblRepairCount;

    @FXML
    private Label lblTotalRepairs;

    @FXML
    private TableView<?> tblRepairs;

    @FXML
    private TextField txtSearch;

    @FXML
    void btnClearFilterOnAction(ActionEvent event) {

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

    @FXML
    void btnUpdateStatusOnAction(ActionEvent event) {
    }

    @FXML
    void btnViewDetailsOnAction(ActionEvent event) {
    }

}
