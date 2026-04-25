<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ page import="dao.UserDAO,model.User" %>

<%
int id = Integer.parseInt(request.getParameter("id"));
User u = UserDAO.getUserById(id);
%>

<!DOCTYPE html>
<html>
<head>
    <title>Update User</title>

   <link rel="stylesheet" href="/Usermanagment/css/style.css">
   <script src="/Usermanagment/js/validation.js"></script>
</head>

<body>

<div class="container">

<h2>Update User</h2>

<form name="regForm" action="UpdateServlet" method="post" onsubmit="return validateForm()">

    
    <input type="hidden" name="id" value="<%=u.getId()%>">

    <input type="text" name="name" value="<%=u.getName()%>" placeholder="Enter Name">

    <input type="text" name="email" value="<%=u.getEmail()%>" placeholder="Enter Email">

    <input type="password" name="password" value="<%=u.getPassword()%>" placeholder="Enter Password">

    <input type="submit" value="Update">

</form>

<br>

<a href="display.jsp">Back to Users</a>

</div>
</body>
</html>