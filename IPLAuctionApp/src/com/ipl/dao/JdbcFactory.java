package com.ipl.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class JdbcFactory {

    public static Connection getConnection()
            throws SQLException {

        String url =
                "jdbc:mysql://localhost:3306/ipl";

        String user = "root";

        String pass = "Gauri@2004";

        Connection conn =
                DriverManager.getConnection(
                        url,
                        user,
                        pass);

        return conn;
    }
}