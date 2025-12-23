package sample;

import Model.RemoveStudent;
import Dao.RemoveStudentDao;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class RemoveStudentController {

    @FXML private TextField studentIdNameField;
    @FXML private TextField standardField;
    @FXML private TextField sectionField;

    @FXML private Button searchBtn;
    @FXML private Button removeBtn;
    @FXML private Button clearBtn;

    @FXML private Label statusLabel;

    private RemoveStudentDao studentDao = new RemoveStudentDao();

    @FXML
    public void initialize() {
        searchBtn.setOnAction(e -> searchStudent());
        removeBtn.setOnAction(e -> removeStudent());
        clearBtn.setOnAction(e -> clearFields());
    }

    // 🔍 Search student
    private void searchStudent() {
        String idOrName = studentIdNameField.getText().trim();
        String standard = standardField.getText().trim();
        String section = sectionField.getText().trim();

        if (idOrName.isEmpty() || standard.isEmpty() || section.isEmpty()) {
            showStatus("Enter ID/Name, Standard, and Section to search!");
            return;
        }

        RemoveStudent student = studentDao.getStudent(idOrName, standard, section);
        if (student != null) {
            showStatus("Student found: " + student.getStudentName());
        } else {
            showStatus("Student not found!");
        }
    }

    // ❌ Remove student
    private void removeStudent() {
        String idOrName = studentIdNameField.getText().trim();
        String standard = standardField.getText().trim();
        String section = sectionField.getText().trim();

        if (idOrName.isEmpty() || standard.isEmpty() || section.isEmpty()) {
            showStatus("Enter ID/Name, Standard, and Section to remove!");
            return;
        }

        boolean deleted = studentDao.deleteStudent(idOrName, standard, section);
        if (deleted) {
            showStatus("Student removed successfully!");
            clearFields();
        } else {
            showStatus("Failed to remove student!");
        }
    }

    // 🧹 Clear fields
    private void clearFields() {
        studentIdNameField.clear();
        standardField.clear();
        sectionField.clear();
        statusLabel.setText("");
    }

    // 📌 Status label helper
    private void showStatus(String message) {
        statusLabel.setText(message);
    }
}
