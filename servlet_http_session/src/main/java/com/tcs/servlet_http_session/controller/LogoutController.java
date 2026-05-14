package com.tcs.servlet_http_session.controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet(value="/logoutUser")
public class LogoutController extends HttpServlet{

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession httpSession=req.getSession();
		
	String email=(String)httpSession.getAttribute("userEmail");
		
		if(email!=null) {
			httpSession.invalidate();
			req.setAttribute("msg", "logout success");
			req.getRequestDispatcher("login.jsp").forward(req, resp);
		}
		else {
			req.setAttribute("msg", "first log in then ");
			req.getRequestDispatcher("login.jsp").forward(req, resp);
		}
	}
	
}
