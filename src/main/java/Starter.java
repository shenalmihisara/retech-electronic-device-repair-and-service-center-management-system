import javafx.application.Application;
import javafx.stage.Stage;
import scean.SceanManager;

public class Starter extends Application {
    public static void maiin(String[] args) {
        launch();
    }

    @Override
    public void start(Stage stage) throws Exception {
        SceanManager.setStage(stage);
        SceanManager.switchPage("/view/repair/repair_registation_page.fxml");
    }
}
