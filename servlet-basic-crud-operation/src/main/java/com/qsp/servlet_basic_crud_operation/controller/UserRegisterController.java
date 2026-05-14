package com.qsp.servlet_basic_crud_operation.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;

import com.qsp.servlet_basic_crud_operation.dao.UserDao;
import com.qsp.servlet_basic_crud_operation.dto.User;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.Servlet;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;

public class UserRegisterController implements Servlet{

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
		
		UserDao dao = new UserDao();
		
		res.setContentType("text/html");
		
		int id = Integer.parseInt(req.getParameter("userid"));
		String name = req.getParameter("username");
		String email = req.getParameter("useremail");
		LocalDate dob = LocalDate.parse(req.getParameter("userdob"));
		String gender = req.getParameter("gender");
		
		User user=new User(id, name, email, dob, gender);
		
		dao.saveUserDao(user);
		
		System.out.println(user);
		
		PrintWriter p=res.getWriter();
		
		p.write("HI What you want in response");
		
		p.write("<html><body><h3>Welcome To Servlet API</h3></body></html>");
		
		
		p.write("<html><body>");
		
		p.write("<h5 style='color:red;'> id = "+id+"</h5>");
		
		p.write("</body></html>");
		
		
		RequestDispatcher dispatcher=req.getRequestDispatcher("register.jsp");
		
		dispatcher.include(req, res);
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
