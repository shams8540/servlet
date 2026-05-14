package com.tcs.servlet_simple_crud_operation.controller;

import java.io.IOException;

import com.tcs.servlet_simple_crud_operation.dao.UserDao;
import com.tcs.servlet_simple_crud_operation.dto.User;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.Servlet;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;

public class UserLoginController implements Servlet {

	
	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		UserDao dao=new UserDao();
		String email=req.getParameter("userEmail");
		String password=req.getParameter("password");
		
		User user=dao.getUserByUserEmailDao(email);
		
		if(user!=null) {
			if(user.getPassword().equals(password)) {
				req.getRequestDispatcher("display.jsp").forward(req, res);
			}else {
				req.setAttribute("msg", "given password is incorrect");
				req.getRequestDispatcher("login.jsp").forward(req, res);
			}
		}
		else {
			req.setAttribute("msg", "given email is incorrect");
			req.getRequestDispatcher("login.jsp").forward(req, res);
	
		}
		
	}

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
	public String getServletInfo() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void destroy() {
		// TODO Auto-generated method stub
		
	}

	
	

}
