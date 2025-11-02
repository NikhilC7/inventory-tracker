package persistence;

import org.json.JSONObject;

// All of persistance package is modeled on the sample code
public interface Writable {
    // EFFECTS: returns this as JSON object
    JSONObject toJson();
}

