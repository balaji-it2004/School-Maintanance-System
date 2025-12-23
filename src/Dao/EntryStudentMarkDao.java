package Dao;

import Model.EntryStudentMarks;
import util.DBconnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EntryStudentMarkDao {

    private final Connection conn;

    public EntryStudentMarkDao() throws ClassNotFoundException, SQLException {
        conn = DBconnection.getConnection();
    }

    // Load students from StudentDetails (for marks entry)
    public List<EntryStudentMarks> getStudents(String standard, String section) throws SQLException {
        List<EntryStudentMarks> list = new ArrayList<>();
        String sql = "SELECT StudentID, StudentName FROM StudentDetails WHERE CurrentStandard = ? AND CurrentSection = ?";
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, standard);
            pst.setString(2, section);
            try (ResultSet rs = pst.executeQuery()) {
                while (rs.next()) {
                    EntryStudentMarks s = new EntryStudentMarks();
                    s.setStudentId(rs.getString("StudentID"));
                    s.setStudentName(rs.getString("StudentName"));
                    // marks default to 0 by model constructor
                    list.add(s);
                }
            }
        }
        return list;
    }

    // Save (insert or update) marks into appropriate table
    public void saveMarks(EntryStudentMarks s, String standard, String section, String examType, String examMonth, String group) throws SQLException {
        String table = getTableName(standard, group);

        // Check if record exists for student+exam+month
        String checkSql = "SELECT 1 FROM " + table + " WHERE student_id = ? AND exam_type = ? AND exam_month = ?";
        try (PreparedStatement check = conn.prepareStatement(checkSql)) {
            check.setString(1, s.getStudentId());
            check.setString(2, examType);
            check.setString(3, examMonth);
            try (ResultSet rs = check.executeQuery()) {
                if (rs.next()) {
                    // update
                    String updateSql = buildUpdateSql(table);
                    try (PreparedStatement upd = conn.prepareStatement(updateSql)) {
                        setAllParams(upd, s, standard, section, examType, examMonth);
                        upd.executeUpdate();
                    }
                } else {
                    // insert
                    String insertSql = buildInsertSql(table);
                    try (PreparedStatement ins = conn.prepareStatement(insertSql)) {
                        setAllParams(ins, s, standard, section, examType, examMonth);
                        ins.executeUpdate();
                    }
                }
            }
        }
    }

    private String getTableName(String standard, String group){
        if(standard != null && standard.matches("1|2|3|4|5|6|7|8|9|10")) return "student_marks_1_10";
        if("CS".equalsIgnoreCase(group)) return "student_marks_cs";
        return "student_marks_bio";
    }

    // Build INSERT SQL with columns that exist in all tables (we included tamil & english in all)
    private String buildInsertSql(String table){
        return "INSERT INTO " + table + " (student_id, student_name, standard, section, exam_type, exam_month, " +
                "tamil, english, maths, science, social, physics, chemistry, computer_science, biology, total_marks, grade, result_status) " +
                "VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
    }

    // Build UPDATE SQL (set subject columns + total/grade/result)
    private String buildUpdateSql(String table){
        return "UPDATE " + table + " SET student_name=?, standard=?, section=?, " +
                "tamil=?, english=?, maths=?, science=?, social=?, physics=?, chemistry=?, computer_science=?, biology=?, total_marks=?, grade=?, result_status=? " +
                "WHERE student_id=? AND exam_type=? AND exam_month=?";
    }

    // Set parameters for either insert or update (we use same order for simplicity)
    private void setAllParams(PreparedStatement ps, EntryStudentMarks s, String standard, String section, String examType, String examMonth) throws SQLException {
        // For INSERT: indexes 1..18 are used in buildInsertSql
        // For UPDATE: our buildUpdateSql expects different order -> we supply values in UPDATE order by checking ps.getParameterMetaData length
        String sql = ps.toString().toUpperCase();
        // Determine which statement by number of parameters:
        ParameterMetaData pmd = ps.getParameterMetaData();
        int paramCount = pmd.getParameterCount();

        if (paramCount == 18) {
            // INSERT order: 1..18 = student_id, student_name, standard, section, exam_type, exam_month, tamil, english, maths, science, social, physics, chemistry, computer_science, biology, total_marks, grade, result_status
            ps.setString(1, s.getStudentId());
            ps.setString(2, s.getStudentName());
            ps.setString(3, standard);
            ps.setString(4, section);
            ps.setString(5, examType);
            ps.setString(6, examMonth);
            ps.setInt(7, s.getTamil());
            ps.setInt(8, s.getEnglish());
            ps.setInt(9, s.getMaths());
            ps.setInt(10, s.getScience());
            ps.setInt(11, s.getSocial());
            ps.setInt(12, s.getPhysics());
            ps.setInt(13, s.getChemistry());
            ps.setInt(14, s.getComputerScience());
            ps.setInt(15, s.getBiology());
            ps.setInt(16, s.getTotalMarks());
            ps.setString(17, s.getGrade());
            ps.setString(18, s.getResultStatus());
        } else {
            // UPDATE parameter order according to buildUpdateSql:
            // 1 student_name, 2 standard, 3 section,
            // 4 tamil,5 english,6 maths,7 science,8 social,9 physics,10 chemistry,11 computer_science,12 biology,13 total_marks,14 grade,15 result_status,
            // 16 student_id,17 exam_type,18 exam_month
            ps.setString(1, s.getStudentName());
            ps.setString(2, standard);
            ps.setString(3, section);
            ps.setInt(4, s.getTamil());
            ps.setInt(5, s.getEnglish());
            ps.setInt(6, s.getMaths());
            ps.setInt(7, s.getScience());
            ps.setInt(8, s.getSocial());
            ps.setInt(9, s.getPhysics());
            ps.setInt(10, s.getChemistry());
            ps.setInt(11, s.getComputerScience());
            ps.setInt(12, s.getBiology());
            ps.setInt(13, s.getTotalMarks());
            ps.setString(14, s.getGrade());
            ps.setString(15, s.getResultStatus());
            ps.setString(16, s.getStudentId());
            ps.setString(17, examType);
            ps.setString(18, examMonth);
        }
    }
}

