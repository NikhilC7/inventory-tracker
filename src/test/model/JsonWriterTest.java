package model;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import java.io.IOException;
import java.util.List;

import org.junit.jupiter.api.Test;

import persistence.JsonReader;
import persistence.JsonWriter;

public class JsonWriterTest extends JsonTest {

    //NOTE TO CPSC 210 STUDENTS: the strategy in designing tests for the JsonWriter is to
    //write data to a file and then use the reader to read it back in and check that we
    //read in a copy of what was written out.

    @Test
    void testWriterInvalidFile() {
        try {
            JsonWriter writer = new JsonWriter("./data/my\nofile.json");
            writer.open();
            fail("IOException was expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testWriterEmptyCatelog() {
        try {
            Catalog catalog = new Catalog();
            JsonWriter writer = new JsonWriter("./data/testWriterEmptyCatelog.json");
            writer.open();
            writer.write(catalog);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterEmptyCatelog.json");
            catalog = reader.read();
            assertEquals(0, catalog.getSize());

        } catch (IOException e) {
            fail("Exception shuold not have been thrown");
        }
    }

    @Test
    void testWriterGeneralCatalog() {
        try {
            Catalog catalog = new Catalog();
            catalog.addItem(new Item("Laptop", "Electronic", 100, 1500.00));
            catalog.addItem(new Item("Iphone", "Electronic", 310, 850.99));
            catalog.addItem(new Item("Pencil", "Writing", 100000, 2.99));
            JsonWriter writer = new JsonWriter("./data/testWriterGeneralCatalog.json");
            writer.open();
            writer.write(catalog);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterGeneralCatalog.json");
            catalog = reader.read();
            assertEquals(3, catalog.getSize());
            List<Item> items = catalog.viewALl();
            assertEquals(3, items.size());
            assertEquals(items.get(0), catalog.getItem("Laptop"));
        } catch (IOException e) {
            fail("Exception should nothave been thrown");
        }
    }
    
}
