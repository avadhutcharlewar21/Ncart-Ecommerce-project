package com.NcartServlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.NcartBean.CustomerBean;
import com.NcartDAO.CustomerRegistrationDAO;

@WebServlet("/cps")
public class CustomerRegistrationServlet extends HttpServlet
{
   @Override
   protected void doPost(HttpServletRequest req, HttpServletResponse res)throws ServletException, IOException
   {
	  
		   CustomerBean cb = new CustomerBean();
		   cb.setUname(req.getParameter("uname"));
		   cb.setPword(req.getParameter("pword"));
		   cb.setFname(req.getParameter("fname"));
		   cb.setLname(req.getParameter("lname"));
		   cb.setAddr(req.getParameter("addr"));
		   cb.setMid(req.getParameter("mid"));
		   cb.setPhno(req.getParameter("phno"));
		   
		   int rowCount = new CustomerRegistrationDAO().insertCustomer(cb);
		   if(rowCount>0)
		   {
			   req.setAttribute("msg", "customer data inserted");
			   req.getRequestDispatcher("CustomerLogin.html").forward(req, res);
		   }
		   else
		   {
			   throw new RuntimeException("data not inserted");
		   }
	   }
   }

