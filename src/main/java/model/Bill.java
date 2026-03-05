package model;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Bill model - combines Pahana-Education's bill structure
 * with bookshop's multi-item bill capability.
 */
public class Bill {
    // Edu fields
    private int billId;
    private String billNo;
    private int accountNo;
    private String customerName;
    private LocalDateTime generatedDate;

    // Bookshop extended fields
    private int id;          // alias for billId
    private int customerId;
    private java.util.Date billDate;
    private double total;
    private List<BillItem> items;

    public Bill() {}

    // Edu-style constructor (single item)
    public Bill(String billNo, int accountNo, String customerName,
                double totalAmount) {
        this.billNo = billNo;
        this.accountNo = accountNo;
        this.customerName = customerName;
        this.total = totalAmount;
        this.generatedDate = LocalDateTime.now();
        this.billDate = new java.util.Date();
    }

    // Getters and setters
    public int getBillId() { return billId; }
    public void setBillId(int billId) { this.billId = billId; this.id = billId; }

    public int getId() { return billId; }
    public void setId(int id) { this.id = id; this.billId = id; }

    public String getBillNo() { return billNo; }
    public void setBillNo(String billNo) { this.billNo = billNo; }

    public int getAccountNo() { return accountNo; }
    public void setAccountNo(int accountNo) { this.accountNo = accountNo; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public LocalDateTime getGeneratedDate() { return generatedDate; }
    public void setGeneratedDate(LocalDateTime generatedDate) { this.generatedDate = generatedDate; }

    public int getCustomerId() { return customerId; }
    public void setCustomerId(int customerId) { this.customerId = customerId; }

    public java.util.Date getBillDate() { return billDate; }
    public void setBillDate(java.util.Date billDate) { this.billDate = billDate; }

    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }

    public double getTotalAmount() { return total; }
    public void setTotalAmount(double total) { this.total = total; }

    public List<BillItem> getItems() { return items; }
    public void setItems(List<BillItem> items) { this.items = items; }
}
