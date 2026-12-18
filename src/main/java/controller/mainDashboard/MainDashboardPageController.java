package controller.mainDashboard;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import model.dto.RecentRepairDto;
import scean.SceanManager;
import service.DashboardService;
import service.impl.DashboardServiceImpl;

import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;

public class MainDashboardPageController implements Initializable {

    DashboardService service = new DashboardServiceImpl();

    @FXML
    private Label lblTotalRepairs;

    @FXML
    private Label lblPendingRepairs;

    @FXML
    private Label lblCompletedRepairs;

    @FXML
    private Label lblTotalCustomers;

    @FXML
    private Label lblLegendPending;

    @FXML
    private Label lblLegendCompleted;

    @FXML
    private Label lblLegendInProgress;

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
    private TableColumn<RecentRepairDto, String> colCustomer;

    @FXML
    private TableColumn<RecentRepairDto, String> colDate;

    @FXML
    private TableColumn<RecentRepairDto, String> colDevice;

    @FXML
    private TableColumn<RecentRepairDto, String> colIssue;

    @FXML
    private TableColumn<RecentRepairDto, String> colRepairId;

    @FXML
    private TableColumn<RecentRepairDto, String> colStatus;

    @FXML
    private TableView<RecentRepairDto> recentRepairTable;

    @FXML
    private BarChart<String, Number> repairChart;

    @FXML
    private PieChart statusChart;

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


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        colRepairId.setCellValueFactory(new PropertyValueFactory<>("repairId"));
        colCustomer.setCellValueFactory(new PropertyValueFactory<>("customer"));
        colDevice.setCellValueFactory(new PropertyValueFactory<>("device"));
        colIssue.setCellValueFactory(new PropertyValueFactory<>("issue"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("date"));

        loadSummaryCards();
        loadStatusChart();
        loadMonthlyChart();

        recentRepairTable.setItems(FXCollections.observableArrayList(service.getRecentRepairs()));
    }

    private void loadSummaryCards() {
        lblTotalRepairs.setText(String.valueOf(service.getTotalRepairCount()));
        lblPendingRepairs.setText(String.valueOf(service.getPendingCount()));
        lblCompletedRepairs.setText(String.valueOf(service.getCompletedCount()));
        lblTotalCustomers.setText(String.valueOf(service.getCustomerCount()));
    }

    private void loadStatusChart() {
        long pending = service.getPendingCount();
        long completed = service.getCompletedCount();
        long inProgress = service.getInProgressCount();

        lblLegendPending.setText(String.valueOf(pending));
        lblLegendCompleted.setText(String.valueOf(completed));
        lblLegendInProgress.setText(String.valueOf(inProgress));

        PieChart.Data pendingSlice = new PieChart.Data("Pending", pending);
        PieChart.Data completedSlice = new PieChart.Data("Completed", completed);
        PieChart.Data inProgressSlice = new PieChart.Data("In Progress", inProgress);

        statusChart.setData(FXCollections.observableArrayList(pendingSlice, completedSlice, inProgressSlice));

        // slice colors match the legend circles (slice nodes are ready after the chart is shown)
        Platform.runLater(() -> {
            pendingSlice.getNode().setStyle("-fx-pie-color: #3B82F6;");
            completedSlice.getNode().setStyle("-fx-pie-color: #22C55E;");
            inProgressSlice.getNode().setStyle("-fx-pie-color: #F59E0B;");
        });
    }

    private void loadMonthlyChart() {
        String[] months = {"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
        int[] monthlyCounts = service.getMonthlyRepairCounts(LocalDate.now().getYear());

        XYChart.Series<String, Number> series = new XYChart.Series<>();

        for (int i = 0; i < months.length; i++) {
            series.getData().add(new XYChart.Data<>(months[i], monthlyCounts[i]));
        }
        repairChart.getData().clear();
        repairChart.getData().add(series);
    }
}
