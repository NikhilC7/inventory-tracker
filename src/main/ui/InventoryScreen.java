package ui;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableModel;

import org.junit.Rule;

import model.Catalog;
import model.Item;
import persistence.JsonReader;
import persistence.JsonWriter;

import java.awt.event.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

// Code taken from SpaceInvaders example project
// Represents the interactive UI display the user interacts with
public class InventoryScreen extends JFrame implements ActionListener {

    public static final String JSON_STORE = "./data/catalog.json";
    private static final String HEADER_TEXT = "Inventory Tracker";
    private static final String LOADING_TEXT = "Save and Re-Load Here";

    private JLabel titleLabel;
    private JLabel loadingLable;
    private InventoryPannel inventoryPannel;
    private DefaultTableModel defaultTableModel;
    private JTable table;

    private JsonWriter jsonWriter;
    private JsonReader jsonReader;

    private JButton saveButton;
    private JButton loadButton;

    private Catalog catalog;

    protected String[] columnToolTips = {"The Items Name",
                                         "The Items Catagory",
                                         "The Amount of Items Left in Stock",
                                         "The Items Selling Pirce ($)",
                                         "Red means low stock, Green means not low on stock"};
                                         
    // Contructs main window
    // EFFECTS: sets up window in which the tracking system
    //          will take place
    public InventoryScreen() {
        super("Inventory Tracker");

        catalog = new Catalog();
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
        
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setPreferredSize(new Dimension(1000,750));
        ((JPanel) getContentPane()).setBorder(new EmptyBorder(13,13,13,13));
        setLayout(new BorderLayout());

        loadTable();
        loadTopOfScreen();
        loadSaveingButtons();

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
        setResizable(false);
        centerOnScreen();
    }

    // EFFECTS: preforms an action based on the user event
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == saveButton) {
            saveCatalog();
        } else if (e.getSource() == loadButton) {
            laodData();;
        }
    }

    // EFFECTS: saves the user catalog in the table
    private void saveCatalog() {
        try {
            jsonWriter.open();
            jsonWriter.write(catalog);
            jsonWriter.close();
            JOptionPane.showMessageDialog(
                    null, "Saved the current Catalog to " + JSON_STORE 
                    + "!", "Confirmation", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException e) {
            System.out.println("UNable to read from file: " + JSON_STORE);
        }
    }

    // EFFECTS: re-loads the catalog into the table
    private void laodData() {
        int rowCount = defaultTableModel.getRowCount();
        for (int i = 0; rowCount > i; i++) {
            defaultTableModel.removeRow(i);
        }
        try {
            catalog = jsonReader.read();
            JOptionPane.showMessageDialog(
                    null, "Loaded the past Catalog from " 
                    + JSON_STORE, "Confirmation", JOptionPane.INFORMATION_MESSAGE);
            
            ArrayList<Item> everyItem;
            everyItem = catalog.viewALl();
            for (Item i : everyItem) {
                Object name = (String) i.getName();
                Object cat = (String) i.getCateogry();
                Object inStock = i.getInStock();
                Object sellingPrice = i.getsellingPrice();
                Object[] add = {name, cat, inStock, sellingPrice};
                defaultTableModel.addRow(add);
            }

        } catch (IOException e) {
            System.out.println("Unable to read from file: " + JSON_STORE);
        }
    }


    // Centres frame on desktop
	// modifies: this
	// EFFECTS:  location of frame is set so frame is centred on desktop
    private void centerOnScreen() {
        Dimension scrn = Toolkit.getDefaultToolkit().getScreenSize();
        setLocation((scrn.width - getWidth()) / 2, (scrn.height - getHeight()) / 2);
    }

    //
    // EFFECTS: creates a title for the application
    private void loadTopOfScreen() {
        titleLabel = new JLabel(HEADER_TEXT, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Comics Sans MS", Font.BOLD, 24));

        JPanel top = new JPanel(); 
        top.setLayout(new BorderLayout());
        top.add(titleLabel, BorderLayout.NORTH);
        inventoryPannel = new InventoryPannel(inventoryPannel, defaultTableModel, table, catalog);
        top.add(inventoryPannel, BorderLayout.SOUTH);
        add(top, BorderLayout.NORTH);
    }

    // EFFECTS: loads the save button 
    private void loadSaveingButtons() {
        loadingLable = new JLabel(LOADING_TEXT, SwingConstants.CENTER);
        loadingLable.setFont(new Font("Comics Sans MS", Font.BOLD, 24));
        
        saveButton = new JButton("Save your Catalog");
        loadButton = new JButton("Re-load past saved Catalog");
        saveButton.addActionListener(this);
        loadButton.addActionListener(this);

        JPanel underTable = new JPanel();
        underTable.setLayout(new FlowLayout(FlowLayout.CENTER));
        inventoryPannel = new InventoryPannel(inventoryPannel, defaultTableModel, table, catalog);
        underTable.add(loadingLable, BorderLayout.NORTH);
        underTable.add(saveButton);
        underTable.add(loadButton);
        
        add(underTable, BorderLayout.SOUTH);
    }


    // EFFECTS: Loads the table for the application with headers/explanations
    private void loadTable() {

        JPanel middle = new JPanel();

        String[] columNames = {"Name", "Catagory", "Amount In Stock", "Selling Price", "Stock Status"};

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
        scrollPane.setPreferredSize(new Dimension(900, 300));
        middle.add(scrollPane);
        add(middle, BorderLayout.CENTER);

    }
  

    // EFFECTS: runs the program
    public static void main(String[] args) {
        SwingUtilities.invokeLater(InventoryScreen::new);
    }

}
