package ui;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;

import model.Catalog;
import model.Item;

import java.awt.event.*;
import java.util.ArrayList;

public class InventoryPannel extends JPanel implements ActionListener, TableCellRenderer {

    JButton addItemButton;
    JButton removeItemButton;
    JButton updateItemButton;
    JButton findItemButton;
    JButton displayInGivenCatagory;
    JButton saveButton;
    JButton reloadDataButton;
    JButton removeAllButton;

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
        showFindItemButton();
        showRemoveAllButton();

        this.inventoryPannel = inventoryPannel;
        this.defaultTableModel = defaultTableModel;
        this.table = table;
        this.catalog = catalog;
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == addItemButton) {
            makeItem();
        } else if (e.getSource() == removeItemButton) {
            removeItem();
        } else if (e.getSource() == updateItemButton) {
            updateItemStock();
        } else if (e.getSource() == findItemButton) {
            findSpecificItem();
        } else if (e.getSource() == removeAllButton) {
            defaultTableModel.setRowCount(0);
        } else {
            throw new UnsupportedOperationException("Unimplemented method 'actionPerformed'");
        }

    }    

    public void showRemoveAllButton() {
        removeAllButton = new JButton("Clear the Catalog");
        removeAllButton.addActionListener(this);
        add(removeAllButton);
    }
    
    public void showAddItemButton() {
        addItemButton = new JButton("Add Item");
        addItemButton.setMnemonic(KeyEvent.VK_I);

        addItemButton.addActionListener(this);

        add(addItemButton);
    }

    public void showRemoveItemButton() {
        removeItemButton = new JButton("Remove Item");
        removeItemButton.setMnemonic(KeyEvent.VK_R);

        removeItemButton.addActionListener(this);
        add(removeItemButton);

    }

    public void showUpdateItemButton() {
        updateItemButton = new JButton("Update Amount In Stock");
        addItemButton.setMnemonic(KeyEvent.VK_D);

        updateItemButton.addActionListener(this);
        add(updateItemButton);
    }

    public void showFindItemButton() {
        findItemButton = new JButton("Search for a specific Item");
        addItemButton.setMnemonic(KeyEvent.VK_F);

        findItemButton.addActionListener(this);
        add(findItemButton);
    }
    
    public void makeItem() {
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

    }

    public void removeItem() {
        String inputName = JOptionPane.showInputDialog("What is the name of the Item you would like to remove?");
            
        for (int i = 0; defaultTableModel.getRowCount() > i; i++) {
            Object dataObject = defaultTableModel.getValueAt(i, 0);
            String data = (String) dataObject;
            if (data.equals(inputName)) {
                defaultTableModel.removeRow(i);
                Item tempItem = catalog.getItem(data);
                catalog.removeItem(tempItem);
            }
        }
    }

    public void updateItemStock() {
        String inputName = JOptionPane.showInputDialog("For what Item would you like to change the stock of?");

        for (int i = 0; defaultTableModel.getRowCount() > i; i++) {
            Object dataObject = defaultTableModel.getValueAt(i, 0);
            String data = (String) dataObject;
            if (data.equals(inputName)) {
                Object itemStock = defaultTableModel.getValueAt(i, 2);
                int itemPriceInt = Integer.parseInt((String) itemStock);
                String inputIncDec = JOptionPane.showInputDialog(
                        "Do you want to increase or Decrease the stock? I for increase d for decrease:");
                if (inputIncDec.equals("i")) {  
                    addStockAction(itemPriceInt, i, inputName);
                } else if (inputIncDec.equals("d")) {
                    removeStockAction(itemPriceInt, i, inputName);
                } else {
                    // nothing
                }
            }
        }

    }
    
    // EFFECTS: helper method for updateItemStock that changes the table and updates Catalog
    public void addStockAction(int itemPriceInt, int i, String inputName) {

        // update table
        String inputInc = JOptionPane.showInputDialog("By how much?");
        int inputIncInt = Integer.parseInt(inputInc);
        inputIncInt = itemPriceInt + inputIncInt;
        String casted = String.valueOf(inputIncInt);
        defaultTableModel.setValueAt(casted, i, 2);
        
        // update catalog
        Item updateItem = catalog.getItem(inputName);
        updateItem.updateAdded(itemPriceInt);

    }

    public void removeStockAction(int itemPriceInt, int i, String inputName) {

        // update table
        String inputInc = JOptionPane.showInputDialog("By how much?");
        int inputDecInt = Integer.parseInt(inputInc);
        inputDecInt = itemPriceInt - inputDecInt;
        if (inputDecInt < 0) {
            inputDecInt = 0;
        }
        String casted = String.valueOf(inputDecInt);
        defaultTableModel.setValueAt(casted, i, 2);

        //update catalog
        Item updateItem = catalog.getItem(inputName);
        updateItem.updateSold(itemPriceInt);

    }

    public void findSpecificItem() {
        String inputName = JOptionPane.showInputDialog("What is the Item you are trying to find?");
        for (int i = 0; defaultTableModel.getRowCount() > i; i++) {
            Object dataObject = defaultTableModel.getValueAt(i, 0);
            String data = (String) dataObject;
            if (data.equals(inputName)) {
                Item e = catalog.getItem(inputName);
                JOptionPane.showMessageDialog(table, "Item Found in Catalog! \n Name: "
                        + e.getName() + "\n Catagory: " + e.getCateogry() + "\n Selling Price: " 
                        + e.getsellingPrice() + "\n Amount In Stock: " + e.getInStock());                              
            }
        }
    }

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus,
            int row, int column) {
        throw new UnsupportedOperationException("Unimplemented method 'getTableCellRendererComponent'");
    }

}
