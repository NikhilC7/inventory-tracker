package ui;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.event.*;

// Code taken from SpaceInvaders example project
// Represents the interactive UI display the user interacts with
public class InventoryScreen extends JFrame {
    private JLabel titleLabel;
    private InventoryPannel inventoryPannel;  
    
    private static final String HEADER_TEXT = "Inventory Tracker";

    // Contructs main window
    // effects: sets up window in which the tracking system
    //          will take place
    public InventoryScreen() {
        super("Inventory Tracker");
        
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setPreferredSize(new Dimension(1000,750));
        ((JPanel) getContentPane()).setBorder(new EmptyBorder(13,13,13,13));
        setLayout(new BorderLayout());

        // Top of Screen
        loadTitle();
        JPanel top = new JPanel(); 
        top.setLayout(new BorderLayout());
        top.add(titleLabel, BorderLayout.NORTH);
        inventoryPannel = new InventoryPannel();
        top.add(inventoryPannel, BorderLayout.SOUTH);
        add(top, BorderLayout.NORTH);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
        setResizable(false);
        centerOnScreen();
    }

    // Centres frame on desktop
	// modifies: this
	// EFFECTS:  location of frame is set so frame is centred on desktop
    private void centerOnScreen() {
        Dimension scrn = Toolkit.getDefaultToolkit().getScreenSize();
        setLocation((scrn.width - getWidth()) / 2, (scrn.height - getHeight()) / 2);
    }

    // EFFECTS: creates a title for the application
    private void loadTitle() {
        titleLabel = new JLabel(HEADER_TEXT, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Comics Sans MS", Font.BOLD, 24));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(InventoryScreen::new);
    }

}
