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
        setPreferredSize(new Dimension(1000,1000));
        ((JPanel) getContentPane()).setBorder(new EmptyBorder(13,13,13,13));
        setLayout(new FlowLayout());

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
        setResizable(false);
        centerOnScreen();
    }

    // Centres frame on desktop
	// modifies: this
	// effects:  location of frame is set so frame is centred on desktop
    private void centerOnScreen() {
        Dimension scrn = Toolkit.getDefaultToolkit().getScreenSize();
        setLocation((scrn.width - getWidth()) / 2, (scrn.height - getHeight()) / 2);
    }


 

    public static void main(String[] args) {
        SwingUtilities.invokeLater(InventoryScreen::new);
    }

}
