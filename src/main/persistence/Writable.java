package persistence;

import org.json.JSONObject;

// All of persistance package is modeled on the sample code
// Represents the main JSON object and saving/storing input
public interface Writable {
    // EFFECTS: returns this as JSON object
    JSONObject toJson();
}

