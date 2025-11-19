package ui;

import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.TableCellRenderer;
import javax.xml.catalog.Catalog;

import model.Item;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.border.Border;
import javax.swing.table.TableCellRenderer;
import java.awt.Color;
import java.awt.Component;

// Code inspired by ColorRenderer.java exmaple on Oracle Site
public class ColorRender extends DefaultTableCellRenderer {
    
    private static final int LOW_STOCK = 25;

    public ColorRender(Catalog catalog) {
        setOpaque(true); 
    }

    public Component getTableCellRendererComponent(
                            JTable table, Object color,
                            boolean isSelected, boolean hasFocus,
                            int row, int column) {

        JLabel label = (JLabel) super.getTableCellRendererComponent(table, color, isSelected, hasFocus, row, column);
        
        String dataObject = (String) table.getValueAt(row, 3);
        int data = Integer.parseInt(dataObject);

        if (data >= LOW_STOCK) {
            table.setBackground(Color.GREEN);
        } else if (data < LOW_STOCK) {
            table.setBackground(Color.RED);
        } else {
            // something wrong if this happens
            table.setBackground(Color.YELLOW);
        }

        return label;
    }
        
}
