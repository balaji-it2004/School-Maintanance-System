/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author Balaji
 */

public class DBconnection {
 
    private static Connection con;
    
    public static Connection getConnection() throws ClassNotFoundException, SQLException
    {
        Class.forName("org.postgresql.Driver");
        
        
        con=DriverManager.getConnection("jdbc:postgresql://localhost:5432/SchoolManagementSystem","postgres","Balaji@20");
        return con;
    }
    
    
}
