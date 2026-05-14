package com.tcs.servlet_http_session.controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet(value="/loginUser")
public class LoginUserController extends HttpServlet{
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		//session is created
		HttpSession httpSession=req.getSession();
		
		String email=req.getParameter("email");
		String password=req.getParameter("password");
		
		if(email.equalsIgnoreCase("anas@gmail.com")) {
			
			if(password.equals("123")) {
				httpSession.setAttribute("userEmail", email);
				//for session logout in second
				httpSession.setMaxInactiveInterval(10);
				req.getRequestDispatcher("home.jsp").forward(req, resp);
				
			}else {
				req.setAttribute("msg", "password is wromg");
				req.getRequestDispatcher("login.jsp").forward(req, resp);
			}
		}else {
			req.setAttribute("msg", "email is wromg");
			req.getRequestDispatcher("login.jsp").forward(req, resp);
		}
	}

}
