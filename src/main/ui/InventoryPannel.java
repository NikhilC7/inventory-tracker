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

        addItemButton = new JButton("Add Item");

        removeItemButton = new JButton("Remove Item");
        updateItemButton = new JButton("Update Amount In Stock");
        

    }
}
