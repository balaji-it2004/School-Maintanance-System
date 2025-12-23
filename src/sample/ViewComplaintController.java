package sample;

import Dao.RaiseStudentComplaintDao;
import Model.RaiseStudentComplaint;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class ViewComplaintController implements Initializable {

    @FXML
    private VBox complaintList; // VBox inside ScrollPane

    private RaiseStudentComplaintDao dao;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        dao = new RaiseStudentComplaintDao();
        complaintList.setPadding(new Insets(10));
        loadComplaints();
    }

    private void loadComplaints() {
        complaintList.getChildren().clear();

        List<RaiseStudentComplaint> complaints = dao.getAllComplaints();
        for (RaiseStudentComplaint c : complaints) {
            addComplaintCard(c);
        }
    }

    private void addComplaintCard(RaiseStudentComplaint complaint) {
        VBox card = new VBox(8);
        card.setPadding(new Insets(15));
        card.setMaxWidth(700); // limit card width
        card.setStyle("-fx-background-color: #ffffff; " +
                      "-fx-border-radius: 10; " +
                      "-fx-background-radius: 10; " +
                      "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 8, 0.2, 0, 3);");

        // Labels with proper text color
        Label idLabel = new Label("Complaint ID : " + complaint.getComplaintId());
        Label standardLabel = new Label("Standard     : " + complaint.getStudentStandard());
        Label titleLabel = new Label("Title        : " + complaint.getTitle());
        Label descLabel = new Label("Description  : " + complaint.getDescription());
        Label statusLabel = new Label("Status       : " + complaint.getStatus());

        // Make description wrap
        descLabel.setWrapText(true);

        // Set text color for all labels for visibility
        idLabel.setStyle("-fx-text-fill: #333;");
        standardLabel.setStyle("-fx-text-fill: #333;");
        titleLabel.setStyle("-fx-text-fill: #333;");
        descLabel.setStyle("-fx-text-fill: #333;");
        statusLabel.setStyle("-fx-text-fill: #333; -fx-font-weight: bold;");

        Button acceptBtn = new Button("Accept");
        Button declineBtn = new Button("Decline");
        Button deleteBtn = new Button("Delete");

        HBox buttonBox = new HBox(10, acceptBtn, declineBtn, deleteBtn);

        card.getChildren().addAll(idLabel, standardLabel, titleLabel, descLabel, statusLabel, buttonBox);

        // Center the card in the VBox
        VBox.setMargin(card, new Insets(10));
        complaintList.getChildren().add(card);

        // Button actions (keep your logic intact)
        acceptBtn.setOnAction(e -> {
            if (dao.updateStatus(complaint.getComplaintId(), "Accepted")) {
                statusLabel.setText("Status       : Accepted");
                showAlert(Alert.AlertType.INFORMATION, "Success", "Complaint Accepted!");
            }
        });

        declineBtn.setOnAction(e -> {
            if (dao.updateStatus(complaint.getComplaintId(), "Declined")) {
                statusLabel.setText("Status       : Declined");
                showAlert(Alert.AlertType.INFORMATION, "Success", "Complaint Declined!");
            }
        });

        deleteBtn.setOnAction(e -> {
            if (dao.deleteComplaint(complaint.getComplaintId())) {
                complaintList.getChildren().remove(card);
                showAlert(Alert.AlertType.INFORMATION, "Deleted", "Complaint deleted successfully!");
            }
        });
    }

    @FXML
    private void handleClearAll() {
        if (dao.deleteAllComplaints()) {
            complaintList.getChildren().clear();
            showAlert(Alert.AlertType.INFORMATION, "Cleared", "All complaints deleted successfully!");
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
