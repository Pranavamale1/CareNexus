// package home.Pharmacy_Login_Side;

// import javafx.application.Platform;
// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.control.*;
// import javafx.scene.effect.DropShadow;
// import javafx.scene.image.Image;
// import javafx.scene.image.ImageView;
// import javafx.scene.layout.*;
// import javafx.scene.paint.Color;
// import javafx.scene.shape.Circle;
// import javafx.scene.text.Font;
// import javafx.scene.text.FontWeight;
// import org.json.JSONArray;
// import org.json.JSONObject;

// import java.awt.Desktop;
// import java.io.BufferedReader;
// import java.io.InputStreamReader;
// // import java.net.HttpURLConnection;
// // import java.net.URI;
// // import java.net.URL;
// import java.net.*;

// public class health {

//     private static final String API_KEY = "86c991b72c6041efab443c1495e1a087";
//     private GridPane grid;
//     private ScrollPane scrollPane;
//     private VBox wrapper;
//     private ProgressIndicator loader;

//     public ScrollPane createNearbyMedicalStoresPane() {
//         grid = new GridPane();
//         grid.setPadding(new Insets(30));
//         grid.setHgap(30);
//         grid.setVgap(30);
//         grid.setAlignment(Pos.CENTER);

//         Button refreshBtn = new Button("🔄 Refresh Nearby Stores");
//         refreshBtn.setFont(Font.font("Arial", FontWeight.BOLD, 16));
//         refreshBtn.setStyle(
//                 "-fx-background-color: #6c5ce7; -fx-text-fill: white; -fx-background-radius: 20; -fx-padding: 10 20;");
//         refreshBtn.setOnAction(e -> fetchAndAddMedicalStores());

//         loader = new ProgressIndicator();
//         loader.setVisible(false);

//         wrapper = new VBox(20, refreshBtn, loader, grid);
//         wrapper.setAlignment(Pos.TOP_CENTER);
//         wrapper.setPadding(new Insets(20));

//         scrollPane = new ScrollPane(wrapper);
//         scrollPane.setFitToWidth(true);
//         scrollPane.setStyle("-fx-background-color: transparent;");
//         scrollPane.setPrefSize(1500, 800);

//         fetchAndAddMedicalStores(); // initial load
//         return scrollPane;
//     }

//     private void fetchAndAddMedicalStores() {
//         loader.setVisible(true); // show loading indicator
//         new Thread(() -> {
//             try {
//                 // ⿡ Get IP location
//                 URL ipUrl = new URL("https://api.geoapify.com/v1/ipinfo?&apiKey=" + API_KEY);
//                 HttpURLConnection ipConn = (HttpURLConnection) ipUrl.openConnection();
//                 ipConn.setRequestProperty("Accept", "application/json");
//                 BufferedReader ipReader = new BufferedReader(new InputStreamReader(ipConn.getInputStream()));
//                 StringBuilder ipSb = new StringBuilder();
//                 String ipLine;
//                 while ((ipLine = ipReader.readLine()) != null)
//                     ipSb.append(ipLine);
//                 ipReader.close();

//                 JSONObject ipJson = new JSONObject(ipSb.toString());
//                 JSONObject location = ipJson.getJSONObject("location");
//                 double lat = location.getDouble("latitude");
//                 double lon = location.getDouble("longitude");

//                 // Small randomness to vary results
//                 lat += (Math.random() - 0.5) / 100;
//                 lon += (Math.random() - 0.5) / 100;

//                 // ⿢ Get Nearby Pharmacies
//                 // String placesUrl = "https://api.geoapify.com/v2/places?" +
//                 // "categories=healthcare.pharmacy&" +
//                 // "filter=circle:" + lon + "," + lat + ",3000&" +
//                 // "limit=9&apiKey=" + API_KEY;

//                 String placesUrl = "https://api.geoapify.com/v2/places?" +
//                         "categories=healthcare.pharmacy&" +
//                         "filter=circle:" + lon + "," + lat + ",3000&" +
//                         "limit=9&apiKey=" + API_KEY;

//                 HttpURLConnection conn = (HttpURLConnection) new URL(placesUrl).openConnection();
//                 conn.setRequestProperty("Accept", "application/json");
//                 BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
//                 StringBuilder sb = new StringBuilder();
//                 String line;
//                 while ((line = reader.readLine()) != null)
//                     sb.append(line);
//                 reader.close();

//                 JSONObject json = new JSONObject(sb.toString());
//                 JSONArray features = json.getJSONArray("features");

