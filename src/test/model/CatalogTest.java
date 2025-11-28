package model;

import static org.junit.Assert.assertEquals;

import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

// Tests for the Catalog class
public class CatalogTest {
    // two different Catalogs
    private Catalog testCatalog; 
    private Catalog testCatalog2;

    // Items to add to the Catalogs
    private Item testItem;
    private Item testItem2;
    private Item testItem3;
    private Item testItem4;

    @BeforeEach
    void runBefore() {

        testCatalog = new Catalog();
        testCatalog2 = new Catalog();
        
        testItem = new Item("Laptop", "Electronic", 100, 500);
        testItem2 = new Item("Iphone", "Electronic", 300, 200.99);
        testItem3 = new Item("AppleWatch", "Electronic", 10, 150);
        testItem4 = new Item("Jeans", "Clothing", 700, 50);
    
    }

    @Test
    void testContructor() {
        assertEquals(0, testCatalog.getSize());
        assertEquals(0, testCatalog2.getSize());
    }

    @Test
    void testClear() {
        testCatalog.addItem(testItem);
        assertEquals(1, testCatalog.getSize());
        testCatalog.addItem(testItem2);
        testCatalog.addItem(testItem3);
        assertEquals(3, testCatalog.getSize());
        testCatalog.emptyCataog();
        assertEquals(0, testCatalog.getSize());
    }

    @Test
    void testAddItem() {
        testCatalog.addItem(testItem);
        assertEquals(1, testCatalog.getSize());
        testCatalog.addItem(testItem2);
        testCatalog.addItem(testItem3);
        assertEquals(3, testCatalog.getSize());
    }

    @Test
    void testRemoveItem() {
        testCatalog.addItem(testItem);
        testCatalog.addItem(testItem2);
        testCatalog.addItem(testItem3);
        testCatalog.addItem(testItem4);
        assertEquals(4, testCatalog.getSize());
        testCatalog.removeItem(testItem4);
        assertEquals(3, testCatalog.getSize());
        testCatalog.removeItem(testItem3);
        testCatalog.removeItem(testItem2);
        testCatalog.removeItem(testItem);
        assertEquals(0, testCatalog.getSize());
    }

    @Test
    void testFilterCatalog() {
        testCatalog.addItem(testItem);
        testCatalog.addItem(testItem2);
        testCatalog.addItem(testItem3);
        testCatalog.addItem(testItem4);
    
        ArrayList<Item> filterTest = new ArrayList<Item>();
        filterTest.add(testItem);
        filterTest.add(testItem2);
        filterTest.add(testItem3);

        assertEquals(filterTest, testCatalog.filterCatalog("Electronic"));
    
    }

    @Test
    void testGetItem() {
        testCatalog.addItem(testItem);
        assertEquals(testItem, testCatalog.getItem("Laptop"));
        testCatalog.addItem(testItem2);
        testCatalog.addItem(testItem3);
        testCatalog.addItem(testItem4);
        assertEquals(testItem4, testCatalog.getItem("Jeans"));
        assertEquals(null, testCatalog.getItem("failing"));
    }

    @Test
    void testGetSize() {
        testCatalog.addItem(testItem);
        testCatalog.addItem(testItem2);
        testCatalog.addItem(testItem3);
        testCatalog.addItem(testItem4);
        assertEquals(4, testCatalog.getSize());
        testCatalog.removeItem(testItem4);
        assertEquals(3, testCatalog.getSize());
    }

    @Test
    void testOrderByStock() {
        testCatalog.addItem(testItem);
        testCatalog.addItem(testItem2);
        testCatalog.addItem(testItem3);
        testCatalog.addItem(testItem4);

        ArrayList<Item> orderStockTest = new ArrayList<Item>();
        orderStockTest.add(testItem3);
        orderStockTest.add(testItem);
        orderStockTest.add(testItem2);
        orderStockTest.add(testItem4);

        assertEquals(orderStockTest, testCatalog.orderByStock());
    }

    @Test
    void testViewAll() {
        testCatalog.addItem(testItem);
        testCatalog.addItem(testItem2);
        testCatalog.addItem(testItem3);
        testCatalog.addItem(testItem4);

        ArrayList<Item> testAll = new ArrayList<Item>();
        testAll.add(testItem);
        testAll.add(testItem2);
        testAll.add(testItem3);
        testAll.add(testItem4);
    
        assertEquals(testAll, testCatalog.viewALl());

    }
} 
