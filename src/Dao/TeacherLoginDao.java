package Dao;

import util.DBconnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class TeacherLoginDao {

    private Connection conn;

    public TeacherLoginDao() throws Exception {
        conn = DBconnection.getConnection();
    }

    // Check if teacher_id exists in TeacherDetails table
    public boolean isTeacherIdValid(String teacherId) {
        String sql = "SELECT teacher_id FROM TeacherDetails WHERE teacher_id = ?";
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, teacherId);
            try (ResultSet rs = pst.executeQuery()) {
                return rs.next(); // true if exists, false if not
            }
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    // Returns teacher name by ID
public String getTeacherNameById(String teacherId) {
    String name = "";
    try {
        String sql = "SELECT name FROM TeacherDetails WHERE teacher_id = ?";
        PreparedStatement pst = conn.prepareStatement(sql);
        pst.setString(1, teacherId);
        ResultSet rs = pst.executeQuery();
        if(rs.next()) {
            name = rs.getString("name");
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return name;
}

}
