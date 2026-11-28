package com.NcartServlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.NcartBean.ProductBean;
import com.NcartDAO.AddProductDAO;

@WebServlet("/aps")
public class AddProductServlet extends HttpServlet {
     
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException 
	{
		HttpSession session = req.getSession(false);
		if(session == null) {
			req.getRequestDispatcher("AdminLogin.html").forward(req, res);
		}else
		{
			ProductBean pb = new ProductBean();
			pb.setPcode(req.getParameter("pcode"));
			pb.setPname(req.getParameter("pname"));
			pb.setPcompany(req.getParameter("pcompany"));
			pb.setPprice(req.getParameter("pprice"));
			pb.setPqty(req.getParameter("pqty"));
			
			int rowCount = new AddProductDAO().addProduct(pb);
			if(rowCount>0) {
				req.setAttribute("msg", "Product data Inserted!!!");
				req.getRequestDispatcher("AddProduct.jsp").forward(req, res);
				
			}
			else
			{
				throw new RuntimeException("Product Not Inserted...");
			}
		}
	}
}
