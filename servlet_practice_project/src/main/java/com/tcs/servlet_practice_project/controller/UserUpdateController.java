package com.tcs.servlet_practice_project.controller;

import java.io.IOException;
import java.time.LocalDate;

import com.tcs.servlet_practice_project.dao.UserDao;
import com.tcs.servlet_practice_project.dto.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(value="/userUpdate")
public class UserUpdateController extends HttpServlet{

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		resp.setContentType("text/html");
		UserDao dao=new UserDao();
		
		int id=Integer.parseInt(req.getParameter("userId"));
		String name=req.getParameter("userName");
		String email=req.getParameter("userEmail");
		String password=req.getParameter("userPassword");
		String gender=req.getParameter("gender");
		LocalDate dob=LocalDate.parse(req.getParameter("userDob"));
		
		User user=new User(id, name, email, password, dob, gender);
		User user2=dao.updateUserDao(user);
		
		req.getRequestDispatcher("display.jsp").forward(req, resp);
		
	}
}
