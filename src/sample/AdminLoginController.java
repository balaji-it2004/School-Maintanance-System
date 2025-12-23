package sample;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class AdminLoginController {

    private Stage stage;
    private Scene scene;
    private Parent root;

    @FXML
    void goToAdmin(ActionEvent event) throws IOException {
        root = FXMLLoader.load(getClass().getResource("/resource/login.fxml"));
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    void goToTeacher(ActionEvent event) throws IOException {
        root = FXMLLoader.load(getClass().getResource("/resource/TeacherLogin.fxml"));
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    void goToStudent(ActionEvent event) throws IOException {
        root = FXMLLoader.load(getClass().getResource("/resource/student_login.fxml"));
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
}
