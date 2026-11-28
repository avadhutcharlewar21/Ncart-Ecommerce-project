<%@ page import="com.NcartBean.CustomerBean" %>
<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>

<%
CustomerBean cbean =
    (CustomerBean) session.getAttribute("cbean");

if (cbean == null) {
    response.sendRedirect("CustomerLogin.html");
    return;
}
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport"
      content="width=device-width, initial-scale=1">

<title>Ncart - Home</title>
<link rel="stylesheet" href="style.css">
</head>

<body>

<nav>
    N<span>cart</span>

    <a href="<%=request.getContextPath()%>/logout">
        Logout
    </a>
</nav>

<div class="welcome">
    Welcome Mr. <%=cbean.getFname()%>
</div>

<div class="cards">

    <a class="card" href="vcps">
        <div class="icon">🛍️</div>
        <h3>View Products</h3>
    </a>

    <a class="card"
       href="<%=request.getContextPath()%>/logout">
        <div class="icon">🚪</div>
        <h3>Logout</h3>
    </a>

</div>

</body>
</html>