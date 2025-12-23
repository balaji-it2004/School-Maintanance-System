package sample;

import java.io.IOException;
import java.net.URL;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class controller {

    @FXML
    private Label messageLabel;

    @FXML
    private TextField username;

    @FXML
    private TextField password;

    private Stage stage;
    private Scene scene;
    private Parent root;

    @FXML
    void handle(ActionEvent event) throws IOException {

        
        String user = username.getText();
        String pass = password.getText();

        if (user.equals("Admin") && pass.equals("2025")) {

            System.out.println("Login Success — loading adminmainpage.fxml");

            URL fxmlPath = getClass().getResource("/resource/adminmainpage.fxml");

            if (fxmlPath == null) {
                System.out.println("FXML not found!");
                return;
            }

            root = FXMLLoader.load(fxmlPath);
            stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            scene = new Scene(root);
            stage.setScene(scene);
            stage.show();

        } else {

            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Login Failed");
            alert.setHeaderText(null);
            alert.setContentText("Incorrect Username or Password!");
            alert.showAndWait();

        }
    }
}
