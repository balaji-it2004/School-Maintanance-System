package sample;

import Model.UpdateStudent;
import Dao.UpdateStudentDao;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class UpdateStudentController {

    @FXML private TextField studentIdField;
    @FXML private TextField studentNameField;
    @FXML private TextField bloodGroupField;
    @FXML private TextField parentPhoneField;
    @FXML private TextField emailField;
    @FXML private TextField addressField;
    @FXML private TextField standardField;
    @FXML private TextField sectionField;
    @FXML private TextField mediumField;

    @FXML private Button searchBtn;
    @FXML private Button updateBtn;
    @FXML private Button clearBtn;

    private UpdateStudentDao studentDao = new UpdateStudentDao();

    @FXML
    public void initialize() {
        searchBtn.setOnAction(e -> searchStudent());
        updateBtn.setOnAction(e -> updateStudent());
        clearBtn.setOnAction(e -> clearFields());
    }

    private void searchStudent() {
        if (studentIdField.getText().isEmpty()) {
            showAlert("Enter Student ID!");
            return;
        }

        UpdateStudent s = studentDao.getStudentById(studentIdField.getText());

        if (s == null) {
            showAlert("Student not found!");
            return;
        }

        studentNameField.setText(s.getStudentName());
        bloodGroupField.setText(s.getBloodGroup());
        parentPhoneField.setText(s.getParentPhone());
        emailField.setText(s.getEmail());
        addressField.setText(s.getAddress());
        standardField.setText(s.getStandard());
        sectionField.setText(s.getSection());
        mediumField.setText(s.getMedium());

        showAlert("Student details loaded!");
    }

    private void updateStudent() {
        if (studentIdField.getText().isEmpty()) {
            showAlert("Enter Student ID!");
            return;
        }

        UpdateStudent s = new UpdateStudent(
                studentIdField.getText(),
                studentNameField.getText(),
                bloodGroupField.getText(),
                parentPhoneField.getText(),
                emailField.getText(),
                addressField.getText(),
                standardField.getText(),
                sectionField.getText(),
                mediumField.getText()
        );

        boolean updated = studentDao.updateStudent(s);

        if (updated) showAlert("Student updated successfully!");
        else showAlert("Update failed!");
    }

    private void clearFields() {
        studentIdField.clear();
        studentNameField.clear();
        bloodGroupField.clear();
        parentPhoneField.clear();
        emailField.clear();
        addressField.clear();
        standardField.clear();
        sectionField.clear();
        mediumField.clear();
    }

    private void showAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.show();
    }
}
