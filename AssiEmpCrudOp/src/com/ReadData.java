package com;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ReadData {
	public static void main(String[] args) {
		try {
			Class.forName("org.postgresql.Driver");
			String url = "jdbc:postgresql://localhost:5432/first";
			String username = "postgres";
			String password = "root";
			
			Connection con = DriverManager.getConnection(url,username,password);
			
			
			Statement st = con.createStatement();
			
			ResultSet resultset = st.executeQuery("select * from employee");
			
			while(resultset.next()) {
				System.out.println(resultset.getInt(1)+" ");
				System.out.println(resultset.getString(2)+" ");
				System.out.println(resultset.getString(3)+" ");
				System.out.println(resultset.getString(4)+" ");
				System.out.println(resultset.getString(5)+" ");
			}
			
			con.close();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}
