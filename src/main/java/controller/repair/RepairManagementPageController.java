package controller.repair;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import model.dto.RepairDto;
import scean.SceanManager;
import service.RepairService;
import service.impl.RepairServiceImpl;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class RepairManagementPageController implements Initializable {

    RepairService repairService = new RepairServiceImpl();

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
    private TableColumn<RepairDto, String> colBrandModel;

    @FXML
    private TableColumn<RepairDto, String> colCharge;

    @FXML
    private TableColumn<RepairDto, String> colCustomer;

    @FXML
    private TableColumn<RepairDto, String> colDevice;

    @FXML
    private TableColumn<RepairDto, String> colReceivedDate;

    @FXML
    private TableColumn<RepairDto, String> colRepairId;

    @FXML
    private TableColumn<RepairDto, String> colStatus;

    @FXML
    private TableColumn<RepairDto, String> colTechnician;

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
    private TableView<RepairDto> tblRepairs;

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
    void btnNewRepairOnAction(ActionEvent event) {
        SceanManager.switchPage("/view/repair/repair_registation_page.fxml");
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

    @FXML
    void btnUpdateStatusOnAction(ActionEvent event) {
        Stage stage = new Stage();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/repair/update_repair_status_form.fxml"))));
            stage.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    void btnViewDetailsOnAction(ActionEvent event) {
    }

    public void loadRepair(){
        colRepairId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colCustomer.setCellValueFactory(new PropertyValueFactory<>("customer"));
        colDevice.setCellValueFactory(new PropertyValueFactory<>("deviceType"));
        colBrandModel.setCellValueFactory(new PropertyValueFactory<>("brand"));
        colReceivedDate.setCellValueFactory(new PropertyValueFactory<>("receivedDate"));
        colTechnician.setCellValueFactory(new PropertyValueFactory<>("assignedTechnion"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("repairStatus"));
        colCharge.setCellValueFactory(new PropertyValueFactory<>("serviceCharge"));

        tblRepairs.setItems(FXCollections.observableList(repairService.getAllCustomer()));

        lblRepairCount.setText("Showing " + repairService.getRepairCount() + " repair Records");
    }

    public void getCounts(){
        lblTotalRepairs.setText(String.valueOf(repairService.getRepairCount()));
        lblReceivedRepairs.setText(String.valueOf(repairService.getRecivedRepairCount()));
        lblInProgressRepairs.setText(String.valueOf(repairService.getInProgressRepairCount()));
        lblCompletedRepairs.setText(String.valueOf(repairService.getCompleatedRepairCount()));
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        loadRepair();
        getCounts();
    }

    public void btnRefreshOnAction(ActionEvent actionEvent) {
        loadRepair();
        getCounts();
    }
}
