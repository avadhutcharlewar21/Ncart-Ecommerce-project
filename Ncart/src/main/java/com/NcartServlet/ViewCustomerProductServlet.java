package com.NcartServlet;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.NcartBean.ProductBean;
import com.NcartDAO.ViewProductDAO;

@WebServlet("/vcps")
public class ViewCustomerProductServlet extends HttpServlet
{
  
	protected void doGet(HttpServletRequest req, HttpServletResponse res)throws ServletException, IOException
	{
		HttpSession session = req.getSession(false);
		if(session == null)
		{
			res.sendRedirect("CustomerLogin.html");
			return;
		}
		ArrayList<ProductBean> al =new ViewProductDAO().retriveProduct();
		session.setAttribute("plist", al);
		req.getRequestDispatcher("ViewCustomerProduct.jsp").forward(req, res);
	}
	
}
