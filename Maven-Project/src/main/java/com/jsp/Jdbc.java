package com.jsp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class Jdbc {
	public static void main(String[] args) {
		//task 5 steps
		try {
			Class.forName("org.postgresql.Driver");
			String url = "jdbc:postgresql://localhost:5432/first";
			String user = "postgres";
			String password = "root";
			Connection connection =  DriverManager.getConnection(url,user,password);
			
			PreparedStatement statement =  connection.prepareStatement(password);
			
			statement.executeQuery("insert into first values(45,'g')");
			connection.close();
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
}
