/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sample;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.control.Button;
import java.io.IOException;

public class StudentDetailsController {

    @FXML
    private Button addBtn, viewBtn, updateBtn, removeBtn;

    @FXML
    private AnchorPane studentAnchorPane; // Staff details root

    private AnchorPane mainContentArea; // Reference from AdminMainPage

    public void setMainContentArea(AnchorPane contentArea) {
        this.mainContentArea = contentArea;
    }

    @FXML
    public void initialize() {
        addBtn.setOnAction(e -> openAddStudent());
        viewBtn.setOnAction(e -> openViewStudent());
        updateBtn.setOnAction(e -> openUpdateStaff());
        removeBtn.setOnAction(e -> openRemoveStaff());
    }

    private void openAddStudent() {
        loadPage("/resource/AddStudent.fxml");
    }

    private void openViewStudent() {
        loadPage("/resource/ViewStudent.fxml");
    }

    private void openUpdateStaff() {
        loadPage("/resource/UpdateStudent.fxml");
    }

    private void openRemoveStaff() {
        loadPage("/resource/RemoveStudent.fxml");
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
                studentAnchorPane.getChildren().setAll(pane);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}