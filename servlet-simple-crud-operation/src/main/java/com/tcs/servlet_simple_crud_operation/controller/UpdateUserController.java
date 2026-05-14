package com.tcs.servlet_simple_crud_operation.controller;

import java.io.IOException;
import java.time.LocalDate;

import com.tcs.servlet_simple_crud_operation.dao.UserDao;
import com.tcs.servlet_simple_crud_operation.dto.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet(value="/userUpdate")
public class UpdateUserController  extends HttpServlet{

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		UserDao dao=new UserDao();
		//  for html code
		resp.setContentType("text/html");
		//
		
	
		int id=Integer.parseInt(req.getParameter("userId"));
		String name=req.getParameter("userName");
		String email=req.getParameter("userEmail");
		LocalDate dob=LocalDate.parse(req.getParameter("userDob"));
		String gender=req.getParameter("gender");
		String password=req.getParameter("userPassword");	

	    User user=new User(id,name,email,dob,gender,password);
	   User user2= dao.updateUserDao(user);
	   
	   req.getRequestDispatcher("display.jsp").forward(req, resp);
	}
}
