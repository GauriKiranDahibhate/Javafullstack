package com.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class PrepareDemo {

    public static void main(String[] args) {

        String sql = "insert into emp values(?,?,?,?,?)";

        try {

            Connection conn = JdbcFactory.getConnection();

            PreparedStatement st =
                    conn.prepareStatement(sql);

            st.setInt(1, Integer.parseInt(args[0]));
            st.setString(2, args[1]);
            st.setString(3, args[2]);
            st.setInt(4, Integer.parseInt(args[3]));
            st.setInt(5, Integer.parseInt(args[4]));

            st.executeUpdate();

            System.out.println("Record inserted successfully");

        }
        catch(SQLException e) {
            e.printStackTrace();
        }

    }
}