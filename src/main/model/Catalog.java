package model;

import java.util.ArrayList;

// Represents an arbitrary sized list that holds all the Items
public class Catalog {

    private ArrayList<Item> itemCatalog;

    // REQUIRES: nothing
    // MODIFIES: this
    // EFFECTS: creats a catalog holding no items at first 
    public Catalog() {
        itemCatalog = new ArrayList<>();
    }

    // REQUIRES: Item object
    // MODIFIES: this
    // EFFECTS: adds an item to the Catalog
    public void addItem(Item item) {
        itemCatalog.add(item);
    }

    // REQUIRES: Item object
    // MODIFIES: this
    // EFFECTS: removes an item to the Catalog
    public void removeItem(Item item) {
        itemCatalog.remove(item);
    }

    // REQUIRES: given category 
    // MODIFIES: 
    // EFFECTS: filters the list and only shows items in that category
    public void filterCatalog(String category) {
        itemCatalog.remove(itemCatalog);
    }

    // REQUIRES: given item name to find 
    // MODIFIES: 
    // EFFECTS: returns the given item
    public Item getItem(String itemName) {
        return null;
    }
 
    // EFFECTS: returns the catalog size 
    public int getSize() {
        return 0;
    }

    // EFFECTS: returns the list of all the items ordered by how much stock they have. Lowest -> Highest
    public ArrayList<Item> orderByStock() {
        return null;
    }










}