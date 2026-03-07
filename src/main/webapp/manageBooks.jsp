<%@ page language="java" import="java.util.List,model.Book" %>
<!DOCTYPE html>
<html>
<head>
    <title>Manage Books</title>
    <link rel="stylesheet" type="text/css" href="CSS/manageBooks.css">
    <link rel="stylesheet" type="text/css" href="CSS/validation.css">
</head>
<body>
<div id="validation" class="validation"></div>

<h2 class="page-title">Manage Books</h2>

<% if (request.getAttribute("success") != null) { %>
<script>
    window.onload = function() { showValidation("<%= request.getAttribute("success") %>"); }
</script>
<% } %>

<!-- Add Book -->
<form action="book" method="post" class="form-box">
    <input type="hidden" name="action" value="add">
    <label>Book Name:</label>
    <input type="text" name="name" required>

    <label>Description:</label>
    <input type="text" name="description" placeholder="Brief description (optional)">

    <label>Price (Rs.):</label>
    <input type="number" step="0.01" name="price" required>

    <div class="button-group">
        <input type="submit" value="Add Book">
        <a href="dashboard.jsp" style="text-decoration:none;">
            <input type="button" value="Back">
        </a>
    </div>
</form>

<hr>

<!-- Edit Book (pre-filled when edit link clicked) -->
<%
    model.Book editBook = (model.Book) request.getAttribute("editBook");
    if (editBook != null) {
%>
<h3 class="table-title">Edit Book</h3>
<form action="book" method="post" class="form-box">
    <input type="hidden" name="action" value="update">
    <input type="hidden" name="book_id" value="<%= editBook.getId() %>">

    <label>Book Name:</label>
    <input type="text" name="name" value="<%= editBook.getName() %>" required>

    <label>Description:</label>
    <input type="text" name="description" value="<%= editBook.getDescription() != null ? editBook.getDescription() : "" %>">

    <label>Price (Rs.):</label>
    <input type="number" step="0.01" name="price" value="<%= editBook.getPrice() %>" required>

    <div class="button-group">
        <input type="submit" value="Update Book">
    </div>
</form>
<hr>
<% } %>

<!-- Books Table -->
<h3 class="table-title">Existing Books</h3>
<div class="table-container">
    <table>
        <thead>
        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Description</th>
            <th>Price (Rs.)</th>
            <th>Action</th>
        </tr>
        </thead>
        <tbody>
        <%
            List<Book> books = (List<Book>) request.getAttribute("books");
            if (books != null) {
                for (Book book : books) {
        %>
        <tr>
            <td><%= book.getId() %></td>
            <td><%= book.getName() %></td>
            <td><%= book.getDescription() != null ? book.getDescription() : "" %></td>
            <td><%= String.format("%.2f", book.getPrice()) %></td>
            <td>
                <a href="book?action=edit&id=<%= book.getId() %>" class="edit-link">Edit</a>
                &nbsp;|&nbsp;
                <form action="book" method="post" style="display:inline;">
                    <input type="hidden" name="action" value="delete">
                    <input type="hidden" name="book_id" value="<%= book.getId() %>">
                    <button type="submit" class="delete-btn"
                            onclick="return confirm('Delete this book?');">Delete</button>
                </form>
            </td>
        </tr>
        <%      }
        }
        %>
        </tbody>
    </table>
</div>

<script>
    function showValidation(message) {
        let v = document.getElementById("validation");
        v.innerText = message;
        v.className = "validation show";
        setTimeout(function(){ v.className = v.className.replace("show", ""); }, 3000);
    }
</script>
</body>
</html>
