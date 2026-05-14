package com.qsp.servlet_basic_crud_operation.controller;

import java.io.IOException;
import java.time.LocalDate;

import com.qsp.servlet_basic_crud_operation.dao.UserDao;
import com.qsp.servlet_basic_crud_operation.dto.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(value = "/userUpdate")
public class UpdateUserController extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		UserDao dao = new UserDao();

		int id = Integer.parseInt(req.getParameter("userid"));
		String name = req.getParameter("username");
		String email = req.getParameter("useremail");
		LocalDate dob = LocalDate.parse(req.getParameter("userdob"));
		String gender = req.getParameter("gender");

		User user = new User(id, name, email, dob, gender);

		dao.updateUserDetailsByUserIdDao(user);
		
		//resp.sendRedirect("display.jsp");
		req.getRequestDispatcher("display.jsp").forward(req, resp);
	}
}
