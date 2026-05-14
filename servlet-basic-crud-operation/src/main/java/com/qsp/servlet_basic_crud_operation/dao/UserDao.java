package com.qsp.servlet_basic_crud_operation.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.qsp.servlet_basic_crud_operation.connection.UserConnection;
import com.qsp.servlet_basic_crud_operation.dto.User;

public class UserDao {

	Connection connection = UserConnection.getUserConenction();

	final private String insertUserQuery = "insert into user(id,name,email,gender,dob) values(?,?,?,?,?)";

	final private String displayUserQuery = "Select * from user";
	final private String DELETEUSERQUERY = "delete from user where id=?";
	final private String DISPLAYUSERBYIDQUERY = "Select * from user where id=?";
	final private String UPDATEUSERBYIDQUERY = "update user set name=?,email=?,gender=?,dob=? where id=?";
	
	
	public User saveUserDao(User user) {

		try {
			PreparedStatement ps = connection.prepareStatement(insertUserQuery);
			ps.setInt(1, user.getId());
			ps.setString(2, user.getName());
			ps.setString(3, user.getEmail());
			ps.setString(4, user.getGender());
			ps.setObject(5, user.getDob());
			int a = ps.executeUpdate();
			System.out.println(insertUserQuery);
			System.out.println("no of row " + a + " is effected");
			return user;
		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		}
	}

	public List<User> getAllUserDao() {
		try {
			PreparedStatement ps = connection.prepareStatement(displayUserQuery);
			ResultSet set=ps.executeQuery();
			List<User> users = new ArrayList<User>();
			while(set.next()) {  
				users.add(new User(set.getInt("id"),
						set.getString("name"),
						set.getString("email"),
						set.getDate("dob").toLocalDate(), 
						set.getString("gender")));
			}
			return users;
		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		}
	}
	
	public int deleteUserDao(int id) {

			try {
				PreparedStatement ps = connection.prepareStatement(DELETEUSERQUERY);
				ps.setInt(1, id);
				int a = ps.executeUpdate();
				if(a!=0) {
					return a;
				}else {
					return a;
				}
			} catch (SQLException e) {
				e.printStackTrace();
				return 0;
			}
	}
	
	public User getUserByIdDao(int userId) {
		try {
			PreparedStatement ps = connection.prepareStatement(DISPLAYUSERBYIDQUERY);
			ps.setInt(1, userId);
			ResultSet set=ps.executeQuery();
			if(set.next()) {  
				return new User(set.getInt("id"),
						set.getString("name"),
						set.getString("email"),
						set.getDate("dob").toLocalDate(), 
						set.getString("gender"));
			}else {
				return null;
			}
		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		}
	}
	
	public int updateUserDetailsByUserIdDao(User user) {
		try {
			PreparedStatement ps = connection.prepareStatement(UPDATEUSERBYIDQUERY);
			ps.setString(1, user.getName());
			ps.setString(2, user.getEmail());
			ps.setString(3, user.getGender());
			ps.setObject(4, user.getDob());
			ps.setInt(5, user.getId());
			
			return ps.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
			return 0;
		}
	}
}
