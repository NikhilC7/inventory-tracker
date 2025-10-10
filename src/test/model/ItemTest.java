package model;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

// Tests for the Item class
public class ItemTest {

    private Item testItem; 
    private Item testItem2;
    private Item problemItem;

    @BeforeEach
    void runBefore() {
        testItem = new Item("Laptop", "Electronic", 10000, 1500.50);
        testItem2 = new Item("Jeans", "Clothing", 500, 59.99);
        problemItem = new Item("test", "test", -4, -100);
    }

    @Test
    void testContructor() {
        assertEquals(10000, testItem.getInStock());
        assertEquals("Laptop", testItem.getName());
        assertEquals("Electronic", testItem.getCateogry());

        assertEquals(0, problemItem.getInStock());

        // ASK TA
        // assertEquals(59.99, testItem2.getsellingPrice());

        // ASK TA
        //assertEquals(0, problemItem.getsellingPrice());

        assertFalse(testItem.isLowStock());
        assertFalse(testItem2.isLowStock());
    }

    @Test
    void testUpdateSold() {
        testItem.updateSold(0);
        assertEquals(10000, testItem.getInStock());
        testItem.updateSold(10);
        assertEquals(9990, testItem.getInStock());        
        testItem.updateSold(100);
        assertEquals(9890, testItem.getInStock());
        testItem.updateSold(0);
        assertEquals(9890, testItem.getInStock());
    }

    @Test
    void testUpdateAdded() {
        testItem2.updateAdded(0);
        assertEquals(500, testItem2.getInStock());
        testItem2.updateAdded(10);
        assertEquals(510, testItem2.getInStock());
        testItem2.updateAdded(1);
        assertEquals(511, testItem2.getInStock());

        testItem.updateAdded(100);
        assertEquals(10100, testItem.getInStock());

    }

    @Test
    void testIsLowStock() {
        assertFalse(testItem.isLowStock());
        assertFalse(testItem2.isLowStock());
        testItem.updateSold(10000);
        assertTrue(testItem.isLowStock());
        testItem2.updateSold(474);
        assertFalse(testItem2.isLowStock());
        testItem2.updateSold(1);
        assertTrue(testItem2.isLowStock());
        testItem2.updateSold(8);
        assertTrue(testItem2.isLowStock());
        testItem2.updateAdded(1000);
        assertFalse(testItem2.isLowStock());
    }
}


