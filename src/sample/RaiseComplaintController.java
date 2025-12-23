package sample;

import Dao.RaiseStudentComplaintDao;
import Model.RaiseStudentComplaint;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import jakarta.mail.*;
import jakarta.mail.internet.*;
import java.util.Properties;
import java.util.Random;

public class RaiseComplaintController {

    @FXML
    private ComboBox<String> comboStandard;
    @FXML
    private TextField txtComplaintID;
    @FXML
    private TextField txtTitle;
    @FXML
    private TextArea txtDescription;
    @FXML
    private Button btnSubmit;
    @FXML
    private Button btnClear;

    // Check Status UI
    @FXML
    private TextField txtCheckComplaintID;
    @FXML
    private Button btnCheckStatus;
    @FXML
    private Label lblStatus;

    // Admin email configuration
    private final String ADMIN_EMAIL = "balajichandrasekar.2004@gmail.com";
    private final String ADMIN_APP_PASSWORD = "xsxroeysjmygpwxa";

    private RaiseStudentComplaintDao dao;

    @FXML
    public void initialize() {
        dao = new RaiseStudentComplaintDao();

        // Populate standards
        comboStandard.getItems().addAll(
            "1st","2nd","3rd","4th","5th","6th","7th","8th","9th","10th","11th","12th"
        );

        // Generate random 3-digit Complaint ID
        generateComplaintID();

        // Button actions
        btnSubmit.setOnAction(e -> submitComplaint());
        btnClear.setOnAction(e -> clearFields());
        btnCheckStatus.setOnAction(e -> checkComplaintStatus());
    }

    // Generate random 3-digit complaint ID
    private void generateComplaintID() {
        Random rnd = new Random();
        int number = 100 + rnd.nextInt(900); // 100-999
        txtComplaintID.setText(String.valueOf(number));
    }

    private void submitComplaint() {
        String standard = comboStandard.getValue();
        String complaintId = txtComplaintID.getText().trim();
        String title = txtTitle.getText().trim();
        String description = txtDescription.getText().trim();

        if (standard == null || title.isEmpty() || description.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Missing Fields", "Please fill all fields.");
            return;
        }

        // Create complaint object
        RaiseStudentComplaint complaint = new RaiseStudentComplaint(complaintId, standard, title, description);

        // Save to DB
        if (dao.insertComplaint(complaint)) {
            sendEmailToAdmin(complaint); // notify admin
            showAlert(Alert.AlertType.INFORMATION,
                    "Success",
                    "Complaint submitted successfully!\nYour Complaint ID: " + complaintId);
            clearFields();
            generateComplaintID(); // new ID for next complaint
        } else {
            showAlert(Alert.AlertType.ERROR, "Error", "Failed to submit complaint.");
        }
    }

    private void clearFields() {
        comboStandard.getSelectionModel().clearSelection();
        txtTitle.clear();
        txtDescription.clear();
    }

    private void checkComplaintStatus() {
        String id = txtCheckComplaintID.getText().trim();
        if (id.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Missing ID", "Please enter your Complaint ID.");
            return;
        }

        String status = dao.getStatusByComplaintId(id);
        if (status != null) {
            lblStatus.setText("Status: " + status);
        } else {
            lblStatus.setText("No complaint found with ID: " + id);
        }
    }

    private void sendEmailToAdmin(RaiseStudentComplaint complaint) {
        try {
            Properties props = new Properties();
            props.put("mail.smtp.auth", "true");
            props.put("mail.smtp.starttls.enable", "true");
            props.put("mail.smtp.host", "smtp.gmail.com");
            props.put("mail.smtp.port", "587");

            Session session = Session.getInstance(props, new Authenticator() {
                protected PasswordAuthentication getPasswordAuthentication() {
                    return new PasswordAuthentication(ADMIN_EMAIL, ADMIN_APP_PASSWORD);
                }
            });

            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(ADMIN_EMAIL));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(ADMIN_EMAIL));
            message.setSubject("New Student Complaint: " + complaint.getTitle());
            message.setText(
                "A new student complaint has been submitted:\n\n" +
                "Complaint ID: " + complaint.getComplaintId() + "\n" +
                "Standard: " + complaint.getStudentStandard() + "\n" +
                "Title: " + complaint.getTitle() + "\n" +
                "Description: " + complaint.getDescription() + "\n" +
                "Status: " + complaint.getStatus()
            );

            Transport.send(message);
            System.out.println("Email sent to admin.");
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void showAlert(Alert.AlertType type, String title, String msg) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
