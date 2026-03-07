<%-- Help Page for Pahana Edu Billing System --%>
<!DOCTYPE html>
<html>
<head>
    <title>Help - Pahana Edu</title>
    <link rel="stylesheet" type="text/css" href="CSS/help.css">
</head>
<body>
<h2>Help &amp; Guidelines</h2>

<div class="help-box">
    <ul>
        <li><b>Login:</b> Use your provided username and password to access the system.</li>
        <li><b>Dashboard:</b> Navigate to Customers, Books, Billing, and other sections.</li>
        <li><b>Add Customer:</b> Register new customers. Enter Customer ID (numeric), optional Account Number (e.g. ACC-0001), name, age, address, telephone, and email.</li>
        <li><b>Edit / View Customers:</b> Search by Customer ID to update or delete customer information. The full customer table is shown below the form.</li>
        <li><b>Manage Books:</b> Add new books with name, description, and price. Edit or delete existing books. Books replace the old "Items" in the system.</li>
        <li><b>Generate Bill:</b> Search for a customer by Account Number or select from the list. Then enter quantities for the books you want to bill. The system supports multiple books per bill. The grand total is calculated live.</li>
        <li><b>Bill View:</b> After generating a bill, view full details including all line items. You can print or download the bill.</li>
        <li><b>Bill History:</b> View all past bills with their totals and dates. Download any bill as a text file.</li>
        <li><b>Logout:</b> Always log out when you finish using the system.</li>
    </ul>
</div>

<div class="button-group">
    <a href="dashboard.jsp" style="text-decoration:none;">
        <input type="button" value="Back to Dashboard">
    </a>
</div>
</body>
</html>
