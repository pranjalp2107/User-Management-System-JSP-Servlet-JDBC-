<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ page import="java.util.*,dao.UserDAO,model.User" %>

<!DOCTYPE html>
<html>
<head>
    <title>User List</title>

    <link rel="stylesheet" href="/Usermanagment/css/style.css">
</head>

<body>

<h2>User List</h2>

<table>
<tr>
<th>ID</th>
<th>Name</th>
<th>Email</th>
<th>Actions</th>
</tr>

<%
List<User> list = UserDAO.getAllUsers();
for(User u : list){
%>

<tr>
<td><%=u.getId()%></td>
<td><%=u.getName()%></td>
<td><%=u.getEmail()%></td>
<td>
<a href="update.jsp?id=<%=u.getId()%>">Edit</a> |
<a href="DeleteServlet?id=<%=u.getId()%>">Delete</a>
</td>
</tr>

<% } %>

</table>

<br>

<a href="register.jsp">Add New User</a>

</body>
</html>