package com.jspider.servlet_simple_crud_opeation_project.connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class StudentConnection {

	 
	 public static Connection getStudentConnection() {
		 
		 
		 try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			return DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc-e3", "root", "root");	
		} catch (ClassNotFoundException | SQLException e) {
			
			e.printStackTrace();
			return null;
		}
	 }
}
