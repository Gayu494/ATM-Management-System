package com.gayu;
//import package
import java.sql.*;

public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/atm_db";
    private static final String USER = "root"; 
    private static final String PASSWORD = "MG75@gayu#"; 

    //Connection method 
    //creates connection with the database
    public static Connection getConnection() {
    	//conn variable of type Connection(interface)
        Connection conn = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // Load JDBC driver
            // DriverManager=built in helper
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            //actual connection object(conn)
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
        return conn;
    }
}
