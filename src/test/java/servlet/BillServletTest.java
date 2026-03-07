package servlet;

import dao.BillDAO;
import dao.BookDAO;
import dao.CustomerDAO;
import model.Book;
import model.Customer;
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

public class BillServletTest {

    private BillServlet servlet;

    @Before
    public void setUp() throws Exception {
        servlet = new BillServlet();

        setField("billDAO", new FakeBillDAO());
        setField("customerDAO", new FakeCustomerDAO());
        setField("bookDAO", new FakeBookDAO());
    }

    @Test
    public void testDoGetDefaultForm() throws Exception {
        FakeDispatcher dispatcher = new FakeDispatcher();

        HttpServletRequest request = createRequest(new HashMap<>(), dispatcher);
        HttpServletResponse response = createResponse();

        servlet.doGet(request, response);

        assertTrue(dispatcher.forwardCalled);
        assertEquals("bill.jsp", dispatcher.path);
        assertNotNull(dispatcher.attributes.get("customers"));
        assertNotNull(dispatcher.attributes.get("books"));
    }

    @Test
    public void testDoGetFormAction() throws Exception {
        FakeDispatcher dispatcher = new FakeDispatcher();

        Map<String, String> params = new HashMap<>();
        params.put("action", "form");

        HttpServletRequest request = createRequest(params, dispatcher);
        HttpServletResponse response = createResponse();

        servlet.doGet(request, response);

        assertTrue(dispatcher.forwardCalled);
        assertEquals("bill.jsp", dispatcher.path);
        assertNotNull(dispatcher.attributes.get("customers"));
        assertNotNull(dispatcher.attributes.get("books"));
    }

    @Test
    public void testDoGetViewMissingId() throws Exception {
        FakeDispatcher dispatcher = new FakeDispatcher();

        Map<String, String> params = new HashMap<>();
        params.put("action", "view");

        HttpServletRequest request = createRequest(params, dispatcher);
        HttpServletResponse response = createResponse();

        servlet.doGet(request, response);

        assertTrue(dispatcher.forwardCalled);
        assertEquals("bill.jsp", dispatcher.path);
        assertEquals("Missing bill ID.", dispatcher.attributes.get("error"));
        assertNotNull(dispatcher.attributes.get("customers"));
        assertNotNull(dispatcher.attributes.get("books"));
    }

    @Test
    public void testDoGetViewInvalidId() throws Exception {
        FakeDispatcher dispatcher = new FakeDispatcher();

        Map<String, String> params = new HashMap<>();
        params.put("action", "view");
        params.put("id", "abc");

        HttpServletRequest request = createRequest(params, dispatcher);
        HttpServletResponse response = createResponse();

        servlet.doGet(request, response);

        assertTrue(dispatcher.forwardCalled);
        assertEquals("bill.jsp", dispatcher.path);
        assertEquals("Invalid bill ID.", dispatcher.attributes.get("error"));
        assertNotNull(dispatcher.attributes.get("customers"));
        assertNotNull(dispatcher.attributes.get("books"));
    }

    @Test
    public void testDoGetSearchCustomerNotFound() throws Exception {
        FakeDispatcher dispatcher = new FakeDispatcher();

        Map<String, String> params = new HashMap<>();
        params.put("action", "searchCustomer");
        params.put("accountNumber", "NOT_FOUND");

        FakeResponseWriter writer = new FakeResponseWriter();
        HttpServletRequest request = createRequest(params, dispatcher);
        HttpServletResponse response = createResponse(writer);

        servlet.doGet(request, response);

        assertFalse(dispatcher.forwardCalled);
        assertTrue(writer.output.contains("\"success\": false"));
        assertTrue(writer.output.contains("Customer not found"));
    }

    private void setField(String fieldName, Object value) throws Exception {
        Field field = BillServlet.class.getDeclaredField(fieldName);
        field.setAccessible(true);
        field.set(servlet, value);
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
        return createResponse(new FakeResponseWriter());
    }

    private HttpServletResponse createResponse(FakeResponseWriter writer) {
        return (HttpServletResponse) Proxy.newProxyInstance(
                HttpServletResponse.class.getClassLoader(),
                new Class[]{HttpServletResponse.class},
                (proxy, method, args) -> {
                    switch (method.getName()) {
                        case "getWriter":
                            return writer;
                        default:
                            return null;
                    }
                }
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

    private static class FakeResponseWriter extends java.io.PrintWriter {
        String output = "";

        FakeResponseWriter() {
            super(new java.io.StringWriter());
        }

        @Override
        public void write(String s) {
            output += s;
        }
    }

    private static class FakeBillDAO extends BillDAO {
    }

    private static class FakeCustomerDAO extends CustomerDAO {
        @Override
        public List<Customer> getAllCustomers() {
            return new ArrayList<>();
        }

        @Override
        public Customer getCustomerByAccountNumber(String accountNumber) {
            return null;
        }

        @Override
        public Customer getCustomer(int accountNo) {
            return null;
        }
    }

    private static class FakeBookDAO extends BookDAO {
        @Override
        public List<Book> getAllBooks() {
            return new ArrayList<>();
        }
    }
}