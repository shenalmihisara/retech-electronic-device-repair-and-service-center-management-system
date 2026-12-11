package controller.spareParts;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import model.dto.SparePartsDto;
import scean.SceanManager;
import service.RepairService;
import service.SparePartsService;
import service.impl.RepairServiceImpl;
import service.impl.SparePartsServiceImpl;

public class SparePartsManagementPage {

    SparePartsService service = new SparePartsServiceImpl();

    @FXML
    private Button btnAdd;

    @FXML
    private Button btnClear;

    @FXML
    private Button btnClearSearch;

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
    private ComboBox<?> cmbCategory;

    @FXML
    private ComboBox<?> cmbStockFilter;

    @FXML
    private TableColumn<?, ?> colCategory;

    @FXML
    private TableColumn<?, ?> colCompatibleDevice;

    @FXML
    private TableColumn<?, ?> colPartId;

    @FXML
    private TableColumn<?, ?> colPartName;

    @FXML
    private TableColumn<?, ?> colReorderLevel;

    @FXML
    private TableColumn<?, ?> colStockQuantity;

    @FXML
    private TableColumn<?, ?> colStockStatus;

    @FXML
    private TableColumn<?, ?> colUnitPrice;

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
    private TableView<?> tblSpareParts;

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
    void btnUpdateOnAction(ActionEvent event) {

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
            sparePartsDto.setStockQuantity(txtStockQuantity.getText());

            boolean IsAdded = service.addSpareParts(sparePartsDto);

            if (IsAdded){
                new Alert(Alert.AlertType.INFORMATION, "Successfully add spare parts").show();
            } else {
                new Alert(Alert.AlertType.ERROR, "Failed to add spare parts").show();
            }
        }
    }

    @FXML
    void btnClearOnAction(ActionEvent event) {

    }

    @FXML
    void btnClearSearchOnAction(ActionEvent event) {

    }

}
