package controller.spareParts;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import model.dto.SparePartsDto;
import scean.SceanManager;
import service.SparePartsService;
import service.impl.SparePartsServiceImpl;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class SparePartsManagementPageController implements Initializable {

    SparePartsService service = new SparePartsServiceImpl();

    @FXML
    private Button btnAdd;

    @FXML
    private Button btnClear;

    @FXML
    public Button btnRefresh;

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
    private Button btnNewPart;

    @FXML
    private Button btnNotification;

    @FXML
    private Button btnPayment;

    @FXML
    private Button btnRepairs;

    @FXML
    private Button btnReports;

    @FXML
    private Button btnRestock;

    @FXML
    private Button btnSearch;

    @FXML
    private Button btnSpearParts;

    @FXML
    private Button btnUpdate;

    @FXML
    private ComboBox<String> cmbCategory;

    @FXML
    private ComboBox<?> cmbStockFilter;

    @FXML
    private TableColumn<SparePartsDto, String> colCategory;

    @FXML
    private TableColumn<SparePartsDto, String> colCompatibleDevice;

    @FXML
    private TableColumn<SparePartsDto, String> colPartId;

    @FXML
    private TableColumn<SparePartsDto, String> colPartName;


    @FXML
    private TableColumn<SparePartsDto, String> colStockQuantity;

    @FXML
    private TableColumn<SparePartsDto, String> colStockStatus;

    @FXML
    private TableColumn<SparePartsDto, String> colUnitPrice;

    @FXML
    private Label lblAvailableStock;

    @FXML
    private Label lblLowStock;

    @FXML
    private Label lblOutOfStock;

    @FXML
    private Label lblPartCount;

    @FXML
    private Label lblTotalParts;

    @FXML
    private TableView<SparePartsDto> tblSpareParts;

    @FXML
    private TextField txtCompatibleDevice;

    @FXML
    private TextField txtPartId;

    @FXML
    private TextField txtPartName;

    @FXML
    private TextField txtReorderLevel;

    @FXML
    private TextField txtSearch;

    @FXML
    private TextField txtStockQuantity;

    @FXML
    private TextField txtTopSearch;

    @FXML
    private TextField txtUnitPrice;

    @FXML
    void btnCustomerOnAction(ActionEvent event) {
        SceanManager.switchPage("/view/customer/Customer_Management_page.fxml");
    }

    @FXML
    void btnDashboardOnAction(ActionEvent event) {
        SceanManager.switchPage("/view/mainDashboard/Main_Dashboard_Page.fxml");
    }

    @FXML
    void btnDeleteOnAction(ActionEvent event) {
        Stage stage = new Stage();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/spareParts/spare_part_delete_page.fxml"))));
            stage.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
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
    void btnNewPartOnAction(ActionEvent event) {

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
    void btnRestockOnAction(ActionEvent event) {

    }

    @FXML
    void btnSearchOnAction(ActionEvent event) {

    }

    @FXML
    void btnSpearPartsOnAction(ActionEvent event) {

    }

    @FXML
    public void btnRefreshOnAction(ActionEvent actionEvent) {
        loadRepairs();
        service.generateSparePartId();
        lblTotalParts.setText(String.valueOf(service.getAllPartsCount()));
        lblAvailableStock.setText(String.valueOf(service.getAvailableStockCount()));
        lblLowStock.setText(String.valueOf(service.getLowStockCount()));
        lblOutOfStock.setText(String.valueOf(service.getOutOfStockCount()));
    }

    @FXML
    void btnUpdateOnAction(ActionEvent event) {
        Stage stage = new Stage();

        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/spareParts/spare_parts_update_page.fxml"))));
            stage.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    void btnAddOnAction(ActionEvent event) {

        SparePartsDto sparePartsDto = new SparePartsDto();

        if (txtPartId == null || txtPartId.getText().trim().isEmpty() ||
            txtPartName == null || txtPartName.getText().trim().isEmpty() ||
            cmbCategory == null ||
            txtCompatibleDevice == null || txtCompatibleDevice.getText().trim().isEmpty() ||
            txtUnitPrice == null || txtUnitPrice.getText().trim().isEmpty() ||
            txtStockQuantity == null || txtStockQuantity.getText().trim().isEmpty()
        ){
            new Alert(Alert.AlertType.ERROR, "Fill all required fields").show();
        } else {
            sparePartsDto.setId(txtPartId.getText());
            sparePartsDto.setName(txtPartName.getText());
            sparePartsDto.setCategory(String.valueOf(cmbCategory.getValue()));
            sparePartsDto.setCompatibleDevice(txtCompatibleDevice.getText());
            sparePartsDto.setUnitPrice(txtUnitPrice.getText());
            sparePartsDto.setStockQuantity(Integer.valueOf(txtStockQuantity.getText()));

            boolean IsAdded = service.addSpareParts(sparePartsDto);

            if (IsAdded){
                new Alert(Alert.AlertType.INFORMATION, "Successfully add spare parts").show();

                loadRepairs();
                txtPartId.setText(service.generateSparePartId());
                txtPartName.clear();
                cmbCategory.getSelectionModel().clearSelection();
                cmbCategory.setValue("Select Category");
                txtCompatibleDevice.clear();
                txtUnitPrice.clear();
                txtStockQuantity.clear();
                lblTotalParts.setText(String.valueOf(service.getAllPartsCount()));
                lblAvailableStock.setText(String.valueOf(service.getAvailableStockCount()));
                lblLowStock.setText(String.valueOf(service.getLowStockCount()));
                lblOutOfStock.setText(String.valueOf(service.getOutOfStockCount()));
            } else {
                new Alert(Alert.AlertType.ERROR, "Failed to add spare parts").show();
            }
        }
    }

    @FXML
    void btnClearOnAction(ActionEvent event) {
        txtPartId.setText(service.generateSparePartId());
        txtPartName.clear();
        cmbCategory.getSelectionModel().clearSelection();
        cmbCategory.setValue("Select Category");
        txtCompatibleDevice.clear();
        txtUnitPrice.clear();
        txtStockQuantity.clear();
    }

    public void loadRepairs() {

        colPartId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colPartName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colCategory.setCellValueFactory(new PropertyValueFactory<>("category"));
        colCompatibleDevice.setCellValueFactory(new PropertyValueFactory<>("compatibleDevice"));
        colUnitPrice.setCellValueFactory(new PropertyValueFactory<>("unitPrice"));
        colStockQuantity.setCellValueFactory(new PropertyValueFactory<>("stockQuantity"));
        colStockStatus.setCellValueFactory(cellData -> {

            String stock = String.valueOf(cellData.getValue().getStockQuantity());

            if (stock == null || stock.trim().isEmpty()
                    || stock.equalsIgnoreCase("null")) {

                return new SimpleStringProperty("Unknown");

            } else if (Integer.parseInt(stock) == 0) {
                return new SimpleStringProperty("Out of Stock");
            } else if (Integer.parseInt(stock) < 5) {
                return new SimpleStringProperty("Low Stock");
            } else {
                return new SimpleStringProperty("Available");
            }
        });

        tblSpareParts.setItems(FXCollections.observableArrayList(service.getAllSpareParts()));
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        txtPartId.setText(service.generateSparePartId());
        cmbCategory.getItems().addAll(
                "Display Parts", "Battery", "Charging Parts", "Audio Parts", "Circuit Components", "Cooling Parts",
                "Input Parts", "Camera Parts", "Other");
        loadRepairs();
        lblTotalParts.setText(String.valueOf(service.getAllPartsCount()));
        lblAvailableStock.setText(String.valueOf(service.getAvailableStockCount()));
        lblLowStock.setText(String.valueOf(service.getLowStockCount()));
        lblOutOfStock.setText(String.valueOf(service.getOutOfStockCount()));
        lblPartCount.setText(String.valueOf(service.getAllPartsCount()));
    }
}
