package home.Doctors_Login_Side;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;

import java.awt.Desktop;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;

public class NearByBloodBank {

    private static final String API_KEY = "AIzaSyDLBkijG1wR635E23FM3WY_mRAUvGm-WbA";
    private static final double USER_LAT = 18.5204;
    private static final double USER_LNG = 73.8567;

    private final FlowPane resultsPane = new FlowPane();

    public Parent getView() {
        Label heading = new Label("Nearby Blood Banks");
        heading.setFont(Font.font("Segoe UI", FontWeight.BOLD, 26));
        heading.setTextFill(Color.web("#d62828"));

        Button findBtn = new Button("🩸 Find Nearby Blood Banks");
        findBtn.setStyle("-fx-background-radius: 30; -fx-font-size: 16px;" +
                "-fx-background-color: linear-gradient(to right, #ff6b6b, #f94d6a); -fx-text-fill: white;");
        findBtn.setPadding(new Insets(10, 20, 10, 20));
        findBtn.setOnAction(e -> fetchNearbyBloodBanks());

        resultsPane.setHgap(20);
        resultsPane.setVgap(20);
        resultsPane.setPadding(new Insets(30));
        resultsPane.setPrefWrapLength(1320); // 3 cards per row
        resultsPane.setAlignment(Pos.TOP_LEFT);

        ScrollPane scrollPane = new ScrollPane(resultsPane);

        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background: transparent; -fx-border-color: transparent -fx-bacg;");

        VBox root = new VBox(20, heading, findBtn, scrollPane);
        root.setAlignment(Pos.TOP_CENTER);
        root.setPadding(new Insets(30));
        root.setStyle("-fx-background-color: #f2f4f7;");

        root.setPrefHeight(1400);
        return root;
    }

    private void fetchNearbyBloodBanks() {
        resultsPane.getChildren().clear();
        new Thread(() -> {
            try {
                String nbUrl = String.format(
                        "https://maps.googleapis.com/maps/api/place/nearbysearch/json?location=%f,%f&radius=5000&keyword=blood+bank&key=%s",
                        USER_LAT, USER_LNG, API_KEY);
                JsonObject nbJson = fetchJSON(nbUrl);
                JsonArray results = nbJson.getAsJsonArray("results");

                for (JsonElement el : results) {
                    JsonObject obj = el.getAsJsonObject();
                    String name = obj.get("name").getAsString();
                    String address = obj.get("vicinity").getAsString();
                    String rating = obj.has("rating") ? obj.get("rating").getAsString() : "N/A";

                    JsonObject loc = obj.getAsJsonObject("geometry").getAsJsonObject("location");
                    double lat = loc.get("lat").getAsDouble();
                    double lng = loc.get("lng").getAsDouble();

                    String dmUrl = String.format(
                            "https://maps.googleapis.com/maps/api/distancematrix/json?origins=%f,%f&destinations=%f,%f&key=%s",
                            USER_LAT, USER_LNG, lat, lng, API_KEY);
                    JsonObject dmJson = fetchJSON(dmUrl);
                    JsonObject el0 = dmJson.getAsJsonArray("rows")
                            .get(0).getAsJsonObject()
                            .getAsJsonArray("elements")
                            .get(0).getAsJsonObject();

                    String distance = el0.getAsJsonObject("distance").get("text").getAsString();
                    String duration = el0.getAsJsonObject("duration").get("text").getAsString();

                    String available = "A+, B+, O+, AB-, O-"; // Dummy blood groups

                    VBox card = createCard(name, address, rating, distance, duration, available, lat, lng);
                    Platform.runLater(() -> resultsPane.getChildren().add(card));
                }

            } catch (Exception ex) {
                ex.printStackTrace();
                Platform.runLater(() -> {
                    Label error = new Label("❌ Error fetching data. Check network/API key.");
                    error.setTextFill(Color.RED);
                    resultsPane.getChildren().add(error);
                });
            }
        }).start();
    }

    private JsonObject fetchJSON(String urlStr) throws Exception {
        URL url = new URL(urlStr);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");
        BufferedReader rdr = new BufferedReader(
                new InputStreamReader(conn.getInputStream()));
        StringBuilder sb = new StringBuilder();
        String line;
        while ((line = rdr.readLine()) != null)
            sb.append(line);
        rdr.close();
        return JsonParser.parseString(sb.toString()).getAsJsonObject();
    }

    private VBox createCard(String name, String address, String rating,
            String distance, String duration, String groups, double lat, double lng) {

        // 🩸 Blood drop image from URL
        Image image = new Image("Assets/DoctorCards/BloodDrop.jpg", true);
        ImageView imageView = new ImageView(image);
        imageView.setFitWidth(80);
        imageView.setFitHeight(80);
        imageView.setClip(new Circle(40, 40, 40)); // Circular image

        // 🔴 Red border circular container
        StackPane circleContainer = new StackPane(imageView);
        circleContainer.setPrefSize(80, 80);
        circleContainer.setMaxSize(80, 80);
        circleContainer.setStyle(
                "-fx-border-color: transparent; -fx-border-width: 2px; -fx-border-radius: 50%; -fx-background-radius: 50%;");

        // 📄 Text Labels (center aligned)
        Text nameText = new Text(name);
        nameText.setStyle("-fx-font-size: 15px; -fx-font-weight: bold;");
        nameText.setTextAlignment(TextAlignment.CENTER);
        nameText.setWrappingWidth(380);

        Text addrText = new Text(address);
        addrText.setStyle("-fx-font-size: 12px;");
        addrText.setTextAlignment(TextAlignment.CENTER);
        addrText.setWrappingWidth(380);

        Text rateText = new Text("⭐ Rating: " + rating);
        rateText.setStyle("-fx-font-size: 12px;");
        rateText.setTextAlignment(TextAlignment.CENTER);
        rateText.setWrappingWidth(380);

        Text distText = new Text("📍 " + distance + " • " + duration);
        distText.setStyle("-fx-font-size: 12px;");
        distText.setTextAlignment(TextAlignment.CENTER);
        distText.setWrappingWidth(380);

        Text grpText = new Text("💉 Blood Groups: " + groups);
        grpText.setStyle("-fx-font-size: 12px;");
        grpText.setTextAlignment(TextAlignment.CENTER);
        grpText.setWrappingWidth(380);

        // 🌍 Google Maps button
        Button mapBtn = new Button("Show Location 🌍");
        mapBtn.setStyle("-fx-background-color: #ef233c; -fx-text-fill: white; -fx-background-radius: 10;");
        mapBtn.setOnAction(e -> {
            try {
                String mapsUrl = String.format("https://www.google.com/maps/search/?api=1&query=%f,%f", lat, lng);
                Desktop.getDesktop().browse(URI.create(mapsUrl));
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        VBox info = new VBox(5, nameText, addrText, rateText, distText, grpText, mapBtn);
        info.setAlignment(Pos.CENTER);

        VBox card = new VBox(10, circleContainer, info);
        card.setPadding(new Insets(15));
        card.setPrefWidth(420);
        card.setPrefHeight(270);
        card.setStyle(
                "-fx-background-color: linear-gradient(to bottom right, #ffffff, #ffeaea);" +
                        "-fx-background-radius: 16;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 8, 0, 2, 4);");
        card.setAlignment(Pos.TOP_CENTER);

        return card;
    }
}