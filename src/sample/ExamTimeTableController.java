package sample;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;

import javafx.collections.FXCollections;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.FileChooser;
import javafx.scene.layout.Pane;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;

import java.io.File;
import java.io.FileOutputStream;
import java.time.format.DateTimeFormatter;

import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;

public class ExamTimeTableController {

    private Pane mainContentArea;

    public void setMainContentArea(Pane contentArea) {
        this.mainContentArea = contentArea;
    }

    @FXML
    private ComboBox<String> classCombo;

    @FXML
    private ComboBox<String> sessionCombo;

    @FXML
    private ComboBox<String> subjectCombo;

    @FXML
    private TextField selectedClassField;

    @FXML
    private TextField startTimeField;

    @FXML
    private TextField endTimeField;

    @FXML
    private DatePicker datePicker;

    @FXML
    private Button addButton;

    @FXML
    private Button editButton;

    @FXML
    private Button deleteButton;

    @FXML
    private Button clearButton;

    @FXML
    private Button pdfButton;

    @FXML
    private TableView<ExamEntry> examTable;

    @FXML
    private TableColumn<ExamEntry, String> colClass;

    @FXML
    private TableColumn<ExamEntry, String> colSubject;

    @FXML
    private TableColumn<ExamEntry, String> colDate;

    @FXML
    private TableColumn<ExamEntry, String> colStart;

    @FXML
    private TableColumn<ExamEntry, String> colEnd;

    @FXML
    private TableColumn<ExamEntry, String> colSession; // Added session column

    @FXML
    public void initialize() {
        // Populate ComboBoxes
        classCombo.setItems(FXCollections.observableArrayList("6", "7", "8", "9", "10","11","12"));
        sessionCombo.setItems(FXCollections.observableArrayList("Morning", "Afternoon"));
        subjectCombo.setItems(FXCollections.observableArrayList("Tamil", "English", "Maths", "Science", "Social Science","ComputerScience","Biology","chemistry"));

        // Setup Table columns
        colClass.setCellValueFactory(new PropertyValueFactory<>("std"));
        colSubject.setCellValueFactory(new PropertyValueFactory<>("subject"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("date"));
        colStart.setCellValueFactory(new PropertyValueFactory<>("startTime"));
        colEnd.setCellValueFactory(new PropertyValueFactory<>("endTime"));
        colSession.setCellValueFactory(new PropertyValueFactory<>("session")); // initialize session column

        // Multi-select logic for classCombo
        classCombo.setOnAction(e -> handleClassSelection());

        // Button actions
        addButton.setOnAction(e -> addExam());
        editButton.setOnAction(e -> editSelected());
        deleteButton.setOnAction(e -> deleteSelected());
        clearButton.setOnAction(e -> examTable.getItems().clear());
        pdfButton.setOnAction(e -> exportPDF());
    }

    /** Multi-select logic for classCombo */
    private void handleClassSelection() {
        String selectedClass = classCombo.getValue();
        if (selectedClass == null || selectedClass.isEmpty()) return;

        String current = selectedClassField.getText();
        if (current.isEmpty()) {
            selectedClassField.setText(selectedClass);
        } else {
            String[] existing = current.split(",");
            boolean exists = false;
            for (String s : existing) {
                if (s.trim().equals(selectedClass)) {
                    exists = true;
                    break;
                }
            }
            if (!exists) {
                selectedClassField.setText(current + "," + selectedClass);
            }
        }
        classCombo.getSelectionModel().clearSelection();
    }

    private void addExam() {
        String selectedClasses = selectedClassField.getText();
        String subject = subjectCombo.getValue();
        String session = sessionCombo.getValue();
        String start = startTimeField.getText();
        String end = endTimeField.getText();
        String date = (datePicker.getValue() != null) ? datePicker.getValue().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) : "";

        if (selectedClasses.isEmpty() || subject == null || session == null || date.isEmpty() || start.isEmpty() || end.isEmpty()) {
            showAlert("Please fill all fields!");
            return;
        }

        examTable.getItems().add(new ExamEntry(selectedClasses, subject, date, start, end, session));

        // Clear fields for next entry
        subjectCombo.getSelectionModel().clearSelection();
        datePicker.setValue(null);
      
    }

    private void editSelected() {
        ExamEntry selected = examTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Select a row to edit!");
            return;
        }

        selected.setStd(selectedClassField.getText());
        selected.setSubject(subjectCombo.getValue());
        selected.setDate((datePicker.getValue() != null) ? datePicker.getValue().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) : "");
        selected.setStartTime(startTimeField.getText());
        selected.setEndTime(endTimeField.getText());
        selected.setSession(sessionCombo.getValue()); // update session

        examTable.refresh();
    }

    private void deleteSelected() {
        ExamEntry selected = examTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Select a row to delete!");
            return;
        }
        examTable.getItems().remove(selected);
    }

    private void showAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION, msg, ButtonType.OK);
        alert.showAndWait();
    }

    /** Export TableView to PDF using iText 5 */
    private void exportPDF() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Save Exam Time Table PDF");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("PDF Files", "*.pdf"));
        File file = fileChooser.showSaveDialog(examTable.getScene().getWindow());

        if (file != null) {
            try {
                Document document = new Document();
                PdfWriter.getInstance(document, new FileOutputStream(file));
                document.open();

                // Title
                Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18, BaseColor.BLACK);
                Paragraph title = new Paragraph("Exam Time Table", titleFont);
                title.setAlignment(Element.ALIGN_CENTER);
                title.setSpacingAfter(20);
                document.add(title);

                PdfPTable pdfTable = new PdfPTable(examTable.getColumns().size());
                pdfTable.setWidthPercentage(100);

                // Header
                for (TableColumn<?, ?> col : examTable.getColumns()) {
                    PdfPCell cell = new PdfPCell(new Phrase(col.getText()));
                    cell.setBackgroundColor(BaseColor.LIGHT_GRAY);
                    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
                    pdfTable.addCell(cell);
                }

                // Rows
                for (ExamEntry entry : examTable.getItems()) {
                    pdfTable.addCell(entry.getStd());
                    pdfTable.addCell(entry.getSubject());
                    pdfTable.addCell(entry.getDate());
                    pdfTable.addCell(entry.getStartTime());
                    pdfTable.addCell(entry.getEndTime());
                    pdfTable.addCell(entry.getSession()); // session added
                }

                document.add(pdfTable);
                document.close();

                showAlert("PDF exported successfully!\nFile path: " + file.getAbsolutePath());
            } catch (Exception e) {
                e.printStackTrace();
                showAlert("Error exporting PDF: " + e.getMessage());
            }
        }
    }

    /** Table model */
    public static class ExamEntry {
        private String std, subject, date, startTime, endTime, session;

        public ExamEntry(String std, String subject, String date, String startTime, String endTime, String session) {
            this.std = std;
            this.subject = subject;
            this.date = date;
            this.startTime = startTime;
            this.endTime = endTime;
            this.session = session;
        }

        public String getStd() { return std; }
        public String getSubject() { return subject; }
        public String getDate() { return date; }
        public String getStartTime() { return startTime; }
        public String getEndTime() { return endTime; }
        public String getSession() { return session; }

        public void setStd(String std) { this.std = std; }
        public void setSubject(String subject) { this.subject = subject; }
        public void setDate(String date) { this.date = date; }
        public void setStartTime(String startTime) { this.startTime = startTime; }
        public void setEndTime(String endTime) { this.endTime = endTime; }
        public void setSession(String session) { this.session = session; }
    }
}
