package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.db.DbConnect;
import com.model.Cart;

public class CartImpl implements CartDao {

	Connection con;
	PreparedStatement ps;
	ResultSet rs;
	int row;
	boolean b;

	@Override
	public boolean add_tocart(Cart c) {
		try {
			con = DbConnect.get_connect();
			ps = con.prepareStatement("INSERT INTO cart (f_id, c_email, f_name, f_price, f_quantity, t_price) VALUES (?, ?, ?, ?, ?, ?)");

			ps.setInt(1, c.getF_id());
		 ps.setString(2, c.getC_email());
			 ps.setString(3, c.getF_name());
			ps.setFloat(4, c.getF_price());
			ps.setInt(5, c.getF_quantity());
			ps.setFloat(6, c.getT_price());
			
			

			row = ps.executeUpdate();
			b = row > 0;

		} catch (Exception e) {
			e.printStackTrace();
		}
		return b;
	}

	@Override
	public Cart get_cart(int f_id) {
		Cart c = null;
		try {
			con = DbConnect.get_connect();
			ps = con.prepareStatement("SELECT * FROM cart WHERE f_id = ?");
			ps.setInt(1, f_id);
			rs = ps.executeQuery();

			while (rs.next()) {
				c = new Cart();
				c.setC_id(rs.getInt("c_id"));
				c.setF_id(rs.getInt("f_id"));
				c.setC_email(rs.getString("c_email"));
				c.setF_name(rs.getString("f_name"));
				c.setF_price(rs.getFloat("f_price"));
				c.setF_quantity(rs.getInt("f_quantity"));
				c.setT_price(rs.getFloat("t_price"));
				
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return c;
	}

	@Override
	public boolean delete_cart(int c_id) {
		try {
			con = DbConnect.get_connect();
			ps = con.prepareStatement("DELETE FROM cart WHERE c_id = ?");
			ps.setInt(1, c_id);

			row = ps.executeUpdate();
			b = row > 0;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return b;
	}

	@Override
	public boolean update_cart(Cart c) {
		try {
			con = DbConnect.get_connect();
			ps = con.prepareStatement("UPDATE cart SET f_quantity = ?, t_price = ? WHERE c_id = ?");
			ps.setInt(1, c.getF_quantity());
			ps.setFloat(2, c.getT_price());
			ps.setInt(3, c.getC_id());

			row = ps.executeUpdate();
			b = row > 0;

		} catch (Exception e) {
			e.printStackTrace();
		}
		return b;
	}

	@Override
	public boolean clear_cart(String c_email) {
		try {
			con = DbConnect.get_connect();
			ps = con.prepareStatement("DELETE FROM cart WHERE c_email = ?");
			ps.setString(1, c_email);

			row = ps.executeUpdate();
			b = row > 0;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return b;
	}

	@Override
	public List<Cart> show_cart(String c_email) {
		List<Cart> list = new ArrayList<>();
		try {
			con = DbConnect.get_connect();
			ps = con.prepareStatement("SELECT * FROM cart WHERE c_email = ?");
			ps.setString(1, c_email);
			rs = ps.executeQuery();

			while (rs.next()) {
				Cart c = new Cart();
				c.setC_id(rs.getInt("c_id"));
				c.setF_id(rs.getInt("f_id"));
				c.setC_email(rs.getString("c_email"));
				c.setF_name(rs.getString("f_name"));
				c.setF_price(rs.getFloat("f_price"));
				c.setF_quantity(rs.getInt("f_quantity"));
				c.setT_price(rs.getFloat("t_price"));
				
				list.add(c);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}
}
