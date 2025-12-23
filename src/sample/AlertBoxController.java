/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sample;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TextArea;
import javafx.scene.layout.Pane;

/**
 * FXML Controller class
 *
 * @author Balaji
 */
public class AlertBoxController implements Initializable {

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }   
    
    
    @FXML
private TextArea descriptionArea;

@FXML
private Button sendButton, clearButton;

@FXML
public void initialize() {
    sendButton.setOnAction(e -> sendAlert());
    clearButton.setOnAction(e -> descriptionArea.clear());
}
private Pane mainContentArea;

    public void setMainContentArea(Pane contentArea) {
        this.mainContentArea = contentArea;
    }

private void sendAlert() {
    String message = descriptionArea.getText();
    if (message.isEmpty()) {
        showAlert("Please type a message!");
        return;
    }
    // logic to send alert to all teachers
    showAlert("Alert sent to all teachers!");
}

private void showAlert(String msg) {
    Alert alert = new Alert(Alert.AlertType.INFORMATION, msg, ButtonType.OK);
    alert.showAndWait();
}

    
}
