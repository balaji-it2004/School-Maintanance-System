package sample;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import Model.TeacherPermissionData;
import Dao.TeacherPermissionDataDao;

import jakarta.mail.*;
import jakarta.mail.internet.*;

import java.net.URL;
import java.util.List;
import java.util.Properties;
import java.util.ResourceBundle;

public class ViewTeacherRequestController implements Initializable {

    @FXML private VBox cardContainer;

    private final String ADMIN_EMAIL = "balajichandrasekar.2004@gmail.com";
    private final String ADMIN_PASSWORD = "xsxroeysjmygpwxa";

    private TeacherPermissionDataDao dao;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        dao = new TeacherPermissionDataDao();
        cardContainer.setPadding(new Insets(10));

        // Load all requests from DB
        List<TeacherPermissionData> requests = dao.getAllRequests();
        for (TeacherPermissionData r : requests) {
            addPermissionCard(r.getTeacherEmail(), r.getTitle(), r.getDescription(), r.getStatus());
        }
    }

    public void addPermissionCard(String email, String title, String description, String status) {
        VBox card = new VBox(5);
        card.setPadding(new Insets(10));
        card.setStyle("-fx-border-color: #333; -fx-border-radius: 5; -fx-background-radius: 5; -fx-background-color: #f0f0f0;");

        Label emailLabel = new Label("Teacher Email: " + email);
        Label titleLabel = new Label("Title       : " + title);
        Label descLabel = new Label("Description : " + description);
        Label statusLabel = new Label("Status: " + status);
        descLabel.setWrapText(true);

        Button acceptBtn = new Button("Accept");
        Button declineBtn = new Button("Decline");
        Button deleteBtn = new Button("Delete");

        HBox buttonBox = new HBox(10, acceptBtn, declineBtn, deleteBtn);
        card.getChildren().addAll(emailLabel, titleLabel, descLabel, statusLabel, buttonBox);
        cardContainer.getChildren().add(card);

        acceptBtn.setOnAction(e -> {
            if (dao.updateStatus(email, title, "APPROVED")) {
                statusLabel.setText("Status: APPROVED");
                sendEmailToTeacher(email, "Request Accepted", "Your permission request has been accepted by admin.");
                showAlert("Request Accepted and email sent!");
            }
        });

        declineBtn.setOnAction(e -> {
            if (dao.updateStatus(email, title, "DECLINED")) {
                statusLabel.setText("Status: DECLINED");
                sendEmailToTeacher(email, "Request Declined", "Sorry, your permission request was declined.");
                showAlert("Request Declined and email sent!");
            }
        });

        deleteBtn.setOnAction(e -> cardContainer.getChildren().remove(card));
    }

    private void sendEmailToTeacher(String teacherEmail, String subject, String messageText) {
        try {
            Properties props = new Properties();
            props.put("mail.smtp.auth", "true");
            props.put("mail.smtp.starttls.enable", "true");
            props.put("mail.smtp.host", "smtp.gmail.com");
            props.put("mail.smtp.port", "587");

            Session session = Session.getInstance(props, new Authenticator() {
                @Override
                protected PasswordAuthentication getPasswordAuthentication() {
                    return new PasswordAuthentication(ADMIN_EMAIL, ADMIN_PASSWORD);
                }
            });

            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(ADMIN_EMAIL));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(teacherEmail));
            message.setSubject(subject);
            message.setText(messageText);

            Transport.send(message);
        } catch (Exception ex) {
            ex.printStackTrace();
            showAlert("Cannot send email to teacher!");
        }
    }

    private void showAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION, msg);
        alert.showAndWait();
    }
}
