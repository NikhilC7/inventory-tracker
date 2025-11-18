package ui;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableModel;

import org.junit.Rule;

import java.awt.event.*;

// Code taken from SpaceInvaders example project
// Represents the interactive UI display the user interacts with
public class InventoryScreen extends JFrame {

    private static final String HEADER_TEXT = "Inventory Tracker";

    private JLabel titleLabel;
    private InventoryPannel inventoryPannel;
    private DefaultTableModel defaultTableModel;
    private JTable table;

    protected String[] columnToolTips = {"The Items Name",
                                         "The Items Catagory",
                                         "The Items Selling Price ($)",
                                         "The Amount of Items Left in Stock",};
                                         
    // Contructs main window
    // EFFECTS: sets up window in which the tracking system
    //          will take place
    public InventoryScreen() {
        super("Inventory Tracker");
        
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setPreferredSize(new Dimension(1000,750));
        ((JPanel) getContentPane()).setBorder(new EmptyBorder(13,13,13,13));
        setLayout(new BorderLayout());

        loadTable();
        loadTopOfScreen();
        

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
    private void loadTopOfScreen() {
        titleLabel = new JLabel(HEADER_TEXT, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Comics Sans MS", Font.BOLD, 24));

        JPanel top = new JPanel(); 
        top.setLayout(new BorderLayout());
        top.add(titleLabel, BorderLayout.NORTH);
        inventoryPannel = new InventoryPannel(inventoryPannel, defaultTableModel, table);
        top.add(inventoryPannel, BorderLayout.SOUTH);
        add(top, BorderLayout.NORTH);
    }

    // EFFECTS: Loads the table for the application with headers/explanations
    private void loadTable() {

        JPanel middle = new JPanel();
        middle.setLayout(new BorderLayout());
        String[] columNames = {"Name", "Catagory", "Selling Price", "Amount In Stock"};

        defaultTableModel = new DefaultTableModel(columNames,0);

        // CODE CREDIT: Code from Demo in Java Oracle Documentation that was given to us
        table = new JTable(defaultTableModel) {
            protected JTableHeader createDefaultTableHeader() {
                return new JTableHeader(columnModel) {
                    public String getToolTipText(MouseEvent e) {
                        String tip = null;
                        java.awt.Point p = e.getPoint();
                        int index = columnModel.getColumnIndexAtX(p.x);
                        int realIndex = columnModel.getColumn(index).getModelIndex();
                        return columnToolTips[realIndex];
                    }
                };
            }
        };
  
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setPreferredSize(new Dimension(100,100));
        middle.add(scrollPane);

        add(middle, BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(InventoryScreen::new);
    }

}
