<%@ page language="java" %>
<%
    if (session.getAttribute("loggedUser") == null) {
        response.sendRedirect("index.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <title>Pahana Edu - Dashboard</title>
    <link rel="stylesheet" type="text/css" href="CSS/dashboard.css">
</head>
<body>
<h2>Welcome to Pahana Edu Billing System</h2>
<ul>
    <li><a href="addCustomer.jsp">Add Customer</a></li>
    <li><a href="editCustomer.jsp">Edit / View Customers</a></li>
    <li><a href="book">Manage Books</a></li>
    <li><a href="bill">Generate Bill</a></li>
    <li><a href="billHistory">Bill History</a></li>
    <li><a href="help.jsp">Help</a></li>
    <li><a href="logout">Logout</a></li>
</ul>
</body>
</html>
