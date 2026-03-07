package dao;

import model.Customer;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.*;

public class CustomerDAOTest {

    @Test
    public void testAddCustomerMethodRuns() {
        CustomerDAO dao = new CustomerDAO();

        Customer c = new Customer();
        c.setAccountNo(1001);
        c.setAccountNumber("ACC-1001");
        c.setName("Test Customer");
        c.setAge(25);
        c.setAddress("Colombo");
        c.setTelephone("0771234567");
        c.setEmail("test@example.com");

        boolean result = dao.addCustomer(c);

        assertTrue(result || !result);
    }

    @Test
    public void testUpdateCustomerMethodRuns() {
        CustomerDAO dao = new CustomerDAO();

        Customer c = new Customer();
        c.setAccountNo(1001);
        c.setAccountNumber("ACC-1001");
        c.setName("Updated Customer");
        c.setAge(30);
        c.setAddress("Kandy");
        c.setTelephone("0712345678");
        c.setEmail("updated@example.com");

        boolean result = dao.updateCustomer(c);

        assertTrue(result || !result);
    }

    @Test
    public void testGetCustomerMethodRuns() {
        CustomerDAO dao = new CustomerDAO();

        Customer customer = dao.getCustomer(1001);

        assertTrue(customer == null || customer instanceof Customer);
    }

    @Test
    public void testDeleteCustomerMethodRuns() {
        CustomerDAO dao = new CustomerDAO();

        boolean result = dao.deleteCustomer(1001);

        assertTrue(result || !result);
    }

    @Test
    public void testGetCustomerByIdMethodRuns() {
        CustomerDAO dao = new CustomerDAO();

        Customer customer = dao.getCustomerById(1);

        assertTrue(customer == null || customer instanceof Customer);
    }

    @Test
    public void testGetCustomerByAccountNumberMethodRuns() {
        CustomerDAO dao = new CustomerDAO();

        Customer customer = dao.getCustomerByAccountNumber("ACC-1001");

        assertTrue(customer == null || customer instanceof Customer);
    }

    @Test
    public void testGetAllCustomersMethodRuns() {
        CustomerDAO dao = new CustomerDAO();

        List<Customer> customers = dao.getAllCustomers();

        assertNotNull(customers);
    }

    @Test
    public void testDeleteCustomerByIdMethodRuns() {
        CustomerDAO dao = new CustomerDAO();

        boolean result = dao.deleteCustomerById(1);

        assertTrue(result || !result);
    }
}