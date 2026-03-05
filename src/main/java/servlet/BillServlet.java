package servlet;

import dao.BillDAO;
import dao.BookDAO;
import dao.CustomerDAO;
import model.Bill;
import model.BillItem;
import model.Book;
import model.Customer;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.*;

/**
 * BillServlet - combines Pahana-Education billing with bookshop multi-item billing.
 * Supports: generate multi-book bill, AJAX customer search by account number,
 * view bill, download bill, bill history.
 */
public class BillServlet extends HttpServlet {

    private final BillDAO     billDAO     = new BillDAO();
    private final CustomerDAO customerDAO = new CustomerDAO();
    private final BookDAO     bookDAO     = new BookDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        if (action == null) action = "form";

        switch (action) {
            case "searchCustomer":
                handleCustomerSearch(request, response);
                return;

            case "view":
                String idParam = request.getParameter("id");
                if (idParam == null) { showError(request, response, "Missing bill ID."); return; }
                try {
                    int id = Integer.parseInt(idParam);
                    Bill bill = billDAO.getBillById(id);
                    if (bill == null) { showError(request, response, "Bill not found."); return; }
                    Customer c = customerDAO.getCustomer(bill.getAccountNo());
                    if (c == null) c = customerDAO.getCustomerById(bill.getCustomerId());
                    request.setAttribute("bill", bill);
                    request.setAttribute("customer", c);
                    request.getRequestDispatcher("billInquiry.jsp").forward(request, response);
                } catch (NumberFormatException e) {
                    showError(request, response, "Invalid bill ID.");
                }
                return;

            case "download":
                downloadBill(request, response);
                return;

            case "form":
            default:
                loadBillForm(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        if ("download".equals(action)) { downloadBill(request, response); return; }

        try {
            // Resolve customer
            String customerIdStr = request.getParameter("customerId");
            String accountNoStr  = request.getParameter("account_no");

            Customer customer = null;
            if (customerIdStr != null && !customerIdStr.trim().isEmpty()) {
                customer = customerDAO.getCustomerById(Integer.parseInt(customerIdStr.trim()));
            }
            if (customer == null && accountNoStr != null && !accountNoStr.trim().isEmpty()) {
                customer = customerDAO.getCustomer(Integer.parseInt(accountNoStr.trim()));
            }

            if (customer == null) {
                request.setAttribute("error", "Customer not found. Please search again.");
                loadBillForm(request, response);
                return;
            }

            // Collect book quantities
            List<Book> allBooks = bookDAO.getAllBooks();
            List<BillItem> items = new ArrayList<>();
            double total = 0;

            for (Book book : allBooks) {
                String qtyParam = request.getParameter("quantity_" + book.getId());
                if (qtyParam != null && !qtyParam.trim().isEmpty()) {
                    try {
                        int qty = Integer.parseInt(qtyParam.trim());
                        if (qty > 0) {
                            BillItem bi = new BillItem();
                            bi.setBookId(book.getId());
                            bi.setQuantity(qty);
                            bi.setPrice(book.getPrice());
                            items.add(bi);
                            total += book.getPrice() * qty;
                        }
                    } catch (NumberFormatException ignored) {}
                }
            }

            if (items.isEmpty()) {
                request.setAttribute("error", "Please select at least one book with quantity > 0.");
                loadBillForm(request, response);
                return;
            }

            // Build and save bill
            Bill bill = new Bill();
            bill.setBillNo("BILL-" + System.currentTimeMillis());
            bill.setCustomerId(customer.getId());
            bill.setAccountNo(customer.getAccountNo());
            bill.setCustomerName(customer.getName());
            bill.setBillDate(new Date());
            bill.setGeneratedDate(java.time.LocalDateTime.now());
            bill.setTotal(total);
            bill.setItems(items);

            int billId = billDAO.saveBill(bill);

            if (billId > 0) {
                response.sendRedirect("bill?action=view&id=" + billId + "&print=true");
            } else {
                request.setAttribute("error", "Failed to save bill. Check database connection.");
                loadBillForm(request, response);
            }

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Unexpected error: " + e.getMessage());
            loadBillForm(request, response);
        }
    }

    // ─── Helpers ────────────────────────────────────────────────────────────

    private void loadBillForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("customers", customerDAO.getAllCustomers());
        request.setAttribute("books",     bookDAO.getAllBooks());
        request.getRequestDispatcher("bill.jsp").forward(request, response);
    }

