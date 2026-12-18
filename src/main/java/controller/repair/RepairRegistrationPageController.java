package controller.repair;

import javafx.animation.PauseTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.util.Duration;
import model.dto.RepairDto;
import scean.SceanManager;
import service.RepairService;
import service.impl.RepairServiceImpl;

import java.net.URL;
import java.util.HashSet;
import java.util.List;
import java.util.ResourceBundle;
import java.util.Set;

public class RepairRegistrationPageController implements Initializable {

    private boolean selectingCustomer = false;
    private boolean selectingSpareParts = false;
    private final PauseTransition customerSearchDelay = new PauseTransition(Duration.millis(300));
    private final PauseTransition sparePartsSearchDelay = new PauseTransition(Duration.millis(300));
    private final Set<String> selectedSpareParts = new HashSet<>();

    RepairService service = new RepairServiceImpl();

    @FXML
    private Button btnAddSparePart;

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
    private ComboBox<String> cmbSpareParts;

    @FXML
    private ComboBox<String> cmbTechnician;

    @FXML
    private DatePicker dpEstimatedDate;

    @FXML
    private DatePicker dpReceivedDate;

    @FXML
    private Label lblRepairStatus;

    @FXML
    private Label lblSparePartsCount;

    @FXML
    private FlowPane lstSparePart;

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

        cmbCustomer.getSelectionModel().clearSelection();
        cmbCustomer.getEditor().clear();

        cmbDeviceType.getSelectionModel().clearSelection();
        txtBrand.clear();
        txtModel.clear();
        txtSerialNumber.clear();
        txtReportedFault.clear();
        cmbSpareParts.getSelectionModel().clearSelection();
        lblSparePartsCount.setText(null);

        selectedSpareParts.clear();
        lstSparePart.getChildren().clear();

        dpReceivedDate.setValue(null);
        dpEstimatedDate.setValue(null);
        cmbTechnician.getSelectionModel().clearSelection();
        txtServiceCharge.clear();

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
        SceanManager.switchPage("/view/login/Login_page.fxml");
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

        // Validate fields first
        if (txtRepairId.getText() == null || txtRepairId.getText().trim().isEmpty() ||
                cmbCustomer.getValue() == null ||
                cmbDeviceType.getValue() == null ||
                txtBrand.getText() == null || txtBrand.getText().trim().isEmpty() ||
                txtModel.getText() == null || txtModel.getText().trim().isEmpty() ||
                txtSerialNumber.getText() == null || txtSerialNumber.getText().trim().isEmpty() ||
                txtReportedFault.getText() == null || txtReportedFault.getText().trim().isEmpty() ||
                dpReceivedDate.getValue() == null ||
                dpEstimatedDate.getValue() == null ||
                cmbTechnician.getValue() == null ||
                txtServiceCharge.getText() == null || txtServiceCharge.getText().trim().isEmpty()
        ) {
            new Alert(Alert.AlertType.ERROR, "Fill all required fields").show();
            return;
        }

        // Create DTO
        RepairDto repairDto = new RepairDto();

        repairDto.setId(txtRepairId.getText());
        repairDto.setCustomer(String.valueOf(cmbCustomer.getValue()));
        repairDto.setDeviceType(String.valueOf(cmbDeviceType.getValue()));
        repairDto.setBrand(txtBrand.getText());
        repairDto.setDeviceModel(txtModel.getText());
        repairDto.setSerialNo(txtSerialNumber.getText());
        repairDto.setFault(txtReportedFault.getText());
        repairDto.setSpareParts(
                String.valueOf(lstSparePart.getChildren().stream()
                        .map(node -> ((HBox) node).getChildren().get(0))
                        .map(node -> ((Label) node).getText())
                        .toList())
        );
        repairDto.setReceivedDate(String.valueOf(dpReceivedDate.getValue()));
        repairDto.setEstimatedDate(String.valueOf(dpEstimatedDate.getValue()));
        repairDto.setAssignedTechnion(String.valueOf(cmbTechnician.getValue()));
        repairDto.setServiceCharge(txtServiceCharge.getText());
        repairDto.setRepairStatus(lblRepairStatus.getText());

        boolean registeredRepairs = service.registerRepairs(repairDto);

        if (registeredRepairs) {
            new Alert(Alert.AlertType.INFORMATION, "Successfully added repair").show();

            cmbCustomer.getSelectionModel().clearSelection();
            cmbCustomer.getEditor().clear();

            cmbDeviceType.getSelectionModel().clearSelection();
            txtBrand.clear();
            txtModel.clear();
            txtSerialNumber.clear();
            txtReportedFault.clear();
            cmbSpareParts.getSelectionModel().clearSelection();
            lblSparePartsCount.setText(null);

            selectedSpareParts.clear();
            lstSparePart.getChildren().clear();

            dpReceivedDate.setValue(null);
            dpEstimatedDate.setValue(null);
            cmbTechnician.getSelectionModel().clearSelection();
            txtServiceCharge.clear();

            txtRepairId.setText(service.genarateRepairId());

        } else {
            new Alert(Alert.AlertType.ERROR, "Failed to add repair").show();
        }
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

