package com.jdbc;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.SQLException;

// import java.sql.DriverManager;
// import com.mysql.cj.jdbc.Driver;

public class ConnectionDemo {

    public static void main(String[] args) {

        // Old method (manual connection)
        // String url = "jdbc:mysql://localhost:3306/mmcoe";

        try {

            // Old method
            // DriverManager.registerDriver(new Driver());

            // Connection conn =
            // DriverManager.getConnection(
            //         url,"root","Gauri@2004");

            // New method using JdbcFactory
            Connection conn = JdbcFactory.getConnection();

            System.out.println("Connection successful");

            DatabaseMetaData meta = conn.getMetaData();

            System.out.println("DB name: "
                    + meta.getDatabaseProductName());

            System.out.println("DB version: "
                    + meta.getDatabaseProductVersion());

            System.out.println("Driver's name: "
                    + meta.getDriverName());

            System.out.println("Driver's version: "
                    + meta.getDriverVersion());

        }
        catch(SQLException e) {

            System.out.println("Connection Failed due to...");
            e.printStackTrace();
        }
    }
}