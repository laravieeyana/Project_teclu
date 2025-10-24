/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UI;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import model.Bill;

/**
 *
 * @author User
 */
public class BillTable extends AbstractTableModel {

    private List<Bill> bills;
    private final String[] COLUMN_NAMES = {"Bill ID", "Description",
        "Date Listed", "Status"};

    public BillTable() {
        this.bills = new ArrayList<>();
    }

    @Override
    public int getRowCount() {
        return this.bills.size();
    }

    @Override
    public int getColumnCount() {
        return this.COLUMN_NAMES.length;
    }

    @Override
    public String getColumnName(int index) {
        return COLUMN_NAMES[index];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Bill bill = bills.get(rowIndex);
        return switch (columnIndex) {
            case 0 ->
                bill.getTaskId();
            case 1 ->
                bill.getDescription();
            case 2 ->
                bill.getDate();
            case 3 ->
                bill.getAmount();
            case 4 ->
                bill.getDue();
            case 5 ->
                bill.getStatus();
            default ->
                null;
        };
    }

    public void setBill(List<Bill>bills){
        this.bills = bills;
        fireTableDataChanged();
    }
    
    public String getTaskId(int rowIndex){
        return bills.get(rowIndex).getTaskId();
    }
}
