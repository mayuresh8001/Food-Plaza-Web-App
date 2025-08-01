package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.db.DbConnect;
import com.model.Admin;
import com.model.Customer;

public class LoginImpl implements loginDao{
	Connection con;
	PreparedStatement ps;
	ResultSet rs;
	int row;
	boolean b;

	@Override
	public boolean admin_login(Admin ad) {

		try {
			con=DbConnect.get_connect();
			ps=con.prepareStatement("select * from admin where a_email=? and  a_pass=?");
			ps.setString(1, ad.getA_email());
			ps.setString(2, ad.getA_pass());
	ResultSet rs=ps.executeQuery();
			if(rs.next()) {
				b=true;
			}else {
				b=false;
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return b;
	}

	@Override
	public boolean admin_changepass(Admin ad) {
			try {
			
			con=DbConnect.get_connect();
			ps=con.prepareStatement("update admin set a_pass=? where a_email=?");
			ps.setString(1, ad.getA_pass());
			ps.setString(2, ad.getA_email());
	
			
			row=ps.executeUpdate();
			b=(row>0)?true:false;
		} catch (Exception e) {
		e.printStackTrace();
		}return b;
	}
	

	@Override
	public boolean user_login(Customer cust) {

		try {
			con=DbConnect.get_connect();
			ps=con.prepareStatement("select * from customer where c_email=? and c_pass=?");
			ps.setString(1, cust.getC_email());
			ps.setString(2, cust.getC_pass());
	
			ResultSet rs=ps.executeQuery();
			if(rs.next()) {
				b=true;
			}else {
				b=false;
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return b;
	}


	@Override
	public boolean user_changepss(Customer cust) {
			try {
			
			con=DbConnect.get_connect();
			ps=con.prepareStatement("update customer set c_pass=? where c_email=?");
			ps.setString(1, cust.getC_email());
			ps.setString(2, cust.getC_pass());
			row=ps.executeUpdate();
			b=(row>0)?true:false;
		} catch (Exception e) {
		e.printStackTrace();
		}return b;
	}
	

}
