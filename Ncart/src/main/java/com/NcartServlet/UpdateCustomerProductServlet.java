package com.NcartServlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/ups")
public class UpdateCustomerProductServlet extends HttpServlet
{
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res)throws ServletException, IOException
	{
		String pCode = req.getParameter("Pcode");
		String pName = req.getParameter("Pname");
		String pCompany = req.getParameter("Pcompany");
		String pPrice = req.getParameter("Pprice");
		String pQty = req.getParameter("Pqty");
		String reqQty = req.getParameter("reqty");
		
		
		
		try {
			double price = Double.parseDouble(pPrice);
			int qty = Integer.parseInt(reqQty);
			
			if(qty <= 0)
			{
				res.getWriter().println("Invalid Quantity");
				return;
			
			}
			
			req.setAttribute("pcode", pCode);
			req.setAttribute("pname", pName);
			req.setAttribute("pcompany", pCompany);
			req.setAttribute("pprice", pPrice);
			req.setAttribute("pqty", pQty);
			req.setAttribute("total", price * qty);
			
			req.getRequestDispatcher("OrderConfirmed.jsp").forward(req, res);
			
		}
		catch(Exception e)
		{
			res.getWriter().println("Error: "+ e.getMessage());
		}
	}

}
