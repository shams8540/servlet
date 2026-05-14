package com.tcs.servlet_practice_project.controller;

import java.io.IOException;

import com.tcs.servlet_practice_project.dao.UserDao;
import com.tcs.servlet_practice_project.dto.User;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.Servlet;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;


public class UserLoginController implements Servlet{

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
		
		String email=req.getParameter("userEmail");
	    String password=req.getParameter("userPassword");
		User user=dao.gerUserbyEmailDao(email);
		
		if(user!=null) {
			if(user.getPassword().equals(password)) {
				req.getRequestDispatcher("display.jsp").forward(req, res);
			}else {
				System.out.println("password is incorect");
				req.setAttribute("msg", "wrong password");
				req.getRequestDispatcher("login.jsp").forward(req, res);
			}
		}
		else {
			req.setAttribute("msg", "given email is incorrect");
			req.getRequestDispatcher("display.jsp");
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
