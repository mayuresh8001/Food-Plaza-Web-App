package com.test;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

import com.dao.CustomerImpl;
import com.model.Customer;

public class CustomerTest {
	public static void main(String[] args) throws Exception {
		Scanner sc = new Scanner(System.in);
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		CustomerImpl dao = new CustomerImpl();
		boolean b;

		while (true) {
			System.out.println("\n1. Add Customer");
			System.out.println("2. Update Customer");
			System.out.println("3. Delete Customer");
			System.out.println("4. Search Customer by Email");
			System.out.println("5. Show All Customers");
			System.out.println("6. Exit");
			System.out.print("Enter your choice: ");
			int ch = sc.nextInt();

			switch (ch) {
			case 1:
				System.out.print("Enter name: ");
				String name = br.readLine();
				System.out.print("Enter email: ");
				String email = br.readLine();
				System.out.print("Enter password: ");
				String pass = br.readLine();
				System.out.print("Enter contact: ");
				long contact = Long.parseLong(br.readLine());
				System.out.print("Enter address: ");
				String address = br.readLine();

				Customer c = new Customer(name, email, pass, contact, address);
				b = dao.add_customer(c);
				System.out.println(b ? "Customer added successfully!" : "Failed to add customer.");
				break;

			case 2:
				System.out.print("Enter email to update: ");
				email = br.readLine();
				System.out.print("Enter new name: ");
				name = br.readLine();
				System.out.print("Enter new password: ");
				pass = br.readLine();
				System.out.print("Enter new contact: ");
				contact = Long.parseLong(br.readLine());
				System.out.print("Enter new address: ");
				address = br.readLine();

				c = new Customer(name, email, pass, contact, address);
				b = dao.update_customer_byiemail(c);
				System.out.println(b ? "Customer updated successfully!" : "Update failed.");
				break;

			case 3:
				System.out.print("Enter email to delete: ");
				email = br.readLine();
				c = new Customer();
				c.setC_email(email);
				b = dao.delete_customer_byemail(c);
				System.out.println(b ? "Customer deleted." : "Delete failed.");
				break;

			case 4:
				System.out.print("Enter email to search: ");
				email = br.readLine();
				c = dao.get_customerbyemail(email);
				if (c != null) {
					System.out.println("Name: " + c.getC_name());
					System.out.println("Email: " + c.getC_email());
					System.out.println("Contact: " + c.getC_contact());
					System.out.println("Address: " + c.getC_address());
				} else {
					System.out.println("Customer not found.");
				}
				break;

			case 5:
				List<Customer> list = dao.get_allcustomer();
				Iterator<Customer> it = list.iterator();
				while (it.hasNext()) {
					Customer cust = it.next();
					System.out.println("Name: " + cust.getC_name() + ", Email: " + cust.getC_email() + ", Contact: "
							+ cust.getC_contact() + ", Address: " + cust.getC_address());
				}
				break;

			case 6:
				System.out.println("Exiting...");
				System.exit(0);

			default:
				System.out.println("Invalid choice.");
			}
		}
	}
}
