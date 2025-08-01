package com.test;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

import com.dao.CartImpl;
import com.model.Cart;
import com.model.Food;

public class CartTest {

	public static void main(String[] args) throws Exception {

		Scanner sc = new Scanner(System.in);
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		Cart c=new Cart();
		CartImpl cartDao = new CartImpl();

		while (true) {
			System.out.println("\n------ CART MENU ------");
			System.out.println("1. Add to Cart");
			System.out.println("2. View Cart by Food ID");
			System.out.println("3. Delete from Cart by Cart ID");
			System.out.println("4. Update Quantity & Total Price");
			System.out.println("5. Clear Cart by Customer Email");
			System.out.println("6. Show All Items in Cart by Email");
			System.out.println("7. Exit");
			System.out.print("Enter your choice: ");
			int choice = sc.nextInt();

			switch (choice) {
			case 1:
				System.out.print("Enter Food ID: ");
				int f_id = Integer.parseInt(br.readLine());
				System.out.print("Enter Customer Email: ");
				String c_email = br.readLine();
				System.out.print("Enter Food Name: ");
				String f_name = br.readLine();
				System.out.print("Enter Food Price: ");
				float f_price = Float.parseFloat(br.readLine());
				System.out.print("Enter Quantity: ");
				int f_quantity = Integer.parseInt(br.readLine());
				float t_price = f_price * f_quantity;
				
				boolean added =cartDao.add_tocart(new Cart(0, f_id, c_email, f_name, f_price, f_quantity, t_price));
				
				System.out.println(added ? "Item added to cart!" : "Failed to add item.");
				break;

				
				
				
				
				
				
				
				
			case 2:
				System.out.print("Enter Food ID to view: ");
				f_id = Integer.parseInt(br.readLine());
				Cart cartItem = cartDao.get_cart(f_id);
				if (cartItem != null) {
					System.out.println("Cart ID: " + cartItem.getC_id());
					System.out.println("Food Name: " + cartItem.getF_name());
					System.out.println("Quantity: " + cartItem.getF_quantity());
					System.out.println("Total Price: " + cartItem.getT_price());
				} 
				break;

			case 3:
				System.out.print("Enter Cart ID to delete: ");
				int c_id = Integer.parseInt(br.readLine());
				boolean deleted = cartDao.delete_cart(c_id);
				System.out.println(deleted ? "Item deleted." : "Delete failed.");
				break;

			case 4:
				System.out.print("Enter Cart ID to update: ");
				c_id = Integer.parseInt(br.readLine());
				System.out.print("Enter new quantity: ");
				f_quantity = Integer.parseInt(br.readLine());
				System.out.print("Enter unit price: ");
				f_price = Float.parseFloat(br.readLine());
				t_price = f_quantity * f_price;

				Cart updateCart = new Cart();
				updateCart.setC_id(c_id);
				updateCart.setF_quantity(f_quantity);
				updateCart.setT_price(t_price);

				boolean updated = cartDao.update_cart(updateCart);
				System.out.println(updated ? "Cart updated." : "Update failed.");
				break;

			case 5:
				System.out.print("Enter Customer Email to clear cart: ");
				c_email = br.readLine();
				boolean cleared = cartDao.clear_cart(c_email);
				System.out.println(cleared ? "Cart cleared for " + c_email : "No items found or clear failed.");
				break;

			case 6:
				System.out.print("Enter Customer Email to show cart: ");
				c_email = br.readLine();
				List<Cart> cartList = cartDao.show_cart(c_email);
				if (cartList.isEmpty()) {
					System.out.println("No items in cart.");
				} else {
					Iterator<Cart> it = cartList.iterator();
					while (it.hasNext()) {
						Cart item = it.next();
						System.out.println("Cart ID: " + item.getC_id() + ", Food Name: " + item.getF_name()
								+ ", Quantity: " + item.getF_quantity() + ", Total Price: " + item.getT_price());
					}
				}
				break;

			case 7:
				System.out.println("Exiting...");
				System.exit(0);
			default:
				System.out.println("Invalid choice. Try again.");
			}
		}
	}
}
