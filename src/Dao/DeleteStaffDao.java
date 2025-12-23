package Dao;

import util.DBconnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DeleteStaffDao {

    // Check if staff exists
    public boolean staffExists(String staffId) {
        String query = "SELECT * FROM TeacherDetails WHERE teacher_id = ?";
        try (Connection conn = DBconnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(query)) {

            pst.setString(1, staffId);
            ResultSet rs = pst.executeQuery();
            return rs.next(); // true if found

        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Delete staff by ID
    public boolean deleteStaff(String staffId) {
        String query = "DELETE FROM TeacherDetails WHERE teacher_id = ?";
        try (Connection conn = DBconnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(query)) {

            pst.setString(1, staffId);
            int rowsDeleted = pst.executeUpdate();
            return rowsDeleted > 0;

        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }
}
