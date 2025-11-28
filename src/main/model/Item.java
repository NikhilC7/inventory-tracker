package model;

import org.json.JSONObject;

import persistence.Writable;

// Represents an item holding all the neccessary information abt it
public class Item implements Writable {

    private static final int LOW_STOCK = 25;

    private String name;
    private String category;
    private int inStock;
    private double sellingPrice;

    public Item(String name, String category, int inStock, double sellingPrice) {
        this.name = name;
        this.category = category;
        this.inStock = inStock;
        this.sellingPrice = sellingPrice;

        // Idea for these two if statments comes from the Teller example
        // that was provided as a lecture starter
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

        EventLog.getInstance().logEvent(new Event("An Item's Stock has been decreased!"));

    }

    // REQUIRES: added > 0
    // MODIFIES: this
    // EFFECTS: changes the amount in stock by the units added
    public void updateAdded(int added) {

        while (added > 0) {
            inStock++;
            added--;
        }

        EventLog.getInstance().logEvent(new Event("An Item's Stock has been increased!"));

    }

    // EFFECTS: checks to see if an item is low in stock
    public boolean isLowStock() {
        if (LOW_STOCK >= inStock) {
            return true;
        }
        return false;
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", name);
        json.put("category", category);
        json.put("inStock", inStock);
        json.put("sellingPrice", sellingPrice);
        return json;
    }
}
