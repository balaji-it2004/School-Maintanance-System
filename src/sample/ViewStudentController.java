package sample;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import Dao.ViewStudentDao;
import Model.ViewStudent;
import java.sql.SQLException;

import java.util.List;

public class ViewStudentController {

    @FXML
    private TextField searchField;
    @FXML
    private Button searchBtn;
    @FXML
    private TableView<ViewStudent> studentTable;

    @FXML private TableColumn<ViewStudent, String> colStudentId;
    @FXML private TableColumn<ViewStudent, String> colStudentName;
    @FXML private TableColumn<ViewStudent, String> colGender;
    @FXML private TableColumn<ViewStudent, String> colDOB;
    @FXML private TableColumn<ViewStudent, String> colBloodGroup;
    @FXML private TableColumn<ViewStudent, String> colParentPhone;
    @FXML private TableColumn<ViewStudent, String> colEmail;
    @FXML private TableColumn<ViewStudent, String> colAddress;
    @FXML private TableColumn<ViewStudent, String> colStandard;
    @FXML private TableColumn<ViewStudent, String> colSection;
    @FXML private TableColumn<ViewStudent, String> colMedium;
    @FXML private TableColumn<ViewStudent, String> colJoiningDate;

    private ViewStudentDao studentDAO;
    private ObservableList<ViewStudent> studentList;

    @FXML
    public void initialize() throws ClassNotFoundException, SQLException {
        // Initialize DAO
        studentDAO = new ViewStudentDao();

        // Initialize Table Columns using PropertyValueFactory
        colStudentId.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("studentId"));
        colStudentName.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("studentName"));
        colGender.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("gender"));
        colDOB.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("dob"));
        colBloodGroup.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("bloodGroup"));
        colParentPhone.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("parentPhone"));
        colEmail.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("email"));
        colAddress.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("address"));
        colStandard.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("standard"));
        colSection.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("section"));
        colMedium.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("medium"));
        colJoiningDate.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("joiningDate"));

        // Load data
        loadStudents();

        // Search button action
        searchBtn.setOnAction(e -> searchStudents());
    }

    private void loadStudents() {
        try {
            List<ViewStudent> students = studentDAO.getAllStudents();
            studentList = FXCollections.observableArrayList(students);
            studentTable.setItems(studentList);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void searchStudents() {
        try {
            String keyword = searchField.getText();
            List<ViewStudent> students = studentDAO.searchStudents(keyword);
            studentList.setAll(students);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
