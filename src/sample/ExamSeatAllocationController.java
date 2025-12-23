package sample;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.FileChooser;
import javafx.stage.Window;

import java.io.File;
import java.io.FileOutputStream;
import java.util.*;

import com.itextpdf.text.Document;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;

public class ExamSeatAllocationController {

    @FXML
    private ComboBox<String> standardCombo, sectionCombo;

    @FXML
    private TextField selectedStandardsField, selectedSectionsField, roomsField, rowsField, columnsField;

    @FXML
    private TextArea outputArea;

    // Map: Standard -> List of selected sections
    private Map<String, List<String>> standardSectionsMap = new LinkedHashMap<>();

    // List of all students (optional, for PDF export)
    private List<Student> studentsList = new ArrayList<>();

    // Room → Rows → Columns
    private List<List<List<String>>> finalSeating = new ArrayList<>();

    @FXML
    private void initialize() {
        for (int i = 1; i <= 12; i++) standardCombo.getItems().add(String.valueOf(i));
        sectionCombo.getItems().addAll("A", "B", "C", "D");
    }

    @FXML
    private void addStandard() {
        String s = standardCombo.getValue();
        if (s != null && !standardSectionsMap.containsKey(s)) {
            standardSectionsMap.put(s, new ArrayList<>());
            updateStandardsField();
        }
    }

    @FXML
    private void addSection() {
        String sec = sectionCombo.getValue();
        String std = standardCombo.getValue();
        if (std != null && sec != null) {
            List<String> sections = standardSectionsMap.get(std);
            if (!sections.contains(sec)) sections.add(sec);
            updateSectionsField();
        }
    }

    private void updateStandardsField() {
        selectedStandardsField.setText(String.join(",", standardSectionsMap.keySet()));
        updateSectionsField();
    }

    private void updateSectionsField() {
        StringBuilder sb = new StringBuilder();
        for (String std : standardSectionsMap.keySet()) {
            sb.append(std).append(":").append(String.join(",", standardSectionsMap.get(std))).append("  ");
        }
        selectedSectionsField.setText(sb.toString());
    }

    @FXML
    private void generateSeating() {

        if (standardSectionsMap.isEmpty()
                || roomsField.getText().isEmpty()
                || rowsField.getText().isEmpty()
                || columnsField.getText().isEmpty()) {
            outputArea.setText("Select standards, sections and enter rooms, rows, columns.");
            return;
        }

        int numRooms, rows, columns;
        try {
            numRooms = Integer.parseInt(roomsField.getText());
            rows = Integer.parseInt(rowsField.getText());
            columns = Integer.parseInt(columnsField.getText());
        } catch (Exception e) {
            outputArea.setText("Rooms, rows, columns must be integers.");
            return;
        }

        studentsList.clear();
        finalSeating.clear();

        // Prepare students per standard-section
        Map<String, Queue<Student>> stdQueues = new LinkedHashMap<>();
        int reg = 100;
        for (String std : standardSectionsMap.keySet()) {
            for (String sec : standardSectionsMap.get(std)) {
                Queue<Student> q = new LinkedList<>();
                for (int i = 0; i < 25; i++) {
                    Student s = new Student(std, sec, reg++);
                    q.add(s);
                    studentsList.add(s);
                }
                stdQueues.put(std + "-" + sec, q);
            }
        }

        // Create cycle list for round-robin seating
        List<String> cycle = new ArrayList<>(stdQueues.keySet());
        StringBuilder sb = new StringBuilder();
        int cycleIndex = 0;

        for (int room = 1; room <= numRooms; room++) {
            sb.append("\n--- ROOM ").append(room).append(" ---\n");

            List<List<String>> roomTable = new ArrayList<>();

            for (int r = 0; r < rows; r++) {
                List<String> row = new ArrayList<>();

                for (int c = 0; c < columns; c++) {
                    String placed = "";
                    int attempts = 0;

                    while (attempts < cycle.size()) {
                        String key = cycle.get(cycleIndex);
                        Queue<Student> q = stdQueues.get(key);

                        if (q == null || q.isEmpty()) {
                            cycleIndex = (cycleIndex + 1) % cycle.size();
                            attempts++;
                            continue;
                        }

                        // Avoid same standard sitting side by side
                        if (!row.isEmpty()) {
                            String prev = row.get(row.size() - 1);
                            if (prev.startsWith("(" + key.split("-")[0])) {
                                cycleIndex = (cycleIndex + 1) % cycle.size();
                                attempts++;
                                continue;
                            }
                        }

                        Student s = q.poll();
                        placed = "(" + s.standard + s.section + ") reg" + s.registerNumber;

                        cycleIndex = (cycleIndex + 1) % cycle.size();
                        break;
                    }

                    if (placed.isEmpty()) row.add("EMPTY");
                    else row.add(placed);
                }

                roomTable.add(row);
                sb.append("| ").append(String.join(" | ", row)).append(" |\n");
            }

            finalSeating.add(roomTable);
        }

        outputArea.setText(sb.toString());
    }

    @FXML
    private void exportToPDF() {
        if (finalSeating.isEmpty()) {
            outputArea.setText("Generate seating first.");
            return;
        }

        Window stage = outputArea.getScene().getWindow();
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Save PDF");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("PDF Files", "*.pdf"));
        File file = fileChooser.showSaveDialog(stage);

        if (file != null) {
            try {
                Document doc = new Document();
                PdfWriter.getInstance(doc, new FileOutputStream(file));
                doc.open();

                for (int room = 0; room < finalSeating.size(); room++) {
                    doc.add(new Paragraph("\n--- ROOM " + (room + 1) + " ---\n"));

                    List<List<String>> roomTable = finalSeating.get(room);

                    for (List<String> row : roomTable) {
                        String rowText = "| " + String.join(" | ", row) + " |";
                        doc.add(new Paragraph(rowText));
                    }
                }

                doc.close();
                outputArea.setText("PDF saved: " + file.getAbsolutePath());

            } catch (Exception e) {
                outputArea.setText("Error saving PDF: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }
    
    
        @FXML
        private void clearAll() {
    // Clear standard-section mapping
    standardSectionsMap.clear();

    // Clear students and seating
    studentsList.clear();
    finalSeating.clear();

    // Clear text fields and output
    selectedStandardsField.clear();
    selectedSectionsField.clear();
    roomsField.clear();
    rowsField.clear();
    columnsField.clear();
    outputArea.clear();

    // Clear combo selections
    standardCombo.getSelectionModel().clearSelection();
    sectionCombo.getSelectionModel().clearSelection();
}


    // Student class
    static class Student {
        String standard;
        String section;
        int registerNumber;

        Student(String s, String sec, int reg) {
            this.standard = s;
            this.section = sec;
            this.registerNumber = reg;
        }
    }
}
