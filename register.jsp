<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Register User</title>

    <link rel="stylesheet" href="/Usermanagment/css/style.css">
    <script src="/Usermanagment/js/validation.js"></script>
</head>

<body>

<div class="container">

<h2>Register User</h2>

<form name="regForm" action="RegisterServlet" method="post" onsubmit="return validateForm()">
    
    <input type="text" name="name" placeholder="Enter Name">
    
    <input type="text" name="email" placeholder="Enter Email">
    
    <input type="password" name="password" placeholder="Enter Password">

    <input type="submit" value="Register">
</form>

<br>

<a href="display.jsp">View Users</a>

</div>

</body>
</html>