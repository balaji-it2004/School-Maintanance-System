package sample;

import Dao.ViewStudentMarkDao;
import Model.ViewStudentMarks;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.util.ArrayList;
import java.util.List;

public class ViewStudentMarksController {

    @FXML private ComboBox<String> comboStandard, comboSection, comboGroup, comboExamMonth;
    @FXML private TextField txtExamName;
    @FXML private TableView<ViewStudentMarks> tableMarks;
    @FXML private TableColumn<ViewStudentMarks, String> colRollNo, colName;

    private ObservableList<ViewStudentMarks> studentList = FXCollections.observableArrayList();
    private ViewStudentMarkDao dao;

    public ViewStudentMarksController() {
        try {
            dao = new ViewStudentMarkDao();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void initialize() {
        comboStandard.setItems(FXCollections.observableArrayList("1","2","3","4","5","6","7","8","9","10","11","12"));
        comboSection.setItems(FXCollections.observableArrayList("A","B","C","D"));
        comboGroup.setItems(FXCollections.observableArrayList("CS","Bio"));
        comboExamMonth.setItems(FXCollections.observableArrayList(
                "January","February","March","April","May","June","July","August",
                "September","October","November","December"
        ));

        comboStandard.setValue("1");
        comboSection.setValue("A");
        comboGroup.setValue("CS");
        comboExamMonth.setValue("January");

        colRollNo.setCellValueFactory(data -> data.getValue().studentIdProperty());
        colName.setCellValueFactory(data -> data.getValue().studentNameProperty());

        addColumns();
        updateVisibleColumns();
    }

    private void addColumns() {
        // All possible subject columns
        String[] subjects = {"Tamil","English","Maths","Science","Social","Physics","Chemistry","Computer Science","Biology","Total"};
        for (String sub : subjects) {
            TableColumn<ViewStudentMarks, Integer> col = new TableColumn<>(sub);
            col.setCellValueFactory(cd -> cd.getValue().getSubjectProperty(sub).asObject());
            tableMarks.getColumns().add(col);
        }

        // Grade column
        TableColumn<ViewStudentMarks, String> gradeCol = new TableColumn<>("Grade");
        gradeCol.setCellValueFactory(cd -> cd.getValue().gradeProperty());
        tableMarks.getColumns().add(gradeCol);

        // Result column
        TableColumn<ViewStudentMarks, String> resultCol = new TableColumn<>("Result");
        resultCol.setCellValueFactory(cd -> cd.getValue().resultStatusProperty());
        tableMarks.getColumns().add(resultCol);
    }

    private void updateVisibleColumns() {
        String std = comboStandard.getValue();
        String group = comboGroup.getValue();

        // Hide all subject columns initially
        tableMarks.getColumns().forEach(c -> {
            String text = c.getText();
            if (text.matches("Tamil|English|Maths|Science|Social|Physics|Chemistry|Computer Science|Biology"))
                c.setVisible(false);
        });

        // Show relevant columns based on standard
        if (std.matches("[1-9]|10")) {
            showCols("Tamil","English","Maths","Science","Social");
        } else if (std.matches("11|12")) {
            if ("CS".equalsIgnoreCase(group))
                showCols("Tamil","English","Maths","Physics","Chemistry","Computer Science");
            else
                showCols("Tamil","English","Maths","Physics","Chemistry","Biology");
        }

        // Always show totals, grade, result
        showCols("Total","Grade","Result");
    }

    private void showCols(String... names) {
        for (String name : names) {
            tableMarks.getColumns().stream()
                    .filter(c -> c.getText().equals(name))
                    .findFirst()
                    .ifPresent(c -> c.setVisible(true));
        }
    }

    @FXML
    private void loadStudents(ActionEvent event) {
        String std = comboStandard.getValue();
        String sec = comboSection.getValue();
        String group = comboGroup.getValue();
        String examName = txtExamName.getText().trim();
        String examMonth = comboExamMonth.getValue();

        if (std == null || sec == null || examName.isEmpty() || examMonth == null) {
            new Alert(Alert.AlertType.WARNING, "Select all filters").show();
            return;
        }

        try {
            // Fetch marks using your existing DAO
            List<ViewStudentMarks> list = dao.getStudentsMarks(std, sec, group, examName, examMonth);
            if (list == null) list = new ArrayList<>();

            studentList = FXCollections.observableArrayList(list);
            tableMarks.setItems(studentList);

            updateVisibleColumns();
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Error loading marks: " + e.getMessage()).show();
        }
    }

    @FXML
    private void saveMarks(ActionEvent event) {
        // Placeholder for PDF download functionality
        new Alert(Alert.AlertType.INFORMATION, "Download PDF clicked").show();
    }

    @FXML
    private void clearForm(ActionEvent event) {
        tableMarks.getItems().clear();
        txtExamName.clear();
        comboStandard.setValue("1");
        comboSection.setValue("A");
        comboGroup.setValue("CS");
        comboExamMonth.setValue("January");

        updateVisibleColumns();
    }
}
