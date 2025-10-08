package model;

public class Item {

    private final int LOW_STOCK_AMOUNT = 25;

    private String name;
    private String category;
    private int inStock;
    private double sellingPrice;

    // Represents an intem of inventory  having an item name, category, units in stock, selling price
    public Item(String name, String category, int inStock, double sellingPrice) {
        this.name = name;
        this.category = category;
        this.inStock = inStock;
        this.sellingPrice = sellingPrice;

        if (inStock <= 0) {
            this.inStock = 0;
        }

        if (sellingPrice <= 0) {
            this.sellingPrice = 0;
        }
        
    }

    public String getName() {
        return name;
    }

    public String getCateogry() {
        return category;
    }

    public int getInStock() {
        return inStock;
    }

    public double getsellingPrice() {
        return sellingPrice;
    }
   
    // REQUIRES: sold > 0
    // MODIFIES: this
    // EFFECTS: changes the amount in stock by the units sold
    public void updateSold(int sold) {

        while (sold > 0) {
            inStock--;
            sold--;
        }

    }

    // REQUIRES: added > 0
    // MODIFIES: this
    // EFFECTS: changes the amount in stock by the units added
    public void updateAdded(int added) {
        
        while (added > 0) {
            inStock++;
            added--;
        }

    }

    // EFFECTS: checks to see if an item is low in stock
    public boolean isLowStock() {
        if (LOW_STOCK_AMOUNT >= inStock) {
            return true;
        }
        return false;
    }

}
