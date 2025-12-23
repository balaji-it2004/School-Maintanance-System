package Dao;

import Model.ViewStudent;
import util.DBconnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ViewStudentDao {

    private Connection conn;

    public ViewStudentDao() throws ClassNotFoundException, SQLException {
        conn = DBconnection.getConnection(); // your DB connection util
    }

    // Fetch all students
    public List<ViewStudent> getAllStudents() {
        List<ViewStudent> students = new ArrayList<>();
        String query = "SELECT * FROM StudentDetails";

        try (PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                ViewStudent s = new ViewStudent(
                        rs.getString("StudentID"),
                        rs.getString("StudentName"),
                        rs.getString("Gender"),
                        rs.getString("DateOfBirth"),
                        rs.getString("BloodGroup"),
                        rs.getString("ParentPhoneNumber"),
                        rs.getString("EmailAddress"),
                        rs.getString("Address"),
                        rs.getString("CurrentStandard"),
                        rs.getString("CurrentSection"),
                        rs.getString("Medium"),
                        rs.getString("JoiningDate")
                );
                students.add(s);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return students;
    }

    // Search students by name or ID
    public List<ViewStudent> searchStudents(String keyword) {
        List<ViewStudent> students = new ArrayList<>();
        String query = "SELECT * FROM StudentDetails WHERE StudentName ILIKE ? OR StudentID ILIKE ?";

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                ViewStudent s = new ViewStudent(
                        rs.getString("StudentID"),
                        rs.getString("StudentName"),
                        rs.getString("Gender"),
                        rs.getString("DateOfBirth"),
                        rs.getString("BloodGroup"),
                        rs.getString("ParentPhoneNumber"),
                        rs.getString("EmailAddress"),
                        rs.getString("Address"),
                        rs.getString("CurrentStandard"),
                        rs.getString("CurrentSection"),
                        rs.getString("Medium"),
                        rs.getString("JoiningDate")
                );
                students.add(s);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return students;
    }
}
