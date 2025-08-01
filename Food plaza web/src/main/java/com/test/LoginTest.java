package com.test;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.dao.CustomerDao;
import com.dao.FoodImpl;
import com.dao.LoginImpl;
import com.model.Admin;
import com.model.Customer;
import com.model.Food;

public class LoginTest {

	public static void main(String[] args) throws Exception{
		Scanner sc =new Scanner(System.in);
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		String a_email;
		String a_pass;
		
		Admin f=new Admin();
		LoginImpl loginObj =new LoginImpl();
		List<Admin> l =new ArrayList<Admin>();
		
		
		while(true) {
			System.out.println("\n1.admin login\n2.change admin passward\n3.user login\n4.change user password");
			System.out.println("enter a choice");
			int choice=sc.nextInt();
			
			switch(choice) {
			case 1:
				System.out.println("enter admin email:");
				a_email=br.readLine();
				System.out.println("enter admin password:");
				a_pass=br.readLine();
				Admin ad=new Admin(a_email, a_pass);
				boolean b1=loginObj.admin_login(ad);
				if(b1) {
					System.out.println("Suceefully login");
				}else {
					System.out.println("failed");
				}
				break;
				
				
			case 2:
				System.out.println("enter admin email:");
				a_email=br.readLine();
				System.out.println("enter updsated password:");
				a_pass=br.readLine();
				
				Admin ad1=new Admin(a_email, a_pass);
				boolean b2= loginObj.admin_changepass(ad1);
				
				if(b2) {
					System.out.println("update sucessfully");
				}else {
					System.out.println("failed");
				}break;
				
				
			case 3:
				System.out.println("enter user email:");
				a_email=br.readLine();
				System.out.println("enter user password:");
				a_pass=br.readLine();
				Customer cs=new Customer(a_email, a_pass);
				boolean b3=loginObj.user_login(cs);
				if(b3) {
					System.out.println("Suceefully login");
				}else {
					System.out.println("failed");
				}
				break;
				
				
			case 4:
				System.out.println("enter user email:");
				a_email=br.readLine();
				System.out.println("enter updated password:");
				a_pass=br.readLine();
				
				Customer cs1=new Customer(a_email, a_pass);
				boolean b4= loginObj.user_changepss(cs1);
				
				if(b4) {
					System.out.println("update sucessfully");
				}else {
					System.out.println("failed");
				}break;
			}
				
				
			}
			
			
		}
	}


