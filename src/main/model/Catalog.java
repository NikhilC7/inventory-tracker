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
    public ArrayList<Item> filterCatalog(String category) {

        ArrayList<Item> filterList = new ArrayList<>();

        for (Item i : itemCatalog) {
            if (category.equals(i.getCateogry())) {
                filterList.add(i);
            }
        }

        return filterList;
        
    }

    // REQUIRES: given item name to find 
    // MODIFIES: 
    // EFFECTS: returns the given item
    public Item getItem(String itemName) {
        for (Item i : itemCatalog) {
            if (itemName.equals(i.getName())) {
                return i;

            }
        }
        return null;
    }
 
    // EFFECTS: returns the catalog size 
    public int getSize() {
        return itemCatalog.size();
    }

    // EFFECTS: returns the list of all the items ordered by how much stock they have. Lowest -> Highest
    public ArrayList<Item> orderByStock() {

        ArrayList<Item> orderedList = new ArrayList<>();
        orderedList.add(itemCatalog.get(0));

        for (int i = 1; i < itemCatalog.size(); i++) {
            if (itemCatalog.get(i).getInStock() <= itemCatalog.get(i - 1).getInStock()) {
                orderedList.add(0, itemCatalog.get(i));
            } else {
                orderedList.add(itemCatalog.get(i));
            }
        }

        return orderedList;
    }

    // EFFECTS: returns al of the items in the Catalog
    public ArrayList<Item> viewALl() {
        return itemCatalog;



    }

      









}