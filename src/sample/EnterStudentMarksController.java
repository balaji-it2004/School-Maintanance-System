package sample;

import Dao.EntryStudentMarkDao;
import Model.EntryStudentMarks;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.util.converter.IntegerStringConverter;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EnterStudentMarksController {

    @FXML private ComboBox<String> comboStandard, comboSection, comboGroup, comboExamMonth;
    @FXML private TextField txtExamName;
    @FXML private TableView<EntryStudentMarks> tableMarks;
    @FXML private TableColumn<EntryStudentMarks, String> colRollNo, colName;

    private ObservableList<EntryStudentMarks> studentList = FXCollections.observableArrayList();
    private EntryStudentMarkDao entryStudentMarkDao;

    public EnterStudentMarksController() {
        try {
            entryStudentMarkDao = new EntryStudentMarkDao();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void initialize() {
        // populate combos
        comboStandard.setItems(FXCollections.observableArrayList("1","2","3","4","5","6","7","8","9","10","11","12"));
        comboSection.setItems(FXCollections.observableArrayList("A","B","C","D"));
        comboExamMonth.setItems(FXCollections.observableArrayList(
                "January","February","March","April","May","June","July","August","September","October","November","December"));
        comboGroup.setItems(FXCollections.observableArrayList("CS","Bio"));

        comboStandard.setValue("1");
        comboSection.setValue("A");
        comboExamMonth.setValue("January");
        comboGroup.setValue("CS");

        // setup basic columns
        colRollNo.setCellValueFactory(data -> data.getValue().studentIdProperty());
        colName.setCellValueFactory(data -> data.getValue().studentNameProperty());

        tableMarks.setEditable(true);

        // Add all possible subject columns once
        addMarksColumn("Tamil");
        addMarksColumn("English");
        addMarksColumn("Maths");
        addMarksColumn("Science");
        addMarksColumn("Social");
        addMarksColumn("Physics");
        addMarksColumn("Chemistry");
        addMarksColumn("Computer Science");
        addMarksColumn("Biology");

        addMarksColumn("Total");
        addGradeColumn();
        addResultColumn();

        updateVisibleColumns();
    }

    private void addMarksColumn(String subject) {
        TableColumn<EntryStudentMarks, Integer> col = new TableColumn<>(subject);
        col.setCellValueFactory(cd -> subject.equals("Total") ? cd.getValue().totalMarksProperty().asObject() : cd.getValue().getSubjectProperty(subject).asObject());
        col.setCellFactory(TextFieldTableCell.forTableColumn(new IntegerStringConverter()));

        col.setOnEditCommit(event -> {
            EntryStudentMarks s = event.getRowValue();
            if (s == null) return;
            int val = event.getNewValue() != null ? event.getNewValue() : 0;

            // update individual subject
            switch (subject) {
                case "Tamil": s.setTamil(val); break;
                case "English": s.setEnglish(val); break;
                case "Maths": s.setMaths(val); break;
                case "Science": s.setScience(val); break;
                case "Social": s.setSocial(val); break;
                case "Physics": s.setPhysics(val); break;
                case "Chemistry": s.setChemistry(val); break;
                case "Computer Science": s.setComputerScience(val); break;
                case "Biology": s.setBiology(val); break;
            }

            // recalc total marks (sum of all subjects)
            int total = s.getTamil() + s.getEnglish() + s.getMaths() + s.getScience() + s.getSocial()
                        + s.getPhysics() + s.getChemistry() + s.getComputerScience() + s.getBiology();
            s.setTotalMarks(total);

            // recalc grade and result
            s.calculateResult();

            tableMarks.refresh();
        });

        tableMarks.getColumns().add(col);
    }

    private void addGradeColumn() {
        TableColumn<EntryStudentMarks, String> col = new TableColumn<>("Grade");
        col.setCellValueFactory(data -> data.getValue().gradeProperty());
        tableMarks.getColumns().add(col);
    }

    private void addResultColumn() {
        TableColumn<EntryStudentMarks, String> col = new TableColumn<>("Result");
        col.setCellValueFactory(data -> data.getValue().resultStatusProperty());
        tableMarks.getColumns().add(col);
    }

    @FXML
    private void loadStudents(ActionEvent event) {
        try {
            String standard = comboStandard.getValue();
            String section = comboSection.getValue();
            String group = comboGroup.getValue();

            if (standard == null || section == null) {
                new Alert(Alert.AlertType.WARNING, "Select Standard and Section").show();
                return;
            }

            List<EntryStudentMarks> list = entryStudentMarkDao.getStudents(standard, section);
            if (list == null) list = new ArrayList<>();

            // set group and ensure result recalculated
            for (EntryStudentMarks s : list) {
                s.setGroup(group);
                s.calculateResult();
            }

            studentList = FXCollections.observableArrayList(list);
            tableMarks.setItems(studentList);
            updateVisibleColumns();
        } catch (SQLException ex) {
            ex.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Error loading students: " + ex.getMessage()).show();
        }
    }

    private void updateVisibleColumns() {
        String std = comboStandard.getValue();
        String currentGroup = comboGroup.getValue();

        tableMarks.getColumns().forEach(c -> {
            String text = c.getText();
            if (text.matches("Tamil|English|Maths|Science|Social|Physics|Chemistry|Computer Science|Biology"))
                c.setVisible(false);
        });

        if (std != null && std.matches("11|12")) {
            if ("CS".equalsIgnoreCase(currentGroup)) showCols("Tamil","English","Maths","Physics","Chemistry","Computer Science");
            else showCols("Tamil","English","Maths","Physics","Chemistry","Biology");
        } else {
            showCols("Tamil","English","Maths","Science","Social");
        }

        showCols("Total", "Grade", "Result");
    }

    private void showCols(String... names) {
        for (String name : names) {
            tableMarks.getColumns().stream().filter(c -> c.getText().equals(name)).findFirst().ifPresent(c -> c.setVisible(true));
        }
    }

    @FXML
    private void saveMarks(ActionEvent event) {
        if (comboExamMonth.getValue() == null || txtExamName.getText().trim().isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Select Exam Month and Exam Name!").show();
            return;
        }

        String standard = comboStandard.getValue();
        String section = comboSection.getValue();
        String examName = txtExamName.getText().trim();
        String examMonth = comboExamMonth.getValue();
        String group = comboGroup.getValue();

        for (EntryStudentMarks s : studentList) {
            try {
                // ensure latest totals
                s.setGroup(group);
                int total = s.getTamil() + s.getEnglish() + s.getMaths() + s.getScience() + s.getSocial()
                            + s.getPhysics() + s.getChemistry() + s.getComputerScience() + s.getBiology();
                s.setTotalMarks(total);
                s.calculateResult();

                entryStudentMarkDao.saveMarks(s, standard, section, examName, examMonth, group);
            } catch (Exception e) {
                e.printStackTrace();
                new Alert(Alert.AlertType.ERROR, "Cannot save marks for student: " + s.getStudentId()).show();
            }
        }
        new Alert(Alert.AlertType.INFORMATION, "Marks saved successfully!").show();
    }

    @FXML
    private void clearForm(ActionEvent event) {
        tableMarks.getItems().clear();
        txtExamName.clear();
        comboExamMonth.setValue("January");
        comboGroup.setValue("CS");
        comboStandard.setValue("1");
        comboSection.setValue("A");
        updateVisibleColumns();
    }
}