//                 Platform.runLater(() -> {
//                     grid.getChildren().clear();
//                     int columns = 3;
//                     for (int i = 0; i < features.length(); i++) {
//                         JSONObject obj = features.getJSONObject(i);
//                         JSONObject prop = obj.getJSONObject("properties");

//                         String name = prop.optString("name", "Unnamed Pharmacy");
//                         String address = prop.optString("formatted", "Address not available");
//                         String hours = prop.optString("opening_hours", "Timings not listed");
//                         String openNow = prop.has("opening_hours")
//                                 ? (prop.optBoolean("opening_hours.open_now", false) ? "🟢 Open Now" : "🔴 Closed")
//                                 : "⚪ Unknown";

//                         JSONObject geometry = obj.getJSONObject("geometry");
//                         JSONArray coordinates = geometry.getJSONArray("coordinates");
//                         double mapLon = coordinates.getDouble(0);
//                         double mapLat = coordinates.getDouble(1);

//                         VBox card = createMedicalStoreCard(name, address, hours, openNow, mapLat, mapLon);
//                         grid.add(card, i % columns, i / columns);
//                     }
//                     loader.setVisible(false); // hide loading after update
//                 });

//             } catch (Exception e) {
//                 e.printStackTrace();
//                 Platform.runLater(() -> {
//                     loader.setVisible(false);
//                     Alert alert = new Alert(Alert.AlertType.ERROR);
//                     alert.setTitle("Error");
//                     alert.setHeaderText("Failed to load nearby stores");
//                     alert.setContentText(e.getMessage());
//                     alert.showAndWait();
//                 });
//             }
//         }).start();
//     }

//     private VBox createMedicalStoreCard(String name, String type, String timing, String openNow, double lat,
//             double lon) {
//         VBox card = new VBox(15);
//         card.setPadding(new Insets(20));
//         card.setAlignment(Pos.CENTER);
//         card.setPrefSize(400, 250);
//         card.setStyle(
//                 "-fx-background-radius: 25; -fx-background-color: linear-gradient(to bottom right, #ff6ec4, #7873f5);");
//         card.setEffect(new DropShadow(10, Color.gray(0.3)));

//        // ImageView storeLogo = new ImageView(new Image("/Assets/icons/logoooooo.jpg"));
//         ImageView storeLogo = new ImageView(new Image(getClass().getResourceAsStream("/Assets/icons/logoooooo.jpg")));

//        storeLogo.setFitWidth(60);
//         storeLogo.setFitHeight(60);
//         storeLogo.setPreserveRatio(false); // Make it strictly square

//         // Clip the image to a perfect circle
//         Circle clip = new Circle(30, 30, 30); // centerX, centerY, radius
//         storeLogo.setClip(clip);

//         // Outer circle background (white border)
//         StackPane logoContainer = new StackPane();
//         logoContainer.setPrefSize(80, 80);
//         logoContainer.setMaxSize(80, 80);
//         logoContainer.setStyle(
//                 "-fx-background-color: white;" +
//                         "-fx-background-radius: 50%;" +
//                         "-fx-border-radius: 50%;" +
//                         "-fx-padding: 10;");
//         logoContainer.getChildren().add(storeLogo);

//         Circle statusDot = new Circle(6,
//                 openNow.contains("🟢") ? Color.LIMEGREEN : (openNow.contains("🔴") ? Color.RED : Color.GRAY));
//         StackPane logoWithDot = new StackPane(logoContainer, statusDot);
//         StackPane.setAlignment(statusDot, Pos.TOP_LEFT);
//         StackPane.setMargin(statusDot, new Insets(0, 6, 6, 0));

//         Label storeName = new Label(name);
//         storeName.setTextFill(Color.WHITE);
//         storeName.setFont(Font.font("Arial", FontWeight.BOLD, 20));

//         Label storeType = new Label(type);
//         storeType.setTextFill(Color.WHITE);
//         storeType.setFont(Font.font("Arial", 14));

//         Label openLabel = new Label(openNow);
//         openLabel.setTextFill(Color.WHITE);
//         openLabel.setFont(Font.font("Arial", FontWeight.BOLD, 13));

//         HBox tags = new HBox(10, createTag("Home Delivery"), createTag("Emergency"), createTag("Open 24/7"));
//         tags.setAlignment(Pos.CENTER);

//         HBox stats = new HBox(20, createStat("⏰", timing, "Timing"));
//         stats.setAlignment(Pos.CENTER);

