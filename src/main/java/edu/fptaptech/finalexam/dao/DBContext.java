package edu.fptaptech.finalexam.dao;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBContext {
    private final String URL = "jdbc:mysql://localhost:3306/HeroGame";
    private final String USER = "root";
    private final String PASSWORD = "root";

    public Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
