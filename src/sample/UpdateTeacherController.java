package sample;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import dao.UpdateTeacherDao;
import Model.UpdateTeacher;

public class UpdateTeacherController {

    @FXML private TextField teacherIdField;
    @FXML private TextField nameField;
    @FXML private TextField standardField;
    @FXML private TextField emailField;
    @FXML private TextField addressField;

    @FXML private Button searchBtn;
    @FXML private Button updateBtn;
    @FXML private Button clearBtn;

    private UpdateTeacherDao dao = new UpdateTeacherDao();

    @FXML
    public void initialize() {
        // Search by Teacher ID
        searchBtn.setOnAction(e -> searchTeacher());

        // Update teacher details
        updateBtn.setOnAction(e -> updateTeacher());

        // Clear all fields
        clearBtn.setOnAction(e -> clearFields());
    }

    private void searchTeacher() {
        String id = teacherIdField.getText().trim();
        if(id.isEmpty()) {
            showAlert("Error", "Please enter Teacher ID to search");
            return;
        }

        try {
            UpdateTeacher teacherData = dao.getTeacherById(id);
            if(teacherData != null) {
                nameField.setText(teacherData.getName());
                standardField.setText(teacherData.getStandardClass());
                emailField.setText(teacherData.getEmail());
                addressField.setText(teacherData.getAddress());
            } else {
                showAlert("Not Found", "No teacher found with ID: " + id);
                clearFields();
            }
        } catch(Exception ex) {
            ex.printStackTrace();
        }
    }

    private void updateTeacher() {
        String id = teacherIdField.getText().trim();
        String name = nameField.getText().trim();
        String standard = standardField.getText().trim();
        String email = emailField.getText().trim();
        String address = addressField.getText().trim();

        if(id.isEmpty() || name.isEmpty() || standard.isEmpty() || email.isEmpty() || address.isEmpty()) {
            showAlert("Error", "All fields are required for update");
            return;
        }

        UpdateTeacher teacher = new UpdateTeacher(id, name, standard, email, address);
        try {
            boolean result = dao.updateTeacher(teacher);
            if(result) {
                showAlert("Success", "Teacher details updated successfully");
            } else {
                showAlert("Failed", "Update failed. Check Teacher ID");
            }
        } catch(Exception ex) {
            ex.printStackTrace();
        }
    }

    private void clearFields() {
        teacherIdField.clear();
        nameField.clear();
        standardField.clear();
        emailField.clear();
        addressField.clear();
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
