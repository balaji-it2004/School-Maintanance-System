package Dao;

import Model.ViewStudentMarks;
import util.DBconnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ViewStudentMarkDao {

    private Connection conn;

    public ViewStudentMarkDao() throws ClassNotFoundException, SQLException {
        conn = DBconnection.getConnection();
    }

    // Fetch students with marks
    public List<ViewStudentMarks> getStudentsMarks(String standard, String section, String group, String examName, String examMonth) throws SQLException {
        List<ViewStudentMarks> list = new ArrayList<>();
        String tableName = "";

        // Determine table name based on standard
        if (standard.matches("[1-9]|10")) tableName = "student_marks_1_10";
        else if ("CS".equalsIgnoreCase(group)) tableName = "student_marks_cs";
        else tableName = "student_marks_bio";

        // <-- Only change is here: exam_name -> exam_type
        String sql = "SELECT * FROM " + tableName + " WHERE standard=? AND section=? AND exam_type=? AND exam_month=? ORDER BY student_id";
        PreparedStatement pst = conn.prepareStatement(sql);
        pst.setString(1, standard);
        pst.setString(2, section);
        pst.setString(3, examName); // UI variable still called examName
        pst.setString(4, examMonth);

        ResultSet rs = pst.executeQuery();
        while (rs.next()) {
            ViewStudentMarks s = new ViewStudentMarks();
            s.studentIdProperty().set(rs.getString("student_id"));
            s.studentNameProperty().set(rs.getString("student_name"));
            s.groupProperty().set(group);

            // Set only relevant subjects
            if (standard.matches("[1-9]|10")) {
                s.tamilProperty().set(rs.getInt("tamil"));
                s.englishProperty().set(rs.getInt("english"));
                s.mathsProperty().set(rs.getInt("maths"));
                s.scienceProperty().set(rs.getInt("science"));
                s.socialProperty().set(rs.getInt("social"));
            } else if (standard.matches("11|12")) {
                s.tamilProperty().set(rs.getInt("tamil"));
                s.englishProperty().set(rs.getInt("english"));
                s.mathsProperty().set(rs.getInt("maths"));
                s.physicsProperty().set(rs.getInt("physics"));
                s.chemistryProperty().set(rs.getInt("chemistry"));
                if ("CS".equalsIgnoreCase(group)) {
                    s.computerScienceProperty().set(rs.getInt("computer_science"));
                } else {
                    s.biologyProperty().set(rs.getInt("biology"));
                }
            }

            // Calculate total, grade, result
            s.calculateResult(standard, group);
            list.add(s);
        }

        rs.close();
        pst.close();
        return list;
    }
}
