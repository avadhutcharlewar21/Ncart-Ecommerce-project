<%@page import="com.NcartBean.ProductBean"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
ProductBean pb=(ProductBean)session.getAttribute("pbean");
if(pb==null){
    response.sendRedirect("CustomerLogin.html");
    return;
}
%>
<!DOCTYPE html>
<html><head><meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Ncart - Buy Product</title>
<link rel="stylesheet" href="style.css"></head>
<body>
<nav>N<span>cart</span><a href="Logout">Logout</a></nav>
<h2>Buy Product</h2>
<form action="ups" method="post">
  <input type="text" name="Pcode" value="<%=pb.getPcode()%>" readonly>
  <input type="text" name="Pname" value="<%=pb.getPname()%>" readonly>
  <input type="text" name="Pcompany" value="<%=pb.getPcompany()%>" readonly>
  <input type="text" name="Pprice" value="<%=pb.getPprice()%>" readonly>
  <input type="text" name="Pqty" placeholder="Available Qty">
  <input type="text" name="reqty" placeholder="Required Qty" required>
  <input type="submit" value="Buy">
</form>
</body></html>>