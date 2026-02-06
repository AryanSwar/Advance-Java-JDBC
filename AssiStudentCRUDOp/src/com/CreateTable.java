package com;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class CreateTable {
	public static void main(String[] args) {
		try {
			Class.forName("org.postgresql.Driver");
			String url = "jdbc:postgresql://localhost:5432/first";
			String username = "postgres";
			String password = "root";
			
			Connection con = DriverManager.getConnection(url,username,password);
			
			
			Statement st = con.createStatement();
			
			st.execute("create table student(sid numeric primary key, firstname char(20), lastname char(20), branch char(20), address varchar(50))");
			
			con.close();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}
