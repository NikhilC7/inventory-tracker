package ui;

import javax.swing.SwingUtilities;

import model.EventLog;

// Is the main method that runs the program
public class Main {
    public static void main(String[] args) throws Exception {
        //new Inventory();
        SwingUtilities.invokeLater(InventoryScreen::new);


    }
}
