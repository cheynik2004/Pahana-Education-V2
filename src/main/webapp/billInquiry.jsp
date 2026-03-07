<%@ page contentType="text/html;charset=UTF-8" language="java"
         import="model.Bill,model.BillItem,model.Customer,model.Book,dao.BookDAO,java.util.List" %>
<%
    Bill bill     = (Bill)     request.getAttribute("bill");
    Customer customer = (Customer) request.getAttribute("customer");
    if (bill == null) {
        response.sendRedirect("bill");
        return;
    }
    BookDAO bookDAO = new BookDAO();
    List<BillItem> items = bill.getItems();
%>
<!DOCTYPE html>
<html>
<head>
    <title>Bill - <%= bill.getBillNo() %></title>
    <link rel="stylesheet" type="text/css" href="CSS/billView.css">
</head>
<body>
<h2>Bill Generated Successfully</h2>

<div class="bill-container">
    <div class="bill-header">
        <h3>PAHANA EDU BILLING SYSTEM</h3>
        <p class="bill-tagline">Your Knowledge Partner</p>
    </div>

    <div class="bill-info">
        <div class="bill-info-block">
            <h4>Customer Details</h4>
            <% if (customer != null) { %>
            <p><b>Account No:</b> <%= customer.getAccountNo() %></p>
            <p><b>Account #:</b>  <%= customer.getAccountNumber() != null ? customer.getAccountNumber() : "" %></p>
            <p><b>Name:</b>       <%= customer.getName() %></p>
            <p><b>Address:</b>    <%= customer.getAddress() %></p>
            <p><b>Telephone:</b>  <%= customer.getTelephone() %></p>
            <% if (customer.getEmail() != null && !customer.getEmail().isEmpty()) { %>
            <p><b>Email:</b>      <%= customer.getEmail() %></p>
            <% } %>
            <% } else { %>
            <p><b>Name:</b> <%= bill.getCustomerName() %></p>
            <% } %>
        </div>
        <div class="bill-info-block">
            <h4>Bill Details</h4>
            <p><b>Bill No:</b>   <%= bill.getBillNo() %></p>
            <p><b>Date:</b>      <%= bill.getGeneratedDate() != null
                    ? bill.getGeneratedDate().toString().substring(0,19)
                    : new java.util.Date().toString() %></p>
            <p><b>Status:</b>    <span class="status-paid">PAID</span></p>
        </div>
    </div>

    <table>
        <thead>
        <tr>
            <th>Book</th>
            <th>Qty</th>
            <th>Unit Price</th>
            <th>Line Total</th>
        </tr>
        </thead>
        <tbody>
        <%
            double grandTotal = 0;
            if (items != null) {
                for (BillItem item : items) {
                    Book book = bookDAO.getBookById(item.getBookId());
                    double lineTotal = item.getPrice() * item.getQuantity();
                    grandTotal += lineTotal;
        %>
        <tr>
            <td><%= book != null ? book.getName() : "Book #" + item.getBookId() %></td>
            <td><%= item.getQuantity() %></td>
            <td>Rs. <%= String.format("%.2f", item.getPrice()) %></td>
            <td>Rs. <%= String.format("%.2f", lineTotal) %></td>
        </tr>
        <%      }
        }
        %>
        </tbody>
        <tfoot>
        <tr class="total-row">
            <td colspan="3" class="total-label"><b>TOTAL:</b></td>
            <td><b>Rs. <%= String.format("%.2f", bill.getTotal()) %></b></td>
        </tr>
        </tfoot>
    </table>

    <p class="thank-you">Thank you for your business!</p>

    <div class="bill-actions">
        <button class="btn btn-primary" onclick="window.print()">Print Bill</button>

        <form action="bill" method="post" style="display:inline;">
            <input type="hidden" name="action"   value="download">
            <input type="hidden" name="bill_no"  value="<%= bill.getBillNo() %>">
            <input type="submit" value="Download Bill" class="btn btn-info">
        </form>

        <a href="bill"          class="btn btn-secondary">Generate Another</a>
        <a href="billHistory"   class="btn btn-secondary">Bill History</a>
        <a href="dashboard.jsp" class="btn btn-secondary">Dashboard</a>
    </div>
</div>

<script>
    window.onload = function() {
        const urlParams = new URLSearchParams(window.location.search);
        if (urlParams.get('print') === 'true') {
            if (confirm('Bill generated! Would you like to print it now?')) {
                window.print();
            }
        }
    };
</script>
</body>
</html>
