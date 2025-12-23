package dao;

import Model.AddTeacherData;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import util.DBconnection;
public class AddTeacher {

    // Assume your DB connection class is imported and has a static getConnection() method
    // Example: import db.DbConnection;  then Connection conn = DbConnection.getConnection();

    public boolean insertTeacher(AddTeacherData teacher) throws ClassNotFoundException {
        String insertQuery = "INSERT INTO TeacherDetails  (teacher_id, name, degree, experience_years, birth_date, email,joining_date, standard_class, address) VALUES (?, ?, ?, ?, ?, ?, ?, ?,?)";
        try (Connection conn = DBconnection.getConnection();  
             PreparedStatement pst = conn.prepareStatement(insertQuery)) 
        {

            pst.setString(1, teacher.getTeacherId());
            pst.setString(2, teacher.getName());
            pst.setString(3, teacher.getDegree());
            pst.setString(4, teacher.getExperienceYears());
            pst.setString(5, teacher.getBirthDate());
            pst.setString(6, teacher.getEmail());
            pst.setString(7, teacher.getJoinDate());
            pst.setString(8, teacher.getStandardClass());
            pst.setString(9, teacher.getAddress());

            int rowsInserted = pst.executeUpdate();
            return rowsInserted > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
