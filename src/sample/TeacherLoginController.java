package sample;

import Dao.TeacherLoginDao;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.layout.StackPane;
import javafx.embed.swing.SwingNode;
import com.github.sarxos.webcam.Webcam;
import com.github.sarxos.webcam.WebcamPanel;
import com.github.sarxos.webcam.WebcamResolution;
import com.google.zxing.*;
import com.google.zxing.client.j2se.BufferedImageLuminanceSource;
import com.google.zxing.common.HybridBinarizer;

import java.awt.image.BufferedImage;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javafx.stage.Stage;

public class TeacherLoginController {

    @FXML private StackPane webcamPane;

    private Webcam webcam;
    private ExecutorService executor;
    private TeacherLoginDao teacherDao;
    private boolean scanning = false;

    @FXML
    public void initialize() {
        executor = Executors.newSingleThreadExecutor();
        try {
            teacherDao = new TeacherLoginDao();
        } catch (Exception e) {
            showAlert("Database Error", "Cannot connect to DB!");
        }
    }

    @FXML
    private void startScan() {
        if (scanning) return;
        scanning = true;

        webcam = Webcam.getDefault();
        if (webcam == null) {
            showAlert("Camera Error", "No camera detected!");
            return;
        }

        webcam.setViewSize(WebcamResolution.VGA.getSize());
        WebcamPanel panel = new WebcamPanel(webcam);
        panel.setMirrored(true);

        SwingNode swingNode = new SwingNode();
        swingNode.setContent(panel);

        Platform.runLater(() -> {
            webcamPane.getChildren().clear();
            webcamPane.getChildren().add(swingNode);
        });

        startQRCheck();
    }

    private void startQRCheck() {
        executor.submit(() -> {
            while (scanning) {
                try {
                    if (webcam.isOpen()) {
                        BufferedImage img = webcam.getImage();
                        String text = decodeQR(img);

                        if (text != null) {
                            scanning = false;
                            webcam.close();

                            Platform.runLater(() -> validateTeacher(text));
                            break;
                        }
                    }
                    Thread.sleep(150);
                } catch (Exception ignored) {}
            }
        });
    }

    private String decodeQR(BufferedImage image) {
        if (image == null) return null;
        try {
            BinaryBitmap bitmap = new BinaryBitmap(
                    new HybridBinarizer(new BufferedImageLuminanceSource(image)));
            return new MultiFormatReader().decode(bitmap).getText();
        } catch (Exception e) {
            return null;
        }
    }

   private void validateTeacher(String qrText) {
    // Extract numeric teacher ID from QR
    String teacherId = qrText.replaceAll("\\D+", "");
    if (teacherId.length() > 5) {
        teacherId = teacherId.substring(0, 5);
    }

    // Check if teacher exists
    if (teacherDao.isTeacherIdValid(teacherId)) {
        // Get teacher name from DB
        String teacherName = teacherDao.getTeacherNameById(teacherId);

        showAlert("SUCCESS", "Login Successful!");

        // Navigate to Admin Main Page with teacher role
       // Navigate to Admin Main Page with teacher info
try {
    FXMLLoader loader = new FXMLLoader(getClass().getResource("/resource/AdminMainPage.fxml"));
    Parent root = loader.load();

    AdminmainpageController controller = loader.getController();
    controller.setUserDetails("teacher", "Balaji", teacherId); // pass teacher name & id dynamically

    Stage stage = (Stage) webcamPane.getScene().getWindow();
    stage.setScene(new Scene(root));
    stage.setTitle("Admin Main Page - Teacher Access");

} catch (Exception e) {
    e.printStackTrace();
    showAlert("Error", "Failed to load Admin Main Page!");
}


    } else {
        showAlert("FAIL", "Teacher ID Not Found!");
    }
}

    @FXML
    private void stopScan() {
        scanning = false;
        if (webcam != null && webcam.isOpen()) webcam.close();
    }

    private void showAlert(String title, String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setHeaderText(null);
        alert.setTitle(title);
        alert.setContentText(msg);
        alert.show();
    }
}
