<%@ page contentType="text/html;charset=UTF-8" language="java" import="java.util.List,model.Bill" %>
<!DOCTYPE html>
<html>
<head>
    <title>Bill History</title>
    <link rel="stylesheet" type="text/css" href="CSS/billHistory.css">
</head>
<body>
<h2>Bill History</h2>

<div class="container">
    <table class="bills-table">
        <thead>
        <tr>
            <th>Bill No</th>
            <th>Customer Account</th>
            <th>Customer Name</th>
            <th>Total Amount</th>
            <th>Date</th>
            <th>Actions</th>
        </tr>
        </thead>
        <tbody>
        <%
            List<Bill> bills = (List<Bill>) request.getAttribute("bills");
            if (bills != null && !bills.isEmpty()) {
                for (Bill bill : bills) {
        %>
        <tr>
            <td><%= bill.getBillNo() %></td>
            <td><%= bill.getAccountNo() %></td>
            <td><%= bill.getCustomerName() != null ? bill.getCustomerName() : "" %></td>
            <td>Rs. <%= String.format("%.2f", bill.getTotal()) %></td>
            <td><%= bill.getGeneratedDate() != null
                    ? bill.getGeneratedDate().toString().substring(0,16)
                    : (bill.getBillDate() != null ? bill.getBillDate().toString().substring(0,16) : "") %></td>
            <td>
                <a href="bill?action=view&id=<%= bill.getBillId() %>"
                   style="color:#1976d2;margin-right:8px;">View</a>
                <form action="bill" method="post" style="display:inline;">
                    <input type="hidden" name="action"  value="download">
                    <input type="hidden" name="bill_no" value="<%= bill.getBillNo() %>">
                    <input type="submit" value="Download"
                           class="btn btn-sm btn-primary"
                           style="padding:4px 10px;background:#1976d2;color:#fff;border:none;
                                  border-radius:6px;cursor:pointer;font-size:13px;">
                </form>
            </td>
        </tr>
        <%      }
            } else {
        %>
        <tr>
            <td colspan="6" class="no-data">No bills found</td>
        </tr>
        <%  } %>
        </tbody>
    </table>

    <div class="actions" style="display:flex;gap:10px;margin-top:20px;justify-content:center;">
        <a href="bill" style="text-decoration:none;">
            <input type="button" value="Generate New Bill" class="btn btn-primary">
        </a>
        <a href="dashboard.jsp" style="text-decoration:none;">
            <input type="button" value="Back to Dashboard" class="btn btn-secondary">
        </a>
    </div>
</div>
</body>
</html>
