package at.edu.c02.ledcontroller;

import org.json.JSONObject;

import java.io.IOException;

public interface ApiService {
    JSONObject getLights() throws IOException;
    JSONObject setLed(int id, String color, boolean on) throws IOException;

    JSONObject getLight(String id) throws IOException;

    default void setLight(String id, boolean on, String color) throws IOException {
        throw new UnsupportedOperationException(
                "LED-Steuerung muss noch mit Story 2.1 verbunden werden"
        );
    }
}
