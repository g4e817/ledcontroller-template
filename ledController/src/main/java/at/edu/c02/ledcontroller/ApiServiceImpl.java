package at.edu.c02.ledcontroller;

import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public class ApiServiceImpl implements ApiService {
    private static final String BASE_URL = "https://campus02-led-server.vercel.app/api/rest";
    private static final String GROUP_KEY = "YOBVdAX9KS-p4I9nPBGedJ2G6-O3bGUtNaAzSlxbR80";

    @Override
    public JSONObject getLights() throws IOException {
        return sendRequest("/getLights", "GET", null);
    }

    @Override
    public JSONObject setLed(int id, String color, boolean state) throws IOException {
        JSONObject payload = new JSONObject();
        payload.put("id", id);
        payload.put("color", color);
        payload.put("state", state);
        return sendRequest("/setLight", "PUT", payload.toString());
    }


    private JSONObject sendRequest(String endpoint, String method, String jsonBody) throws IOException {
        URL url = new URL(BASE_URL + endpoint);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod(method);
        connection.setRequestProperty("X-LED-Group-Key", GROUP_KEY);

        if (jsonBody != null) {
            connection.setRequestProperty("Content-Type", "application/json");
            connection.setDoOutput(true);
            try (OutputStream os = connection.getOutputStream()) {
                os.write(jsonBody.getBytes(StandardCharsets.UTF_8));
            }
        }

        int responseCode = connection.getResponseCode();
        if (responseCode != HttpURLConnection.HTTP_OK) {
            String errorDetails = "";
            if (connection.getErrorStream() != null) {
                errorDetails = new String(connection.getErrorStream().readAllBytes(), StandardCharsets.UTF_8);
            }
            throw new IOException("Error: " + endpoint + " request failed with response code " + responseCode + " - " + errorDetails);
        }


    private JSONObject performApiRequest(String urlString) throws IOException {
        URL url = new URL(urlString);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("GET");
        connection.setRequestProperty("X-LED-Group-Key", "Todo");

        BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
        StringBuilder sb = new StringBuilder();

        BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8));
        StringBuilder sb = new StringBuilder();
        int character;
        while ((character = reader.read()) != -1) {
            sb.append((char) character);
        }
        reader.close();

        return new JSONObject(sb.toString());
    }

    @Override
    public JSONObject getLights() throws IOException {
        String url = "https://campus02-led-server.vercel.app/api/rest/getLights";
        return performApiRequest(url);
    }

    @Override
    public JSONObject getLight(String id) throws IOException {

        return new JSONObject(sb.toString());
        String url = "https://campus02-led-server.vercel.app/api/rest/getLight/" + id;
        return performApiRequest(url);
    }
}
