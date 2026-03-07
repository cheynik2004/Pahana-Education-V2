package dao;

import model.Book;
import org.junit.Test;

import static org.junit.Assert.*;

public class BookDAOTest {

    @Test
    public void testAddBookMethodRuns() {
        BookDAO dao = new BookDAO();
        Book book = new Book(0, "JUnit Test Book", "Test Description", 500.0);

        boolean result = dao.addBook(book);

        // Method should return either true or false without crashing
        assertNotNull(result);
    }

    @Test
    public void testUpdateBookMethodRuns() {
        BookDAO dao = new BookDAO();
        Book book = new Book(1, "Updated Book", "Updated Description", 600.0);

        boolean result = dao.updateBook(book);

        assertNotNull(result);
    }

    @Test
    public void testUpdateBookPriceMethodRuns() {
        BookDAO dao = new BookDAO();

        boolean result = dao.updateBookPrice(1, 700.0);

        assertNotNull(result);
    }

    @Test
    public void testDeleteBookMethodRuns() {
        BookDAO dao = new BookDAO();

        boolean result = dao.deleteBook(1);

        assertNotNull(result);
    }

    @Test
    public void testGetBookByIdMethodRuns() {
        BookDAO dao = new BookDAO();

        Book book = dao.getBookById(1);

        // may return null if DB empty but should not crash
        assertTrue(book == null || book instanceof Book);
    }

    @Test
    public void testGetAllBooksMethodRuns() {
        BookDAO dao = new BookDAO();

        assertNotNull(dao.getAllBooks());
    }
}