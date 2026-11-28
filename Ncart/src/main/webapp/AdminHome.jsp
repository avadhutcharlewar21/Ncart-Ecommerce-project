<%@page import="com.NcartBean.AdminBean"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html><head><meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Ncart - Admin Home</title>
<link rel="stylesheet" href="style.css"></head>
<body>
<%
AdminBean abean=(AdminBean)session.getAttribute("abean");
%>
<nav>N<span>cart</span> | Admin<a href="Logout">Logout</a></nav>
<div class="welcome">Welcome Mr. <%=abean.getaFname()%></div>
<div class="cards">
  <a class="card" href="AddProduct.html"><div class="icon">➕</div><h3>Add Product</h3></a>
  <a class="card" href="view1"><div class="icon">📦</div><h3>View Product</h3></a>
  <a class="card" href="Logout"><div class="icon">🚪</div><h3>Logout</h3></a>
</div>
</body></html>