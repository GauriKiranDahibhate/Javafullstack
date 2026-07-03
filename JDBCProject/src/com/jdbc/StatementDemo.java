package com.jdbc;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.SQLException;

public class StatementDemo {

    public static void main(String[] args) {

        String sql = "insert into emp values(105,'gauri','manager',2000,10)";

        try {
            Connection conn = JdbcFactory.getConnection();

            Statement st = conn.createStatement();

            st.executeUpdate(sql);

            System.out.println("Record inserted Successfully");
        }
        catch(SQLException e) {
            e.printStackTrace();
        }
    }
}