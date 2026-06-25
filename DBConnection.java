package com.agrochain.database;
import java.sql.*;
public class  DBConnection {

    private static final String URL =
            "jdbc:mysql://localhost:3306/agrochain";

    private static final String USER = "root";

    private static final String PASSWORD = "root";

    public static Connection getConnection() {

        Connection connection = null;

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            connection = DriverManager.getConnection(
                    URL,
                    USER,
                    PASSWORD
            );

            System.out.println("Database Connected Successfully!");

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }

        return connection;
    }
}