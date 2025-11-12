package ui;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.event.*;

public class InventoryPannel extends JPanel {

    JButton addItemButton;
    JButton removeItemButton;
    JButton updateItemButton;
    
    

    public InventoryPannel() {

        setLayout(new FlowLayout(FlowLayout.CENTER));
        showAddItemButton();
        showRemoveItemButton();
        showUpdateItemButton();

    }

    public void showAddItemButton() {
        addItemButton = new JButton("Add Item");
        addItemButton.setMnemonic(KeyEvent.VK_I);
        add(addItemButton);
    }

    public void showRemoveItemButton() {
        removeItemButton = new JButton("Remove Item");
        addItemButton.setMnemonic(KeyEvent.VK_R);
        add(removeItemButton);

    }

    public void showUpdateItemButton() {
        updateItemButton = new JButton("Update Amount In Stock");
        addItemButton.setMnemonic(KeyEvent.VK_U);
        add(updateItemButton);
    }
}
