package com.jspider.servlet_simple_crud_opeation_project.controller;

import java.io.IOException;

import com.jspider.servlet_simple_crud_opeation_project.dao.StudentDao;
import com.jspider.servlet_simple_crud_opeation_project.entity.Student;

import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;

public class LoginStudentController extends GenericServlet {

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		
		String email = req.getParameter("email");
		String password = req.getParameter("password");
		
		Student student=new StudentDao().getUserByEmailDao(email);
		
		if(student!=null) {
			
			if(password.equals(student.getPassword())) {
				
				req.getRequestDispatcher("student-display.jsp").forward(req, res);
				
			}else {
				req.setAttribute("msg", "password is wrong");
				req.getRequestDispatcher("student-login.jsp").forward(req, res);
			}
			
		}else {
			req.setAttribute("msg", "email is wrong");
			req.getRequestDispatcher("student-login.jsp").forward(req, res);
		}
	}

}
