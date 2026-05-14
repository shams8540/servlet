package com.tcs.servlet_simple_crud_operation.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.tcs.servlet_simple_crud_operation.dto.User;
import com.mysql.cj.protocol.Resultset;
import com.tcs.servlet_simple_crud_operation.connection.UserConnection;

public class UserDao {
	 
      Connection connection=UserConnection.getUserConnection();
      final String INSERTUSERQUERY="INSERT INTO USER(id,name,email,dob,gender,password) values(?,?,?,?,?,?)";
      final String USEREMAILQUERY="SELECT * FROM USER WHERE EMAIL=?";
      final String displayAllUserQuery="select * from User";
      final String DELETEUSERQUERY="delete from user where id=?";
      final String displayUserByIdQuery="select * from user where id=?";
      final String updateUserQuery="update user set name=?,email=?,dob=?,gender=?,password=? where id=?";
      
	//1
	public User saveUserDao(User user) {
		try {
		PreparedStatement ps=connection.prepareStatement(INSERTUSERQUERY);
		ps.setInt(1, user.getId());
		ps.setString(2, user.getName());
		ps.setString(3, user.getEmail());
		ps.setObject(4, user.getDob());
		ps.setString(5, user.getGender());
		ps.setString(6, user.getPassword());
		int a=ps.executeUpdate();
		String msg=a!=0?"data stored":"please check your code";
		System.out.println(msg);
		return user;
		
		}catch(SQLException e) {
			e.printStackTrace();
			return null;
		}
	}
   
	
	//2 for login page  login controller
	public User getUserByUserEmailDao(String userEmail) {
		try {
			PreparedStatement ps=connection.prepareStatement(USEREMAILQUERY);
			ps.setString(1, userEmail);
			ResultSet set=ps.executeQuery();
			if(set.next()) {
				String email=set.getString("emial");
				String password=set.getString("password");
				return new User(email, password);
				}
			else {
				return null;
			}
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	//3  displlay
     public List<User> getAllUserDao() {
    	 try {
    			PreparedStatement ps=connection.prepareStatement(displayAllUserQuery);
    			
    			ResultSet resultSet=ps.executeQuery();
    			
    			List<User> users=new ArrayList<User>();
    			while(resultSet.next()) {
    				int id=resultSet.getInt("id");
    				String name=resultSet.getString("name");
    				String email=resultSet.getString("email");
    				LocalDate dob= resultSet.getDate("dob").toLocalDate();
    				String gender=resultSet.getString("gender");
    				
    				User user=new User(id, name, email, dob, gender);
    				users.add(user);
    			}
    				return users;	
    			
    			}catch(SQLException e) {
    				e.printStackTrace();
    				return null;
    			}
     }

    
     //4     delete by id
     public int deleteUserByIdDao(int userId) {
    	 try {
				PreparedStatement ps = connection.prepareStatement(DELETEUSERQUERY);
				ps.setInt(1, userId);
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
     
     //5==========edit data 
    public User getUserByIdDao(int userId) {
    	try {
			PreparedStatement ps=connection.prepareStatement(displayUserByIdQuery);
			ps.setInt(1,userId);
			ResultSet resultSet=ps.executeQuery();
			
			if(resultSet.next()) {
				int id=resultSet.getInt("id");
				String name=resultSet.getString("name");
				String email=resultSet.getString("email");
				LocalDate dob=resultSet.getDate("dob").toLocalDate();
				String gender=resultSet.getString("gender");
				String password=resultSet.getString("password");

				User user=new User(id, name, email, dob, gender, password);
				return user;
			}
			else {
				return null;
			}
					
			
			}catch(SQLException e) {
				e.printStackTrace();
				return null;
			}
    	
     }
    
    
    //6 update
    public User updateUserDao(User user) {
    	try {
			PreparedStatement ps=connection.prepareStatement(updateUserQuery);
			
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
			
			
			}catch(SQLException e) {
				e.printStackTrace();
				return null;
			}
    	
    }
}
