package com.NcartDAO;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.NcartBean.ProductBean;

public class DeleteProductDAO {
    
	public int deleteProductDAO(String pcode)
	{
		int rowCount=0;
		
		try {
			Connection con= DBConnection.getCon();
			PreparedStatement pstmt= con.prepareStatement("Delete from product where pcode=? ");
			pstmt.setString(1, pcode);
		    rowCount = pstmt.executeUpdate();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return rowCount;
	}
}
