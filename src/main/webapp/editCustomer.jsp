<%@ page language="java" contentType="text/html; charset=UTF-8" import="model.Customer,dao.CustomerDAO,java.util.List" %>
<%
    dao.CustomerDAO cdao = new dao.CustomerDAO();
    java.util.List<Customer> customers = cdao.getAllCustomers();
%>
<!DOCTYPE html>
<html>
<head>
    <title>Edit Customer</title>
    <link rel="stylesheet" type="text/css" href="CSS/editCustomer.css">
    <link rel="stylesheet" type="text/css" href="CSS/validation.css">
    <script>
        function showToast(message, isError = false) {
            let toast = document.getElementById("toast");
            toast.innerText = message;
            toast.className = "toast show" + (isError ? " error" : "");
            setTimeout(function(){ toast.className = toast.className.replace("show",""); }, 3000);
        }
        window.onload = function() {
            <% if (request.getAttribute("success") != null) { %>
            showToast("<%= request.getAttribute("success") %>");
            <% } else if (request.getAttribute("error") != null) { %>
            showToast("<%= request.getAttribute("error") %>", true);
            <% } %>
        }
        function confirmDelete(accountNo) {
            if (confirm("Are you sure you want to delete this customer?")) {
                document.getElementById("deleteForm-" + accountNo).submit();
            }
        }
    </script>
</head>
<body>
<div id="toast" class="toast"></div>

<h2 class="page-title">Edit Customer</h2>

<div class="container">
    <div class="form-section">
        <form action="editCustomer" method="post">
            <label>Customer ID (Account No):</label>
            <input type="number" name="account_no"
                   value="<%= request.getParameter("account_no") != null ? request.getParameter("account_no") : "" %>" required>
            <input type="submit" name="search" value="Search">
            <br><br>

            <label>Account Number:</label>
            <input type="text" name="account_number"
                   value="<%= request.getAttribute("account_number") != null ? request.getAttribute("account_number") : "" %>"
                   placeholder="ACC-0001"><br><br>

            <label>Name:</label>
            <input type="text" name="name"
                   value="<%= request.getAttribute("name") != null ? request.getAttribute("name") : "" %>"><br><br>

            <label>Age:</label>
            <input type="number" name="age"
                   value="<%= request.getAttribute("age") != null ? request.getAttribute("age") : "" %>" min="1" max="120"><br><br>

            <label>Address:</label>
            <input type="text" name="address"
                   value="<%= request.getAttribute("address") != null ? request.getAttribute("address") : "" %>"><br><br>

            <label>Telephone:</label>
            <input type="text" name="telephone"
                   value="<%= request.getAttribute("telephone") != null ? request.getAttribute("telephone") : "" %>"><br><br>

            <label>Email:</label>
            <input type="email" name="email"
                   value="<%= request.getAttribute("email") != null ? request.getAttribute("email") : "" %>"><br><br>

            <input type="submit" name="update" value="Update Customer">
            <a href="dashboard.jsp" style="text-decoration:none;">
                <input type="button" value="Back to Dashboard" style="margin-left:10px;">
            </a>
        </form>
    </div>

    <div class="table-section">
        <h3>All Customers</h3>
        <table>
            <tr>
                <th>Account No</th>
                <th>Account #</th>
                <th>Name</th>
                <th>Address</th>
                <th>Telephone</th>
                <th>Email</th>
                <th>Action</th>
            </tr>
            <% for (Customer c : customers) { %>
            <tr>
                <td><%= c.getAccountNo() %></td>
                <td><%= c.getAccountNumber() != null ? c.getAccountNumber() : "" %></td>
                <td><%= c.getName() %></td>
                <td><%= c.getAddress() %></td>
                <td><%= c.getTelephone() %></td>
                <td><%= c.getEmail() != null ? c.getEmail() : "" %></td>
                <td>
                    <form id="deleteForm-<%= c.getAccountNo() %>" action="editCustomer" method="post" style="display:inline;">
                        <input type="hidden" name="account_no" value="<%= c.getAccountNo() %>">
                        <input type="hidden" name="delete" value="true">
                        <button type="button" class="delete-btn" onclick="confirmDelete(<%= c.getAccountNo() %>)">Delete</button>
                    </form>
                </td>
            </tr>
            <% } %>
        </table>
    </div>
</div>
</body>
</html>
