package ui;

import java.util.Scanner;

import model.Catalog;
import model.Item;
import persistence.JsonReader;
import persistence.JsonWriter;

import java.io.IOException;
import java.util.ArrayList;

// Credits - Teller application for scanner and method setup

// Represents the interactive UI the user has with the inventory application
public class Inventory {
    
    public static final String JSON_STORE = "./data/catalog.json";
    private Catalog catalog = new Catalog();
    private Scanner input;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;
    
    // EFFECTS: runs the Inventory application
    Inventory() {
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
        runInventory();
    }


    // MODIFIES: this
    // EFFECTS: keeps the application running
    // Credits - This code is modified from the Teller exmaple
    private void runInventory() {
        System.out.println("Welcome to the Inventory Tracker!");
        System.out.println("If you had a previous Catalog saved feel free to re-launch it!");

        boolean keepGoing = true;
        String command = null;

        input = new Scanner(System.in);

        while (keepGoing) {
            displayMenu();
            command = input.next();
            
            if (command.equals("9")) {
                keepGoing = false;
            } else {
                processCommand(command);
            }
        }
        System.out.println("You have quit the application!");
    }

    // MODIFIES: this
    // EFFECTS: processes the users input 
    private void processCommand(String userInput) {
        if (userInput.equals("1")) {
            addItem();
        } else if (userInput.equals("2")) {
            deleteItem();
        } else if (userInput.equals("3")) {
            displayCatalog();
        } else if (userInput.equals("4")) {
            displayCatalogStock();
        } else if (userInput.equals("5")) {
            displayCatagory();
        } else if (userInput.equals("6")) {
            updateStock();
        } else if (userInput.equals("7")) {
            saveCatalog();
        } else if (userInput.equals("8")) {
            loadCatalog();
        } else {
            System.out.println("Thats not a valid command, please try again.");
        }
    }

    // EFFECTS: displays the options to the user  
    private void displayMenu() {
        System.out.println("Please Select an option below:");
        System.out.println("1) Add an item to the Catalog");
        System.out.println("2) Delete an item from the Catalog");
        System.out.println("3) View the Catalog");
        System.out.println("4) Sort and view the Catalog by stock, lowest to highest");
        System.out.println("5) Display the items within a given category");
        System.out.println("6) Update the amount of stock in an item");
        System.out.println("7) Save the current catalog");
        System.out.println("8) Load the past saved catalog");
        System.out.println("9) Quit the application");
    }

    // MODIFIES: this
    // EFFECTS: adds an Item to the catalog
    private void addItem() {
        String name;
        String category;
        int inStock;
        double sellingPrice;

        
        System.out.println("What is the name of the item?");
        name = input.nextLine();
        name = input.nextLine();
        System.out.println("What the the category of the item?");
        category = input.nextLine();
        System.out.println("What the the amount in stock of the item?");
        inStock = input.nextInt();
        System.out.println("What the the selling price of the item?");
        sellingPrice = input.nextDouble();

        Item userItem = new Item(name, category, inStock, sellingPrice);
        catalog.addItem(userItem);
        System.out.println("Great! " + userItem.getName() + " has been added!");

    }

    // MODIFIES: this
    // EFFECTS: deletes the item from the catalog
    private void deleteItem() {
        Item itemtoRemove = null;
        String itemRemove;
        ArrayList<Item> everyItem = catalog.viewALl();
        boolean removed = false;
        System.out.println("What is the name of the item you would like to delete?");
        itemRemove = input.nextLine();
        itemRemove = input.nextLine();
        while (removed == false) {
            for (Item i : everyItem) {
                if (i.getName().equals(itemRemove)) {
                    itemtoRemove = i;
                    removed = true;
                }
            }
            if (removed == true) {
                catalog.removeItem(itemtoRemove);
                System.out.println("The item has been removed!");
            } else {
                System.out.println("Nothing was removed!");
                System.out.println("You may have inputed the wrong name or the catalog is empty!");
                removed = true;
            }
        }  
    }

