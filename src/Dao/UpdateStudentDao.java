package Dao;

import Model.UpdateStudent;
import util.DBconnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UpdateStudentDao {

    // Fetch student by ID
    public UpdateStudent getStudentById(String studentId) {
        String query = "SELECT * FROM StudentDetails WHERE StudentID = ?";

        try (Connection conn = DBconnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(query)) {

            pst.setString(1, studentId);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                return new UpdateStudent(
                        rs.getString("StudentID"),
                        rs.getString("StudentName"),
                        rs.getString("BloodGroup"),
                        rs.getString("ParentPhoneNumber"),
                        rs.getString("EmailAddress"),
                        rs.getString("Address"),
                        rs.getString("CurrentStandard"),
                        rs.getString("CurrentSection"),
                        rs.getString("Medium")
                );
            }

        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }

        return null;
    }

    // Update student details
    public boolean updateStudent(UpdateStudent student) {
        String query = "UPDATE StudentDetails SET " +
                "StudentName=?, BloodGroup=?, ParentPhoneNumber=?, EmailAddress=?, " +
                "Address=?, CurrentStandard=?, CurrentSection=?, Medium=? " +
                "WHERE StudentID=?";

        try (Connection conn = DBconnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(query)) {

            pst.setString(1, student.getStudentName());
            pst.setString(2, student.getBloodGroup());
            pst.setString(3, student.getParentPhone());
            pst.setString(4, student.getEmail());
            pst.setString(5, student.getAddress());
            pst.setString(6, student.getStandard());
            pst.setString(7, student.getSection());
            pst.setString(8, student.getMedium());
            pst.setString(9, student.getStudentId());

            return pst.executeUpdate() > 0;

        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }
}