//         Button locationBtn = new Button("📍 View Location");
//         locationBtn.setFont(Font.font("Arial", FontWeight.BOLD, 14));
//         locationBtn.setStyle(
//                 "-fx-background-color: white; -fx-text-fill: #6c5ce7; -fx-background-radius: 20; -fx-padding: 10 20;");
//         locationBtn.setOnAction(e -> {
//             try {
//                 String url = String.format("https://www.google.com/maps/search/?api=1&query=%f,%f", lat, lon);
//                 Desktop.getDesktop().browse(URI.create(url));
//             } catch (Exception ex) {
//                 ex.printStackTrace();
//             }
//         });

//         card.getChildren().addAll(logoWithDot, storeName, storeType, openLabel, tags, stats, locationBtn);
//         return card;
//     }

//     private Label createTag(String text) {
//         Label tag = new Label(text);
//         tag.setFont(Font.font("Arial", FontWeight.NORMAL, 13));
//         tag.setStyle(
//                 "-fx-background-color: #2d3436; -fx-text-fill: white; -fx-padding: 6 12; -fx-background-radius: 20;");
//         return tag;
//     }

//     private VBox createStat(String icon, String value, String label) {
//         VBox stat = new VBox(3);
//         stat.setAlignment(Pos.CENTER);
//         Label iconLabel = new Label(icon);
//         iconLabel.setFont(Font.font(20));
//         Label valueLabel = new Label(value);
//         valueLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));
//         valueLabel.setTextFill(Color.WHITE);
//         Label textLabel = new Label(label);
//         textLabel.setFont(Font.font("Arial", 12));
//         textLabel.setTextFill(Color.WHITE);
//         stat.getChildren().addAll(iconLabel, valueLabel, textLabel);
//         return stat;
//     }
// }



package home.Pharmacy_Login_Side;

import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import org.json.JSONArray;
import org.json.JSONObject;

import java.awt.Desktop;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.*;

public class health {

    private static final String API_KEY = "86c991b72c6041efab443c1495e1a087";
    private GridPane grid;
    private ScrollPane scrollPane;
    private VBox wrapper;
    private ProgressIndicator loader;

    public ScrollPane createNearbyMedicalStoresPane() {
        grid = new GridPane();
        grid.setPadding(new Insets(30));
        grid.setHgap(30);
        grid.setVgap(30);
        grid.setAlignment(Pos.CENTER);

        Button refreshBtn = new Button("🔄 Refresh Nearby Stores");
        refreshBtn.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        refreshBtn.setStyle(
                "-fx-background-color: #6c5ce7; -fx-text-fill: white; -fx-background-radius: 20; -fx-padding: 10 20;");
        refreshBtn.setOnAction(e -> fetchAndAddMedicalStores());

        loader = new ProgressIndicator();
        loader.setVisible(false);

        wrapper = new VBox(20, refreshBtn, loader, grid);
        wrapper.setAlignment(Pos.TOP_CENTER);
        wrapper.setPadding(new Insets(20));

        scrollPane = new ScrollPane(wrapper);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: transparent;");
        scrollPane.setPrefSize(1500, 800);

        fetchAndAddMedicalStores(); // initial load
        return scrollPane;
    }

