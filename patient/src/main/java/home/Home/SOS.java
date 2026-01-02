// package home.Home;

// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.control.Button;
// import javafx.scene.layout.*;
// import javafx.scene.text.Text;
// import org.json.JSONArray;
// import org.json.JSONObject;

// import java.awt.Desktop;
// import java.io.*;
// import java.net.*;

// public class SOS {

//     private final String API_KEY = "AIzaSyDLBkijG1wR635E23FM3WY_mRAUvGm-WbA"; // 🔁 Replace with your actual key
//     private final double USER_LAT = 18.457; // 🔁 Your latitude
//     private final double USER_LNG = 73.856; // 🔁 Your longitude

//     private VBox root;
//     private VBox resultContainer;

//     public SOS() {
//         root = new VBox(20);
//         root.setPadding(new Insets(20));
//         root.setAlignment(Pos.TOP_CENTER);

//         resultContainer = new VBox(15);
//         resultContainer.setPadding(new Insets(10));

//         Button sosButton = new Button("🚨 Emergency SOS - Find Ambulance Services");
//         sosButton.setStyle("-fx-background-color: red; -fx-text-fill: white; -fx-font-size: 16;");

//         sosButton.setOnAction(e -> fetchNearbyAmbulances());

//         root.getChildren().addAll(sosButton, resultContainer);
//     }

//     public VBox getView() {
//         return root;
//     }

//     private void fetchNearbyAmbulances() {
//         resultContainer.getChildren().clear();

//         try {
//             String nearbyUrl = String.format(
//                     "https://maps.googleapis.com/maps/api/place/nearbysearch/json?location=%f,%f&radius=7000&type=hospital&keyword=ambulance&key=%s",
//                     USER_LAT, USER_LNG, API_KEY);

//             String response = getHttpResponse(nearbyUrl);
//             JSONObject json = new JSONObject(response);
//             JSONArray results = json.getJSONArray("results");

//             FlowPane cardsPane = new FlowPane();
//             cardsPane.setPadding(new Insets(10));
//             cardsPane.setHgap(20);
//             cardsPane.setVgap(20);
//             cardsPane.setPrefWidth(1050);

//             for (int i = 0; i < results.length(); i++) {
//                 JSONObject place = results.getJSONObject(i);
//                 String name = place.getString("name");
//                 String address = place.optString("vicinity", "No Address");

//                 JSONObject loc = place.getJSONObject("geometry").getJSONObject("location");
//                 double lat = loc.getDouble("lat");
//                 double lng = loc.getDouble("lng");

//                 String placeId = place.optString("place_id", "");
//                 String phoneNumber = getPhoneNumber(placeId);
//                 String[] distanceInfo = getDistanceAndTime(lat, lng);

//                 Pane card = createAmbulanceCard(name, address, lat, lng, distanceInfo, phoneNumber);
//                 cardsPane.getChildren().add(card);
//             }

//             resultContainer.getChildren().add(cardsPane);

//         } catch (Exception ex) {
//             ex.printStackTrace();
//             resultContainer.getChildren().add(new Text("⚠ Failed to fetch ambulance services."));
//         }
//     }

//     private String getPhoneNumber(String placeId) {
//         if (placeId == null || placeId.isEmpty())
//             return "Phone: N/A";

//         try {
//             String url = String.format(
//                     "https://maps.googleapis.com/maps/api/place/details/json?place_id=%s&fields=formatted_phone_number&key=%s",
//                     placeId, API_KEY);
//             String response = getHttpResponse(url);
//             JSONObject json = new JSONObject(response);
//             return json.getJSONObject("result").optString("formatted_phone_number", "Phone: N/A");
//         } catch (Exception e) {
//             return "Phone: N/A";
//         }
//     }

//     private String[] getDistanceAndTime(double destLat, double destLng) throws IOException {
//         String url = String.format(
//                 "https://maps.googleapis.com/maps/api/distancematrix/json?origins=%f,%f&destinations=%f,%f&key=%s",
//                 USER_LAT, USER_LNG, destLat, destLng, API_KEY);

