package com.NcartDAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.NcartBean.CustomerBean;

public class CustomerLoginDAO {
     
	public CustomerBean customerLogin(String uname, String pword) {
		    CustomerBean cb = null;
		    try {
		    	Connection con = DBConnection.getCon();
		    	PreparedStatement ps = con.prepareStatement("SELECT * FROM CUSTOMER WHERE UNAME=? AND PWORD=?");
		    	ps.setString(1, uname);
		    	ps.setString(2, pword);
		    	ResultSet rs = ps.executeQuery();
		    	if(rs.next())
		    	{
		    		cb= new CustomerBean();
		    		cb.setUname(rs.getString("UNAME"));
		    		cb.setPword(rs.getString("PWORD"));
		    		cb.setFname(rs.getString("FNAME"));
		    		cb.setLname(rs.getString("LNAME"));
		    		cb.setAddr(rs.getString("ADDR"));
		    		cb.setMid(rs.getString("MID"));
		    		cb.setPhno(rs.getString("PHNO"));
		    	}
		    }catch(Exception e)
		    {
		    	e.printStackTrace();
		    }
		    return cb;
  }
} 
