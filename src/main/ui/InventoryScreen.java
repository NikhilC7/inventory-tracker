package ui;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.event.*;

// Represents the interactive UI display the user interacts with
public class InventoryScreen extends JFrame {
    private JLabel label;
    private JTextField field;    

    // Contructs main window
    // effects: sets up window in which the tracking system
    //          will take place
    public InventoryScreen() {
        super("Testing Title");
        
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setPreferredSize(new Dimension(1920,1080));
        ((JPanel) getContentPane()).setBorder(new EmptyBorder(13,13,13,13));

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
        setResizable(false);
    }

    public static void main(String[] args) {
        new InventoryScreen();
    }

}
