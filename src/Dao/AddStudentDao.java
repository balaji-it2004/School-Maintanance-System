package Dao;

import Model.AddStudentData;
import util.DBconnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class AddStudentDao {

    public boolean insertStudent(AddStudentData student) throws ClassNotFoundException {
        String insertQuery = "INSERT INTO StudentDetails " +
                "(StudentID, StudentName, Gender, DateOfBirth, BloodGroup, ParentPhoneNumber, EmailAddress, Address, CurrentStandard, CurrentSection, Medium, JoiningDate) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBconnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(insertQuery)) {

            pst.setString(1, student.getStudentId());
            pst.setString(2, student.getStudentName());
            pst.setString(3, student.getGender());
            pst.setString(4, student.getDob());
            pst.setString(5, student.getBloodGroup());
            pst.setString(6, student.getParentPhone());
            pst.setString(7, student.getEmail());
            pst.setString(8, student.getAddress());
            pst.setString(9, student.getCurrentStandard());
            pst.setString(10, student.getCurrentSection());
            pst.setString(11, student.getMedium());
            pst.setString(12, student.getJoiningDate());

            int rowsInserted = pst.executeUpdate();
            return rowsInserted > 0;  // Returns true if insert successful

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
