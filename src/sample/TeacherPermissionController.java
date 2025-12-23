package sample;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;

public class TeacherPermissionController implements Initializable {

    @FXML
    private AnchorPane teacherpermissionAnchorPane;

    @FXML
    private Button permission;

    @FXML
    private Button viewrequest;

    private AnchorPane mainContentArea; // from AdminMainPage

    // called by AdminmainpageController
    public void setMainContentArea(AnchorPane contentArea) {
        this.mainContentArea = contentArea;
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // handle Enter Marks button click
        permission.setOnAction(e -> openpermissionSystem());

        // handle View Marks button click
        viewrequest.setOnAction(e -> openrequest());
    }

    // ===== Open Enter Marks Page =====
    private void openpermissionSystem() {
        loadPage("/resource/PermissionBox.fxml");
    }

    // ===== Open View Marks Page =====
    private void openrequest() {
        loadPage("/resource/ViewTeacherRequest.fxml");
    }

    // ===== Reusable Loader =====
    private void loadPage(String fxmlFile) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlFile));
            Parent pane = loader.load();

            if (mainContentArea != null) {
                // Show inside Admin main content area
                mainContentArea.getChildren().setAll(pane);
            } else {
                // Fallback if loaded standalone
                teacherpermissionAnchorPane.getChildren().setAll(pane);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
