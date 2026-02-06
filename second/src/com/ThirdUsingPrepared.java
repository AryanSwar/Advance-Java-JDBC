package com;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Properties;

public class ThirdUsingPrepared {
	public static void main(String[] args) {
		try {
			Class.forName("org.postgresql.Driver");
			String url = "jdbc:postgresql://localhost:5432/first";
			String username = "postgres";
			String password = "root";
			
			Connection connection = DriverManager.getConnection(url,username,password);
			
//			FileInputStream f = new FileInputStream("src/com/app2.properties");
//			
//			Properties p = new Properties();
//			p.load(f);
//			String driver = p.getProperty("driver");
//			Class.forName(p.getProperty("driver"));
//			String url = p.getProperty("url");
//			String user = p.getProperty("user");
//			String password = p.getProperty("password");
//			
//			Connection connection = DriverManager.getConnection(url,user,password);
			
			
			PreparedStatement stmt = connection.prepareStatement("insert into first values(?,?)");
			int x = 25;
			
			for(int i=1;i<=5;i++) {
				stmt.setInt(1,x++);
				stmt.setString(2, "d");
				stmt.executeUpdate();
			}
			
			
			connection.close();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		} 
//			catch (FileNotFoundException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		} catch (IOException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
	}
}
