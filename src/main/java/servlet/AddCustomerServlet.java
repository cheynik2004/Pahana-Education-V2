package servlet;

import dao.CustomerDAO;
import model.Customer;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class AddCustomerServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accountNoStr = request.getParameter("account_no");
        String name         = request.getParameter("name");
        String address      = request.getParameter("address");
        String telephone    = request.getParameter("telephone");
        String email        = request.getParameter("email");
        String ageStr       = request.getParameter("age");
        String accountNumber = request.getParameter("account_number");

        try {
            int accountNo = Integer.parseInt(accountNoStr);
            int age = (ageStr != null && !ageStr.isEmpty()) ? Integer.parseInt(ageStr) : 0;

            Customer c = new Customer();
            c.setAccountNo(accountNo);
            c.setAccountNumber(accountNumber != null && !accountNumber.isEmpty()
                    ? accountNumber : "ACC-" + String.format("%04d", accountNo));
            c.setName(name);
            c.setAge(age);
            c.setAddress(address);
            c.setTelephone(telephone);
            c.setEmail(email != null ? email : "");

            boolean success = new CustomerDAO().addCustomer(c);

            if (success) {
                request.setAttribute("success", "Customer added successfully!");
            } else {
                request.setAttribute("error", "Customer ID already exists or duplicate account number!");
            }
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Invalid Customer ID or Age.");
        }

        request.getRequestDispatcher("addCustomer.jsp").forward(request, response);
    }
}
