package com.NcartServlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.NcartBean.ProductBean;
import com.NcartDAO.BuyProductDAO;

@WebServlet("/bps")
public class BuyProductServlet extends HttpServlet
{
	
	protected void doGet(HttpServletRequest req, HttpServletResponse res)throws ServletException, IOException
	{
		HttpSession session= req.getSession(false);
		if(session == null)
		{
			res.sendRedirect("CustomerLogin.html");
			return;
			
		}
		String pcode = req.getParameter("pcode");
		ProductBean pb = new BuyProductDAO().getProduct(pcode);
		session.setAttribute("pbean", pb);
		req.getRequestDispatcher("BuyProduct.jsp").forward(req, res);
	}

}
