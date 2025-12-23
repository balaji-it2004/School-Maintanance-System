package sample;

import Dao.AddStudentDao;
import Model.AddStudentData;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.event.ActionEvent;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.MultiFormatWriter;

import java.io.File;
import java.nio.file.FileSystems;
import java.nio.file.Path;

public class AddStudentController {

    @FXML private TextField studentIdField;
    @FXML private TextField studentNameField;
    @FXML private ComboBox<String> genderComboBox;
    @FXML private DatePicker dobPicker;
    @FXML private TextField bloodGroupField;
    @FXML private TextField parentPhoneField;
    @FXML private TextField emailField;
    @FXML private TextField addressField;
    @FXML private TextField currentStandardField;
    @FXML private TextField currentSectionField;
    @FXML private TextField mediumField;
    @FXML private DatePicker joiningDatePicker;
    @FXML private Button submitBtn;

    @FXML
    public void initialize() {
        genderComboBox.getItems().addAll("Male", "Female", "Other");
    }

    @FXML
    private void handleAddStudent(ActionEvent event) {

        try {
            String studentId = studentIdField.getText().trim();
            String studentName = studentNameField.getText().trim();
            String gender = genderComboBox.getValue() != null ? genderComboBox.getValue() : "";
            String dob = dobPicker.getValue() != null ? dobPicker.getValue().toString() : "";
            String bloodGroup = bloodGroupField.getText().trim();
            String parentPhone = parentPhoneField.getText().trim();
            String email = emailField.getText().trim();
            String address = addressField.getText().trim();
            String currentStandard = currentStandardField.getText().trim();
            String currentSection = currentSectionField.getText().trim();
            String medium = mediumField.getText().trim();
            String joiningDate = joiningDatePicker.getValue() != null ? joiningDatePicker.getValue().toString() : "";

            // Required fields validation
            if(studentId.isEmpty() || studentName.isEmpty()) {
                showAlert("Error", "Student ID and Name are required!");
                return;
            }

            // ==============================
            // ★ Generate Barcode With All Data
            // ==============================
            String barcodeContent =
                    "ID:" + studentId +
                    "|Name:" + studentName +
                    "|Gender:" + gender +
                    "|DOB:" + dob +
                    "|Blood:" + bloodGroup +
                    "|Phone:" + parentPhone +
                    "|Email:" + email +
                    "|Address:" + address +
                    "|Std:" + currentStandard +
                    "|Sec:" + currentSection +
                    "|Medium:" + medium +
                    "|Join:" + joiningDate;

            generateBarcode(studentId, barcodeContent);

            // Create student object
            AddStudentData student = new AddStudentData(
                    studentId, studentName, gender, dob,
                    bloodGroup, parentPhone, email, address,
                    currentStandard, currentSection, medium, joiningDate
            );

            // Insert into DB
            AddStudentDao dao = new AddStudentDao();
            boolean success = dao.insertStudent(student);

            if(success){
                showAlert("Success", "Student added & barcode generated successfully!");
                clearFields();
            } else {
                showAlert("Error", "Failed to add student.");
            }

        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Error", "Something went wrong!");
        }
    }

    // ===============================
    // Generate Barcode Only
    // ===============================
    private void generateBarcode(String studentId, String content) throws Exception {

        int width = 600;   // Wider for full content
        int height = 150;

        String folderPath = "D:/BarCode";

        File folder = new File(folderPath);
        if(!folder.exists()) folder.mkdirs();

        String filePath = folderPath + "/" + studentId + "_BARCODE.png";
        Path path = FileSystems.getDefault().getPath(filePath);

        BitMatrix matrix = new MultiFormatWriter()
                .encode(content, BarcodeFormat.CODE_128, width, height);

        MatrixToImageWriter.writeToPath(matrix, "PNG", path);
    }

    // Clear all input fields
    private void clearFields() {
        studentIdField.clear();
        studentNameField.clear();
        dobPicker.setValue(null);
        bloodGroupField.clear();
        parentPhoneField.clear();
        emailField.clear();
        addressField.clear();
        currentStandardField.clear();
        currentSectionField.clear();
        mediumField.clear();
        joiningDatePicker.setValue(null);
    }

    // Show alert
    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
