package sample;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.control.Button;
import java.io.IOException;

public class StudentComplaintBoxController {

    @FXML
    private Button RaiseComplaint,ViewComplaint;

    @FXML
    private AnchorPane StudentComplaintBox;  // Root anchorpane of this page

    private AnchorPane mainContentArea;  // Admin page content area

    // Called by AdminMainPageController after loading this FXML
    public void setMainContentArea(AnchorPane contentArea) {
        this.mainContentArea = contentArea;
    }

    @FXML
    public void initialize() {
        RaiseComplaint.setOnAction(e -> openRaiseComplaint());
        ViewComplaint.setOnAction(e -> openViewComplaints());
    }

    @FXML
    private void openRaiseComplaint() {
        loadPage("/resource/RaiseComplaint.fxml");   // Load RaiseComplaint.fxml
    }

    @FXML
    private void openViewComplaints() {
        loadPage("/resource/ViewComplaint.fxml");   // Load View Complaints UI
    }

    // UNIVERSAL PAGE LOADER (WORKING PERFECTLY)
    private void loadPage(String fxmlFile) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlFile));
            Parent pane = loader.load();

            if (mainContentArea != null) {
                // Load inside Admin Main Content Area
                mainContentArea.getChildren().setAll(pane);
            } else {
                // Fallback — load inside this page
                StudentComplaintBox.getChildren().setAll(pane);
                System.out.println("⚠ Warning: mainContentArea is NULL. Loaded inside StudentComplaintBox instead.");
            }

        } catch (IOException e) {
            System.out.println("❌ Error loading FXML file: " + fxmlFile);
            e.printStackTrace();
        }
    }
}
