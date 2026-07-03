package com.jdbc;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class TransactionDemo {

    public static void main(String[] args) {

        String sql1 = "insert into emp values(104,'Avani','clerk',5000,20)";
        String sql2 = "update emp set salary=3000 where emp_id=101";
        String sql3 = "delete from emp where emp_id=105";

        Connection conn = null;

        try {

            conn = JdbcFactory.getConnection();

            // Disable auto commit
            conn.setAutoCommit(false);

            Statement st = conn.createStatement();

            // Add all queries to batch
            st.addBatch(sql1);
            st.addBatch(sql2);
            st.addBatch(sql3);

            // Execute all queries
            st.executeBatch();

            // Save changes permanently
            conn.commit();

            System.out.println("Transaction completed successfully");

        }
        catch(SQLException e) {

            System.out.println("Transaction failed");

            try {

                if(conn != null) {
                    conn.rollback();
                    System.out.println("Rollback completed");
                }

            }
            catch(SQLException e1) {
                e1.printStackTrace();
            }

            e.printStackTrace();
        }
    }
}