 private void fetchAndAddMedicalStores() {
    loader.setVisible(true); // show loading indicator
    new Thread(() -> {
        try {
            // 🔁 Use fixed coordinates for Pune (FC Road area)
            double lat = 18.5284;
            double lon = 73.8567;

            // Small randomness to vary results slightly
            lat += (Math.random() - 0.5) / 100;
            lon += (Math.random() - 0.5) / 100;

            // ⿢ Get Nearby Pharmacies in Pune
            String placesUrl = "https://api.geoapify.com/v2/places?" +
                    "categories=healthcare.pharmacy&" +
                    "filter=circle:" + lon + "," + lat + ",3000&" +
                    "limit=9&apiKey=" + API_KEY;

            HttpURLConnection conn = (HttpURLConnection) new URL(placesUrl).openConnection();
            conn.setRequestProperty("Accept", "application/json");
            BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null)
                sb.append(line);
            reader.close();

            JSONObject json = new JSONObject(sb.toString());
            JSONArray features = json.getJSONArray("features");

            Platform.runLater(() -> {
                grid.getChildren().clear();
                int columns = 3;
                for (int i = 0; i < features.length(); i++) {
                    JSONObject obj = features.getJSONObject(i);
                    JSONObject prop = obj.getJSONObject("properties");

                    String name = prop.optString("name", "Unnamed Pharmacy");
                    String address = prop.optString("formatted", "Address not available");
                    String hours = prop.optString("opening_hours", "Timings not listed");
                    String openNow = prop.has("opening_hours")
                            ? (prop.optBoolean("opening_hours.open_now", false) ? "🟢 Open Now" : "🔴 Closed")
                            : "⚪ Unknown";

                    JSONObject geometry = obj.getJSONObject("geometry");
                    JSONArray coordinates = geometry.getJSONArray("coordinates");
                    double mapLon = coordinates.getDouble(0);
                    double mapLat = coordinates.getDouble(1);

                    VBox card = createMedicalStoreCard(name, address, hours, openNow, mapLat, mapLon);
                    grid.add(card, i % columns, i / columns);
                }
                loader.setVisible(false); // hide loading after update
            });

        } catch (Exception e) {
            e.printStackTrace();
            Platform.runLater(() -> {
                loader.setVisible(false);
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText("Failed to load nearby stores");
                alert.setContentText(e.getMessage());
                alert.showAndWait();
            });
        }
    }).start();
}


    private VBox createMedicalStoreCard(String name, String type, String timing, String openNow, double lat,
                                        double lon) {
        VBox card = new VBox(15);
        card.setPadding(new Insets(20));
        card.setAlignment(Pos.CENTER);
        card.setPrefSize(400, 250);
        card.setStyle("-fx-background-radius: 25; -fx-background-color: linear-gradient(to bottom right, #ff6ec4, #7873f5);");
        card.setEffect(new DropShadow(10, Color.gray(0.3)));

        ImageView storeLogo = new ImageView(new Image(getClass().getResourceAsStream("/Assets/icons/logoooooo.jpg")));
        storeLogo.setFitWidth(60);
        storeLogo.setFitHeight(60);
        storeLogo.setPreserveRatio(false);

        Circle clip = new Circle(30, 30, 30);
        storeLogo.setClip(clip);

        StackPane logoContainer = new StackPane();
        logoContainer.setPrefSize(80, 80);
        logoContainer.setMaxSize(80, 80);
        logoContainer.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 50%;" +
                        "-fx-border-radius: 50%;" +
                        "-fx-padding: 10;");
        logoContainer.getChildren().add(storeLogo);

        Circle statusDot = new Circle(6,
                openNow.contains("🟢") ? Color.LIMEGREEN : (openNow.contains("🔴") ? Color.RED : Color.GRAY));
        StackPane logoWithDot = new StackPane(logoContainer, statusDot);
        StackPane.setAlignment(statusDot, Pos.TOP_LEFT);
        StackPane.setMargin(statusDot, new Insets(0, 6, 6, 0));

        Label storeName = new Label(name);
        storeName.setTextFill(Color.WHITE);
        storeName.setFont(Font.font("Arial", FontWeight.BOLD, 20));

        Label storeType = new Label(type);
        storeType.setTextFill(Color.WHITE);
        storeType.setFont(Font.font("Arial", 14));

        Label openLabel = new Label(openNow);
        openLabel.setTextFill(Color.WHITE);
        openLabel.setFont(Font.font("Arial", FontWeight.BOLD, 13));

        HBox tags = new HBox(10, createTag("Home Delivery"), createTag("Emergency"), createTag("Open 24/7"));
        tags.setAlignment(Pos.CENTER);

        HBox stats = new HBox(20, createStat("⏰", timing, "Timing"));
        stats.setAlignment(Pos.CENTER);

        Button locationBtn = new Button("📍 View Location");
        locationBtn.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        locationBtn.setStyle(
                "-fx-background-color: white; -fx-text-fill: #6c5ce7; -fx-background-radius: 20; -fx-padding: 10 20;");
        locationBtn.setOnAction(e -> {
            try {
                String url = String.format("https://www.google.com/maps/search/?api=1&query=%f,%f", lat, lon);
                Desktop.getDesktop().browse(URI.create(url));
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        card.getChildren().addAll(logoWithDot, storeName, storeType, openLabel, tags, stats, locationBtn);
        return card;
    }

    private Label createTag(String text) {
        Label tag = new Label(text);
        tag.setFont(Font.font("Arial", FontWeight.NORMAL, 13));
        tag.setStyle(
                "-fx-background-color: #2d3436; -fx-text-fill: white; -fx-padding: 6 12; -fx-background-radius: 20;");
        return tag;
    }

    private VBox createStat(String icon, String value, String label) {
        VBox stat = new VBox(3);
        stat.setAlignment(Pos.CENTER);
        Label iconLabel = new Label(icon);
        iconLabel.setFont(Font.font(20));
        Label valueLabel = new Label(value);
        valueLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        valueLabel.setTextFill(Color.WHITE);
        Label textLabel = new Label(label);
        textLabel.setFont(Font.font("Arial", 12));
        textLabel.setTextFill(Color.WHITE);
        stat.getChildren().addAll(iconLabel, valueLabel, textLabel);
        return stat;
    }
}