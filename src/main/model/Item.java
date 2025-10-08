package model;

public class Item {

    private final int LOW_STOCK_AMOUNT = 25;

    private String name;
    private String category;
    private int inStock;
    private double sellingPrice;

    // Represents an intem of inventory  having an item name, category, units in stock, selling price
    public Item(String name, String category, int inStock, double sellingPrice) {
  
        
    }
   
    // REQUIRES: sold > 0
    // MODIFIES: this
    // EFFECTS: changes the amount in stock by the units sold
    public void updateSold(int sold) {

  

    }

    // REQUIRES: added > 0
    // MODIFIES: this
    // EFFECTS: changes the amount in stock by the units added
    public void updateAdded(int added) {
        
  

    }

    // EFFECTS: checks to see if an item is low in stock
    public boolean isLowStock() {
 

}
