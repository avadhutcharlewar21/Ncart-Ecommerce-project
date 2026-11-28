package com.NcartDAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.NcartBean.AdminBean;

public class AdminLoginDAO {
      
	public AdminBean checkAdminLogin(String uname, String pword) {
		AdminBean abean = null;
		try {
			Connection con =DBConnection.getCon();
			PreparedStatement pstmt = con.prepareStatement("select * from admin where uname=? and pword=?");
			pstmt.setString(1, uname);
			pstmt.setString(2, pword);
			ResultSet rs = pstmt.executeQuery();
			if(rs.next()) {
				abean = new AdminBean();
				abean.setaUname(rs.getString(1));
				abean.setaPword(rs.getString(2));
				abean.setaFname(rs.getString(3));
				abean.setaLname(rs.getString(4));
				abean.setaAddr(rs.getString(5));
				abean.setaMid(rs.getString(6));
				abean.setaPhno(rs.getString(7));
			}
		}catch(Exception e)
		{
			e.printStackTrace();
		}
		return abean;
	}
}
