<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Ncart - Logged out</title>
<link rel="stylesheet" href="style.css">
</head>
<body>

<%
String data = (String) request.getAttribute("msg");

if (data == null) {
    data = "Logged out successfully!";
}
%>

<nav>N<span>cart</span></nav>

<div class="hero">
    <div style="font-size:70px">👋</div>

    <h2 class="msg"><%=data%></h2>

    <div class="cards">
        <a class="card" href="index.html">
            <h3>Back to Home</h3>
        </a>
    </div>
</div>

</body>
</html>