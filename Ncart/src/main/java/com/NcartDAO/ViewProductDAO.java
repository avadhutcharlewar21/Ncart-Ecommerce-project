package com.NcartDAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import com.NcartBean.ProductBean;

public class ViewProductDAO {

    public ArrayList<ProductBean> retriveProduct() {

        ArrayList<ProductBean> al = new ArrayList<>();

        String sql = "SELECT PCODE, PNAME, PCOMPANY, PPRICE, PQTY FROM product";

        try {
            Connection con = DBConnection.getCon();
            PreparedStatement pstmt = con.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                ProductBean pb = new ProductBean();

                pb.setPcode(rs.getString("PCODE"));
                pb.setPname(rs.getString("PNAME"));
                pb.setPcompany(rs.getString("PCOMPANY"));
                pb.setPprice(rs.getString("PPRICE"));
                pb.setPqty(rs.getString("PQTY"));

                al.add(pb);
            }

            rs.close();
            pstmt.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return al;
    }
}
     


