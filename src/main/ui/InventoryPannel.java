package ui;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;

import java.awt.event.*;

public class InventoryPannel extends JPanel implements ActionListener {

    JButton addItemButton;
    JButton removeItemButton;
    JButton updateItemButton;

    private InventoryPannel inventoryPannel;
    private DefaultTableModel defaultTableModel;
    private JTable table;

    public InventoryPannel(InventoryPannel inventoryPannel, DefaultTableModel defaultTableModel, JTable table) {

        setLayout(new FlowLayout(FlowLayout.CENTER));
        showAddItemButton();
        showRemoveItemButton();
        showUpdateItemButton();

        this.inventoryPannel = inventoryPannel;
        this.defaultTableModel = defaultTableModel;
        this.table = table;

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
            defaultTableModel.addRow(getComponentListeners());
        } else if (e.getSource() == removeItemButton) {
            defaultTableModel.removeRow(selectedRow);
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
