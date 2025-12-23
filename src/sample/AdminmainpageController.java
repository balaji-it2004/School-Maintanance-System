package sample;

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.scene.layout.AnchorPane;
import javafx.scene.control.ScrollPane;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;

public class AdminmainpageController {

    @FXML private ScrollPane sideMenuScroll;
    @FXML private VBox sideMenu;
    @FXML private AnchorPane contentArea;
    @FXML private Button menuButton;

    // Newly added UI elements
    @FXML private Label profileLabel;
    @FXML private Label pageTitle;
    @FXML private Label welcomeLabel;

    private boolean menuVisible = false;

    // Role: "admin" or "teacher"
    private String userRole = "admin";
    private String teacherName = "";
    private String teacherId = "";

    
    // For setting dynamic teacher profile info
public void setTeacherProfile(String teacherName, String teacherId) {
    welcomeLabel.setText("Welcome Teacher!");
    profileLabel.setText("👤 " + teacherName + " — " + teacherId);
}

    public void setUserDetails(String role, String name, String id) {
    this.userRole = role;
    this.teacherName = name;
    this.teacherId = id;

    if (isTeacher()) {
        profileLabel.setText("👤 " + teacherName + " — " + teacherId);
        welcomeLabel.setText("Welcome, " + teacherName + "!");
        pageTitle.setText("Teacher Dashboard");
    } else {
        profileLabel.setText("👤 Admin");
        welcomeLabel.setText("Welcome, Admin!");
        pageTitle.setText("Admin Dashboard");
    }
}


    private boolean isTeacher() {
        return "teacher".equalsIgnoreCase(userRole);
    }

    private boolean checkAccess() {
        if (isTeacher()) {
            showAlert("ACCESS DENIED", "You are not allowed to access this feature!");
            return false;
        }
        return true;
    }

    // ===== Toggle Side Menu =====
    @FXML
    private void toggleMenu(ActionEvent event) {
        menuVisible = !menuVisible;
        sideMenuScroll.setVisible(menuVisible);
        if (menuVisible) {
            contentArea.setLayoutX(sideMenuScroll.getPrefWidth());
        } else {
            contentArea.setLayoutX(0);
        }
    }

    @FXML
    public void openStaffDetails(ActionEvent event) {
        if (!checkAccess()) return;

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/resource/staffDetails.fxml"));
            Parent pane = loader.load();
            StaffDetailsController controller = loader.getController();
            controller.setMainContentArea(contentArea);
            contentArea.getChildren().setAll(pane);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void openStudentDetails(ActionEvent event) {
        if (!checkAccess()) return;

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/resource/StudentDetails.fxml"));
            Parent pane = loader.load();
            StudentDetailsController controller = loader.getController();
            controller.setMainContentArea(contentArea);
            contentArea.getChildren().setAll(pane);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void openMarkDetails(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/resource/StudentMarkDetails.fxml"));
            Parent pane = loader.load();
            StudentMarkDetailsController controller = loader.getController();
            controller.setMainContentArea(contentArea);
            contentArea.getChildren().setAll(pane);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void openComplaintBox(ActionEvent event) {
        if (!checkAccess()) return;

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/resource/StudentComplaintBox.fxml"));
            Parent pane = loader.load();
            StudentComplaintBoxController controller = loader.getController();
            controller.setMainContentArea(contentArea);
            contentArea.getChildren().setAll(pane);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void openStudentAttendance(ActionEvent event) {
        if (!checkAccess()) return;
        System.out.println("Opening Student Attendance...");
    }

    @FXML
    private void openTeacherAttendance(ActionEvent event) {
        if (!checkAccess()) return;
        System.out.println("Opening Teacher Attendance...");
    }

    @FXML
    private void openTeacherPermission(ActionEvent event) {
       
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/resource/TeacherPermission.fxml"));
            Parent pane = loader.load();
            contentArea.getChildren().setAll(pane);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void openExamTimetable(ActionEvent event) {
        if (!checkAccess()) return;
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/resource/ExamTimeTable.fxml"));
            Parent pane = loader.load();
            contentArea.getChildren().setAll(pane);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void openSeatAllocation(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/resource/ExamSeatAllocation.fxml"));
            Parent pane = loader.load();
            contentArea.getChildren().setAll(pane);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void openHallticket(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/resource/HallTicketCreation.fxml"));
            Parent pane = loader.load();
            contentArea.getChildren().setAll(pane);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void openAlertBox(ActionEvent event) {
        if (!checkAccess()) return;
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/resource/AlertBox.fxml"));
            Parent pane = loader.load();
            contentArea.getChildren().setAll(pane);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void openMaintenance(ActionEvent event) {
        if (!checkAccess()) return;
        System.out.println("Opening School Maintenance Entry...");
    }

    @FXML
    private void openSettings(ActionEvent event) {
        if (!checkAccess()) return;
        System.out.println("Opening Settings...");
    }

    private void showAlert(String title, String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setHeaderText(null);
        alert.setTitle(title);
        alert.setContentText(msg);
        alert.show();
    }
}
