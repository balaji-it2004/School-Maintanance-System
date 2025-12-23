package dao;

import Model.UpdateTeacher;

import java.sql.*;
import util.DBconnection;

public class UpdateTeacherDao {

    // Fetch teacher by ID
    public UpdateTeacher getTeacherById(String teacherId) {
        String query = "SELECT * FROM TeacherDetails WHERE teacher_id = ?";
        try (Connection conn = DBconnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(query)) {

            pst.setString(1, teacherId);
            ResultSet rs = pst.executeQuery();

            if(rs.next()) {
                UpdateTeacher teacher = new UpdateTeacher();
                teacher.setTeacherId(rs.getString("teacher_id"));
                teacher.setName(rs.getString("name"));
                teacher.setStandardClass(rs.getString("standard_class"));
                teacher.setEmail(rs.getString("email"));
                teacher.setAddress(rs.getString("address"));
                return teacher;
            }

        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Update teacher details
    public boolean updateTeacher(UpdateTeacher teacher) {
        String query = "UPDATE TeacherDetails SET name = ?, standard_class = ?, email = ?, address = ? WHERE teacher_id = ?";
        try (Connection conn = DBconnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(query)) {

            pst.setString(1, teacher.getName());
            pst.setString(2, teacher.getStandardClass());
            pst.setString(3, teacher.getEmail());
            pst.setString(4, teacher.getAddress());
            pst.setString(5, teacher.getTeacherId());

            int rowsUpdated = pst.executeUpdate();
            return rowsUpdated > 0;

        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }
}
