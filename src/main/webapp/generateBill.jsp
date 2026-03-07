<%@ page contentType="text/html;charset=UTF-8" language="java"
         import="dao.CustomerDAO,dao.BookDAO,model.Customer,model.Book,java.util.List" %>
<%
    List<Customer> customers = (List<Customer>) request.getAttribute("customers");
    List<Book>     books     = (List<Book>)     request.getAttribute("books");
    if (customers == null) customers = new java.util.ArrayList<>();
    if (books == null)     books     = new java.util.ArrayList<>();
%>
<!DOCTYPE html>
<html>
<head>
    <title>Generate Bill</title>
    <link rel="stylesheet" type="text/css" href="CSS/generateBill.css">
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

        function searchCustomer() {
            const acct = document.getElementById("accountSearch").value.trim();
            if (!acct) { showToast("Please enter an account number", true); return; }

            fetch("bill?action=searchCustomer&accountNumber=" + encodeURIComponent(acct))
                .then(r => r.json())
                .then(data => {
                    if (data.success) {
                        const c = data.customer;
                        document.getElementById("customerInfo").style.display = "block";
                        document.getElementById("customerDetails").innerHTML =
                            "<b>Account No:</b> " + c.accountNo + "&nbsp;&nbsp;" +
                            "<b>Account #:</b> " + c.accountNumber + "<br>" +
                            "<b>Name:</b> " + c.name + "&nbsp;&nbsp;" +
                            "<b>Telephone:</b> " + c.telephone + "<br>" +
                            "<b>Address:</b> " + c.address +
                            (c.email ? "<br><b>Email:</b> " + c.email : "");
                        document.getElementById("selectedCustomerId").value  = c.id;
                        document.getElementById("selectedAccountNo").value   = c.accountNo;
                    } else {
                        showToast(data.message || "Customer not found", true);
                        document.getElementById("customerInfo").style.display = "none";
                        document.getElementById("selectedCustomerId").value = "";
                        document.getElementById("selectedAccountNo").value  = "";
                    }
                })
                .catch(() => showToast("Search failed. Try again.", true));
        }

        function updateTotal() {
            let total = 0;
            document.querySelectorAll("input[data-price]").forEach(function(inp) {
                const qty = parseInt(inp.value) || 0;
                const price = parseFloat(inp.dataset.price) || 0;
                const lineEl = document.getElementById("line_" + inp.dataset.bookid);
                const lineTotal = qty * price;
                if (lineEl) lineEl.innerText = "Rs. " + lineTotal.toFixed(2);
                total += lineTotal;
            });
            document.getElementById("grandTotal").innerText = "Rs. " + total.toFixed(2);
        }

        function validateForm() {
            if (!document.getElementById("selectedCustomerId").value) {
                showToast("Please search and select a customer first", true); return false;
            }
            let hasItem = false;
            document.querySelectorAll("input[data-price]").forEach(function(inp) {
                if ((parseInt(inp.value) || 0) > 0) hasItem = true;
            });
            if (!hasItem) {
                showToast("Please enter quantity for at least one book", true); return false;
            }
            return true;
        }
    </script>
</head>
<body>
<div id="toast" class="toast"></div>

<h2>Generate Bill</h2>

<div class="search-box">
    <h3 class="section-title">Customer Search</h3>
    <div class="search-row">
        <label>Account No or ACC-XXXX:</label>
        <input type="text" id="accountSearch" placeholder="e.g. 1 or ACC-0001">
        <input type="button" value="Search Customer" onclick="searchCustomer()">
    </div>

    <div id="customerInfo" class="customer-found" style="display:none;">
        <span class="found-badge">✓ Customer Found</span>
        <div id="customerDetails" class="customer-details"></div>
    </div>

    <div class="select-row">
        <label>Or select from list:</label>
        <select id="customerSelect" onchange="preselectCustomer(this.value)">
            <option value="">-- select --</option>
            <% for (Customer c : customers) { %>
            <option value="<%= c.getAccountNo() %>"><%= c.getAccountNo() %> – <%= c.getName() %> (<%= c.getAccountNumber() != null ? c.getAccountNumber() : "" %>)</option>
            <% } %>
        </select>
    </div>
</div>

<form action="bill" method="post" onsubmit="return validateForm()">
    <input type="hidden" id="selectedCustomerId" name="customerId" value="">
    <input type="hidden" id="selectedAccountNo"  name="account_no"  value="">

    <div class="books-section">
        <h3 class="section-title centered">Select Books &amp; Quantities</h3>

        <div class="table-wrapper">
            <table>
                <thead>
                <tr>
                    <th>Book Name</th>
                    <th>Description</th>
                    <th>Price (Rs.)</th>
                    <th>Quantity</th>
                    <th>Line Total</th>
                </tr>
                </thead>
                <tbody>
                <% for (Book book : books) { %>
                <tr>
                    <td><%= book.getName() %></td>
                    <td class="desc-cell"><%= book.getDescription() != null ? book.getDescription() : "" %></td>
                    <td>Rs. <%= String.format("%.2f", book.getPrice()) %></td>
                    <td>
                        <input type="number"
                               name="quantity_<%= book.getId() %>"
                               data-price="<%= book.getPrice() %>"
                               data-bookid="<%= book.getId() %>"
                               value="0" min="0" max="999"
                               oninput="updateTotal()"
                               class="qty-input">
                    </td>
                    <td id="line_<%= book.getId() %>">Rs. 0.00</td>
                </tr>
                <% } %>
                </tbody>
                <tfoot>
                <tr class="grand-total-row">
                    <td colspan="4" class="grand-total-label">Grand Total:</td>
                    <td id="grandTotal">Rs. 0.00</td>
                </tr>
                </tfoot>
            </table>
        </div>
    </div>

    <div class="form-actions">
        <input type="submit" value="Generate Bill" class="btn-generate">
        <a href="dashboard.jsp" style="text-decoration:none;">
            <input type="button" value="Back" class="btn-back">
        </a>
    </div>
</form>

<script>
    function preselectCustomer(accountNoVal) {
        if (!accountNoVal) return;
        fetch("bill?action=searchCustomer&account_no=" + encodeURIComponent(accountNoVal))
            .then(r => r.json())
            .then(data => {
                if (data.success) {
                    const c = data.customer;
                    document.getElementById("customerInfo").style.display = "block";
                    document.getElementById("customerDetails").innerHTML =
                        "<b>Account No:</b> " + c.accountNo + "&nbsp;&nbsp;" +
                        "<b>Account #:</b> " + c.accountNumber + "<br>" +
                        "<b>Name:</b> " + c.name + "&nbsp;&nbsp;" +
                        "<b>Telephone:</b> " + c.telephone;
                    document.getElementById("selectedCustomerId").value = c.id;
                    document.getElementById("selectedAccountNo").value  = c.accountNo;
                    document.getElementById("accountSearch").value = c.accountNumber || c.accountNo;
                }
            });
    }
</script>
</body>
</html>
