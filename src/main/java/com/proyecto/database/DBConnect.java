package com.proyecto.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnect {
    private static final String urlConnection = "jdbc:mysql://localhost:4000/Bancaite";
    private static final String user = "kittle";
    private static final String password = "1234567";

    public static Connection connect(){
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(urlConnection, user, password);
            return conn;
        } catch (SQLException e) {
            e.printStackTrace();
            return conn;
        }
    } 
}
