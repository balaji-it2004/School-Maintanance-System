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

public class StudentMarkDetailsController implements Initializable {

    @FXML
    private AnchorPane StudentMarkDetailsAnchorPane;

    @FXML
    private Button enterMarksBtn;

    @FXML
    private Button viewMarksBtn;

    private AnchorPane mainContentArea; // from AdminMainPage

    // called by AdminmainpageController
    public void setMainContentArea(AnchorPane contentArea) {
        this.mainContentArea = contentArea;
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // handle Enter Marks button click
        enterMarksBtn.setOnAction(e -> openEnterMarkSystem());

        // handle View Marks button click
        viewMarksBtn.setOnAction(e -> openViewMarks());
    }

    // ===== Open Enter Marks Page =====
    private void openEnterMarkSystem() {
        loadPage("/resource/EnterStudentMarks.fxml");
    }

    // ===== Open View Marks Page =====
    private void openViewMarks() {
        loadPage("/resource/ViewStudentMarks.fxml");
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
                StudentMarkDetailsAnchorPane.getChildren().setAll(pane);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
