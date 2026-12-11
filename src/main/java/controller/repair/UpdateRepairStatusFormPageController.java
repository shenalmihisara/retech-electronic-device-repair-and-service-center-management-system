package controller.repair;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import model.dto.RepairDto;
import service.RepairService;
import service.impl.RepairServiceImpl;

import java.net.URL;
import java.util.ResourceBundle;

public class UpdateRepairStatusFormPageController implements Initializable {

    RepairService service = new RepairServiceImpl();

    @FXML
    private Button btnCancel;

    @FXML
    private Button btnSearchRepair;

    @FXML
    private Button btnupdateStatus;

    @FXML
    private ComboBox<String> cmbNewStatus;

    @FXML
    private TextField txtCurrentStatus;

    @FXML
    private TextField txtCustomer;

    @FXML
    private TextField txtDeviceModel;

    @FXML
    private TextField txtDeviceType;

    @FXML
    private TextField txtRepairId;

    @FXML
    void btnCancelOnAction(ActionEvent event) {
        Stage stage = (Stage) btnCancel.getScene().getWindow();
        stage.close();
    }

    @FXML
    void btnSearchRepairOnAction(ActionEvent event) {

        if (txtRepairId == null || txtRepairId.getText().trim().isEmpty()) {
            new Alert(Alert.AlertType.ERROR, "pleas enter customer id and search it").show();
            return;
        }

        if (service.repairIsExist(txtRepairId.getText())){
            RepairDto repair = service.searchRepairDetails(txtRepairId.getText());

            txtCustomer.setText(repair.getCustomer());
            txtDeviceType.setText(repair.getDeviceType());
            txtDeviceModel.setText(repair.getDeviceModel());
            txtCurrentStatus.setText(repair.getRepairStatus());
        } else {
            new Alert(Alert.AlertType.ERROR, "Cannot find customer").show();
        }
    }

    @FXML
    void btnupdateStatusOnAction(ActionEvent event) {

        System.out.println("hii");

        if (service.updateStatus(cmbNewStatus.getValue(), txtRepairId.getText())){
            new Alert(Alert.AlertType.INFORMATION,"Status update successfully").show();

            txtRepairId.clear();
            txtCustomer.clear();
            txtDeviceType.clear();
            txtDeviceModel.clear();
            txtCurrentStatus.clear();
            cmbNewStatus.getItems().clear();

        } else {
            new Alert(Alert.AlertType.ERROR, "Something went a wrong").show();
        }

    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        cmbNewStatus.getItems().addAll("Received", "In progress", "Completed");
    }
}
