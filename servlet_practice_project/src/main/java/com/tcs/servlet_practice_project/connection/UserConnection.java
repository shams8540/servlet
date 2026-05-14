package com.tcs.servlet_practice_project.connection;

import java.sql.Connection;
import java.sql.DriverManager;

import com.mysql.cj.jdbc.Driver;

public class UserConnection {

	 public static Connection getUserConnection() {
		 try {
			 Class.forName("com.mysql.cj.jdbc.Driver.class");
//				Driver driver=new Driver();
//				DriverManager.deregisterDriver(driver);
			return	DriverManager.getConnection("jdbc:mysql://localhost:3306/servlet","root","bablu@12345");
				}
				catch(Exception e) {
					e.printStackTrace();
					return null;
				}
	 }
}
