package sample;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.application.Platform;
import javafx.scene.control.Alert.AlertType;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.qrcode.QRCodeWriter;

import Model.AddTeacherData;
import dao.AddTeacher;

import jakarta.mail.*;
import jakarta.mail.internet.*;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.nio.file.FileSystems;
import java.nio.file.Path;
import java.util.Properties;
import java.util.Random;
import java.util.ResourceBundle;

public class AddteacherController implements Initializable {

    @FXML private TextField teacherIdField;
    @FXML private TextField nameField;
    @FXML private TextField degreeField;
    @FXML private TextField experienceField;
    @FXML private DatePicker birthDatePicker;
    @FXML private TextField emailField;
    @FXML private DatePicker joinDatePicker;
    @FXML private TextField standardField;
    @FXML private TextField addressField;

   private final String SENDER_EMAIL = "balajichandrasekar.2004@gmail.com"; // your Gmail
private final String SENDER_APP_PASSWORD = "qsoxmzgjopvubvmq"; // your 16-character App Password


    @Override
    public void initialize(URL location, ResourceBundle resources) {
        teacherIdField.setText(generateRandomTeacherId());
        teacherIdField.setEditable(false);
    }

    private String generateRandomTeacherId() {
        Random rand = new Random();
        return String.valueOf(10000 + rand.nextInt(90000));
    }

    @FXML
    public void handleSubmit() throws ClassNotFoundException {
        // Collect values
        String id = teacherIdField.getText();
        String name = nameField.getText() != null ? nameField.getText().trim() : "";
        String degree = degreeField.getText() != null ? degreeField.getText().trim() : "";
        String exp = experienceField.getText() != null ? experienceField.getText().trim() : "";
        String birth = (birthDatePicker.getValue() != null) ? birthDatePicker.getValue().toString() : "";
        String email = emailField.getText() != null ? emailField.getText().trim() : "";
        String joinDate = (joinDatePicker.getValue() != null) ? joinDatePicker.getValue().toString() : "";
        String standard = standardField.getText() != null ? standardField.getText().trim() : "";
        String address = addressField.getText() != null ? addressField.getText().trim() : "";

        // Validation
        if (name.isEmpty()) { showAlert(AlertType.ERROR, "Validation Error", "Please enter teacher name."); return; }
        if (email.isEmpty()) { showAlert(AlertType.ERROR, "Validation Error", "Please enter teacher email."); return; }
        if (!email.contains("@") || email.length() < 5) { showAlert(AlertType.ERROR, "Validation Error", "Invalid email."); return; }

        // DB insert
        AddTeacherData teacherData = new AddTeacherData(id, name, degree, exp, birth, email, joinDate, standard, address);
        AddTeacher dao = new AddTeacher();
        boolean result = false;
        try {
            result = dao.insertTeacher(teacherData);
        } catch (Exception ex) {
            ex.printStackTrace();
            showAlert(AlertType.ERROR, "Database Error", "Exception while inserting teacher: " + ex.getMessage());
            return;
        }
        if (!result) {
            showAlert(AlertType.ERROR, "Insert Failed", "Teacher was not inserted.");
            return;
        }

        // Generate QR
        File qrFile;
        try {
            QRCodeWriter qrCodeWriter = new QRCodeWriter();
            String qrContent = "ID:" + id + "\nName:" + name + "\nEmail:" + email + "\nStandard:" + standard;
            BitMatrix bitMatrix = qrCodeWriter.encode(qrContent, BarcodeFormat.QR_CODE, 300, 300);
            qrFile = File.createTempFile("QR_" + id + "_", ".png");
            Path path = FileSystems.getDefault().getPath(qrFile.getAbsolutePath());
            MatrixToImageWriter.writeToPath(bitMatrix, "PNG", path);
        } catch (WriterException | IOException we) {
            we.printStackTrace();
            showAlert(AlertType.ERROR, "QR Error", "Failed to generate QR: " + we.getMessage());
            return;
        }

        // Send Email
        try {
            sendEmailWithAttachment(email, "Your Teacher QR Code",
                    "Hello " + name + ",\n\nPlease find your QR attached.", qrFile);
        } catch (MessagingException | IOException mex) {
            mex.printStackTrace();
            showAlert(AlertType.ERROR, "Email Error",
                    "Failed to send email.\nMake sure 'Display Unlock Captcha' is allowed and App Password is correct.\nError: " + mex.getMessage());
            return;
        }

        showAlert(AlertType.INFORMATION, "Success", "Teacher added and email sent successfully.");

        // Reset fields
        teacherIdField.setText(generateRandomTeacherId());
        nameField.clear();
        degreeField.clear();
        experienceField.clear();
        birthDatePicker.setValue(null);
        emailField.clear();
        joinDatePicker.setValue(null);
        standardField.clear();
        addressField.clear();
    }

    private void sendEmailWithAttachment(String recipient, String subject, String messageText, File attachment)
            throws MessagingException, IOException {

        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        Session session = Session.getInstance(props, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(SENDER_EMAIL, SENDER_APP_PASSWORD);
            }
        });

        Message message = new MimeMessage(session);
        message.setFrom(new InternetAddress(SENDER_EMAIL));
        message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(recipient));
        message.setSubject(subject);

        MimeBodyPart textPart = new MimeBodyPart();
        textPart.setText(messageText);

        MimeBodyPart attachmentPart = new MimeBodyPart();
        attachmentPart.attachFile(attachment);

        Multipart multipart = new MimeMultipart();
        multipart.addBodyPart(textPart);
        multipart.addBodyPart(attachmentPart);

        message.setContent(multipart);

        // Send with timeout handling
        Transport.send(message);
    }

    private void showAlert(AlertType type, String title, String message) {
        Platform.runLater(() -> {
            Alert a = new Alert(type);
            a.setTitle(title);
            a.setHeaderText(null);
            a.setContentText(message);
            a.showAndWait();
        });
    }
}
