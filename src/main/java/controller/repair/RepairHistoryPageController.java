package controller.repair;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import scean.SceanManager;

public class RepairHistoryPageController {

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
    private Button btnNotification;

    @FXML
    private Button btnPayment;

    @FXML
    private Button btnRefresh;

    @FXML
    private Button btnRepairs;

    @FXML
    private Button btnReports;

    @FXML
    private Button btnReset;

    @FXML
    private Button btnSearch;

    @FXML
    private Button btnSpearParts;

    @FXML
    private Button btnViewDetails;

    @FXML
    private Button btnViewInvoice;

    @FXML
    private Button btnViewParts;

    @FXML
    private ComboBox<?> cmbStatus;

    @FXML
    private TableColumn<?, ?> colCompletedDate;

    @FXML
    private TableColumn<?, ?> colCustomer;

    @FXML
    private TableColumn<?, ?> colDevice;

    @FXML
    private TableColumn<?, ?> colFinalStatus;

    @FXML
    private TableColumn<?, ?> colInvoiceTotal;

    @FXML
    private TableColumn<?, ?> colReceivedDate;

    @FXML
    private TableColumn<?, ?> colRepairId;

    @FXML
    private DatePicker dpFromDate;

    @FXML
    private DatePicker dpToDate;

    @FXML
    private Label lblCompletedRepairs;

    @FXML
    private Label lblPendingRepairs;

    @FXML
    private Label lblRecordCount;

    @FXML
    private Label lblSelectedCustomer;

    @FXML
    private Label lblSelectedDevice;

    @FXML
    private Label lblSelectedRepair;

    @FXML
    private Label lblSelectedRepairId;

    @FXML
    private Label lblSelectedTotal;

    @FXML
    private Label lblTotalRepairs;

    @FXML
    private Label lblTotalRevenue;

    @FXML
    private TableView<?> tblRepairHistory;

    @FXML
    private TextField txtSearch;

    @FXML
    private TextField txtTopSearch;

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
    void btnRefreshOnAction(ActionEvent event) {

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
    void btnResetOnAction(ActionEvent event) {
    }

    @FXML
    void btnSearchOnAction(ActionEvent event) {
    }

    @FXML
    void btnSpearPartsOnAction(ActionEvent event) {
        SceanManager.switchPage("/view/spareParts/spare_parts_management_page.fxml");
    }

    @FXML
    void btnViewDetailsOnAction(ActionEvent event) {

    }

    @FXML
    void btnViewInvoiceOnAction(ActionEvent event) {

    }

    @FXML
    void btnViewPartsOnAction(ActionEvent event) {

    }

}
