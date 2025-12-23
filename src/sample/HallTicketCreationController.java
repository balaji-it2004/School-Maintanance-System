package sample;

import com.itextpdf.io.image.ImageData;
import com.itextpdf.io.image.ImageDataFactory;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Image;

import javafx.embed.swing.SwingFXUtils;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.WritableImage;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.time.format.DateTimeFormatter;

public class HallTicketCreationController {

    // ===== Input Fields =====
    @FXML private TextField studentNameField;
    @FXML private TextField registerNoField;
    @FXML private ComboBox<String> standardCombo;
    @FXML private ComboBox<String> sectionCombo;
    @FXML private TextField examNameField;
    @FXML private DatePicker examDatePicker;

    // ===== Hall Ticket Preview Labels =====
    @FXML private Label previewName;
    @FXML private Label previewRegNo;
    @FXML private Label previewStandard;
    @FXML private Label previewSection;
    @FXML private Label previewExam;
    @FXML private Label previewDate;

    // ===== Hall Ticket Preview Container =====
    @FXML private VBox hallTicketPreview;

    // ===== Initialize ComboBox Options =====
    @FXML
    public void initialize() {
        standardCombo.getItems().addAll("1","2","3","4","5","6","7","8","9","10","11","12");
        sectionCombo.getItems().addAll("A","B","C","D");
    }

    // ===== Generate Preview =====
    @FXML
    private void generatePreview() {
        previewName.setText(studentNameField.getText());
        previewRegNo.setText(registerNoField.getText());
        previewStandard.setText(standardCombo.getValue() != null ? standardCombo.getValue() : "");
        previewSection.setText(sectionCombo.getValue() != null ? sectionCombo.getValue() : "");
        previewExam.setText(examNameField.getText());
        if (examDatePicker.getValue() != null) {
            previewDate.setText(examDatePicker.getValue().format(DateTimeFormatter.ofPattern("dd-MM-yyyy")));
        } else {
            previewDate.setText("");
        }
    }

   @FXML
private void saveHallTicketAsPDF() {
    try {
        if (hallTicketPreview == null) {
            System.out.println("❌ hallTicketPreview is null!");
            return;
        }

        // Snapshot the preview VBox
        WritableImage snapshot = hallTicketPreview.snapshot(null, null);
        BufferedImage bufferedImage = SwingFXUtils.fromFXImage(snapshot, null);

        // Convert BufferedImage to byte[]
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ImageIO.write(bufferedImage, "png", baos);
        byte[] imageBytes = baos.toByteArray();

        // Choose file location
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Save Hall Ticket as PDF");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("PDF Files", "*.pdf"));
        File file = fileChooser.showSaveDialog(hallTicketPreview.getScene().getWindow());
        if (file == null) return; // User cancelled

        // ===== iText PDF Creation =====
        PdfWriter writer = new PdfWriter(file.getAbsolutePath());
        PdfDocument pdfDoc = new PdfDocument(writer);
        Document document = new Document(pdfDoc);

        // Convert byte array to iText image
        ImageData imageData = ImageDataFactory.create(imageBytes);
        Image pdfImage = new Image(imageData);
        pdfImage.setAutoScale(true);

        document.add(pdfImage);
        document.close();

        System.out.println("✅ Hall Ticket saved as PDF!");
    } catch (Exception e) {
        e.printStackTrace();
        System.out.println("❌ Failed to save Hall Ticket as PDF!");
    }
}

}
