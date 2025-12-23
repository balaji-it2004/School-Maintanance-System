package sample;

import Dao.DeleteStaffDao;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class DeleteStaffController {

    @FXML private TextField staffIdField;
    @FXML private Button searchBtn;
    @FXML private Button removeBtn;
    @FXML private Button clearBtn;
    @FXML private Label statusLabel;

    private DeleteStaffDao dao = new DeleteStaffDao();

    @FXML
    public void initialize() {

        // Search button action
        searchBtn.setOnAction(e -> searchStaff());

        // Remove button action
        removeBtn.setOnAction(e -> removeStaff());

        // Clear button action
        clearBtn.setOnAction(e -> clearFields());
    }

    private void searchStaff() {
        String staffId = staffIdField.getText().trim();
        if(staffId.isEmpty()) {
            statusLabel.setText("Please enter Staff ID to search.");
            return;
        }

        boolean exists = dao.staffExists(staffId);
        if(exists) {
            statusLabel.setText("Staff found with ID: " + staffId);
        } else {
            statusLabel.setText("Staff not found with ID: " + staffId);
        }
    }

    private void removeStaff() {
        String staffId = staffIdField.getText().trim();
        if(staffId.isEmpty()) {
            statusLabel.setText("Please enter Staff ID to remove.");
            return;
        }

        boolean removed = dao.deleteStaff(staffId);
        if(removed) {
            statusLabel.setText("Staff removed successfully!");
            clearFields();
        } else {
            statusLabel.setText("Failed to remove staff. Check ID.");
        }
    }

    private void clearFields() {
        staffIdField.clear();
        statusLabel.setText("");
    }
}
