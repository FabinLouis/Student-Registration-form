package com.StudentListForm;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBCon  {
	
	public static Connection getConnection() {
		
		Connection conn=null;
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/studentlistform", "root", "");
			
			
			
			
		} catch (Exception e) {
		e.printStackTrace();
		System.out.println("connection failed!!!!!!!!!");
		}
		return conn;
		
	}

}
