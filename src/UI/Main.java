/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UI;

import BillController.BillController;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import model.BillManager;
import java.util.logging.Logger;
import java.util.logging.Level;

/**
 *
 * @author User
 */
public class Main {

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (ClassNotFoundException | InstantiationException |
                 IllegalAccessException | UnsupportedLookAndFeelException ex) {
            Logger.getLogger(Main.class.getName()).log(Level.SEVERE, "Error setting System Look and Feel", ex);
        }

        BillManager billManager = new BillManager();
        billManager.loadBill(); 
    }
}