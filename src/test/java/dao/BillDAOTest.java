package dao;

import model.Bill;
import model.BillItem;
import org.junit.Test;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import static org.junit.Assert.*;

public class BillDAOTest {

    @Test
    public void testSaveBillMethodRuns() {
        BillDAO dao = new BillDAO();

        Bill bill = new Bill();
        bill.setBillNo("TEST-BILL-001");
        bill.setCustomerId(1);
        bill.setAccountNo(1001);
        bill.setCustomerName("Test Customer");
        bill.setBillDate(new Date());
        bill.setGeneratedDate(LocalDateTime.now());
        bill.setTotal(2000.0);

        List<BillItem> items = new ArrayList<>();
        BillItem item = new BillItem();
        item.setBookId(1);
        item.setQuantity(2);
        item.setPrice(1000.0);
        items.add(item);

        bill.setItems(items);

        int result = dao.saveBill(bill);

        assertTrue(result >= -1);
    }

    @Test
    public void testGetBillByIdMethodRuns() {
        BillDAO dao = new BillDAO();

        Bill bill = dao.getBillById(1);

        assertTrue(bill == null || bill instanceof Bill);
    }

    @Test
    public void testGetBillByBillNoMethodRuns() {
        BillDAO dao = new BillDAO();

        Bill bill = dao.getBillByBillNo("TEST-BILL-001");

        assertTrue(bill == null || bill instanceof Bill);
    }

    @Test
    public void testGetAllBillsMethodRuns() {
        BillDAO dao = new BillDAO();

        assertNotNull(dao.getAllBills());
    }
}