package com.NcartDAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.NcartBean.ProductBean;

public class BuyProductDAO {
     
	public ProductBean getProduct(String pcode)
	{
		ProductBean pb = null;
		try
		{
			Connection con = DBConnection.getCon();
			PreparedStatement ps = con.prepareStatement("Select * from product where pcode=?");
			ps.setString(1, pcode);
			ResultSet rs = ps.executeQuery();
			if(rs.next())
			{
				pb = new ProductBean();
				pb.setPcode(rs.getString("PCODE"));
				pb.setPname(rs.getString("PNAME"));
				pb.setPcompany(rs.getString("PCOMPANY"));
				pb.setPprice(rs.getString("PPRICE"));
				pb.setPqty(rs.getString("PQTY"));
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return pb;
	}
}
