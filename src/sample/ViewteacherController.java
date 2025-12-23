package sample;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import Model.ViewTeacherData;
import Dao.ViewTeacher;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class ViewteacherController implements Initializable {

    @FXML private TableView<ViewTeacherData> teacherTable;
    @FXML private TableColumn<ViewTeacherData, String> colTeacherId;
    @FXML private TableColumn<ViewTeacherData, String> colName;
    @FXML private TableColumn<ViewTeacherData, String> colDegree;
    @FXML private TableColumn<ViewTeacherData, String> colExperience;
    @FXML private TableColumn<ViewTeacherData, String> colBirthDate;
    @FXML private TableColumn<ViewTeacherData, String> colEmail;
    @FXML private TableColumn<ViewTeacherData, String> colJoinDate; // NEW

    @FXML private TableColumn<ViewTeacherData, String> colStandard;
    @FXML private TableColumn<ViewTeacherData, String> colAddress;

    @FXML private TextField searchField;
    @FXML private Button searchBtn;

    private ObservableList<ViewTeacherData> teacherList = FXCollections.observableArrayList();

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // Map columns
        colTeacherId.setCellValueFactory(new PropertyValueFactory<>("teacherId"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
         colDegree.setCellValueFactory(new PropertyValueFactory<>("degree")); 
         colExperience.setCellValueFactory(new PropertyValueFactory<>("experienceYears"));
         colBirthDate.setCellValueFactory(new PropertyValueFactory<>("birthDate"));
         colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
         colJoinDate.setCellValueFactory(new PropertyValueFactory<>("joinDate")); // NEW
        colStandard.setCellValueFactory(new PropertyValueFactory<>("standardClass")); 
        colAddress.setCellValueFactory(new PropertyValueFactory<>("address"));

        // Load all teacher data
        loadTeacherData();

        // Setup search button action
        searchBtn.setOnAction(e -> filterTeacher());
    }

    private void loadTeacherData() {
        ViewTeacher dao = new ViewTeacher();
        try {
            teacherList.clear();
            List<ViewTeacherData> list = dao.getAllTeachers();
            teacherList.addAll(list);
            teacherTable.setItems(teacherList);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void filterTeacher() {
        String keyword = searchField.getText().trim().toLowerCase();

        if (keyword.isEmpty()) {
            teacherTable.setItems(teacherList); // Show all if empty
            return;
        }

        FilteredList<ViewTeacherData> filteredData = new FilteredList<>(teacherList, t -> 
            t.getTeacherId().toLowerCase().contains(keyword) ||
            t.getName().toLowerCase().contains(keyword)
        );

        teacherTable.setItems(filteredData);
    }
}
