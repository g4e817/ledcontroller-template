package at.edu.c02.ledcontroller;

import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.Test;

import static org.mockito.Mockito.*;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

public class LedControllerTest {

    @Test
    public void testTurnOffAllLeds() throws Exception {

        ApiService apiService = mock(ApiService.class);

        LedController controller = new LedControllerImpl(apiService);

        controller.turnOffAllLeds();

        verify(apiService).setLight("13", false, "#fff");
        verify(apiService).setLight("14", false, "#fff");
    public void testGetGroupLedsReturnsLightsFromApi() throws Exception {
        // 1. Mock für ApiService erstellen
        ApiService apiServiceMock = mock(ApiService.class);

        // 2. Beispiel-JSON-Antwort wie in der Aufgabenstellung vorbereiten
        String fakeJsonResponse = """
                {
                  "lights": [
                    { "id": 13, "on": true, "color": "#fff" },
                    { "id": 14, "on": false, "color": "#000" }
                  ]
                }
                """;
        when(apiServiceMock.getLights()).thenReturn(new JSONObject(fakeJsonResponse));

        // 3. LedControllerImpl mit dem Mock testen
        LedController controller = new LedControllerImpl(apiServiceMock);
        JSONArray result = controller.getGroupLeds();

        // 4. Erwartungen prüfen
        assertEquals(2, result.length());

        JSONObject firstLed = result.getJSONObject(0);
        assertEquals(13, firstLed.getInt("id"));
        assertTrue(firstLed.getBoolean("on"));
        assertEquals("#fff", firstLed.getString("color"));

        JSONObject secondLed = result.getJSONObject(1);
        assertEquals(14, secondLed.getInt("id"));
        assertFalse(secondLed.getBoolean("on"));
        assertEquals("#000", secondLed.getString("color"));

        // 5. Sicherstellen, dass apiService.getLights() genau einmal aufgerufen wurde
        verify(apiServiceMock, times(1)).getLights();
    }
}