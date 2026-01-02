package home.Ambulance_Login_Side;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.*;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import org.json.JSONArray;
import org.json.JSONObject;

import java.awt.Desktop;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.*;
import java.util.ArrayList;
import java.util.List;

public class NearByHospitals {

    private static final String API_KEY = "AIzaSyDLBkijG1wR635E23FM3WY_mRAUvGm-WbA";
    private static final double USER_LAT = 18.4576;
    private static final double USER_LNG = 73.8531;

    public Parent getView() {
        VBox root = new VBox(20);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.TOP_CENTER);

        Button fetchBtn = new Button("🔍 Show Nearby Hospitals");
        fetchBtn.setStyle("-fx-font-size: 18; -fx-background-color: #4CAF50; -fx-text-fill: white;");

        VBox cardsContainer = new VBox(20);
        ScrollPane scrollPane = new ScrollPane(cardsContainer);
        scrollPane.setFitToWidth(true);

        root.getChildren().addAll(fetchBtn, scrollPane);

        fetchBtn.setOnAction(e -> {
            fetchBtn.setDisable(true);
            new Thread(() -> fetchAndDisplayHospitals(cardsContainer, fetchBtn)).start();
        });
        return root;
    }

    private void fetchAndDisplayHospitals(VBox cardsContainer, Button fetchBtn) {
        try {
            String placesUrl = String.format(
                    "https://maps.googleapis.com/maps/api/place/nearbysearch/json?location=%f,%f&radius=3000&type=hospital&key=%s",
                    USER_LAT, USER_LNG, API_KEY);

            HttpURLConnection conn = (HttpURLConnection) new URL(placesUrl).openConnection();
            BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder placesResponse = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null)
                placesResponse.append(line);
            reader.close();

            JSONObject json = new JSONObject(placesResponse.toString());
            JSONArray results = json.getJSONArray("results");

            List<Pane> cards = new ArrayList<>();

            for (int i = 0; i < results.length(); i++) {
                JSONObject hospital = results.getJSONObject(i);
                String name = hospital.optString("name", "Unnamed");
                String address = hospital.optString("vicinity", "Address not available");

                JSONObject location = hospital.getJSONObject("geometry").getJSONObject("location");
                double lat = location.getDouble("lat");
                double lng = location.getDouble("lng");

                String category = "Hospital";
                JSONArray types = hospital.optJSONArray("types");
                if (types != null && types.length() > 0) {
                    category = types.getString(0).replace("_", " ");
                }

                String[] distTime = getDistanceAndTime(lat, lng);
                String distance = distTime[0];
                String duration = distTime[1];

                Pane card = createHospitalCard(name, address, category, distance, duration, lat, lng);
                cards.add(card);
            }

            Platform.runLater(() -> {
                cardsContainer.getChildren().clear();
                HBox row = null;
                for (int i = 0; i < cards.size(); i++) {
                    if (i % 3 == 0) {
                        row = new HBox(30);
                        row.setAlignment(Pos.CENTER);
                        row.setPadding(new Insets(10));
                        cardsContainer.getChildren().add(row);
                    }
                    row.getChildren().add(cards.get(i));
                }
                fetchBtn.setDisable(false);
            });

        } catch (Exception e) {
            e.printStackTrace();
            Platform.runLater(() -> showError("API Error", e.getMessage()));
        }
    }

    private String[] getDistanceAndTime(double lat, double lng) {
        try {
            String distUrl = String.format(
                    "https://maps.googleapis.com/maps/api/distancematrix/json?origins=%f,%f&destinations=%f,%f&key=%s",
                    USER_LAT, USER_LNG, lat, lng, API_KEY);

            HttpURLConnection conn = (HttpURLConnection) new URL(distUrl).openConnection();
            BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder distResponse = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null)
                distResponse.append(line);
            reader.close();

            JSONObject json = new JSONObject(distResponse.toString());
            JSONObject element = json.getJSONArray("rows").getJSONObject(0)
                    .getJSONArray("elements").getJSONObject(0);

            String distance = element.getJSONObject("distance").getString("text");
            String duration = element.getJSONObject("duration").getString("text");

            return new String[] { distance, duration };

        } catch (Exception e) {
            return new String[] { "N/A", "N/A" };
        }
    }

    private Pane createHospitalCard(String name, String address, String category, String distance, String duration,
            double lat, double lng) {
        VBox card = new VBox(10);
        card.setPadding(new Insets(20));
        card.setStyle("-fx-background-color: linear-gradient(from 0% 0% to 100% 100%, #d0e2ff, #ffffff)\r\n" + //
                ";" +
                "-fx-border-color: #3498db;" +
                "-fx-border-radius: 12;" +
                "-fx-background-radius: 12;");
        card.setPrefWidth(320);
        card.setAlignment(Pos.CENTER);

        StackPane emojiCircle = new StackPane();
        emojiCircle.setPrefSize(60, 60);
        emojiCircle.setMaxSize(60, 60);
        emojiCircle.setStyle("-fx-background-color: #3498db; -fx-background-radius: 50%;");

        Text emoji = new Text("🏥");
        emoji.setStyle("-fx-font-size: 28;");
        emojiCircle.getChildren().add(emoji);

        Text nameText = new Text(name);
        nameText.setStyle("-fx-font-size: 16; -fx-font-weight: bold;");

        Text addressText = new Text(address);
        addressText.setStyle("-fx-font-size: 13;");
        addressText.setWrappingWidth(280);

        Text categoryText = new Text(category.toUpperCase());
        categoryText.setStyle("-fx-font-weight: bold; -fx-fill: #555;");

        Text distTimeText = new Text(distance + " • " + duration);
        distTimeText.setStyle("-fx-fill: #777; -fx-font-size: 12;");

        Button viewBtn = new Button("📍 View Location");
        viewBtn.setStyle("-fx-background-color: #2980b9; -fx-text-fill: white;");
        viewBtn.setOnAction(e -> {
            try {
                String mapUrl = String.format("https://www.google.com/maps/search/?api=1&query=%f,%f", lat, lng);
                Desktop.getDesktop().browse(new URI(mapUrl));
            } catch (Exception ex) {
                showError("Failed to open location", ex.getMessage());
            }
        });

        card.getChildren().addAll(emojiCircle, nameText, categoryText, addressText, distTimeText, viewBtn);

        // Shadow effect on hover
        card.setOnMouseEntered(e -> card.setStyle(
                "-fx-background-color: linear-gradient(from 0% 0% to 100% 100%, #a7c4f1ff, #ffffff);" +
                        "-fx-border-color: #3498db;" +
                        "-fx-border-radius: 12;" +
                        "-fx-background-radius: 12;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 8, 0, 2, 2);"));
        card.setOnMouseExited(e -> card.setStyle(
                "-fx-background-color: linear-gradient(from 0% 0% to 100% 100%, #e6f0ff, #ffffff);" +
                        "-fx-border-color: #3498db;" +
                        "-fx-border-radius: 12;" +
                        "-fx-background-radius: 12;"));

        return card;
    }

    private void showError(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR, message);
        alert.setTitle("Error");
        alert.setHeaderText(title);
        alert.showAndWait();
    }
}