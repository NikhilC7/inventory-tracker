package model;

import static org.junit.Assert.assertEquals;

public class JsonTest {

    protected void checkItem(String name, String category, int inStock, double sellingPrice, Item item) {
        assertEquals(name, item.getName());
        assertEquals(category, item.getCateogry());
        assertEquals(inStock, item.getInStock());
        assertEquals(sellingPrice, item.getsellingPrice(), .0000001);
        // Had errors with the doubles before, and again with these Tests
        // Used google to look up how to deal with doubles and asssertEquals
    }
}
