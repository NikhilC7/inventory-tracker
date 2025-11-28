package model;

import java.util.ArrayList;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writable;

// Represents an arbitrary sized list that holds all the Items
public class Catalog implements Writable {

    private ArrayList<Item> itemCatalog;

    // MODIFIES: this
    // EFFECTS: creats a catalog holding no items at first 
    public Catalog() {
        itemCatalog = new ArrayList<>();
    }

    // EFFECTS: clears the entire catlog, resetting it
    public void emptyCataog() {
        itemCatalog.clear();
        EventLog.getInstance().logEvent(new Event("Catalag has been cleared!"));
    }

    // REQUIRES: Item object
    // MODIFIES: this
    // EFFECTS: adds the given item to the Catalog
    public void addItem(Item item) {
        itemCatalog.add(item);
        EventLog.getInstance().logEvent(new Event("An Item has been added to the Catalog!"));
    }

    // REQUIRES: Item object
    // MODIFIES: this
    // EFFECTS: removes an item to the Catalog
    public void removeItem(Item item) {
        itemCatalog.remove(item);
        EventLog.getInstance().logEvent(new Event("An Item has been removed from the Catalog!"));
    }

    // REQUIRES: given String category 
    // MODIFIES: nothing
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
    // MODIFIES: nothing
    // EFFECTS: returns the given item
    public Item getItem(String itemName) {

        EventLog.getInstance().logEvent(new Event("An Item has been specific searched for!"));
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

    // EFFECTS: returns list of items ordered by lowest to highest stock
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

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("items", itemsToJson());
        return json;
    }

    // EFFECTS: returns item in this catalogas a JSON array
    private JSONArray itemsToJson() {
        JSONArray jsonArray = new JSONArray();

        for (Item i : itemCatalog) {
            jsonArray.put(i.toJson());
        }

        return jsonArray;

    }

}