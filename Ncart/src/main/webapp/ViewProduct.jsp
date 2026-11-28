
<%@page import="java.util.ArrayList"%>
<%@page import="com.NcartBean.AdminBean"%>
<%@page import="com.NcartBean.ProductBean"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html><head><meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Ncart - View Products</title>
<link rel="stylesheet" href="style.css"></head>
<body>
<%
AdminBean abean=(AdminBean)session.getAttribute("abean");
ArrayList<ProductBean> al=(ArrayList<ProductBean>)session.getAttribute("ProductList");
%>
<nav>N<span>cart</span> | Admin<a href="Logout">Logout</a><a href="AdminHome.jsp">Home</a></nav>
<div class="page">
<h2>Hello <%=abean.getaFname()%>, these are your products</h2>
<% if(al==null || al.size()==0){ %>
  <p class="msg">There are no products available</p>
<% }else{ %>
  <table>
    <tr><th>Code</th><th>Name</th><th>Company</th><th>Price</th><th>Qty</th><th>Action</th></tr>
    <% for(ProductBean pb : al){ %>
    <tr>
      <td><%=pb.getPcode()%></td>
      <td><%=pb.getPname()%></td>
      <td><%=pb.getPcompany()%></td>
      <td>₹ <%=pb.getPprice()%></td>
      <td><%=pb.getPqty()%></td>
      <td><a class="btn" href="edit?pcode=<%=pb.getPcode()%>">Edit</a>
          <a class="btn del" href="delete?pcode=<%=pb.getPcode()%>">Delete</a></td>
    </tr>
    <% } %>
  </table>
<% } %>
</div>
</body></html>