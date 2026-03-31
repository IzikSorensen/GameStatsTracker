package model;

import java.sql.*;

public class DBConnection {

    // ===== Capability 2: Integrate with a Database =====
    public static Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/gametracker",
            "root",
            "password"
        );
    }
}