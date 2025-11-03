package persistence;

import model.Catalog;
import org.json.JSONObject;

import java.io.FileNotFoundException;
import java.io.PrintWriter;

import java.io.*;




// Represents a writer that write JSON representation of Catelog to file
public class JsonWriter {

    private static final int TAB = 4;
    private PrintWriter writer;
    private String destination;

    //EFFECTS: constructs writer to write to destination file
    public JsonWriter(String destination) {
        this.destination = destination;

    }

    // MODIFIES: this
    // EFFECTS: opens writer; throws FIleNotFoundExcpetion if destination file
    // cannot be opened for writing
    public void open() throws FileNotFoundException {
        writer = new PrintWriter(new File(destination));
    }

    // MODIFIES: this
    // EFFECTS: writes JSON representation of Catalog to file
    public void write(Catalog c) {
        JSONObject json = c.toJson();
        saveToFile(json.toString(TAB));
    }

    // MODIFIES: this 
    // EFFECTS: closes writer
    public void close() {
        writer.close();
    }

    // MODIFIES: this
    // EFFECTS: writes string to file
    private void saveToFile(String json) {
        writer.print(json);
    }
    
}
