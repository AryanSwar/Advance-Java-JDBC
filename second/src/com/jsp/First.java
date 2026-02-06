package com.jsp;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

public class First {
	public static void main(String[] args) {
		try {
			FileInputStream f = new FileInputStream("src/com/app2.properties");
			
			Properties p = new Properties();
			p.load(f);
			String driver = p.getProperty("driver");
			Class.forName(p.getProperty("driver"));
			String url = p.getProperty("url");
			String user = p.getProperty("user");
			String password = p.getProperty("password");
			
			Connection connection =  DriverManager.getConnection(url,user,password);
			
			Statement statement = connection.createStatement();
			
			statement.addBatch("insert into first values(30,'z')");
			statement.addBatch("insert into first values(31,'z')");
			statement.addBatch("insert into first values(32,'z')");
			statement.addBatch("insert into first values(33,'z')");
			statement.addBatch("insert into first values(34,'z')");
			statement.addBatch("insert into first values(35,'z')");
			
			statement.executeBatch();
			
			System.out.println("done");
			
			connection.close();
			
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
