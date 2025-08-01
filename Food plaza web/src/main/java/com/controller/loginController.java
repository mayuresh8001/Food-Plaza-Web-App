package com.controller;

import java.io.Console;
import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.dao.LoginImpl;
import com.model.Admin;
import com.model.Customer;


@WebServlet("/login")
public class loginController extends HttpServlet {
  
  LoginImpl l=new LoginImpl();
  boolean b;
  
  
		protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
			// TODO Auto-generated method stub
			super.doGet(req, resp);
	  HttpSession session=req.getSession();
		session.invalidate();
		resp.sendRedirect("index.jsp");
	}

protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	HttpSession session=req.getSession();
	String action=req.getParameter("action");
	String type=req.getParameter("type");
	String email=req.getParameter("email");
	String pass=req.getParameter("pass");
	
	if(type!=null && type.equals("admin")) {
		session.setAttribute("type", type);
		if(action!=null && action.equals("login")) {
			b=l.admin_login(new Admin(email, pass));
			if(b) {
				session.setAttribute("a_email", email);
				resp.sendRedirect("index.jsp");
				System.out.println("login successfully");
			}else {
				resp.sendRedirect("failed.jsp");
				System.out.println("failed");
			}
			
		}
	
	if(action!=null && action.equals("change")) {
		String n_pass=req.getParameter("n_pass");
		String c_pass=req.getParameter("c_pass");		
				
			if(n_pass.equals(c_pass))
			
			
		{
				b=l.admin_changepass(new Admin(email, pass));
				
			if(b) 
			{
				
				resp.sendRedirect("success.jsp");
				System.out.println("login successfully");
				System.out.println(b);
			}
			
			else 
			{
				resp.sendRedirect("failed.jsp");
				System.out.println("failed");
			}
			
			
		}
			else
			{
				System.out.println("Fail");
				
			}
			
			
		
	}
	
	}
	
	
	// user login------------
	
	
		if(type!=null && type.equals("user")) 
		{
			session.setAttribute("type", type);
			if(action!=null && action.equals("login")) 
			{
				b=l.user_login(new Customer(email, pass));
				if(b) 
				{
					session.setAttribute("c_email", email);
					resp.sendRedirect("index.jsp");
					System.out.println("login successfully");
				}else 
				{
					System.out.println("failed.jsp");
				}
			}
		

		if(action!=null && action.equals("change")) 
		{
			String n_pass=req.getParameter("n_pass");
			String c_pass=req.getParameter("c_pass");
			
					
				if(n_pass.equals(c_pass)) 
				{
					b=l.user_changepss(new Customer(email, pass));
				if(b) 
				{
					session.setAttribute("a_email", email);
					resp.sendRedirect("success.jsp");
					System.out.println("login successfully");
				}else 
				{
					System.out.println("failed.jsp");
				
				}
			}
				else 
				{
					System.out.println("failed");
				}
			
		}
		
		}
	  
	  
	  
}}

