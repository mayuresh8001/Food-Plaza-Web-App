package com.dao;

import com.model.Admin;
import com.model.Customer;

public interface loginDao {

	boolean admin_login(Admin ad);
	boolean admin_changepass(Admin ad);
	boolean user_login(Customer cust);
	boolean user_changepss(Customer cust);
	
}
