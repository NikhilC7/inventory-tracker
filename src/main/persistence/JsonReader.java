package persistence;

import java.io.IOException;

import org.json.JSONObject;

import model.Catalog;

// Represents a reader that reads Catelog from JSON data stored in file
public class JsonReader {

    private Catalog cat = new Catalog();

    // EFFECTS: constructs reader to read from source file
    public JsonReader(String source) {

    }

    // EFFECTS: reades Catelog from file and returns it
    // throws IOException if an error occurs reading data from file
    public Catalog read() throws IOException {
        return cat;

    }

    // EFFECTS reads source file as string and returns it
    private String readFile(String source) throws IOException {
        return "";
    }

    // EFFECTS: parses Catalog from JSON object and returns it
    private Catalog parseCatalog(JSONObject jsonObject) {
        return cat;
    }

    // MODIFIES: Catalog
    // EFFECTS: parses Items from JSON object and adds them to Catalog
    private void addItems(Catalog c, JSONObject jsonObject) {

    }

    // MODIFIES: Catalog
    // EFFECTS: parses Catalog from JSON object and adds it to Catalog
    private void addItem(Catalog catagory, JSONObject jsonObject) {
        
    }
}
