package com.wip.foodordermanagement.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBUtil {
	
	private static final String URL= "jdbc:mysql://localhost:3306/fooddb";
	private static final String USER = "root";
	private static final String PASSWORD = "rps@12345";
	
	public static Connection getConnection() throws Exception{
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		return DriverManager.getConnection(URL,USER,PASSWORD);
		
	}

}
