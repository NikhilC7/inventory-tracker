package model;

import static org.junit.Assert.assertEquals;

import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CatalogTest {
    // two different Catalogs
    private Catalog tesCatalog; 
    private Catalog testCatalog2;

    // Items to add to the Catalogs
    private Item testItem;
    private Item testItem2;
    private Item testItem3;
    private Item testItem4;

    @BeforeEach
    void runBefore() {

        tesCatalog = new Catalog();
        testCatalog2 = new Catalog();
        
        testItem = new Item("Laptop", "Electronic", 100, 500);
        testItem2 = new Item("Iphone", "Electronic", 300, 200.99);
        testItem3 = new Item("AppleWatch", "Electronic", 10, 150);
        testItem4 = new Item("Jeans", "Clothing", 700, 50);
    
    }

    @Test
    void testContructor() {
        assertEquals(0, tesCatalog.getSize());
        assertEquals(0, testCatalog2.getSize());
    }

    @Test
    void testAddItem() {
        tesCatalog.addItem(testItem);
        assertEquals(1, tesCatalog.getSize());
        tesCatalog.addItem(testItem2);
        tesCatalog.addItem(testItem3);
        assertEquals(3, tesCatalog.getSize());
    }

    @Test
    void testRemoveItem() {
        tesCatalog.addItem(testItem);
        tesCatalog.addItem(testItem2);
        tesCatalog.addItem(testItem3);
        tesCatalog.addItem(testItem4);
        assertEquals(4, tesCatalog.getSize());
        tesCatalog.removeItem(testItem4);
        assertEquals(3, tesCatalog.getSize());
        tesCatalog.removeItem(testItem3);
        tesCatalog.removeItem(testItem2);
        tesCatalog.removeItem(testItem);
        assertEquals(0, tesCatalog.getSize());
    }

    @Test
    void testFilterCatalog() {
        tesCatalog.addItem(testItem);
        tesCatalog.addItem(testItem2);
        tesCatalog.addItem(testItem3);
        tesCatalog.addItem(testItem4);

        ArrayList<Item> filterTest = new ArrayList<Item>();
        tesCatalog.filterCatalog("Electronic");
        assertEquals(3, filterTest.size());
    }

    @Test
    void testGetItem() {
        tesCatalog.addItem(testItem);
        assertEquals(testItem, tesCatalog.getItem("Laptop"));
        tesCatalog.addItem(testItem2);
        tesCatalog.addItem(testItem3);
        tesCatalog.addItem(testItem4);
        assertEquals(testItem4, tesCatalog.getItem("Jeans"));
    }

    @Test
    void testGetSize() {
        tesCatalog.addItem(testItem);
        tesCatalog.addItem(testItem2);
        tesCatalog.addItem(testItem3);
        tesCatalog.addItem(testItem4);
        assertEquals(4, tesCatalog.getSize());
        tesCatalog.removeItem(testItem4);
        assertEquals(3, tesCatalog.getSize());
    }

    @Test
    void testOrderByStock() {
        tesCatalog.addItem(testItem);
        tesCatalog.addItem(testItem2);
        tesCatalog.addItem(testItem3);
        tesCatalog.addItem(testItem4);

        ArrayList<Item> orderStockTest = new ArrayList<Item>();
        assertEquals(orderStockTest.get(0), testItem4);
        assertEquals(orderStockTest.get(1), testItem3);
        assertEquals(orderStockTest.get(2), testItem2);
        assertEquals(orderStockTest.get(3), testItem);
    }
} 
