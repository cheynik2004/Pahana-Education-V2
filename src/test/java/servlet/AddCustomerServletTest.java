package servlet;

import org.junit.Test;

import javax.servlet.RequestDispatcher;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.lang.reflect.Proxy;
import java.util.HashMap;
import java.util.Map;

import static org.junit.Assert.*;

public class AddCustomerServletTest {

    @Test
    public void testDoPostInvalidCustomerId() throws Exception {
        AddCustomerServlet servlet = new AddCustomerServlet();
        FakeDispatcher dispatcher = new FakeDispatcher();

        Map<String, String> params = new HashMap<>();
        params.put("account_no", "abc"); // invalid int
        params.put("name", "John");
        params.put("address", "Colombo");
        params.put("telephone", "0771234567");
        params.put("email", "john@example.com");
        params.put("age", "25");
        params.put("account_number", "ACC-0001");

        HttpServletRequest request = createRequest(params, dispatcher);
        HttpServletResponse response = createResponse();

        servlet.doPost(request, response);

        assertTrue(dispatcher.forwardCalled);
        assertEquals("addCustomer.jsp", dispatcher.path);
        assertEquals("Invalid Customer ID or Age.", dispatcher.attributes.get("error"));
    }

    @Test
    public void testDoPostInvalidAge() throws Exception {
        AddCustomerServlet servlet = new AddCustomerServlet();
        FakeDispatcher dispatcher = new FakeDispatcher();

        Map<String, String> params = new HashMap<>();
        params.put("account_no", "1");
        params.put("name", "John");
        params.put("address", "Colombo");
        params.put("telephone", "0771234567");
        params.put("email", "john@example.com");
        params.put("age", "abc"); // invalid int
        params.put("account_number", "ACC-0001");

        HttpServletRequest request = createRequest(params, dispatcher);
        HttpServletResponse response = createResponse();

        servlet.doPost(request, response);

        assertTrue(dispatcher.forwardCalled);
        assertEquals("addCustomer.jsp", dispatcher.path);
        assertEquals("Invalid Customer ID or Age.", dispatcher.attributes.get("error"));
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
}