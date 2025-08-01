package com.db;

import java.sql.Connection;
import java.sql.DriverManager;

public class DbConnect {

	public static Connection get_connect() {
		Connection con=null;
		
		
		try 
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
					con=DriverManager.getConnection("jdbc:mysql://localhost:3306/FS","root","root");
			
		}
		catch (Exception e)
		{
			// TODO: handle exception
		}
		return con;
	}
}
