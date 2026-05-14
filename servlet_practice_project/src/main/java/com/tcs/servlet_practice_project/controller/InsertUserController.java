package com.tcs.servlet_practice_project.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.LocalTime;

import com.tcs.servlet_practice_project.dao.UserDao;
import com.tcs.servlet_practice_project.dto.User;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.Servlet;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;

public class InsertUserController implements Servlet {

	@Override
	public void init(ServletConfig config) throws ServletException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public ServletConfig getServletConfig() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		UserDao dao=new UserDao();
		res.setContentType("text/html");
		
	
	
      int id=Integer.parseInt(req.getParameter("userId"));
      String name=req.getParameter("userName");
        String email=req.getParameter("userEmail");
     LocalDate dob=LocalDate.parse(req.getParameter("userDob"));
	String gender=req.getParameter("gender");
	String password=req.getParameter("userPassword");
	
//	System.out.println(id);
//	System.out.println(name);
//	System.out.println(email);
//	System.out.println(password);
//	System.out.println(dob);
//	System.out.println(gender);
	
	User user=new User(id, name, email, password, dob, gender);
	
	User user2=dao.saveUserDao(user);
	
	PrintWriter p=res.getWriter();
	if(user2!=null) {
		p.write("this is service method");
		p.write("successfully");
		p.write("<html><body><h5 style='color:red'> success</h5></body></html>");
		p.write("<html><body><h5 style='color:red'>"+LocalDate.now()+"</h5></body></html>");
		p.write("<html><body><h5 style='color:red'> "+LocalTime.now()+"</h5></body></html>");

	RequestDispatcher rd=	req.getRequestDispatcher("register.jsp");
	rd.include(req, res);
	
	}
	else {
		
		p.write("this is else");
		p.write("<html><body><h5 style='color:red'> data not sturedr</h5></body></html>");
		
	RequestDispatcher rd=	req.getRequestDispatcher("register.jsp");
	rd.include(req, res);
	
	}
			
	}

	@Override
	public String getServletInfo() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void destroy() {
		// TODO Auto-generated method stub
		
	}

}
