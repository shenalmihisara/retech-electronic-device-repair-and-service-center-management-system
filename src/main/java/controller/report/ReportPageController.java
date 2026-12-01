package controller.report;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class ReportPageController {

    @FXML
    private Button btnCustomer;

    @FXML
    private Button btnDashboard;

    @FXML
    private Button btnDevices;

    @FXML
    private Button btnExportExcel;

    @FXML
    private Button btnExportPDF;

    @FXML
    private Button btnGenerateReport;

    @FXML
    private Button btnHistory;

    @FXML
    private Button btnLogout;

    @FXML
    private Button btnNotification;

    @FXML
    private Button btnPayment;

    @FXML
    private Button btnRefreshStock;

    @FXML
    private Button btnRepairs;

    @FXML
    private Button btnReports;

    @FXML
    private Button btnReset;

    @FXML
    private Button btnSpearParts;

    @FXML
    private BarChart<?, ?> chartRepairStatus;

    @FXML
    private TableColumn<?, ?> colCategory;

    @FXML
    private TableColumn<?, ?> colCurrentStock;

    @FXML
    private TableColumn<?, ?> colPartId;

    @FXML
    private TableColumn<?, ?> colPartName;

    @FXML
    private TableColumn<?, ?> colReorderLevel;

    @FXML
    private TableColumn<?, ?> colStockStatus;

    @FXML
    private DatePicker dpFromDate;

    @FXML
    private DatePicker dpToDate;

    @FXML
    private Label lblAverageRepairValue;

    @FXML
    private Label lblBreakdownTotal;

    @FXML
    private Label lblCompletedRepairs;

    @FXML
    private Label lblLowStockCount;

    @FXML
    private Label lblLowStockItems;

    @FXML
    private Label lblPartsRevenue;

    @FXML
    private Label lblReportPeriod;

    @FXML
    private Label lblServiceRevenue;

    @FXML
    private Label lblTotalRevenue;

    @FXML
    private TableView<?> tblLowStock;

    @FXML
    private TextField txtTopSearch;

    @FXML
    void btnCustomerOnAction(ActionEvent event) {

    }

    @FXML
    void btnDashboardOnAction(ActionEvent event) {

    }

    @FXML
    void btnDevicesOnAction(ActionEvent event) {

    }

    @FXML
    void btnExportExcelOnAction(ActionEvent event) {

    }

    @FXML
    void btnExportPDFOnAction(ActionEvent event) {

    }

    @FXML
    void btnGenerateReportOnAction(ActionEvent event) {

    }

    @FXML
    void btnHistoryOnAction(ActionEvent event) {

    }

    @FXML
    void btnLogoutOnAction(ActionEvent event) {

    }

    @FXML
    void btnPaymentOnAction(ActionEvent event) {

    }

    @FXML
    void btnRefreshStockOnAction(ActionEvent event) {

    }

    @FXML
    void btnRepairOnAction(ActionEvent event) {

    }

    @FXML
    void btnReportsOnAction(ActionEvent event) {

    }

    @FXML
    void btnResetOnAction(ActionEvent event) {

    }

    @FXML
    void btnSpearPartsOnAction(ActionEvent event) {

    }

}