    public void btnAddSparePartOnAction(ActionEvent actionEvent) {
        String sparePartsValue = cmbSpareParts.getValue();

        if (sparePartsValue == null || sparePartsValue.isBlank()) {
            new Alert(Alert.AlertType.WARNING, "Pleas select a spare parts");
            return;
        }
        if (selectedSpareParts.contains(sparePartsValue)) {
            new Alert(Alert.AlertType.WARNING, "this spare part is already added");
            return;
        }

        selectedSpareParts.add(sparePartsValue);
        addSpearpartChip(sparePartsValue);

        cmbSpareParts.getSelectionModel().clearSelection();
        cmbSpareParts.getEditor().clear();

        updateSparePartsCount();
    }

    private void addSpearpartChip(String sparePartsValue) {

        HBox chip = new HBox(8);
        chip.setAlignment(Pos.CENTER);
        chip.getStyleClass().add("part-chip");

        Label nameLabel = new Label(sparePartsValue);

        Button removeButton = new Button("×");
        removeButton.getStyleClass().add("remove-button");

        removeButton.setOnAction(event -> {
            selectedSpareParts.remove(sparePartsValue);

            lstSparePart.getChildren().remove(chip);

            updateSparePartsCount();
        });

        chip.getChildren().addAll(nameLabel, removeButton);

        lstSparePart.getChildren().add(chip);
    }

    private void updateSparePartsCount() {
        lblSparePartsCount.setText(selectedSpareParts.size() + "items");
    }

    @FXML
    public void cmbCustomerOnAction(ActionEvent actionEvent) {

        String selected = cmbCustomer.getSelectionModel().getSelectedItem();

        if (selected == null) {
            return;
        }

        selectingCustomer = true;

        try {
            customerSearchDelay.stop();

            cmbCustomer.getEditor().setText(selected);

            cmbCustomer.hide();

        } finally {
            selectingCustomer = false;
        }
    }


    @FXML
    public void cmbSparePartsOnAction(ActionEvent actionEvent) {

        String selected = cmbSpareParts.getSelectionModel().getSelectedItem();

        if (selected == null) {
            return;
        }

        selectingSpareParts = true;

        try {
            sparePartsSearchDelay.stop();

            cmbSpareParts.getEditor().setText(selected);

            cmbSpareParts.hide();

        } finally {
            selectingSpareParts = false;
        }
    }

    private void initializeCustomerSearch() {

        cmbCustomer.setEditable(true);
        cmbCustomer.getEditor().textProperty().addListener(
                (observable, oldValue, newValue) -> {
                    if (selectingCustomer) {
                        return;
                    }
                    customerSearchDelay.stop();

                    if (newValue == null || newValue.trim().isEmpty()) {
                        cmbCustomer.hide();
                        cmbCustomer.getItems().clear();
                        return;
                    }

                    String keyword = newValue.trim();

                    customerSearchDelay.setOnFinished(event -> {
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

                    customerSearchDelay.playFromStart();
                }
        );
    }


    private void initializeSparePartsSearch() {

        cmbSpareParts.setEditable(true);
        cmbSpareParts.getEditor().textProperty().addListener(
                (observable, oldValue, newValue) -> {
                    if (selectingSpareParts) {
                        return;
                    }
                    sparePartsSearchDelay.stop();

                    if (newValue == null || newValue.trim().isEmpty()) {
                        cmbSpareParts.hide();
                        cmbSpareParts.getItems().clear();
                        return;
                    }

                    String keyword = newValue.trim();

                    sparePartsSearchDelay.setOnFinished(event -> {
                        List<String> spareParts =
                                service.searchSpareParts(keyword);

                        if (!selectingSpareParts &&
                                cmbSpareParts.getEditor().getText()
                                        .trim().equals(keyword)) {

                            cmbSpareParts.getItems().setAll(spareParts);

                            if (!spareParts.isEmpty()) {
                                cmbSpareParts.show();
                            } else {
                                cmbSpareParts.hide();
                            }
                        }
                    });

                    sparePartsSearchDelay.playFromStart();
                }
        );
    }


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        txtRepairId.setText(service.genarateRepairId());
        initializeCustomerSearch();
        initializeSparePartsSearch();
        cmbDeviceType.getItems().addAll("Laptop",
                "Desktop PC",
                "Mobile Phone",
                "Tablet",
                "Printer",
                "Monitor",
                "Other"
        );
        cmbTechnician.getItems().addAll("Jagath",
                "Kamal",
                "Nimal",
                "Sunil");
    }
}