package com.jdbc;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;

public class CallableDemo {

    public static void main(String[] args) {

        try {

            Connection conn = JdbcFactory.getConnection();

            CallableStatement st =
                    conn.prepareCall("{?=call get_name(?)}");

            st.registerOutParameter(1, Types.VARCHAR);

            st.setInt(2, 101);

            st.execute();

            System.out.println("Name: "
                    + st.getString(1));

        }
        catch(SQLException e) {
            e.printStackTrace();
        }
    }
}