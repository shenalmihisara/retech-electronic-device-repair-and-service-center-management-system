package controller.spareParts;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.dto.SparePartsDto;
import service.SparePartsService;
import service.impl.SparePartsServiceImpl;

public class SparePartsUpdatePageController {

    SparePartsService service = new SparePartsServiceImpl();

    @FXML
    private Button btnCancel;

    @FXML
    private Button btnClear;

    @FXML
    private Button btnGetDetails;

    @FXML
    private Button btnUpdate;

    @FXML
    private ComboBox<String> cmbCategory;

    @FXML
    private VBox editDetailsBox;

    @FXML
    private Label lblCategory;

    @FXML
    private Label lblCompatibleDevice;

    @FXML
    private Label lblPartId;

    @FXML
    private Label lblPartName;

    @FXML
    private Label lblStockQuantity;

    @FXML
    private Label lblUnitPrice;

    @FXML
    private VBox sparePartsDetailsBox;

    @FXML
    private TextField txtCompatibleDevice;

    @FXML
    private TextField txtPartId;

    @FXML
    private TextField txtPartName;

    @FXML
    private TextField txtStockQuantity;

    @FXML
    private TextField txtUnitPrice;

    @FXML
    void btnCancelOnAction(ActionEvent event) {
        Stage stage = (Stage) btnCancel.getScene().getWindow();
        stage.close();
    }

    @FXML
    void btnClearOnAction(ActionEvent event) {
        lblPartId.setText(null);
        lblPartName.setText(null);
        lblCategory.setText(null);
        lblCompatibleDevice.setText(null);
        lblUnitPrice.setText(null);
        lblStockQuantity.setText(null);

        txtPartId.clear();
        txtPartName.clear();
        cmbCategory.getSelectionModel().clearSelection();
        cmbCategory.setValue("select category");
        txtCompatibleDevice.clear();
        txtUnitPrice.clear();
        txtStockQuantity.clear();
    }

    @FXML
    void btnGetDetailsOnAction(ActionEvent event) {

        if (txtPartId == null || txtPartId.getText().trim().isEmpty()){
            new Alert(Alert.AlertType.ERROR, "Enter spare part id").show();
            return;
        }

        if (service.SparePartIsExist(txtPartId.getText())){
            SparePartsDto details = service.getDetails(txtPartId.getText());

            lblPartId.setText(details.getId());
            lblPartName.setText(details.getName());
            lblCategory.setText(details.getCategory());
            lblCompatibleDevice.setText(details.getCompatibleDevice());
            lblUnitPrice.setText(details.getUnitPrice());
            lblStockQuantity.setText(String.valueOf(details.getStockQuantity()));

            txtPartId.setText(details.getId());
            txtPartName.setText(details.getName());
            cmbCategory.getItems().addAll(
                    "Display Parts", "Battery", "Charging Parts", "Audio Parts", "Circuit Components", "Cooling Parts",
                    "Input Parts", "Camera Parts", "Other");
            cmbCategory.setValue(details.getCategory());
            txtCompatibleDevice.setText(details.getCompatibleDevice());
            txtUnitPrice.setText(details.getUnitPrice());
            txtStockQuantity.setText(String.valueOf(details.getStockQuantity()));
        } else {
            new Alert(Alert.AlertType.ERROR, "Cannot find spare part").show();
        }
    }

    @FXML
    void btnUpdateOnAction(ActionEvent event) {
        boolean isUpdated = service.updateSparePart(
                txtPartId.getText(),
                txtPartName.getText(),
                cmbCategory.getValue(),
                txtCompatibleDevice.getText(),
                txtUnitPrice.getText(),
                txtStockQuantity.getText()
        );

        if (isUpdated){
            new Alert(Alert.AlertType.INFORMATION, "Successfully update spare part").show();

            lblPartId.setText(null);
            lblPartName.setText(null);
            lblCategory.setText(null);
            lblCompatibleDevice.setText(null);
            lblUnitPrice.setText(null);
            lblStockQuantity.setText(null);

            txtPartId.clear();
            txtPartName.clear();
            cmbCategory.getSelectionModel().clearSelection();
            cmbCategory.setValue("select category");
            txtCompatibleDevice.clear();
            txtUnitPrice.clear();
            txtStockQuantity.clear();
        }else {
            new Alert(Alert.AlertType.ERROR, "Failed to update spare part").show();
        }
    }

}