//         String json = getHttpResponse(url);
//         JSONObject obj = new JSONObject(json);
//         JSONArray rows = obj.getJSONArray("rows");
//         JSONArray elements = rows.getJSONObject(0).getJSONArray("elements");
//         JSONObject element = elements.getJSONObject(0);

//         String distance = element.getJSONObject("distance").getString("text");
//         String duration = element.getJSONObject("duration").getString("text");

//         return new String[] { distance, duration };
//     }

//     private Pane createAmbulanceCard(String name, String address, double lat, double lng, String[] distanceInfo,
//             String phoneNumber) {
//         VBox card = new VBox(10);
//         card.setPadding(new Insets(15));
//         card.setPrefWidth(300);
//         card.setStyle("-fx-background-color: linear-gradient(from 0% 0% to 100% 100%, #ff9999, #ffffff);" +
//                 "-fx-border-color: #b30000; -fx-border-radius: 12; -fx-background-radius: 12;" +
//                 "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 5, 0, 0, 4);");
//         card.setAlignment(Pos.CENTER);

//         StackPane emojiCircle = new StackPane();
//         emojiCircle.setPrefSize(60, 60);
//         emojiCircle.setStyle("-fx-background-color: #b30000; -fx-background-radius: 50%;");

//         Text emoji = new Text("🚑");
//         emoji.setStyle("-fx-font-size: 28;");
//         emojiCircle.getChildren().add(emoji);

//         Text nameText = new Text(name);
//         nameText.setStyle("-fx-font-size: 14; -fx-font-weight: bold;");

//         Text category = new Text("Category: Ambulance Service");
//         category.setStyle("-fx-font-size: 12; -fx-font-weight: bold;");

//         Text addressText = new Text(address);
//         addressText.setStyle("-fx-font-size: 12;");
//         addressText.setWrappingWidth(270);

//         Text distance = new Text("🛣 " + distanceInfo[0] + " • ⏱ " + distanceInfo[1]);
//         distance.setStyle("-fx-font-size: 12;");

//         Text phone = new Text("📞 " + phoneNumber);
//         phone.setStyle("-fx-font-size: 12;");

//         Button viewBtn = new Button("📍 View Location");
//         viewBtn.setStyle("-fx-background-color: #b30000; -fx-text-fill: white;");
//         viewBtn.setOnAction(e -> {
//             try {
//                 String mapUrl = String.format("https://www.google.com/maps/search/?api=1&query=%f,%f", lat, lng);
//                 Desktop.getDesktop().browse(new URI(mapUrl));
//             } catch (Exception ex) {
//                 ex.printStackTrace();
//             }
//         });

//         card.getChildren().addAll(emojiCircle, nameText, category, addressText, distance, phone, viewBtn);
//         return card;
//     }

//     private String getHttpResponse(String urlString) throws IOException {
//         URL url = new URL(urlString);
//         HttpURLConnection conn = (HttpURLConnection) url.openConnection();
//         conn.setRequestMethod("GET");

//         InputStream stream = conn.getInputStream();
//         BufferedReader reader = new BufferedReader(new InputStreamReader(stream));
//         StringBuilder response = new StringBuilder();
//         String line;

//         while ((line = reader.readLine()) != null)
//             response.append(line);

//         return response.toString();
//     }
// }


package home.Home;

import javafx.concurrent.Task;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ProgressIndicator;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.*;
import javafx.scene.text.Text;
import org.json.JSONArray;
import org.json.JSONObject;

import java.awt.Desktop;
import java.io.*;
import java.net.*;

public class SOS {

    private final String API_KEY = "AIzaSyDLBkijG1wR635E23FM3WY_mRAUvGm-WbA"; // Replace with actual API key
    private final double USER_LAT = 18.457;
    private final double USER_LNG = 73.856;

