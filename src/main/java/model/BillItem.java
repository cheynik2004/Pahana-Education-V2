package model;

/**
 * BillItem - represents one book line in a bill (from bookshop).
 * Supports multi-book billing unlike the original single-item edu billing.
 */
public class BillItem {
    private int id;
    private int billId;
    private int bookId;
    private int quantity;
    private double price;

    public BillItem() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getBillId() { return billId; }
    public void setBillId(int billId) { this.billId = billId; }

    public int getBookId() { return bookId; }
    public void setBookId(int bookId) { this.bookId = bookId; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public double getTotalPrice() { return price * quantity; }
}
