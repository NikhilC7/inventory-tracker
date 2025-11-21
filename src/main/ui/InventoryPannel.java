package ui;

import java.awt.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;

import model.Catalog;
import model.Item;

import java.awt.event.*;
import java.util.ArrayList;

// Represents the interactive display that adds to the main pannel 
public class InventoryPannel extends JPanel implements ActionListener, TableCellRenderer {

    JButton addItemButton;
    JButton removeItemButton;
    JButton updateItemButton;
    JButton findItemButton;
    JButton displayInGivenCatagory;
    JButton saveButton;
    JButton reloadDataButton;
    JButton removeAllButton;
    JButton displayInCategory;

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
        showDisplayCat();
        showRemoveAllButton();
        
        this.inventoryPannel = inventoryPannel;
        this.defaultTableModel = defaultTableModel;
        this.table = table;
        this.catalog = catalog;
    }

    // EFFECTS: preforms an action based on the user event
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == addItemButton) {
            makeItem();
            showAddItemImage();
        } else if (e.getSource() == removeItemButton) {
            removeItem();
        } else if (e.getSource() == updateItemButton) {
            updateItemStock();
        } else if (e.getSource() == findItemButton) {
            findSpecificItem();
        } else if (e.getSource() == removeAllButton) {
            defaultTableModel.setRowCount(0);
        } else if (e.getSource() == displayInCategory) {
            displayAllInCategory();
        } else {
            throw new UnsupportedOperationException("Unimplemented method 'actionPerformed'");
        }

    }    

    // EFFECTS: displays the show All in Catageory button
    public void showDisplayCat() {
        displayInCategory = new JButton("View All Item in a Category");
        displayInCategory.addActionListener(this);
        add(displayInCategory);

    }

    // EFFECTS: displays the Remove all Button on screen
    public void showRemoveAllButton() {
        removeAllButton = new JButton("Clear the Catalog");
        removeAllButton.addActionListener(this);
        add(removeAllButton);
    }
    
    // EFFECTS: displays the add item button on screen
    public void showAddItemButton() {
        addItemButton = new JButton("Add Item");
        addItemButton.setMnemonic(KeyEvent.VK_I);

        addItemButton.addActionListener(this);

        add(addItemButton);
    }

    // EFFECTS: displays the remove item button on screen
    public void showRemoveItemButton() {
        removeItemButton = new JButton("Remove Item");
        removeItemButton.setMnemonic(KeyEvent.VK_R);

        removeItemButton.addActionListener(this);
        add(removeItemButton);

    }

    // EFFECTS: displays the update item button on screen
    public void showUpdateItemButton() {
        updateItemButton = new JButton("Update Amount In Stock");
        addItemButton.setMnemonic(KeyEvent.VK_D);

        updateItemButton.addActionListener(this);
        add(updateItemButton);
    }

    // EFFECTS: displays the find item button on screen
    public void showFindItemButton() {
        findItemButton = new JButton("Search for a specific Item");
        addItemButton.setMnemonic(KeyEvent.VK_F);

        findItemButton.addActionListener(this);
        add(findItemButton);
    }

    // EFFECTS: updates the catalog that is used to process data when the user re-loads it
    public void updateCatalog(Catalog catalog) {
        this.catalog = catalog;
    }
    
    // REQUIRES: name, catagory, instock, and selling price to be strings
    // EFFECTS: makes the item based on user input and adds it to the catalog/table
    // MODIFES: The catalog object and deafaultTableModel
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

    // REQUIRES: name to be a string
    // EFFECTS: removes the item based on user input and removes it to the catalog/table
    // MODIFES: The catalog object and deafaultTableModel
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

    // REQUIRES: name to be a string
    // EFFECTS: updates the stock of the item based on user input and updates it to the catalog/table
    // MODIFES: The catalog object and deafaultTableModel    
    public void updateItemStock() {
        String inputName = JOptionPane.showInputDialog("For what Item would you like to change the stock of?");

        for (int i = 0; defaultTableModel.getRowCount() > i; i++) {
            Object dataObject = defaultTableModel.getValueAt(i, 0);
            String data = (String) dataObject;
            if (data.equals(inputName)) {
                Object itemStock = defaultTableModel.getValueAt(i, 2);
                int itemStockInt = Integer.parseInt((String) itemStock);
                String inputIncDec = JOptionPane.showInputDialog(
                        "Do you want to increase or Decrease the stock? I for increase d for decrease:");
                if (inputIncDec.equals("i")) {  
                    addStockAction(itemStockInt, i, inputName);
                } else if (inputIncDec.equals("d")) {
                    removeStockAction(itemStockInt, i, inputName);
                } else {
                    // nothing
                }
            }
        }

    }
    
    
    // EFFECTS: helper method for updateItemStock that changes the table and updates Catalog
    public void addStockAction(int itemStockInt, int i, String inputName) {

        // update table
        String inputInc = JOptionPane.showInputDialog("By how much?");
        int stockToAdd = Integer.parseInt(inputInc);
        stockToAdd = stockToAdd + itemStockInt;

        defaultTableModel.setValueAt(String.valueOf(stockToAdd), i, 2);
        
        // update catalog
        Item updateItem = catalog.getItem(inputName);
        updateItem.updateAdded(Integer.parseInt(inputInc));

    }

    // REQUIRES: name to be a string
    // EFFECTS: removes the stock of the item based on user input and updates it to the catalog/table
    // MODIFES: The catalog object and deafaultTableModel   
    public void removeStockAction(int itemStockInt, int i, String inputName) {

        // update table
        String inputDec = JOptionPane.showInputDialog("By how much?");
        int stockToRemove = Integer.parseInt(inputDec);
        int updatedStock = itemStockInt - stockToRemove;

        if (updatedStock < 0) {
            updatedStock = 0;
        }

        defaultTableModel.setValueAt(String.valueOf(updatedStock), i, 2);

        //update catalog
        Item updateItem = catalog.getItem(inputName);
        updateItem.updateSold(Integer.parseInt(inputDec));

    }

    // EFFECTS: displays the found item to the user in a different pannel
    public void findSpecificItem() {
        String inputName = JOptionPane.showInputDialog("What is the Item you are trying to find?");
        for (int i = 0; defaultTableModel.getRowCount() > i; i++) {
            Object dataObject = defaultTableModel.getValueAt(i, 0);
            String data = (String) dataObject;
            if (data.equals(inputName)) {
                Item e = catalog.getItem(inputName);
                int stock = e.getInStock();
                if (stock < 0) {
                    stock = 0;
                }
                JOptionPane.showMessageDialog(table, "Item Found in Catalog! \n Name: "
                        + e.getName() + "\n Catagory: " + e.getCateogry() + "\n Selling Price: " 
                        + e.getsellingPrice() + "\n Amount In Stock: " + stock);                              
            }
        }
    }

    // EFFECTS: displays all the found items in the given category by the user      
    public void displayAllInCategory() {
        String inputCat = JOptionPane.showInputDialog("For what Category do you want to see all the items of?");
        ArrayList<String> tempList = new ArrayList<>();
    
        for (int i = 0; defaultTableModel.getRowCount() > i; i++) {
            String data = (String)defaultTableModel.getValueAt(i, 1);
            if (data.equals(inputCat)) {
                Object inputName = defaultTableModel.getValueAt(i, 0);
                Item e = catalog.getItem((String)inputName);
                String tempName = e.getName();
                tempList.add(tempName);                           
            }
        }
        
        if (tempList.isEmpty()) {
            JOptionPane.showMessageDialog(table, "Nothing was found in the given Category!");
            return;
        }

        String finalMessage = "";
        for (String s : tempList) {
            finalMessage = finalMessage + s + ", ";
        }

        JOptionPane.showMessageDialog(table, "Here are all of the Items in the given Cateogry!\n" + finalMessage);

    }

    // EFFECTS: displays the image after item is added
    public void showAddItemImage() {
        ImageIcon image = new ImageIcon(getClass().getResource("yay.png"));
        JOptionPane.showMessageDialog(table, image);
    }

    // EFFECTS: sets up the table with the Jtable and deafaultTableModel
    @Override
    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus,
            int row, int column) {
        throw new UnsupportedOperationException("Unimplemented method 'getTableCellRendererComponent'");
    }

}