    private VBox root;
    private VBox resultContainer;
    private StackPane overlayPane;

    public SOS() {
        root = new VBox(20);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.TOP_CENTER);

        resultContainer = new VBox(15);
        resultContainer.setPadding(new Insets(10));

        Button sosButton = new Button("\uD83D\uDEA8 Emergency SOS - Find Ambulance Services");
        sosButton.setStyle("-fx-background-color: red; -fx-text-fill: white; -fx-font-size: 16;");
        sosButton.setOnAction(e -> fetchNearbyAmbulances());

        overlayPane = new StackPane();
        overlayPane.getChildren().add(resultContainer);

        ScrollPane scrollPane = new ScrollPane(overlayPane);
        scrollPane.setFitToWidth(true);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setPrefViewportHeight(600);

        root.getChildren().addAll(sosButton, scrollPane);
    }

    public VBox getView() {
        return root;
    }

   private void fetchNearbyAmbulances() {
    resultContainer.getChildren().clear();

    ProgressIndicator loader = new ProgressIndicator();
    loader.setStyle("-fx-progress-color: #4caf50;");
    overlayPane.getChildren().add(loader);

    Task<FlowPane> fetchTask = new Task<>() {
        @Override
        protected FlowPane call() throws Exception {
            String nearbyUrl = String.format(
                    "https://maps.googleapis.com/maps/api/place/nearbysearch/json?location=%f,%f&radius=10000&keyword=ambulance&key=%s",
                    USER_LAT, USER_LNG, API_KEY);

            String response = getHttpResponse(nearbyUrl);
            JSONObject json = new JSONObject(response);
            JSONArray results = json.getJSONArray("results");

            FlowPane cardsPane = new FlowPane();
            cardsPane.setPadding(new Insets(10));
            cardsPane.setHgap(20);
            cardsPane.setVgap(20);
            cardsPane.setAlignment(Pos.TOP_CENTER);

            // 🛠 Updated layout logic
            cardsPane.setPrefWrapLength(900); // controls row width for better wrapping
            cardsPane.setMaxWidth(Double.MAX_VALUE);

            if (results.length() == 0) {
                Text noResult = new Text("\u26A0 No ambulance services found nearby.");
                cardsPane.getChildren().add(noResult);
                return cardsPane;
            }

            for (int i = 0; i < results.length(); i++) {
                JSONObject place = results.getJSONObject(i);
                String name = place.getString("name");
                String address = place.optString("vicinity", "No Address");

                JSONObject loc = place.getJSONObject("geometry").getJSONObject("location");
                double lat = loc.getDouble("lat");
                double lng = loc.getDouble("lng");

                String placeId = place.optString("place_id", "");
                String phoneNumber = getPhoneNumber(placeId);
                String[] distanceInfo = getDistanceAndTime(lat, lng);

                Pane card = createAmbulanceCard(name, address, lat, lng, distanceInfo, phoneNumber);
                cardsPane.getChildren().add(card);
            }

            return cardsPane;
        }
    };

    fetchTask.setOnSucceeded(event -> {
        overlayPane.getChildren().remove(loader);
        resultContainer.getChildren().add(fetchTask.getValue());
    });

    fetchTask.setOnFailed(event -> {
        overlayPane.getChildren().remove(loader);
        resultContainer.getChildren().add(new Text("\u26A0 Failed to fetch ambulance services."));
    });

    new Thread(fetchTask).start();
}


    private String getPhoneNumber(String placeId) {
        if (placeId == null || placeId.isEmpty()) return "Phone: N/A";

        try {
            String url = String.format(
                    "https://maps.googleapis.com/maps/api/place/details/json?place_id=%s&fields=formatted_phone_number&key=%s",
                    placeId, API_KEY);
            String response = getHttpResponse(url);
            JSONObject json = new JSONObject(response);
            return json.getJSONObject("result").optString("formatted_phone_number", "Phone: N/A");
        } catch (Exception e) {
            return "Phone: N/A";
        }
    }

    private String[] getDistanceAndTime(double destLat, double destLng) throws IOException {
        String url = String.format(
                "https://maps.googleapis.com/maps/api/distancematrix/json?origins=%f,%f&destinations=%f,%f&key=%s",
                USER_LAT, USER_LNG, destLat, destLng, API_KEY);

        String json = getHttpResponse(url);
        JSONObject obj = new JSONObject(json);
        JSONArray rows = obj.getJSONArray("rows");
        JSONArray elements = rows.getJSONObject(0).getJSONArray("elements");
        JSONObject element = elements.getJSONObject(0);

        String distance = element.getJSONObject("distance").getString("text");
        String duration = element.getJSONObject("duration").getString("text");

        return new String[]{distance, duration};
    }

   private Pane createAmbulanceCard(String name, String address, double lat, double lng, String[] distanceInfo, String phoneNumber) {
    VBox card = new VBox(10);
    card.setPadding(new Insets(15));
    card.setPrefWidth(280);
    card.setPrefHeight(250);
    card.setStyle("""
        -fx-background-color: linear-gradient(from 0% 0% to 100% 100%, #ff9999, #ffffff);
        -fx-border-color: #b30000;
        -fx-border-radius: 12;
        -fx-background-radius: 12;
        -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 5, 0, 0, 4);
    """);
    card.setAlignment(Pos.TOP_CENTER);

    // Circle profile emoji background using Region for perfect circle
    StackPane emojiCircle = new StackPane();
    emojiCircle.setPrefSize(60, 60);
    emojiCircle.setMaxSize(60, 60);
    emojiCircle.setStyle("""
        -fx-background-color: #b30000;
        -fx-background-radius: 30;
        -fx-shape: "M30,0 A30,30 0 1,0 30.001,0 Z"; /* Perfect circle using SVG path */
    """);

    Text emoji = new Text("\uD83D\uDE91");
    emoji.setStyle("-fx-font-size: 28; -fx-fill: white;");
    emojiCircle.getChildren().add(emoji);

    Text nameText = new Text(name);
    nameText.setStyle("-fx-font-size: 14; -fx-font-weight: bold;");
    nameText.setWrappingWidth(260);

    Text category = new Text("Category: Ambulance Service");
    category.setStyle("-fx-font-size: 12; -fx-font-weight: bold;");
    category.setWrappingWidth(260);

    Text addressText = new Text(address);
    addressText.setStyle("-fx-font-size: 12;");
    addressText.setWrappingWidth(260);

    Text distance = new Text("\uD83D\uDEA3 " + distanceInfo[0] + " • \u23F1 " + distanceInfo[1]);
    distance.setStyle("-fx-font-size: 12;");
    distance.setWrappingWidth(260);

    Text phone = new Text("\uD83D\uDCDE " + phoneNumber);
    phone.setStyle("-fx-font-size: 12;");
    phone.setWrappingWidth(260);

    Button viewBtn = new Button("\uD83D\uDCCD View Location");
    viewBtn.setStyle("-fx-background-color: #b30000; -fx-text-fill: white;");
    viewBtn.setOnAction(e -> {
        try {
            String mapUrl = String.format("https://www.google.com/maps/search/?api=1&query=%f,%f", lat, lng);
            Desktop.getDesktop().browse(new URI(mapUrl));
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    });

    card.getChildren().addAll(emojiCircle, nameText, category, addressText, distance, phone, viewBtn);
    return card;
}


    private String getHttpResponse(String urlString) throws IOException {
        URL url = new URL(urlString);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");

        InputStream stream = conn.getInputStream();
        BufferedReader reader = new BufferedReader(new InputStreamReader(stream));
        StringBuilder response = new StringBuilder();
        String line;

        while ((line = reader.readLine()) != null)
            response.append(line);

        return response.toString();
    }
}