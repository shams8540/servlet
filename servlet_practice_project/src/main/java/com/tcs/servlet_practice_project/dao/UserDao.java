package com.tcs.servlet_practice_project.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.tcs.servlet_practice_project.connection.UserConnection;
import com.tcs.servlet_practice_project.dto.User;

public class UserDao {
     final String insertQuery="insert into practice(id,name,email,password,dob,gender)values(?,?,?,?,?,?)";
	final String getByEmailQuery="select * from practice where email=?";
	final String displayAllQuery="select * from practice";
	final String deleteQuery="delete from practice where id=?";
	final String displayQueryById="select * from practice where id=?";
	final String updateQuery="update practice set name=?,email=?,password=?,dob=?,gender=? where id=?";
	Connection con=UserConnection.getUserConnection();
	
	
	// user insert
	public  User saveUserDao(User user) {
		try {
			PreparedStatement ps=con.prepareStatement(insertQuery);
			ps.setInt(1, user.getId());
			ps.setString(2, user.getName());
			ps.setNString(3, user.getEmail());
			ps.setNString(4, user.getPassword());
			ps.setObject(5, user.getDob());
			ps.setNString(6, user.getGender());
			
		int a=	ps.executeUpdate();
		System.out.println(insertQuery);
		System.out.println("no of row " + a + " is effected");
			String message=a!=0 ?"dato inserted":"data not inserted";
			System.out.println(message);
			return user;
		} catch (SQLException e) {
			
			e.printStackTrace();
			return null;
		}
	}
	
	
	
	//2 user login dao
	public User gerUserbyEmailDao(String userEmail) {
		try {
			PreparedStatement ps=con.prepareStatement(getByEmailQuery);
			ps.setString(1, userEmail);
			ResultSet rs=ps.executeQuery();
			if(rs.next()) {
				String email=rs.getString("email");
				String password=rs.getString("password");
				
				User user=new User(email,password);
				System.out.println(user);
				return user;
			}
			else {
				System.out.println("wront email");
				return null;
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return null;
		}
		
	}
	
	//3 get all data to diaplay from database
	
	public  List<User> getAllUserDao() {
		
		try {
			PreparedStatement ps=con.prepareStatement(displayAllQuery);
			ResultSet rs=ps.executeQuery();
			
			List<User> users=new ArrayList<User>();
			while(rs.next()) {
			int id=rs.getInt("id");
			String name=rs.getString("name");
			String email=rs.getString("email");
		    LocalDate dob=rs.getDate("dob").toLocalDate();
		    String gender=rs.getString("gender");
		    
		    User user=new User(id, name, email, dob, gender);
			
		    users.add(user);
			}
		    return users;
		    
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return null;
		}
	}
	
	//4//delete user
	public int deleteUserByIdDao(int userId) {
		
		try {
			PreparedStatement ps=con.prepareStatement(deleteQuery);
			ps.setInt(1, userId);
			int a=ps.executeUpdate();
			if(a!=0) {
				return a;
			}
			else
				return a;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return 0;
		}
	}
	
	////5/// display user by id
	
	public User getUserByIdDao(int userId) {
		try {
			PreparedStatement ps=con.prepareStatement(displayQueryById);
			ps.setInt(1, userId);
			ResultSet rs=ps.executeQuery();
			if(rs.next()) {
				int id=rs.getInt("id");
				String name=rs.getString("name");
				String email=rs.getString("email");
				String password=rs.getString("password");
				String gender=rs.getString("gender");
				LocalDate dob=rs.getDate("dob").toLocalDate();
				
				User user=new User(id, name, email,password, dob, gender);
				return user;
			}else
				return null;
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return null;
		}
	}
	
	
	//6/////update user dao
	public User updateUserDao(User user) {
		try {
			PreparedStatement ps=con.prepareStatement(updateQuery);
			
			ps.setInt(6, user.getId());
			ps.setString(1, user.getName());
			ps.setString(2, user.getEmail());
			ps.setObject(3, user.getDob());
			ps.setString(4, user.getGender());
			ps.setString(5, user.getPassword());
			int a=ps.executeUpdate();
			String msg=a!=0?"data updated":"please check your code";
			System.out.println(msg);
			return user;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return null;
		}
	}
}


