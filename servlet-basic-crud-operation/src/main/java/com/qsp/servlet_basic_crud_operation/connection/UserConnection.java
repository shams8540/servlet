package com.qsp.servlet_basic_crud_operation.connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import com.mysql.cj.jdbc.Driver;

public class UserConnection {

	public static Connection getUserConenction() {
		
		try {
			Driver driver = new Driver();
			DriverManager.registerDriver(driver);
			return DriverManager.getConnection("jdbc:mysql://localhost:3306/servlet", "root", "bablu@12345");
		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		}
	}
}
