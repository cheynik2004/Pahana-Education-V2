<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Pahana Edu - Login</title>
    <link rel="stylesheet" type="text/css" href="CSS/login.css">
</head>
<body>
<h2>Login</h2>
<form action="login" method="post">
    <label>Username:</label>
    <input type="text" name="username" required>

    <label>Password:</label>
    <input type="password" name="password" required>

    <input type="submit" value="Login">
</form>
<%
    if (request.getAttribute("error") != null) {
%>
<p style="color:red;"><%= request.getAttribute("error") %></p>
<%
    }
%>
</body>
</html>
