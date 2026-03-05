package dao;

import model.Bill;
import model.BillItem;
import model.Book;
import util.DBConnection;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * BillDAO - handles bills and bill_items tables.
 * Supports multi-book billing (from bookshop) plus bill history (from edu).
 */
public class BillDAO {

    /**
     * Save a new bill with all its items. Returns the generated bill ID or -1 on failure.
     */
    public int saveBill(Bill bill) {
        String billSql = "INSERT INTO bills (bill_no, customer_id, account_no, customer_name, bill_date, total_amount) "
                       + "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(billSql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, bill.getBillNo());
            ps.setInt(2, bill.getCustomerId());
            ps.setInt(3, bill.getAccountNo());
            ps.setString(4, bill.getCustomerName() != null ? bill.getCustomerName() : "");
            ps.setTimestamp(5, bill.getBillDate() != null
                    ? new Timestamp(bill.getBillDate().getTime())
                    : Timestamp.valueOf(LocalDateTime.now()));
            ps.setDouble(6, bill.getTotal());

            int affected = ps.executeUpdate();
            if (affected == 0) return -1;

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    int billId = keys.getInt(1);
                    // Save bill items
                    if (bill.getItems() != null) {
                        for (BillItem item : bill.getItems()) {
                            item.setBillId(billId);
                            saveBillItem(item, con);
                        }
                    }
                    return billId;
                }
            }
        } catch (Exception e) { e.printStackTrace(); }
        return -1;
    }

    private void saveBillItem(BillItem item, Connection con) throws Exception {
        String sql = "INSERT INTO bill_items (bill_id, book_id, quantity, unit_price, total_price) "
                   + "VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, item.getBillId());
            ps.setInt(2, item.getBookId());
            ps.setInt(3, item.getQuantity());
            ps.setDouble(4, item.getPrice());
            ps.setDouble(5, item.getTotalPrice());
            ps.executeUpdate();
        }
    }

    public Bill getBillById(int id) {
        String sql = "SELECT * FROM bills WHERE id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Bill bill = mapRow(rs);
                bill.setItems(getBillItems(id, con));
                return bill;
            }
        } catch (Exception e) { e.printStackTrace(); }
        return null;
    }

    public Bill getBillByBillNo(String billNo) {
        String sql = "SELECT * FROM bills WHERE bill_no=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, billNo);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Bill bill = mapRow(rs);
                bill.setItems(getBillItems(bill.getBillId(), con));
                return bill;
            }
        } catch (Exception e) { e.printStackTrace(); }
        return null;
    }

    public List<Bill> getAllBills() {
        List<Bill> bills = new ArrayList<>();
        String sql = "SELECT * FROM bills ORDER BY bill_date DESC";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Bill bill = mapRow(rs);
                bill.setItems(getBillItems(bill.getBillId(), con));
                bills.add(bill);
            }
        } catch (Exception e) { e.printStackTrace(); }
        return bills;
    }

    private List<BillItem> getBillItems(int billId, Connection con) throws Exception {
        List<BillItem> items = new ArrayList<>();
        String sql = "SELECT * FROM bill_items WHERE bill_id=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, billId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                BillItem item = new BillItem();
                item.setId(rs.getInt("id"));
                item.setBillId(rs.getInt("bill_id"));
                item.setBookId(rs.getInt("book_id"));
                item.setQuantity(rs.getInt("quantity"));
                try { item.setPrice(rs.getDouble("unit_price")); }
                catch (SQLException e) { item.setPrice(rs.getDouble("price")); }
                items.add(item);
            }
        }
        return items;
    }

    // ─── Helper ─────────────────────────────────────────────────────────────

    private Bill mapRow(ResultSet rs) throws SQLException {
        Bill bill = new Bill();
        try { bill.setBillId(rs.getInt("id")); } catch (SQLException ignored) {}
        try { bill.setBillNo(rs.getString("bill_no")); } catch (SQLException ignored) {}
        try { bill.setCustomerId(rs.getInt("customer_id")); } catch (SQLException ignored) {}
        try { bill.setAccountNo(rs.getInt("account_no")); } catch (SQLException ignored) {}
        try { bill.setCustomerName(rs.getString("customer_name")); } catch (SQLException ignored) {}
        try {
            Timestamp ts = rs.getTimestamp("bill_date");
            if (ts != null) {
                bill.setBillDate(new java.util.Date(ts.getTime()));
                bill.setGeneratedDate(ts.toLocalDateTime());
            }
        } catch (SQLException ignored) {}
        try { bill.setTotal(rs.getDouble("total_amount")); } catch (SQLException ignored) {}
        return bill;
    }
}
