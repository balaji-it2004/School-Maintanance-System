package sample;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.control.Button;
import java.io.IOException;

public class StaffDetailsController {

    @FXML
    private Button addBtn, viewBtn, updateBtn, removeBtn;

    @FXML
    private AnchorPane staffAnchorPane; // Staff details root

    private AnchorPane mainContentArea; // Reference from AdminMainPage

    public void setMainContentArea(AnchorPane contentArea) {
        this.mainContentArea = contentArea;
    }

    @FXML
    public void initialize() {
        addBtn.setOnAction(e -> openAddTeacher());
        viewBtn.setOnAction(e -> openViewStaff());
        updateBtn.setOnAction(e -> openUpdateStaff());
        removeBtn.setOnAction(e -> openRemoveStaff());
    }

    private void openAddTeacher() {
        loadPage("/resource/Addteacher.fxml");
    }

    private void openViewStaff() {
        loadPage("/resource/Viewteacher.fxml");
    }

    private void openUpdateStaff() {
        loadPage("/resource/UpdateTeacher.fxml");
    }

    private void openRemoveStaff() {
        loadPage("/resource/DeleteStaff.fxml");
    }

    private void loadPage(String fxmlFile) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlFile));
            Parent pane = loader.load();

            // Load inside main content area if available
            if (mainContentArea != null) {
                mainContentArea.getChildren().setAll(pane);
            } else {
                // fallback if loaded standalone
                staffAnchorPane.getChildren().setAll(pane);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
