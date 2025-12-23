package sample;

import Model.TeacherPermissionData;
import Dao.TeacherPermissionDataDao;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import jakarta.mail.*;
import jakarta.mail.internet.*;
import java.util.Properties;

public class PermissionBoxController {

    @FXML private TextField emailField;
    @FXML private TextField titleField;
    @FXML private TextArea descriptionField;

    @FXML private Button submitButton;
    @FXML private Button showStatusButton;
    @FXML private Label statusLabel;

    private final String ADMIN_EMAIL = "balajichandrasekar.2004@gmail.com";
    private final String ADMIN_APP_PASSWORD = "xsxroeysjmygpwxa";

    private TeacherPermissionDataDao dao;

    @FXML
    public void initialize() {
        dao = new TeacherPermissionDataDao();

        submitButton.setOnAction(e -> submitRequest());
        showStatusButton.setOnAction(e -> showStatus());

        // Hide status label initially
        statusLabel.setVisible(false);
    }

    // Submit teacher permission request
    private void submitRequest() {
        String email = emailField.getText().trim();
        String title = titleField.getText().trim();
        String desc = descriptionField.getText().trim();

        if (email.isEmpty() || title.isEmpty() || desc.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Missing Fields", "Please fill all fields before submitting.");
            return;
        }

        // Send email to admin
        try {
            sendEmail(ADMIN_EMAIL, "New Teacher Permission Request",
                    buildAdminEmailContent(email, title, desc));
        } catch (Exception ex) {
            ex.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Email Error", "Cannot send email to admin. Check configuration.");
            return;
        }

        // Save to DB
        TeacherPermissionData data = new TeacherPermissionData(email, title, desc);
        boolean success = dao.insertRequest(data);

        if (success) {
            showAlert(Alert.AlertType.INFORMATION, "Request Submitted",
                    "Your permission request has been sent. Admin will receive an email.");
            clearFields();
        } else {
            showAlert(Alert.AlertType.ERROR, "Error", "Failed to save request in database.");
        }
    }

    // Show teacher request status
    private void showStatus() {
        String email = emailField.getText().trim();
        if (email.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Email Required", "Enter your email to check status.");
            return;
        }

        String status = dao.getStatusByEmail(email);
        if (status == null) {
            statusLabel.setText("No requests found for this email.");
        } else {
            switch (status.toUpperCase()) {
                case "PENDING": statusLabel.setText("Your request is still PENDING."); break;
                case "APPROVED": statusLabel.setText("Your request has been APPROVED! ✔️"); break;
                case "DECLINED": statusLabel.setText("Your request has been DECLINED ❌"); break;
                default: statusLabel.setText("Status: " + status);
            }
        }
        statusLabel.setVisible(true);
    }

    // Utility: Send email via Gmail SMTP
    private void sendEmail(String recipient, String subject, String content) throws MessagingException {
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
        message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(recipient));
        message.setSubject(subject);
        message.setText(content);

        Transport.send(message);
    }

    // Build content of email to admin
    private String buildAdminEmailContent(String teacherEmail, String title, String description) {
        return "A teacher has requested permission:\n\n" +
                "Teacher Email: " + teacherEmail + "\n" +
                "Title: " + title + "\n" +
                "Description:\n" + description;
    }

    // Clear form fields
    private void clearFields() {
        emailField.clear();
        titleField.clear();
        descriptionField.clear();
    }

    // Show alert utility
    private void showAlert(Alert.AlertType type, String title, String msg) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
