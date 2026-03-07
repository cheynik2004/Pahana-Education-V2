package servlet;

import dao.BillDAO;
import model.Bill;
import org.junit.Test;

import javax.servlet.RequestDispatcher;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.StringWriter;
import java.lang.reflect.Proxy;
import java.util.HashMap;
import java.util.Map;

import static org.junit.Assert.*;

public class BillHistoryServletTest {

    @Test
    public void testDoGetForwardsToBillHistoryJsp() throws Exception {
        BillHistoryServlet servlet = new BillHistoryServlet();
        FakeDispatcher dispatcher = new FakeDispatcher();

        HttpServletRequest request = createRequest(dispatcher);
        HttpServletResponse response = createResponse();

        servlet.doGet(request, response);

        assertTrue(dispatcher.forwardCalled);
        assertEquals("billHistory.jsp", dispatcher.path);
        assertNotNull(dispatcher.attributes.get("bills"));
    }

    private HttpServletRequest createRequest(FakeDispatcher dispatcher) {
        return (HttpServletRequest) Proxy.newProxyInstance(
                HttpServletRequest.class.getClassLoader(),
                new Class[]{HttpServletRequest.class},
                (proxy, method, args) -> {
                    switch (method.getName()) {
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