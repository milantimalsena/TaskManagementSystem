package com.example.profilemanagementsystem.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnection {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/testdb ";
    private static final String DB_USER = "root";
    private static String DB_PASSWORD = "1234";

    public  static Connection getConnrcton() throws SQLException {
        return DriverManager.getConnection(DB_URL, DB_USER,DB_PASSWORD);
    }

}