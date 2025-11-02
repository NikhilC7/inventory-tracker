package model;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import java.io.IOException;
import java.util.List;

import org.junit.Test;

import persistence.JsonReader;
import persistence.JsonWriter;

public class JsonReaderTest extends JsonTest {

    @Test
    void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/noSuchFile.json");
        try {
            Catalog catalog = reader.read();
            fail("IOException expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testReaderEmptyCatalog() {
        JsonReader reader = new JsonReader("./data/testReaderEmptyCatalog.json");
        try {
            Catalog catalog = reader.read();
            assertEquals(0, catalog.getSize());

        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    void testReaderGeneralCatalog() {
        JsonReader reader = new JsonReader("./data/testReaderGeneralCatalog.json");
        try {
            Catalog catalog = reader.read();
            assertEquals(0, catalog.getSize());
            List<Item> items = catalog.viewALl();
            checkItem("Laptop", "Electronic", 100, 1500.00, items.get(0));
            checkItem("Iphone", "Electronic", 310, 850.99, items.get(1));
            checkItem("Pencil", "Writing", 100000, 2.99, items.get(2));
            
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }
    
}
