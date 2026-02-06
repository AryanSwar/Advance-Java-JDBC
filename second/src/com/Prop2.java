package com;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class Prop2 {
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
			
			Connection connection = DriverManager.getConnection(url,user,password);
			
			System.out.println(driver);
			System.out.println(url);
			System.out.println(user);
			System.out.println(password);
			
			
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
