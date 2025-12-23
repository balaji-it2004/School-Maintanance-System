package Dao;

import Model.RemoveStudent;
import util.DBconnection;

import java.sql.*;

public class RemoveStudentDao {

    // 🔍 Get student by ID or Name + Standard + Section
    public RemoveStudent getStudent(String idOrName, String standard, String section) {
        String query = "SELECT * FROM StudentDetails WHERE (StudentID=? OR StudentName=?) AND CurrentStandard=? AND CurrentSection=?";

        try (Connection conn = DBconnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(query)) {

            pst.setString(1, idOrName);
            pst.setString(2, idOrName);
            pst.setString(3, standard);
            pst.setString(4, section);

            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                return new RemoveStudent(
                        rs.getString("StudentID"),
                        rs.getString("StudentName"),
                        rs.getString("CurrentStandard"),
                        rs.getString("CurrentSection")
                );
            }

        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return null;
    }

    // ❌ Delete student by ID or Name + Standard + Section
    public boolean deleteStudent(String idOrName, String standard, String section) {
        String query = "DELETE FROM StudentDetails WHERE (StudentID=? OR StudentName=?) AND CurrentStandard=? AND CurrentSection=?";

        try (Connection conn = DBconnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(query)) {

            pst.setString(1, idOrName);
            pst.setString(2, idOrName);
            pst.setString(3, standard);
            pst.setString(4, section);

            int rows = pst.executeUpdate();
            return rows > 0;

        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }
}