    // EFFECTS: shows all the items in the catalog
    private void displayCatalog() {
        ArrayList<Item> everyItem;
        everyItem = catalog.viewALl();
        System.out.println("Here are all of the items in the catalog:");
        for (Item i : everyItem) {
            System.out.println("Name: " + i.getName());
            System.out.println("Category: " + i.getCateogry());
            System.out.println("Amount In Stock: " + i.getInStock());
            System.out.println("Selling price: " + i.getsellingPrice());
            System.out.println();
        }
    }

    // EFFECTS: shows all the items in the catalog under a catagory
    private void displayCatagory() {
        System.out.println("Under what cateogry?");
        String inputCategory = input.nextLine();
        inputCategory = input.nextLine();
        ArrayList<Item> categoryItem = catalog.filterCatalog(inputCategory);
        if (categoryItem != null && !categoryItem.isEmpty()) {
            System.out.println("Here are all of the items in the catalog under this category: " + inputCategory);
            for (Item i : categoryItem) {
                System.out.println("Name: " + i.getName());
                System.out.println("Amount In Stock: " + i.getInStock());
                System.out.println("Selling price: " + i.getsellingPrice());
                System.out.println();
            }
        } else {
            System.out.println("There is nothing in the catalog, or you misentered the category!");
            System.out.println();
        }
    }

    // EFFECTS: shows items by stock, low -> high
    private void displayCatalogStock() {
        ArrayList<Item> stockItem;
        stockItem = catalog.orderByStock();
        System.out.println("Here are all of the items ordered from least to most in stock:");
        for (Item i : stockItem) {
            System.out.println("Name: " + i.getName());
            System.out.println("Amount In Stock: " + i.getInStock());
            System.out.println("Selling price: " + i.getsellingPrice());
            System.out.println();
        }

    }

    // EFFECTS: updates amount in stock of an item
    private void updateStock() {

        if (catalog.getSize() <= 0) {
            System.out.println("There are no items in the list!\nAdd an item before editing stock!");
            return;
        } 

        System.out.println("For what Item do you want to update the stock of?");
        String name = input.nextLine();
        name = input.nextLine();
        Item i = catalog.getItem(name);
        if (i == null) {
            System.out.println("You have entered something incorrectly!");
        } else if (name.equals(i.getName())) { 
            interactionHelper();
            String incDec = input.next();
            if (incDec.equals("i")) {
                int amountInc = incDecAmount("i"); 
                i.updateAdded(amountInc);
            } else if (incDec.equals("d")) {
                int amountDec = incDecAmount("d");
                i.updateSold(amountDec);
            } else {
                System.out.println("You have entered something incorrectly! Try again!");
            } 
        }
    } 

    // REQUIRES: Nothing
    // EFFECTS: helper method to ask user questions
    private void interactionHelper() {
        System.out.println("Would you like to increase or decrease the amount in Stock?");
        System.out.println("To increase press 'i' to decrease press 'd'");
    }

    // REQUIRES: String i or d
    // EFFECTS: helper method to increase/decrease the stock
    private int incDecAmount(String s) {
        if (s.equals("i")) {
            System.out.println("Increase by how much? Enter a postive integer number.");
            int amount = input.nextInt();
            return amount;
        } else if (s.equals("d")) {
            System.out.println("Decrease by how much? Enter a postive integer number.");
            int amount = input.nextInt();
            return amount;
        }
        return 0;
    }

    // EFFECTS: saves the catalog to file
    private void saveCatalog() {
        try {
            jsonWriter.open();
            jsonWriter.write(catalog);
            jsonWriter.close();
            System.out.println("Saved the current Catalog to " + JSON_STORE + "!");
        } catch (IOException e) {
            System.out.println("UNable to read from file: " + JSON_STORE);
        }
    }
    
    // EFFECTS: loads the saved catalog to the reader
    private void loadCatalog() {
        try {
            catalog = jsonReader.read();
            System.out.println("Loaded the past Catalog from " + JSON_STORE);
            System.out.println("Press 3 to view the saved Catalog!");
            System.out.println("Feel free to change anything about it and save it again!");
        } catch (IOException e) {
            System.out.println("Unable to read from file: " + JSON_STORE);
        }
    }
}
