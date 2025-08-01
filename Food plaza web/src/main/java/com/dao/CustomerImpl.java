package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.db.DbConnect;
import com.model.Customer;

public class CustomerImpl implements CustomerDao {

	Connection con;
	PreparedStatement ps;
	ResultSet rs;
	int row;
	boolean b;

	@Override
	public boolean add_customer(Customer cs) {
		try {
			con = DbConnect.get_connect();
			ps = con.prepareStatement("INSERT INTO customer (c_name, c_email, c_pass, c_contact, c_address) VALUES (?, ?, ?, ?, ?)");
			ps.setString(1, cs.getC_name());
			ps.setString(2, cs.getC_email());
			ps.setString(3, cs.getC_pass());
			ps.setLong(4, cs.getC_contact());
			ps.setString(5, cs.getC_address());

			row = ps.executeUpdate();
			b = row > 0;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return b;
	}

	@Override
	public boolean update_customer_byiemail(Customer cs) {
		try {
			con = DbConnect.get_connect();
			ps = con.prepareStatement("UPDATE customer SET c_name=?, c_pass=?, c_contact=?, c_address=? WHERE c_email=?");
			ps.setString(1, cs.getC_name());
			ps.setString(2, cs.getC_pass());
			ps.setLong(3, cs.getC_contact());
			ps.setString(4, cs.getC_address());
			ps.setString(5, cs.getC_email());

			row = ps.executeUpdate();
			b = row > 0;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return b;
	}

	@Override
	public boolean delete_customer_byemail(Customer cs) {
		try {
			con = DbConnect.get_connect();
			ps = con.prepareStatement("DELETE FROM customer WHERE c_email=?");
			ps.setString(1, cs.getC_email());

			row = ps.executeUpdate();
			b = row > 0;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return b;
	}

	@Override
	public Customer get_customerbyemail(String c_email) {
		Customer cs = null;
		try {
			con = DbConnect.get_connect();
			ps = con.prepareStatement("SELECT * FROM customer WHERE c_email=?");
			ps.setString(1, c_email);

			rs = ps.executeQuery();
			if (rs.next()) {
				cs = new Customer();
				cs.setC_name(rs.getString("c_name"));
				cs.setC_email(rs.getString("c_email"));
				cs.setC_pass(rs.getString("c_pass"));
				cs.setC_contact(rs.getLong("c_contact"));
				cs.setC_address(rs.getString("c_address"));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return cs;
	}

	@Override
	public List<Customer> get_allcustomer() {
		List<Customer> list = new ArrayList<>();
		try {
			con = DbConnect.get_connect();
			ps = con.prepareStatement("SELECT * FROM customer");
			rs = ps.executeQuery();

			while (rs.next()) {
				Customer cs = new Customer();
				cs.setC_name(rs.getString("c_name"));
				cs.setC_email(rs.getString("c_email"));
				cs.setC_pass(rs.getString("c_pass"));
				cs.setC_contact(rs.getLong("c_contact"));
				cs.setC_address(rs.getString("c_address"));

				list.add(cs);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}
}
