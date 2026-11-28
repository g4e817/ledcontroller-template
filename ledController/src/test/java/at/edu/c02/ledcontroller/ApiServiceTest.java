package at.edu.c02.ledcontroller;

import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class ApiServiceTest {

    @Test
    public void testSetLedEndToEnd() throws Exception {
        ApiService apiService = new ApiServiceImpl();
        int testLedId = 17;

        JSONObject initialLed = findLedById(apiService.getLights(), testLedId);
        boolean currentState = initialLed.getBoolean("on");
        String newColor = "#0f0";

        boolean newState = !currentState;

        apiService.setLed(testLedId, newColor, newState);

        JSONObject updatedLed = findLedById(apiService.getLights(), testLedId);
        assertEquals(newColor, updatedLed.getString("color"));
        assertEquals(newState, updatedLed.getBoolean("on"));
    }

    private JSONObject findLedById(JSONObject response, int id) {
        JSONArray lights = response.getJSONArray("lights");
        for (int i = 0; i < lights.length(); i++) {
            JSONObject led = lights.getJSONObject(i);
            if (led.getInt("id") == id) {
                return led;
            }
        }
        throw new IllegalArgumentException("LED with id " + id + " not found");
    }
}
