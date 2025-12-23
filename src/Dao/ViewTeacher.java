package Dao;

import Model.ViewTeacherData;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import util.DBconnection;

public class ViewTeacher {

    // Fetch all teacher records from the database
    public List<ViewTeacherData> getAllTeachers() throws ClassNotFoundException {
        List<ViewTeacherData> teacherList = new ArrayList<>();
        String sql = "SELECT * FROM TeacherDetails";

        try (Connection conn = DBconnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                ViewTeacherData teacher = new ViewTeacherData(
                        rs.getString("teacher_id"),
                        rs.getString("name"),
                        rs.getString("degree"),
                        rs.getString("experience_years"),
                        rs.getString("birth_date"),
                        rs.getString("email"),
                        rs.getString("joining_date"),
                        rs.getString("standard_class"),
                        rs.getString("address")
                );
                teacherList.add(teacher);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return teacherList;
    }

    // Optional: Delete teacher by ID
    public boolean deleteTeacher(String teacherId) throws ClassNotFoundException {
        String sql = "DELETE FROM TeacherDetails WHERE teacher_id = ?";

        try (Connection conn = DBconnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, teacherId);
            int rowsDeleted = pst.executeUpdate();
            return rowsDeleted > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
