package com.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.dao.CustomerImpl;
import com.model.Customer;


@WebServlet("/customer")
public class customerController extends HttpServlet{
	CustomerImpl cd=new CustomerImpl();
	boolean b;

	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	
		String action=req.getParameter("action");
		String name=req.getParameter("c_name");
		String email=req.getParameter("c_email");
		String pass=req.getParameter("c_pass");
		String address=req.getParameter("c_add");
		long con=Long.parseLong(req.getParameter("c_con"));
		
		if(action!=null && action.equals("add")){
			b=cd.add_customer(new Customer(name,email,pass,con,address));
			if(b) {
				resp.sendRedirect("success.jsp");
			}else {
				resp.sendRedirect("failed.jsp");
			}
		}
	}

	

}
