package com.jsp;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

public class Second {

	public static void main(String[] args) {
		try {
			FileInputStream f = new FileInputStream("src/com/app2.properties");
			
			Properties p = new Properties();
			p.load(f);
			String driver = p.getProperty("driver");
			Class.forName(driver);
			String url = p.getProperty("url");
			String user = p.getProperty("user");
			String password = p.getProperty("password");
			
			Connection connection = DriverManager.getConnection(url,user,password);
			
			Statement statement = connection.createStatement();
			
			statement.addBatch("insert into first values(36,'b')");
			statement.addBatch("insert into first values(37,'b')");
			statement.addBatch("insert into first values(38,'b')");
			statement.addBatch("insert into first values(39,'b')");
			statement.addBatch("insert into first values(40,'b')");
			statement.addBatch("insert into first values(41,'b')");
			
			statement.executeBatch();
			System.out.println("data is inserted into batch in the db");
			connection.close();
			
		} catch (FileNotFoundException e) {
		
			e.printStackTrace();
		} catch (IOException e) {
			
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			
			e.printStackTrace();
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
	}

}
