package com.test;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

import com.dao.ordersImpl;
import com.model.Orders;

public class orderTest {

	public static void main(String[] args) throws Exception{
		Scanner sc =new Scanner(System.in);
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		 int o_id;
		 String c_email;
		 float t_price;
		 String date;
		 
		 Orders o=new Orders();
		 ordersImpl od=new ordersImpl();

		 while(true) {
			 System.out.println("\n1.place order\n2.show order\n.3.update order");
			 System.out.println("enter a choice");
				int choice=sc.nextInt();
				switch(choice) {
				case 1:
					System.out.println("enter existing email_id");
					c_email=br.readLine();
					if(o!=null) {
						System.out.println(o);
					}else {
						System.out.println("failed");
					}
					
					break;
				case 2:
					System.out.println("show orders");
					List<Orders>l=od.show_order();
					Iterator<Orders>itr=l.iterator();
					while(itr.hasNext()) {
						System.out.println(itr.next());
					}
				}
		 }
	}

	

}
