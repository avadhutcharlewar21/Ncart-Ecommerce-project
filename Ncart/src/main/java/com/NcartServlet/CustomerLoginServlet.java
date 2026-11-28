package com.NcartServlet;

import java.io.IOException;


import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.NcartBean.CustomerBean;
import com.NcartDAO.CustomerLoginDAO;


@WebServlet("/clog")
public class CustomerLoginServlet extends HttpServlet {
 
	 @Override
	    protected void doPost(HttpServletRequest req, HttpServletResponse res)  throws ServletException, IOException
	            
	    {
	        String uname = req.getParameter("cname");
	        String pword = req.getParameter("cpwd");
	        
	        

	        CustomerBean cb = new CustomerLoginDAO().customerLogin(uname,pword);
	        if(cb != null)
	        {
	            HttpSession session = req.getSession();
	            session.setAttribute("cbean", cb);

	            req.setAttribute("msg", "Customer Login Successful");
	            req.getRequestDispatcher("CustomerHome.jsp").forward(req, res);
	        }
	        else
	        {
	            req.setAttribute("msg", "Invalid Username or Password");
	            req.getRequestDispatcher("CustomerLogin.jsp").forward(req, res);
	        }
	    }

	 }


