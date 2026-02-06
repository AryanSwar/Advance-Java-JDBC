package com;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class UpdateData {
	public static void main(String[] args) {
		try {
			Class.forName("org.postgresql.Driver");
			String url = "jdbc:postgresql://localhost:5432/first";
			String username = "postgres";
			String password = "root";
			
			Connection con = DriverManager.getConnection(url,username,password);
			
			
			Statement st = con.createStatement();
			
			st.execute("update employee set designation = 'software developer' where eid = 1" );
			
			
			con.close();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}
