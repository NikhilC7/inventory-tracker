package persistence;

import java.io.FileNotFoundException;

import model.Catalog;

// Represents a writer that write JSON representation of Catelog to file
public class JsonWriter {

    //EFFECTS: constructs writer to write to destination file
    public JsonWriter(String destination) {

    }

    // MODIFIES: this
    // EFFECTS: opens writer; throws FIleNotFoundExcpetion if destination file
    // cannot be opened for writing
    public void open() throws FileNotFoundException {

    }

    // MODIFIES: this
    // EFFECTS: writes JSON representation of Catalog to file
    public void write(Catalog c) {

    }

    // MODIFIES: this 
    // EFFECTS: closes writer
    public void close() {

    }

    // MODIFIES: this
    // EFFECTS: writes string to file
    private void saveToFile(String json) {

    }
    
}
