package com.NcartDAO;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.NcartBean.CustomerBean;

public class CustomerRegistrationDAO {
      
	 public int insertCustomer(CustomerBean cb) {

	        int rowCount = 0;

	        try 
	        {
	           Connection con = DBConnection.getCon();
	           PreparedStatement ps = con.prepareStatement( "INSERT INTO CUSTOMER (UNAME, PWORD, FNAME, LNAME, ADDR, MID, PHNO) VALUES (?, ?, ?, ?, ?, ?, ?)");
	            ps.setString(1, cb.getUname());
	            ps.setString(2, cb.getPword());
	            ps.setString(3, cb.getFname());
	            ps.setString(4, cb.getLname());
	            ps.setString(5, cb.getAddr());
	            ps.setString(6, cb.getMid());
	            ps.setString(7, cb.getPhno());

	            rowCount = ps.executeUpdate();

	       } 
	         catch (Exception e)
	         {
	           e.printStackTrace();
	         }

	        return rowCount;
	    
	}
 }

	 

