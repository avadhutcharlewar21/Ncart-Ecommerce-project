<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html><head><meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Ncart - Order Confirmed</title>
<link rel="stylesheet" href="style.css"></head>
<body>
<nav>N<span>cart</span><a href="Logout">Logout</a></nav>
<div class="hero">
  <div style="font-size:70px">✅</div>
  <h1>Hello Customer!</h1>
  <h2>You have been charged ₹ ${total}</h2>
  <h3 class="msg">Your order is placed successfully!</h3>
  <div class="cards">
    <a class="card" href="view1"><h3>View Products</h3></a>
    <a class="card" href="Logout"><h3>Logout</h3></a>
  </div>
</div>
</body></html>