package com.jdbc;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;

public class ResultDemo {
	public static void main(String[] args) {
		String sql="select * from emp";
		try {
			Connection conn=JdbcFactory.getConnection();
			Statement st=conn.createStatement();
			ResultSet rs=st.executeQuery(sql);
			
			ResultSetMetaData meta=rs.getMetaData();
			System.out.println(meta.getColumnCount());
			
			while(rs.next()) {
				for(int c=1;c<=meta.getColumnCount();c++) {
					System.out.println(rs.getString(c)+",");
					System.out.println();
				}
			}
			
			}
		catch(SQLException e) {
			e.printStackTrace();
		}
	}
}
