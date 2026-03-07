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

<div class="nav-grid">
    <a href="addCustomer.jsp" class="nav-card">
        <span>Add Customer</span>
    </a>
    <a href="editCustomer.jsp" class="nav-card">
        <span>Edit / View Customers</span>
    </a>
    <a href="book" class="nav-card">
        <span>Manage Books</span>
    </a>
    <a href="bill" class="nav-card">
        <span>Generate Bill</span>
    </a>
    <a href="billHistory" class="nav-card">
        <span>Bill History</span>
    </a>
    <a href="help.jsp" class="nav-card">
        <span>Help</span>
    </a>
    <a href="logout" class="nav-card nav-card--logout">
        <span>Logout</span>
    </a>
</div>
</body>
</html>
