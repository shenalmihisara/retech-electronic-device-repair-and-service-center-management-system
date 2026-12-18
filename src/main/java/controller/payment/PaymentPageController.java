
package controller.payment;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import model.dto.PaymentDto;
import model.dto.PaymentPartDto;
import model.dto.RepairDto;
import scean.SceanManager;
import service.PaymentService;
import service.impl.PaymentServiceImpl;

import java.net.URL;
import java.util.ResourceBundle;

public class PaymentPageController implements Initializable {

    PaymentService service = new PaymentServiceImpl();

    private String selectedRepairId;
    private String customerName;

    @FXML
    private Button btnCalculate;

    @FXML
    private Button btnClear;

    @FXML
    private Button btnConfirmCollection;

    @FXML
    private Button btnCustomer;

    @FXML
    private Button btnDashboard;

    @FXML
    private Button btnDevices;

    @FXML
    private Button btnExportPDF;

    @FXML
    private Button btnHistory;

    @FXML
    private Button btnLoadRepair;

    @FXML
    private Button btnLogout;

    @FXML
    private Button btnNotification;

    @FXML
    private Button btnPayment;

    @FXML
    private Button btnPrintInvoice;

    @FXML
    private Button btnRepairs;

    @FXML
    private Button btnReports;

    @FXML
    private Button btnSavePayment;

    @FXML
    private Button btnSpearParts;

    @FXML
    private ComboBox<String> cmbPaymentMethod;

    @FXML
    private ComboBox<String> cmbRepair;

    @FXML
    private Label lblBrand;

    @FXML
    private Label lblChange;

    @FXML
    private Label lblCustomerName;

    @FXML
    private Label lblCustomerPhone;

    @FXML
    private Label lblDeviceType;

    @FXML
    private Label lblGrandTotal;

    @FXML
    private Label lblInvoiceId;

    @FXML
    private Label lblInvoiceMessage;

    @FXML
    private Label lblModel;

    @FXML
    private Label lblPaidAmount;

    @FXML
    private Label lblPartsSubtotal;

    @FXML
    private Label lblPaymentDate;

    @FXML
    private Label lblPaymentStatus;

    @FXML
    private Label lblReceivedDate;

    @FXML
    private Label lblRepairId;

    @FXML
    private Label lblRepairStatus;

    @FXML
    private Label lblSummaryParts;

    @FXML
    private Label lblSummaryService;

    @FXML
    private Label lblTechnician;

    @FXML
    private TableView<PaymentPartDto> tblPartsUsed;

    @FXML
    private TextField txtAmountPaid;

    @FXML
    private TextField txtServiceCharge;

    @FXML
    private TextField txtTopSearch;


    private double partsTotal;
    private double serviceCharge;
    private double grandTotal;
    private double amountPaid;
    private double balance;

    @FXML
    boolean btnCalculateOnAction(ActionEvent event) {
        if (selectedRepairId == null) {
            new Alert(Alert.AlertType.WARNING, "Please load a repair first").show();
            return false;
        }
        try {
            serviceCharge = Double.parseDouble(txtServiceCharge.getText().trim());

            String paidText = txtAmountPaid.getText().trim();
            amountPaid = paidText.isEmpty() ? 0 : Double.parseDouble(paidText);
        } catch (NumberFormatException e) {
            new Alert(Alert.AlertType.ERROR, "Service charge and amount paid must be numbers").show();
            return false;
        }

        grandTotal = partsTotal + serviceCharge;
        balance = Math.max(amountPaid - grandTotal, 0);

        lblSummaryParts.setText(String.valueOf(partsTotal));
        lblSummaryService.setText(String.valueOf(serviceCharge));
        lblPaidAmount.setText("LKR " + amountPaid);
        lblGrandTotal.setText("LKR " + grandTotal);
        lblChange.setText("LKR " + balance);

        if (amountPaid >= grandTotal) {
            lblPaymentStatus.setText("Paid");
            lblPaymentStatus.getStyleClass().setAll("status-paid");
        } else {
            lblPaymentStatus.setText("Pending");
            lblPaymentStatus.getStyleClass().setAll("status-pending");
        }
        return true;
    }

    @FXML
    void btnClearOnAction(ActionEvent event) {
    }

    @FXML
    void btnConfirmCollectionOnAction(ActionEvent event) {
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
    void btnExportPDFOnAction(ActionEvent event) {
        new Alert(Alert.AlertType.INFORMATION,
                "Export PDF is not added yet").show();
    }

    @FXML
    void btnHistoryOnAction(ActionEvent event) {
        SceanManager.switchPage("/view/repair/repair_history_page.fxml");
    }

    @FXML
    void btnLoadRepairOnAction(ActionEvent event) {

        String selectedRepair = cmbRepair.getValue();

        if (selectedRepair == null || selectedRepair.isBlank()) {
            new Alert(Alert.AlertType.WARNING,
                    "Please select a repair").show();
            return;
        }

        selectedRepairId = selectedRepair.split(" - ")[0];

        RepairDto repair = service.getRepairDetails(selectedRepairId);

        if (repair == null) {
            new Alert(Alert.AlertType.ERROR,
                    "Repair not found").show();
            return;
        }

        customerName = repair.getCustomer();

        lblRepairId.setText(repair.getId());
        lblCustomerName.setText(repair.getCustomer());
        lblCustomerPhone.setText(service.getCustomerPhone(repair.getCustomer()));
        lblReceivedDate.setText(repair.getReceivedDate());
        lblDeviceType.setText(repair.getDeviceType());
        lblBrand.setText(repair.getBrand());
        lblModel.setText(repair.getDeviceModel());
        lblTechnician.setText(repair.getAssignedTechnion());
        lblRepairStatus.setText(repair.getRepairStatus());

        txtServiceCharge.setText(repair.getServiceCharge());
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
    void btnPrintInvoiceOnAction(ActionEvent event) {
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
    void btnSavePaymentOnAction(ActionEvent event) {
    }

    @FXML
    void btnSpearPartsOnAction(ActionEvent event) {
        SceanManager.switchPage("/view/spareParts/spare_parts_management_page.fxml");
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        cmbRepair.getItems().addAll(service.loadRepairs());
        cmbPaymentMethod.getItems().addAll("Cash", "Card", "Bank Transfer");
    }
}
