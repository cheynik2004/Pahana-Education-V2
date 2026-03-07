<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Add Customer</title>
    <link rel="stylesheet" type="text/css" href="./CSS/addCustomer.css">
    <link rel="stylesheet" type="text/css" href="./CSS/validation.css">
    <script>
        function showToast(message, isError = false) {
            let toast = document.getElementById("toast");
            toast.innerText = message;
            toast.className = "toast show" + (isError ? " error" : "");
            setTimeout(function(){
                toast.className = toast.className.replace("show", "");
            }, 3000);
        }
        window.onload = function() {
            <% if (request.getAttribute("success") != null) { %>
            showToast("<%= request.getAttribute("success") %>");
            <% } else if (request.getAttribute("error") != null) { %>
            showToast("<%= request.getAttribute("error") %>", true);
            <% } %>

            // Auto-fill account_number from account_no
            document.getElementById("account_no").addEventListener("input", function() {
                let val = parseInt(this.value);
                if (!isNaN(val)) {
                    document.getElementById("account_number").value =
                        "ACC-" + String(val).padStart(4, "0");
                }
            });
        }
    </script>
</head>
<body>
<div id="toast" class="toast"></div>

<h2>Add New Customer</h2>
<form action="addCustomer" method="post">

    <label for="account_no">Customer ID (Account No)</label>
    <input type="number" id="account_no" name="account_no" required>

    <label for="account_number">Account Number (e.g. ACC-0001)</label>
    <input type="text" id="account_number" name="account_number" placeholder="ACC-0001">

    <label for="name">Name</label>
    <input type="text" id="name" name="name" required>

    <label for="age">Age</label>
    <input type="number" id="age" name="age" min="1" max="120">

    <label for="address">Address</label>
    <input type="text" id="address" name="address" required>

    <label for="telephone">Telephone</label>
    <input type="text" id="telephone" name="telephone" required>

    <label for="email">Email</label>
    <input type="email" id="email" name="email">

    <div class="button-group">
        <input type="submit" value="Add Customer">
        <input type="button" value="Cancel" onclick="window.location.href='dashboard.jsp'">
    </div>
</form>
</body>
</html>
