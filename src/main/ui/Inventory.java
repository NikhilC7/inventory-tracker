package ui;

import java.util.Scanner;

import model.Catalog;
import model.Item;

import java.util.ArrayList;

// Credits - Teller application for scanner and method setup

// Represents the interactive UI the user has with the inventory application
public class Inventory {
    
    private Catalog catalog;
    private Scanner input;
    
    // EFFECTS: runs the Inventory application
    Inventory() {
        runInventory();
    }


    // MODIFIES: this
    // EFFECTS: keeps the application running
    // Credits - This code is modified from the teller exmaple
    private void runInventory() {
        System.out.println("Welcome to the Inventory Tracker!");

        boolean keepGoing = true;
        String command = null;

        input = new Scanner(System.in);

        while (keepGoing) {
            displayMenu();
            command = input.next();
            
            if (command.equals("6")) {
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
            String inputCategory;
            System.out.println("Enter the Category you would like to see: ");
            inputCategory = input.nextLine();
            displayCatagory(inputCategory);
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
        System.out.println("6) Quit the application");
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
        System.out.println("What the the category of the item?");
        category = input.nextLine();
        System.out.println("What the the amount in stock of the item?");
        inStock = input.nextInt();
        System.out.println("What the the selling price of the item?");
        sellingPrice = input.nextDouble();

        Item userItem = new Item(name, category, inStock, sellingPrice);
        catalog.addItem(userItem);
        System.out.println("Great! " + name + "has been added!");

    }

    // MODIFIES: this
    // EFFECTS: deletes the item from the catalog
    private void deleteItem() {
        String itemRemove;
        ArrayList<Item> everyItem;
        everyItem = catalog.viewALl();
        boolean removed = false;

        System.out.println("What is the name of the item you would like to delete?");
        itemRemove = input.nextLine();
        while (removed == false) {
            for (Item i : everyItem) {
                if (i.getName().equals(itemRemove)) {
                    catalog.removeItem(i);
                    removed = true;
                }
            }
        }

        System.out.println("The item has been removed!");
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
    private void displayCatagory(String catagory) {
        ArrayList<Item> categoryItem;
        categoryItem = catalog.filterCatalog(catagory);
        System.out.println("Here are all of the items in the catalog under this category: " + catagory);
        for (Item i : categoryItem) {
            System.out.println("Name: " + i.getName());
            System.out.println("Amount In Stock: " + i.getInStock());
            System.out.println("Selling price: " + i.getsellingPrice());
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
}
