/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BillController;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import model.Bill;
import model.BillManager;
//import ui.Bills;

/**
 *
 * @author User
 */
public class BillController {

    private final BillManager model;
    private Bill view;

    public BillController(BillManager model) {
        this.model = model;
    }

    public void setView(Bill view) {
        this.view = view;
    }

    public void handleAddBill(String description, String due) {
        if (description.trim().isEmpty() || due.trim().isEmpty()) {
            return;
        }

        Bill bill = new Bill();
        bill.setDescription(description);
        bill.setDue(due);

        this.model.addBill(bill);
        this.model.saveBill();

        if (this.view != null) {
            this.view.refreshBillList();
        }
    }

    public boolean handleDeleteBill(String id) {
        Bill bill = this.model.deleteBill(id);
        if (bill != null) {
            this.model.saveBill();
            System.out.println("Deleted Bill: " + bill.getDescription());

            if (this.view != null) {
                this.view.refreshBillList();
            }

            return true;
        } else {
            System.out.println("Bill not found");
            return false;
        }
    }

    public boolean handleUpdateBill(String id, String description, String due, String status) {
        if (description.trim().isEmpty() || due.trim().isEmpty() || status.trim().isEmpty()) {
            return false;
        }

        Bill bill = this.model.findBill(id);
        if (bill == null) {
            return false;
        }

        bill.setDescription(description);
        bill.setDue(due);
        bill.setStatus(status);

        this.model.saveBill();

        if (this.view != null) {
            this.view.refreshBillList();
        }

        return true;
    }

    public List<Bill> getAllBills() {
        Collection<Bill> tasksFromMap = this.model.findAll().values();
        ArrayList<Bill>billList = ArrayList<>(tasksFromMap);
        return taskList;
                
    }

    public Bill getBillDetails(String id) {
        return this.model.findBill(id);
    }
}