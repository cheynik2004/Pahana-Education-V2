package servlet;

import dao.CustomerDAO;
import model.Customer;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class EditCustomerServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("search") != null ? "search" :
                        request.getParameter("update") != null ? "update" :
                        request.getParameter("delete") != null ? "delete" : "";

        String accountNoStr = request.getParameter("account_no");

        if (accountNoStr == null || accountNoStr.trim().isEmpty()) {
            request.setAttribute("error", "Account No is required.");
            forwardWithCustomers(request, response);
            return;
        }

        int accountNo;
        try {
            accountNo = Integer.parseInt(accountNoStr);
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Invalid Account No.");
            forwardWithCustomers(request, response);
            return;
        }

        CustomerDAO dao = new CustomerDAO();

        switch (action) {
            case "search":
                Customer found = dao.getCustomer(accountNo);
                if (found != null) {
                    request.setAttribute("name",          found.getName());
                    request.setAttribute("address",       found.getAddress());
                    request.setAttribute("telephone",     found.getTelephone());
                    request.setAttribute("email",         found.getEmail());
                    request.setAttribute("age",           found.getAge());
                    request.setAttribute("account_number", found.getAccountNumber());
                    request.setAttribute("selectedCustomer", found);
                } else {
                    request.setAttribute("error", "Customer not found.");
                }
                break;

            case "update":
                String name     = request.getParameter("name");
                String address  = request.getParameter("address");
                String telephone = request.getParameter("telephone");
                String email    = request.getParameter("email");
                String ageStr   = request.getParameter("age");
                String accountNumber = request.getParameter("account_number");
                int age = 0;
                try { age = Integer.parseInt(ageStr); } catch (Exception ignored) {}

                Customer upd = new Customer();
                upd.setAccountNo(accountNo);
                upd.setAccountNumber(accountNumber != null && !accountNumber.isEmpty()
                        ? accountNumber : "ACC-" + String.format("%04d", accountNo));
                upd.setName(name);
                upd.setAge(age);
                upd.setAddress(address);
                upd.setTelephone(telephone);
                upd.setEmail(email != null ? email : "");

                boolean success = dao.updateCustomer(upd);
                request.setAttribute("selectedCustomer", upd);
                if (success) {
                    request.setAttribute("success", "Customer updated successfully!");
                } else {
                    request.setAttribute("error", "Error updating customer.");
                }
                break;

            case "delete":
                boolean deleted = dao.deleteCustomer(accountNo);
                if (deleted) {
                    request.setAttribute("success", "Customer deleted successfully!");
                } else {
                    request.setAttribute("error", "Error deleting customer.");
                }
                break;
        }

        forwardWithCustomers(request, response);
    }

    private void forwardWithCustomers(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Reload all customers for the table display
        request.getRequestDispatcher("editCustomer.jsp").forward(request, response);
    }
}
