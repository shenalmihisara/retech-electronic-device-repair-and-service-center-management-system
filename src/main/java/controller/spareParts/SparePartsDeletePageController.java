package controller.spareParts;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.dto.SparePartsDto;
import service.SparePartsService;
import service.impl.SparePartsServiceImpl;

public class SparePartsDeletePageController {

    SparePartsService service = new SparePartsServiceImpl();

    @FXML
    private Button btnCancel;

    @FXML
    private Button btnDelete;

    @FXML
    private Button btnGetDetails;

    @FXML
    private Label lblCategory;

    @FXML
    private Label lblCompatibleDevice;

    @FXML
    private Label lblPartId;

    @FXML
    private Label lblPartName;

    @FXML
    private Label lblReorderLevel;

    @FXML
    private Label lblStockQuantity;

    @FXML
    private Label lblUnitPrice;

    @FXML
    private VBox sparePartsDetailsBox;

    @FXML
    private TextField txtPartId;

    @FXML
    void btnCancelOnAction(ActionEvent event) {
        Stage stage = (Stage) btnCancel.getScene().getWindow();
        stage.close();
    }

    @FXML
    void btnDeleteOnAction(ActionEvent event) {
        if (service.deleteSparePart(txtPartId.getText())){
            new Alert(Alert.AlertType.INFORMATION, "Successfully delete spare part").show();

            txtPartId.setText(null);
            lblPartId.setText(null);
            lblPartName.setText(null);
            lblCategory.setText(null);
            lblCompatibleDevice.setText(null);
            lblUnitPrice.setText(null);
            lblStockQuantity.setText(null);
        }
    }

    @FXML
    void btnGetDetailsOnAction(ActionEvent event) {

        if (txtPartId.getText() == null || txtPartId.getText().trim().isEmpty()){
            new Alert(Alert.AlertType.ERROR, "Must enter SparePart id").show();
            return;
        }
            if (service.SparePartIsExist(txtPartId.getText())){

                SparePartsDto deletedDetails = service.getDeletedDetails(txtPartId.getText());

                lblPartId.setText(deletedDetails.getId());
                lblPartName.setText(deletedDetails.getName());
                lblCategory.setText(deletedDetails.getCategory());
                lblCompatibleDevice.setText(deletedDetails.getCompatibleDevice());
                lblUnitPrice.setText(deletedDetails.getUnitPrice());
                lblStockQuantity.setText(String.valueOf(deletedDetails.getStockQuantity()));
            } else {
                new Alert(Alert.AlertType.ERROR, "Cannot find Spare parts").show();
            }
    }
}