    private void handleCustomerSearch(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        String accountNumber = request.getParameter("accountNumber");
        String accountNoStr  = request.getParameter("account_no");

        Customer customer = null;
        if (accountNumber != null && !accountNumber.trim().isEmpty()) {
            customer = customerDAO.getCustomerByAccountNumber(accountNumber.trim());
            if (customer == null) {
                try { customer = customerDAO.getCustomer(Integer.parseInt(accountNumber.trim())); }
                catch (NumberFormatException ignored) {}
            }
        } else if (accountNoStr != null && !accountNoStr.trim().isEmpty()) {
            try { customer = customerDAO.getCustomer(Integer.parseInt(accountNoStr.trim())); }
            catch (NumberFormatException ignored) {}
        }

        if (customer != null) {
            response.getWriter().write("{"
                + "\"success\": true,"
                + "\"customer\": {"
                + "\"id\": " + customer.getId() + ","
                + "\"accountNo\": " + customer.getAccountNo() + ","
                + "\"accountNumber\": \"" + esc(customer.getAccountNumber()) + "\","
                + "\"name\": \"" + esc(customer.getName()) + "\","
                + "\"address\": \"" + esc(customer.getAddress()) + "\","
                + "\"telephone\": \"" + esc(customer.getTelephone()) + "\","
                + "\"email\": \"" + esc(customer.getEmail()) + "\""
                + "}"
                + "}");
        } else {
            response.getWriter().write("{\"success\": false, \"message\": \"Customer not found\"}");
        }
    }

    private void downloadBill(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        String billNo = request.getParameter("bill_no");
        String idParam = request.getParameter("id");

        Bill bill = null;
        if (billNo != null) bill = billDAO.getBillByBillNo(billNo);
        if (bill == null && idParam != null) {
            try { bill = billDAO.getBillById(Integer.parseInt(idParam)); } catch (NumberFormatException ignored) {}
        }

        if (bill == null) { response.sendError(404, "Bill not found"); return; }

        Customer customer = customerDAO.getCustomer(bill.getAccountNo());

        response.setContentType("text/plain");
        response.setHeader("Content-Disposition",
                "attachment; filename=\"" + (bill.getBillNo() != null ? bill.getBillNo() : "bill") + ".txt\"");

        StringBuilder sb = new StringBuilder();
        sb.append("=========================================\n");
        sb.append("       PAHANA EDU BILLING SYSTEM        \n");
        sb.append("=========================================\n\n");
        sb.append("Bill No:  ").append(bill.getBillNo()).append("\n");
        sb.append("Date:     ").append(bill.getGeneratedDate() != null
                ? bill.getGeneratedDate().toString() : new Date().toString()).append("\n\n");
        sb.append("Customer Details:\n");
        if (customer != null) {
            sb.append("  Account No:  ").append(customer.getAccountNo()).append("\n");
            sb.append("  Account:     ").append(customer.getAccountNumber()).append("\n");
            sb.append("  Name:        ").append(customer.getName()).append("\n");
            sb.append("  Address:     ").append(customer.getAddress()).append("\n");
            sb.append("  Telephone:   ").append(customer.getTelephone()).append("\n");
            if (customer.getEmail() != null && !customer.getEmail().isEmpty())
                sb.append("  Email:       ").append(customer.getEmail()).append("\n");
        } else {
            sb.append("  Name: ").append(bill.getCustomerName()).append("\n");
        }
        sb.append("\nItems:\n");
        double grandTotal = 0;
        if (bill.getItems() != null) {
            for (BillItem item : bill.getItems()) {
                Book book = bookDAO.getBookById(item.getBookId());
                String bookName = book != null ? book.getName() : "Book #" + item.getBookId();
                double lineTotal = item.getPrice() * item.getQuantity();
                grandTotal += lineTotal;
                sb.append("  ").append(bookName)
                  .append("  x").append(item.getQuantity())
                  .append("  @Rs.").append(String.format("%.2f", item.getPrice()))
                  .append("  = Rs.").append(String.format("%.2f", lineTotal)).append("\n");
            }
        }
        sb.append("\n  TOTAL: Rs.").append(String.format("%.2f", bill.getTotal())).append("\n");
        sb.append("\n=========================================\n");
        sb.append("     Thank you for your business!        \n");
        sb.append("=========================================\n");

        response.getWriter().write(sb.toString());
    }

    private void showError(HttpServletRequest request, HttpServletResponse response, String msg)
            throws ServletException, IOException {
        request.setAttribute("error", msg);
        loadBillForm(request, response);
    }

    private String esc(String s) {
        if (s == null) return "";
        return s.replace("\\", "\\\\").replace("\"", "\\\"")
                .replace("\n", "\\n").replace("\r", "\\r");
    }
}
