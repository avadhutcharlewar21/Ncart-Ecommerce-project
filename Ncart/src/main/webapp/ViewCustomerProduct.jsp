<%@page import="com.NcartBean.ProductBean"%>
<%@page import="java.util.ArrayList"%>
<%@page import="com.NcartBean.CustomerBean"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
CustomerBean cbean=(CustomerBean)session.getAttribute("cbean");
if(cbean==null){
    response.sendRedirect("CustomerLogin.html");
    return;
}
ArrayList<ProductBean> al=(ArrayList<ProductBean>)session.getAttribute("plist");
%>
<!DOCTYPE html>
<html><head><meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Ncart - Products</title>
<link rel="stylesheet" href="style.css"></head>
<body>
<nav>N<span>cart</span><a href="Logout">Logout</a><a href="CustomerHome.jsp">Home</a></nav>
<div class="page">
<h2>Hello <%=cbean.getFname()%></h2>
<% if(al==null || al.size()==0){ %>
  <p class="msg">No products available</p>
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
      <td><a class="btn" href="bps?pcode=<%=pb.getPcode()%>">Buy</a></td>
    </tr>
    <% } %>
  </table>
<% } %>
</div>
</body></html>