package com;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Update12 {
	public static void main(String[] args) {
		try {
			Class.forName("org.postgresql.Driver");
			String url = "jdbc:postgresql://localhost:5432/first";
			String username = "postgres";
			String password = "root";
			
			Connection connection =  DriverManager.getConnection(url,username,password);
			
			Statement statement =  connection.createStatement();
			
			statement.execute("update students set name = 'anshu' where id = 012");
			connection.close();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}catch (SQLException e) {
			// TODO: handle exception
		}
	}
}
