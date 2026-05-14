package com.tcs.servlet_practice_project.controller;

import java.io.IOException;

import com.tcs.servlet_practice_project.dao.UserDao;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(value="/delete")
public class UserDeleteController extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		UserDao dao=new UserDao();
		int id=Integer.parseInt(req.getParameter("id"));
		int a=dao.deleteUserByIdDao(id);
		if(a!=0) {
			req.getRequestDispatcher("display.jsp").forward(req, resp);
		}
	}
	
}
