package servlet;

import dao.BookDAO;
import model.Book;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

/**
 * BookServlet - manages books (replaces ItemServlet from Pahana-Education).
 * Adds description field and edit functionality from the bookshop.
 */
public class BookServlet extends HttpServlet {

    private final BookDAO bookDAO = new BookDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "edit":
                int editId = Integer.parseInt(request.getParameter("id"));
                Book book = bookDAO.getBookById(editId);
                request.setAttribute("editBook", book);
                // fall through to show list + edit form
            case "list":
            default:
                request.setAttribute("books", bookDAO.getAllBooks());
                request.getRequestDispatcher("manageBooks.jsp").forward(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        if (action == null) action = "";
        String successMsg = null;

        switch (action) {
            case "add":
                String name = request.getParameter("name");
                String desc = request.getParameter("description");
                double price = Double.parseDouble(request.getParameter("price"));
                bookDAO.addBook(new Book(0, name, desc, price));
                successMsg = "Book added successfully!";
                break;

            case "update":
                int bookId    = Integer.parseInt(request.getParameter("book_id"));
                String uName  = request.getParameter("name");
                String uDesc  = request.getParameter("description");
                double uPrice = Double.parseDouble(request.getParameter("price"));
                bookDAO.updateBook(new Book(bookId, uName, uDesc, uPrice));
                successMsg = "Book updated successfully!";
                break;

            case "delete":
                int delId = Integer.parseInt(request.getParameter("book_id"));
                bookDAO.deleteBook(delId);
                successMsg = "Book deleted!";
                break;
        }

        request.setAttribute("books", bookDAO.getAllBooks());
        if (successMsg != null) request.setAttribute("success", successMsg);
        request.getRequestDispatcher("manageBooks.jsp").forward(request, response);
    }
}
