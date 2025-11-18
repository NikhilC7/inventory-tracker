package ui;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;

import model.Catalog;
import model.Item;

import java.awt.event.*;

public class InventoryPannel extends JPanel implements ActionListener {

    JButton addItemButton;
    JButton removeItemButton;
    JButton updateItemButton;

    private InventoryPannel inventoryPannel;
    private DefaultTableModel defaultTableModel;
    private JTable table;
    private Catalog catalog;

    public InventoryPannel(InventoryPannel inventoryPannel, DefaultTableModel defaultTableModel,
                            JTable table, Catalog catalog) {

        setLayout(new FlowLayout(FlowLayout.CENTER));
        showAddItemButton();
        showRemoveItemButton();
        showUpdateItemButton();

        this.inventoryPannel = inventoryPannel;
        this.defaultTableModel = defaultTableModel;
        this.table = table;
        this.catalog = catalog;
    }

    public void showAddItemButton() {
        addItemButton = new JButton("Add Item");
        addItemButton.setMnemonic(KeyEvent.VK_I);

        addItemButton.addActionListener(this);

        add(addItemButton);
    }

    public void actionPerformed(ActionEvent e) {
        int selectedRow = table.getSelectedRow();
        if (e.getSource() == addItemButton) {
            String inputName = JOptionPane.showInputDialog("What is the Name of the Item?");
            String inputCategory = JOptionPane.showInputDialog("What is the Category of the Item?");
            String inputInStockString = JOptionPane.showInputDialog("How much of the Item is in stock? (int value)");
            int inputInStock = Integer.parseInt(inputInStockString);
            String inputSellingPriceString = JOptionPane.showInputDialog(
                        "What is the selling price of this Item. (int or double)");
            double inputSellingPrice = Double.parseDouble(inputSellingPriceString);
            
            catalog.addItem(new Item(inputName, inputCategory, inputInStock, inputSellingPrice));
            String[] displayInput = {inputName, inputCategory, inputInStockString, inputSellingPriceString};
            defaultTableModel.addRow(displayInput);


        } else if (e.getSource() == removeItemButton) {
            String inputName = JOptionPane.showInputDialog("What is the name of the Item you would like to remove?");
            
            for (int i = 0; defaultTableModel.getRowCount() > i; i++) {
                Object dataObject = defaultTableModel.getValueAt(i, 0);
                String data = (String) dataObject;
                if (data.equals(inputName)) {
                    defaultTableModel.removeRow(i);
                }
            }
           
            
        } else {
            throw new UnsupportedOperationException("Unimplemented method 'actionPerformed'");
        }

    }

    public void showRemoveItemButton() {
        removeItemButton = new JButton("Remove Item");
        removeItemButton.setMnemonic(KeyEvent.VK_R);

        removeItemButton.addActionListener(this);
        add(removeItemButton);

    }

    public void showUpdateItemButton() {
        updateItemButton = new JButton("Update Amount In Stock");
        addItemButton.setMnemonic(KeyEvent.VK_U);
        add(updateItemButton);
    }
    
}
