package com.qsp.servlet_basic_crud_operation.controller;

import java.io.IOException;

import com.qsp.servlet_basic_crud_operation.dao.UserDao;

import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;

public class UserDeleteController extends GenericServlet {

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		
		System.out.println("delete wala class");
		
		int id = Integer.parseInt(req.getParameter("id"));
		
		System.out.println(id);
		
		int a=new UserDao().deleteUserDao(id);
	
		if(a!=0) {
			req.setAttribute("msg1", "data deleted success");
			req.getRequestDispatcher("display.jsp").forward(req, res);
		}else {
			req.setAttribute("msg", "data not deleted due to some code error");
			req.getRequestDispatcher("display.jsp").include(req, res);
		}
	}
}
