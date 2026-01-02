
package home.controller;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

import org.json.JSONObject;

public class LoginAuthController {

    private static final String API_KEY = "AIzaSyDxxxmJnmtCByCvlao7d-jBjzdr1hRxP4w";

    private String lastErrorMessage = "";

    public boolean loginWithEmailAndPassword(String email, String password) {
        try {
            URL url = new URL("https://identitytoolkit.googleapis.com/v1/accounts:signInWithPassword?key=" + API_KEY);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);

            String payload = String.format(
                "{\"email\":\"%s\",\"password\":\"%s\",\"returnSecureToken\":true}",
                email, password);

            OutputStream os = conn.getOutputStream();
            os.write(payload.getBytes());
            os.flush();
            os.close();

            int responseCode = conn.getResponseCode();

            if (responseCode == 200) {
                lastErrorMessage = ""; // Clear previous error
                return true;
            } else {
                BufferedReader br = new BufferedReader(new InputStreamReader(conn.getErrorStream()));
                StringBuilder response = new StringBuilder();
                String line;
                while ((line = br.readLine()) != null) {
                    response.append(line);
                }

                JSONObject json = new JSONObject(response.toString());
                String errorCode = json.getJSONObject("error").getJSONArray("errors").getJSONObject(0).getString("message");

                switch (errorCode) {
                    case "EMAIL_NOT_FOUND":
                        lastErrorMessage = "\u26A0\uFE0F Email not registered.";
                        break;
                    case "INVALID_PASSWORD":
                        lastErrorMessage = "\u26A0\uFE0F Incorrect password.";
                        break;
                    case "INVALID_EMAIL":
                        lastErrorMessage = " Please enter a valid email address.";
                        break;
                    default:
                        lastErrorMessage = "Login failed: " + errorCode;
                        break;
                }

                return false;
            }

        } catch (Exception e) {
            e.printStackTrace();
            lastErrorMessage = "\u26A0\uFE0F An error occurred during login.";
            return false;
        }
    }

    public String getLastErrorMessage() {
        return lastErrorMessage;
    }
}