package controller.repair;

import javafx.animation.PauseTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.util.Duration;
import model.dto.RepairDto;
import model.entity.CustomerEntity;
import scean.SceanManager;
import service.RepairService;
import service.impl.RepairServiceImpl;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class RepairRegistationPageController implements Initializable {

    RepairService service = new RepairServiceImpl();

    @FXML
    public ComboBox<String> cmbSpareParts;

    @FXML
    public Button btnAddSparePart;

    @FXML
    public Label lblSparePartsCount;

    @FXML
    public VBox sparePartsList;

    @FXML
    public Label lblSpareParts;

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
    private ComboBox<String> cmbCustomer;

    @FXML
    private ComboBox<String> cmbDeviceType;

    @FXML
    private ComboBox<String> cmbTechnician;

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
        RepairDto repairDto = new RepairDto();

        repairDto.setId(txtRepairId.getText());
        repairDto.setCustomer(String.valueOf(cmbCustomer.getValue()));
        repairDto.setDeviceType(String.valueOf(cmbDeviceType.getValue()));
        repairDto.setBrand(txtBrand.getText());
        repairDto.setDeviceModel(txtModel.getText());
        repairDto.setSerialNo(txtSerialNumber.getText());
        repairDto.setFault(txtReportedFault.getText());
        repairDto.setSpareParts(lblSpareParts.getText());
        repairDto.setReceivedDate(String.valueOf(dpReceivedDate.getValue()));
        repairDto.setAssignedTechnion(String.valueOf(dpEstimatedDate.getValue()));
        repairDto.setAssignedTechnion(String.valueOf(cmbTechnician.getValue()));
        repairDto.setServiceCharge(txtServiceCharge.getText());

        if (txtRepairId.getText() == null || txtRepairId.getText().trim().isEmpty() ||
            cmbCustomer.getValue().equals(null) ||
            cmbDeviceType.getValue().equals(null) ||
            txtBrand.getText() == null ||  txtBrand.getText().trim().isEmpty() ||
            txtModel.getText() == null || txtModel.getText().trim().isEmpty() ||
            txtSerialNumber.getText() == null || txtModel.getText().trim().isEmpty() ||
            txtReportedFault.getText() == null || txtReportedFault.getText().trim().isEmpty() ||
            lblSpareParts.getText() == null || lblSpareParts.getText().trim().isEmpty() ||
            dpEstimatedDate.getValue().equals(null) ||
            cmbTechnician.getValue().equals(null) ||
            txtServiceCharge.getText() == null || txtServiceCharge.getText().trim().isEmpty()
        ){
            new Alert(Alert.AlertType.ERROR,"Fill all requird fields").show();
        }

        boolean registeredRepairs = service.registerRepairs(repairDto);

        if (registeredRepairs){
            new Alert(Alert.AlertType.INFORMATION,"Successfully added repairs").show();
        } else {
            new Alert(Alert.AlertType.ERROR,"failed to add customer").show();
        }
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

    public void btnAddSparePartOnAction(ActionEvent actionEvent) {

    }

    private boolean selectingCustomer = false;
    private final PauseTransition searchDelay = new PauseTransition(Duration.millis(300));

    private boolean selectingSpareParts = false;


    public void cmbCustomerOnAction(ActionEvent actionEvent) {

        String selected = cmbCustomer.getSelectionModel().getSelectedItem();

        if (selected == null) {
            return;
        }

        selectingCustomer = true;

        try {
            searchDelay.stop();

            cmbCustomer.getEditor().setText(selected);

            cmbCustomer.hide();

        } finally {
            selectingCustomer = false;
        }

    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        txtRepairId.setText(service.genarateRepairId());

        cmbCustomer.setEditable(true);
        cmbCustomer.getEditor().textProperty().addListener(
                (observable, oldValue, newValue) -> {
                    if (selectingCustomer) {
                        return;
                    }
                    searchDelay.stop();

                    if (newValue == null || newValue.trim().isEmpty()) {
                        cmbCustomer.hide();
                        cmbCustomer.getItems().clear();
                        return;
                    }

                    String keyword = newValue.trim();

                    searchDelay.setOnFinished(event -> {
                        List<String> customers =
                                service.searchCustomer(keyword);

                        if (!selectingCustomer &&
                                cmbCustomer.getEditor().getText()
                                        .trim().equals(keyword)) {

                            cmbCustomer.getItems().setAll(customers);

                            if (!customers.isEmpty()) {
                                cmbCustomer.show();
                            } else {
                                cmbCustomer.hide();
                            }
                        }
                    });

                    searchDelay.playFromStart();
                }
        );

        cmbDeviceType.getItems().addAll("Laptop",
                "Desktop PC",
                "Mobile Phone",
                "Tablet",
                "Printer",
                "Monitor",
                "Other"
        );

        cmbSpareParts.setEditable(true);
        cmbSpareParts.getEditor().textProperty().addListener(
                (observable, oldValue, newValue) -> {
                    if (selectingSpareParts){
                        return;
                    }
                    searchDelay.stop();

                    if (newValue == null || newValue.trim().isEmpty()){
                        cmbSpareParts.hide();
                        cmbSpareParts.getItems().clear();
                        return;
                    }

                    String Keyword = newValue.trim();
                    searchDelay.setOnFinished(event ->{
                        List<String> spareParts = service.searchSpareParts(Keyword);

                        if (!selectingSpareParts &&
                                cmbSpareParts.getEditor().getText()
                                        .trim().equals(Keyword)) {
                            cmbSpareParts.getItems().setAll(spareParts);

                            if (!spareParts.isEmpty()) {
                                cmbSpareParts.show();
                            } else {
                                cmbSpareParts.hide();
                            }
                        }
                    });

                    searchDelay.playFromStart();
                }
        );
    }

    public void cmbSparePartsOnAction(ActionEvent actionEvent) {
        String selected = cmbSpareParts.getSelectionModel().getSelectedItem();

        if (selected == null){
            return;
        }

        selectingSpareParts = true;

        try {
            searchDelay.stop();

            cmbSpareParts.getEditor().setText(selected);
            cmbSpareParts.hide();
        }finally {
            selectingCustomer = false;
        }
    }
}
