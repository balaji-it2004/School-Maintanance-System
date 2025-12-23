package Dao;

import Model.TeacherPermissionData;
import util.DBconnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TeacherPermissionDataDao {

    private Connection conn;

    public TeacherPermissionDataDao() {
        try {
            conn = DBconnection.getConnection();
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
    }

    // Insert new permission request
    public boolean insertRequest(TeacherPermissionData data) {
        String sql = "INSERT INTO teacher_permissions (teacher_email, title, description, status) VALUES (?, ?, ?, 'PENDING')";
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, data.getTeacherEmail());
            pst.setString(2, data.getTitle());
            pst.setString(3, data.getDescription());
            int rows = pst.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Get latest status by teacher email
    public String getStatusByEmail(String email) {
        String sql = "SELECT status FROM teacher_permissions WHERE teacher_email = ? ORDER BY request_date DESC LIMIT 1";
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, email);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                return rs.getString("status");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null; // no request found
    }

    // Fetch all requests for admin view
    public List<TeacherPermissionData> getAllRequests() {
        List<TeacherPermissionData> list = new ArrayList<>();
        String sql = "SELECT teacher_email, title, description, status FROM teacher_permissions ORDER BY request_date DESC";
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                TeacherPermissionData data = new TeacherPermissionData();
                data.setTeacherEmail(rs.getString("teacher_email"));
                data.setTitle(rs.getString("title"));
                data.setDescription(rs.getString("description"));
                data.setStatus(rs.getString("status"));
                list.add(data);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // Update status by teacher email and title (unique combination)
    public boolean updateStatus(String email, String title, String status) {
        String sql = "UPDATE teacher_permissions SET status = ? WHERE teacher_email = ? AND title = ?";
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, status);
            pst.setString(2, email);
            pst.setString(3, title);
            int rows = pst.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
