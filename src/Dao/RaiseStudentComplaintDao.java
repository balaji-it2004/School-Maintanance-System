package Dao;

import Model.RaiseStudentComplaint;
import util.DBconnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RaiseStudentComplaintDao {

    private Connection conn;

    public RaiseStudentComplaintDao() {
        try {
            conn = DBconnection.getConnection();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Insert new complaint
    public boolean insertComplaint(RaiseStudentComplaint complaint) {
        String sql = "INSERT INTO student_complaints (complaint_id, student_standard, title, description, status) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, complaint.getComplaintId());
            pst.setString(2, complaint.getStudentStandard());
            pst.setString(3, complaint.getTitle());
            pst.setString(4, complaint.getDescription());
            pst.setString(5, complaint.getStatus());
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Fetch all complaints
    public List<RaiseStudentComplaint> getAllComplaints() {
        List<RaiseStudentComplaint> list = new ArrayList<>();
        String sql = "SELECT * FROM student_complaints ORDER BY request_date DESC";
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                RaiseStudentComplaint c = new RaiseStudentComplaint();
                c.setComplaintId(rs.getString("complaint_id"));
                c.setStudentStandard(rs.getString("student_standard"));
                c.setTitle(rs.getString("title"));
                c.setDescription(rs.getString("description"));
                c.setStatus(rs.getString("status"));
                list.add(c);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // Update complaint status
    public boolean updateStatus(String complaintId, String status) {
        String sql = "UPDATE student_complaints SET status = ? WHERE complaint_id = ?";
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, status);
            pst.setString(2, complaintId);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Delete complaint by ID
    public boolean deleteComplaint(String complaintId) {
        String sql = "DELETE FROM student_complaints WHERE complaint_id = ?";
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, complaintId);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Delete all complaints
    public boolean deleteAllComplaints() {
        String sql = "DELETE FROM student_complaints";
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // **New method to get status by complaint ID**
    public String getStatusByComplaintId(String complaintId) {
        String sql = "SELECT status FROM student_complaints WHERE complaint_id = ?";
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, complaintId);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                return rs.getString("status");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null; // complaint not found
    }
}
