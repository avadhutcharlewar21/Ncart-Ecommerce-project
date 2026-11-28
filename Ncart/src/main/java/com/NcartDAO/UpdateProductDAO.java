package com.NcartDAO;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.NcartBean.ProductBean;

public class UpdateProductDAO {
  
	 public int updateProduct(ProductBean pb)
	 {
		 int rowCount=0;
		 
		 try {
			 Connection con=DBConnection.getCon();
			 PreparedStatement pstmt= con.prepareStatement("update product set pprice=? where pcode=?");
			 pstmt.setString(1,pb.getPprice());
			 pstmt.setString(2, pb.getPqty());
			 pstmt.setString(3, pb.getPcode());
			 rowCount=pstmt.executeUpdate();
			 
			 pstmt.close();
		 }
		 catch(Exception e)
		 {
			 e.printStackTrace();
		 }
		 return rowCount;
	 }
}
