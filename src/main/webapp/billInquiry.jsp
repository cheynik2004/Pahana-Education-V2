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
    <link rel="stylesheet" type="text/css" href="CSS/billInquiry.css">
    <style>
        .bill-container { max-width:700px;margin:30px auto;background:#fff;
            padding:30px;border-radius:10px;box-shadow:0 2px 12px rgba(0,0,0,0.1); }
        .bill-header { text-align:center;border-bottom:2px solid #333;padding-bottom:16px;margin-bottom:24px; }
        .bill-header h3 { margin:0 0 6px 0;font-size:22px;color:#1976d2; }
        .bill-info { display:flex;justify-content:space-between;margin-bottom:24px;gap:20px;flex-wrap:wrap; }
        .bill-info div { flex:1;min-width:200px; }
        .bill-info h4 { color:#555;border-bottom:1px solid #ddd;padding-bottom:6px;margin-bottom:10px; }
        .bill-info p  { margin:4px 0;color:#333;font-size:14px; }
        table { width:100%;border-collapse:collapse;margin:16px 0; }
        th,td { border:1px solid #ccc;padding:10px 12px;text-align:left; }
        th { background:#e3eafc;font-weight:bold; }
        .total-row { font-weight:bold;background:#e8f0fe; }
        .bill-actions { text-align:center;margin-top:24px; }
        .btn { display:inline-block;padding:10px 20px;margin:6px;border:none;border-radius:8px;
               cursor:pointer;font-size:14px;text-decoration:none; }
        .btn-primary   { background:#1976d2;color:#fff; }
        .btn-secondary { background:#757575;color:#fff; }
        .btn-info      { background:#0288d1;color:#fff; }
        .btn:hover { opacity:0.88; }
        @media print {
            .bill-actions { display:none !important; }
            body { background:#fff; }
            .bill-container { box-shadow:none;margin:0;padding:10px; }
        }
    </style>
</head>
<body>
<h2>Bill Generated Successfully</h2>
<div class="bill-container">
    <div class="bill-header">
        <h3>PAHANA EDU BILLING SYSTEM</h3>
        <p style="color:#666;margin:0;">Your Knowledge Partner</p>
    </div>

    <div class="bill-info">
        <div>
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
        <div>
            <h4>Bill Details</h4>
            <p><b>Bill No:</b>   <%= bill.getBillNo() %></p>
            <p><b>Date:</b>      <%= bill.getGeneratedDate() != null
                    ? bill.getGeneratedDate().toString().substring(0,19)
                    : new java.util.Date().toString() %></p>
            <p><b>Status:</b>    <span style="color:#2e7d32;font-weight:bold;">PAID</span></p>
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
            <td colspan="3" style="text-align:right;"><b>TOTAL:</b></td>
            <td><b>Rs. <%= String.format("%.2f", bill.getTotal()) %></b></td>
        </tr>
        </tfoot>
    </table>

    <p style="text-align:center;color:#888;font-size:13px;">Thank you for your business!</p>

    <div class="bill-actions">
        <button class="btn btn-primary" onclick="window.print()">🖨️ Print Bill</button>

        <form action="bill" method="post" style="display:inline;">
            <input type="hidden" name="action"   value="download">
            <input type="hidden" name="bill_no"  value="<%= bill.getBillNo() %>">
            <input type="submit" value="⬇ Download Bill" class="btn btn-info">
        </form>

        <a href="bill.jsp" class="btn btn-secondary">Generate Another</a>
        <a href="billHistory" class="btn btn-secondary">Bill History</a>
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
