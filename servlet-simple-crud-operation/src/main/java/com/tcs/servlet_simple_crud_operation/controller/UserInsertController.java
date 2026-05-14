package com.tcs.servlet_simple_crud_operation.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.LocalTime;

import com.tcs.servlet_simple_crud_operation.dao.UserDao;
import com.tcs.servlet_simple_crud_operation.dto.User;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.Servlet;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;

public class UserInsertController implements Servlet {

	@Override
	public void init(ServletConfig config) throws ServletException {
		System.out.println("this is init method");
		
	}

	@Override
	public ServletConfig getServletConfig() {
		// TODO Auto-generated method stub
		return null;
		
	}

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		UserDao dao=new UserDao();
		//  for html code
		res.setContentType("text/html");
		//
		
		System.out.println("service method");
		int id=Integer.parseInt(req.getParameter("userId"));
		String name=req.getParameter("userName");
		String email=req.getParameter("userEmail");
		LocalDate dob=LocalDate.parse(req.getParameter("userDob"));
		String gender=req.getParameter("gender");
		String password=req.getParameter("userPassword");	
//		System.out.println(id);
//		System.out.println(name);
//		System.out.println(email);
//		System.out.println(dob);
//		System.out.println(gender);
		
	    User user=new User(id,name,email,dob,gender,password);
	   User user2= dao.saveUserDao(user);
		
		// send response
		PrintWriter p=res.getWriter();
		if(user2!=null) {
		p.write("<html><body><h5 style='color:red'> current time="+LocalDate.now()+"</h5></body></html>");
		p.write("<html><body><h5 style='color:red'> current time="+LocalTime.now()+"</h5></body></html>");

		p.write("success");
		
		p.write("<html><body><h5 style='color:red'> success</h5></body></html>");
		
		// after submit re show registration form 
		RequestDispatcher dispatcher=req.getRequestDispatcher("login.jsp");
		
		//dispatcher.forward(req, res);     //its forward  the form to another page
		
		dispatcher.include(req, res);     // is display as it is, with response
		}
		else {
			p.write("<html><body><h5 style='color:red'> data-not-stored</h5></body></html>");
			RequestDispatcher dispatcher=req.getRequestDispatcher("register.jsp");
			dispatcher.include(req, res);
		}
	
	}

	@Override
	public String getServletInfo() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void destroy() {
		System.out.println("this is destroy method");
		
	}

}
