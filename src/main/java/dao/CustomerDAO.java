package dao;

import model.Customer;
import util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CustomerDAO {

    // ─── EDU-style methods (by integer accountNo) ───────────────────────────

    public boolean addCustomer(Customer c) {
        String sql = "INSERT INTO customers (account_no, account_number, name, age, address, telephone, email) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, c.getAccountNo());
            ps.setString(2, c.getAccountNumber() != null ? c.getAccountNumber()
                    : "ACC-" + String.format("%04d", c.getAccountNo()));
            ps.setString(3, c.getName());
            ps.setInt(4, c.getAge());
            ps.setString(5, c.getAddress());
            ps.setString(6, c.getTelephone());
            ps.setString(7, c.getEmail() != null ? c.getEmail() : "");
            return ps.executeUpdate() > 0;
        } catch (Exception e) { e.printStackTrace(); }
        return false;
    }

    public boolean updateCustomer(Customer c) {
        String sql = "UPDATE customers SET name=?, age=?, address=?, telephone=?, email=?, account_number=? "
                   + "WHERE account_no=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, c.getName());
            ps.setInt(2, c.getAge());
            ps.setString(3, c.getAddress());
            ps.setString(4, c.getTelephone());
            ps.setString(5, c.getEmail() != null ? c.getEmail() : "");
            ps.setString(6, c.getAccountNumber() != null ? c.getAccountNumber()
                    : "ACC-" + String.format("%04d", c.getAccountNo()));
            ps.setInt(7, c.getAccountNo());
            return ps.executeUpdate() > 0;
        } catch (Exception e) { e.printStackTrace(); }
        return false;
    }

    public Customer getCustomer(int accountNo) {
        String sql = "SELECT * FROM customers WHERE account_no=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, accountNo);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapRow(rs);
        } catch (Exception e) { e.printStackTrace(); }
        return null;
    }

    public boolean deleteCustomer(int accountNo) {
        String sql = "DELETE FROM customers WHERE account_no=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, accountNo);
            return ps.executeUpdate() > 0;
        } catch (Exception e) { e.printStackTrace(); }
        return false;
    }

    // ─── Bookshop-style methods (by ID or accountNumber string) ─────────────

    public Customer getCustomerById(int id) {
        String sql = "SELECT * FROM customers WHERE id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapRow(rs);
        } catch (Exception e) { e.printStackTrace(); }
        return null;
    }

    public Customer getCustomerByAccountNumber(String accountNumber) {
        String sql = "SELECT * FROM customers WHERE account_number=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, accountNumber);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapRow(rs);
        } catch (Exception e) { e.printStackTrace(); }
        return null;
    }

    public List<Customer> getAllCustomers() {
        List<Customer> customers = new ArrayList<>();
        String sql = "SELECT * FROM customers ORDER BY account_no";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) customers.add(mapRow(rs));
        } catch (Exception e) { e.printStackTrace(); }
        return customers;
    }

    public boolean deleteCustomerById(int id) {
        String sql = "DELETE FROM customers WHERE id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) { e.printStackTrace(); }
        return false;
    }

    // ─── Helper ─────────────────────────────────────────────────────────────

    private Customer mapRow(ResultSet rs) throws SQLException {
        Customer c = new Customer();
        try { c.setId(rs.getInt("id")); } catch (SQLException ignored) {}
        try { c.setAccountNo(rs.getInt("account_no")); } catch (SQLException ignored) {}
        try { c.setAccountNumber(rs.getString("account_number")); } catch (SQLException ignored) {}
        try { c.setName(rs.getString("name")); } catch (SQLException ignored) {}
        try { c.setAge(rs.getInt("age")); } catch (SQLException ignored) {}
        try { c.setAddress(rs.getString("address")); } catch (SQLException ignored) {}
        try { c.setTelephone(rs.getString("telephone")); } catch (SQLException ignored) {}
        try { c.setEmail(rs.getString("email")); } catch (SQLException ignored) {}
        return c;
    }
}
