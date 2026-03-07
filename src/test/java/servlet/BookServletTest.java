package servlet;

import dao.BookDAO;
import model.Book;
import org.junit.Before;
import org.junit.Test;

import javax.servlet.RequestDispatcher;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.lang.reflect.Field;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.Assert.*;

public class BookServletTest {

    private BookServlet servlet;
    private FakeBookDAO fakeBookDAO;

    @Before
    public void setUp() throws Exception {
        servlet = new BookServlet();
        fakeBookDAO = new FakeBookDAO();

        Field field = BookServlet.class.getDeclaredField("bookDAO");
        field.setAccessible(true);
        field.set(servlet, fakeBookDAO);
    }

    @Test
    public void testDoGetDefaultList() throws Exception {
        FakeDispatcher dispatcher = new FakeDispatcher();

        HttpServletRequest request = createRequest(new HashMap<>(), dispatcher);
        HttpServletResponse response = createResponse();

        servlet.doGet(request, response);

        assertTrue(dispatcher.forwardCalled);
        assertEquals("manageBooks.jsp", dispatcher.path);
        assertNotNull(dispatcher.attributes.get("books"));
    }

    @Test
    public void testDoGetListAction() throws Exception {
        FakeDispatcher dispatcher = new FakeDispatcher();

        Map<String, String> params = new HashMap<>();
        params.put("action", "list");

        HttpServletRequest request = createRequest(params, dispatcher);
        HttpServletResponse response = createResponse();

        servlet.doGet(request, response);

        assertTrue(dispatcher.forwardCalled);
        assertEquals("manageBooks.jsp", dispatcher.path);
        assertNotNull(dispatcher.attributes.get("books"));
    }

    @Test
    public void testDoGetEditAction() throws Exception {
        FakeDispatcher dispatcher = new FakeDispatcher();

        Map<String, String> params = new HashMap<>();
        params.put("action", "edit");
        params.put("id", "1");

        HttpServletRequest request = createRequest(params, dispatcher);
        HttpServletResponse response = createResponse();

        servlet.doGet(request, response);

        assertTrue(dispatcher.forwardCalled);
        assertEquals("manageBooks.jsp", dispatcher.path);
        assertNotNull(dispatcher.attributes.get("editBook"));
        assertNotNull(dispatcher.attributes.get("books"));
    }

    private HttpServletRequest createRequest(Map<String, String> params, FakeDispatcher dispatcher) {
        return (HttpServletRequest) Proxy.newProxyInstance(
                HttpServletRequest.class.getClassLoader(),
                new Class[]{HttpServletRequest.class},
                (proxy, method, args) -> {
                    switch (method.getName()) {
                        case "getParameter":
                            return params.get((String) args[0]);
                        case "setAttribute":
                            dispatcher.attributes.put((String) args[0], args[1]);
                            return null;
                        case "getAttribute":
                            return dispatcher.attributes.get((String) args[0]);
                        case "getRequestDispatcher":
                            dispatcher.path = (String) args[0];
                            return dispatcher;
                        default:
                            return null;
                    }
                }
        );
    }

    private HttpServletResponse createResponse() {
        return (HttpServletResponse) Proxy.newProxyInstance(
                HttpServletResponse.class.getClassLoader(),
                new Class[]{HttpServletResponse.class},
                (proxy, method, args) -> null
        );
    }

    private static class FakeDispatcher implements RequestDispatcher {
        boolean forwardCalled = false;
        String path;
        Map<String, Object> attributes = new HashMap<>();

        @Override
        public void forward(javax.servlet.ServletRequest request, javax.servlet.ServletResponse response) {
            forwardCalled = true;
        }

        @Override
        public void include(javax.servlet.ServletRequest request, javax.servlet.ServletResponse response) {
        }
    }

    private static class FakeBookDAO extends BookDAO {
        private final List<Book> books = new ArrayList<>();

        FakeBookDAO() {
            books.add(new Book(1, "Java", "Basics", 1000.0));
            books.add(new Book(2, "Servlet", "Web", 2000.0));
        }

        @Override
        public Book getBookById(int id) {
            if (id == 1) {
                return books.get(0);
            }
            if (id == 2) {
                return books.get(1);
            }
            return null;
        }

        @Override
        public List<Book> getAllBooks() {
            return books;
        }
    }
}