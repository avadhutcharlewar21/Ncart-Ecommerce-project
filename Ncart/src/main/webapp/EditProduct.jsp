<%@page import="com.NcartBean.ProductBean"%>
<%@page import="com.NcartBean.AdminBean"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html><head><meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Ncart - Edit Product</title>
<link rel="stylesheet" href="style.css"></head>
<body>
<%
AdminBean abean=(AdminBean)session.getAttribute("abean");
ProductBean pb=(ProductBean)request.getAttribute("ProductBean");
%>
<nav>N<span>cart</span> | Admin<a href="Logout">Logout</a></nav>
<div class="welcome">Hello <%=abean.getaFname()%>, please edit</div>
<form action="update" method="post">
  <input type="text" name="pPrice" value="<%=pb.getPprice()%>" placeholder="Product Price">
  <input type="text" name="pQty" value="<%=pb.getPqty()%>" placeholder="Product Quantity">
  <input type="hidden" name="pcode" value="<%=pb.getPcode()%>">
  <input type="submit" value="Update">
</form>
</body></html>