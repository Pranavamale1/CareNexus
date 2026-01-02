package home.Pharmacy_Login_Side;

import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.EventListener;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.FirestoreException;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import com.google.firebase.cloud.FirestoreClient; // For Admin SDK
import com.google.firebase.FirebaseApp; // For Admin SDK
import com.google.firebase.FirebaseOptions; // For Admin SDK

import javafx.application.Platform; // For UI updates on JavaFX Application Thread
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.FileChooser;

import javax.annotation.Nullable; // For @Nullable annotation

import java.io.File;
import java.io.FileInputStream; // For loading service account key
import java.io.IOException;
import java.io.PrintWriter;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException; // For handling Futures

public class PrescriptionPage {

        private VBox cardContainer;
        private Map<String, Map<String, Object>> currentPrescriptions = new HashMap<>();
        private Firestore db;

        public PrescriptionPage() {
                try {
                        if (FirebaseApp.getApps().isEmpty()) {
                                FileInputStream serviceAccount = new FileInputStream(
                                                "path/to/your/serviceAccountKey.json");

                                FirebaseOptions options = FirebaseOptions.builder()
                                                .setCredentials(com.google.auth.oauth2.GoogleCredentials
                                                                .fromStream(serviceAccount))
                                                .setDatabaseUrl("https://YOUR_PROJECT_ID.firebaseio.com") // Replace
                                                                                                          // with your
                                                                                                          // project ID
                                                .build();

                                FirebaseApp.initializeApp(options);
                                System.out.println("Firebase initialized successfully.");
                        }
                        db = FirestoreClient.getFirestore();
                } catch (IOException e) {
                        System.err.println("Error initializing Firebase: " + e.getMessage());
                        e.printStackTrace();
                }
        }

        public Parent getView() {
                cardContainer = new VBox(20);
                cardContainer.setPadding(new Insets(30));
                cardContainer.setStyle("-fx-background-color: white;");
                cardContainer.setAlignment(Pos.TOP_CENTER);

                listenForPrescriptionUpdates();

                ScrollPane scrollPane = new ScrollPane(cardContainer);
                scrollPane.setFitToWidth(true);
                scrollPane.setStyle("-fx-background: white; -fx-background-color: white;");
                scrollPane.setPadding(new Insets(10));

                return scrollPane;
        }

        private void listenForPrescriptionUpdates() {
                if (db == null) {
                        System.err.println("Firestore not initialized. Cannot listen for updates.");
                        return;
                }

                db.collection("addPrescriptionData")
                                .addSnapshotListener(new EventListener<QuerySnapshot>() {
                                        @Override
                                        public void onEvent(@Nullable QuerySnapshot snapshots,
                                                        @Nullable FirestoreException e) {
                                                if (e != null) {
                                                        System.err.println("Listen failed:" + e);
                                                        Platform.runLater(() -> {
                                                                Alert errorAlert = new Alert(Alert.AlertType.ERROR,
                                                                                "Failed to load prescriptions: "
                                                                                                + e.getMessage());
                                                                errorAlert.setHeaderText(null);
                                                                errorAlert.showAndWait();
                                                        });
                                                        return;
                                                }

                                                if (snapshots != null) {
                                                        Platform.runLater(() -> cardContainer.getChildren().clear());
                                                        currentPrescriptions.clear();

                                                        for (DocumentSnapshot doc : snapshots.getDocuments()) {
                                                                String patientName = doc.getId();
                                                                Map<String, Object> prescriptionData = doc.getData();

                                                                if (prescriptionData != null) {
                                                                        currentPrescriptions.put(patientName,
                                                                                        prescriptionData);
                                                                        Platform.runLater(() -> {
                                                                                HBox card = createCard(patientName,
                                                                                                prescriptionData);
                                                                                cardContainer.getChildren().add(card);
                                                                        });
                                                                }
                                                        }
                                                        System.out.println("Prescriptions updated from Firestore.");
                                                }
                                        }
                                });
        }

        public void searchPatients(String query) {
                query = query.toLowerCase().trim();
                Platform.runLater(() -> cardContainer.getChildren().clear());

                List<HBox> matched = new ArrayList<>();
                List<HBox> others = new ArrayList<>();

                for (Map.Entry<String, Map<String, Object>> entry : currentPrescriptions.entrySet()) {
                        String patientName = entry.getKey();
                        Map<String, Object> prescriptionData = entry.getValue();

                        HBox card = createCard(patientName, prescriptionData);

                        if (patientName.toLowerCase().contains(query)) {
                                matched.add(card);
                                card.setStyle(card.getStyle() + "-fx-border-color: #4CAF50; -fx-border-width: 3;");
                        } else {
                                others.add(card);
                        }
                }

                Platform.runLater(() -> {
                        cardContainer.getChildren().addAll(matched);
                        cardContainer.getChildren().addAll(others);
                });
        }

        private HBox createCard(String patientName, Map<String, Object> prescriptionData) {
                HBox card = new HBox(20);
                card.setPadding(new Insets(20));
                card.setAlignment(Pos.CENTER_LEFT);
                card.setStyle(
                                "-fx-background-color: white;" +
                                                "-fx-background-radius: 12;" +
                                                "-fx-border-radius: 12;" +
                                                "-fx-border-color: #dddddd;" +
                                                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 6, 0.2, 0, 2);");

                ImageView imageView = new ImageView();
                String imageUrlFromFirestore = (String) prescriptionData.get("imageurl");

                System.out.println("--- Image Loading Debug for Patient: " + patientName + " ---");
                System.out.println("Image URL from Firestore (raw): " + imageUrlFromFirestore);

                try {
                        Image image;
                        if (imageUrlFromFirestore != null && (imageUrlFromFirestore.startsWith("http://")
                                        || imageUrlFromFirestore.startsWith("https://"))) {
                                System.out.println("Loading image from web URL: " + imageUrlFromFirestore);
                                image = new Image(imageUrlFromFirestore, 80, 80, true, true);
                        } else {
                                String localImagePath = "/Assets/selectUserimages/patient.jpg";
                                System.out.println("Loading image from local classpath (default/fallback): "
                                                + localImagePath);

                                URL resourceUrl = getClass().getResource(localImagePath);
                                if (resourceUrl == null) {
                                        System.err.println("ERROR: Local resource NOT FOUND for path: " + localImagePath
                                                        + ". This path is likely incorrect or the file is not in the classpath.");
                                } else {
                                        System.out.println("SUCCESS: Local resource found at URL: " + resourceUrl);
                                }
                                image = new Image(getClass().getResourceAsStream(localImagePath), 80, 80, true, true);
                        }

                        imageView.setImage(image);
                        if (image.isError()) {
                                System.err.println("ERROR: Image object itself reported an error loading. Error: "
                                                + image.getException());
                        } else {
                                System.out.println("SUCCESS: Image set for patient: " + patientName);
                        }
                } catch (Exception e) {
                        System.err.println("CRITICAL ERROR: Exception during image loading for: " + patientName
                                        + ". Exception: " + e.getMessage());
                        e.printStackTrace();
                        try {
                                String fallbackPath = "/Assets/PrescriptionPageImages/patient_placeholder.png";
                                URL fallbackUrl = getClass().getResource(fallbackPath);
                                if (fallbackUrl == null) {
                                        System.err.println("ERROR: Final fallback resource NOT FOUND for path: "
                                                        + fallbackPath);
                                } else {
                                        System.out.println("SUCCESS: Final fallback resource found at URL: "
                                                        + fallbackUrl);
                                }
                                Image fallbackImage = new Image(getClass().getResourceAsStream(fallbackPath), 80, 80,
                                                true, true);
                                imageView.setImage(fallbackImage);
                                if (fallbackImage.isError()) {
                                        System.err.println(
                                                        "ERROR: Final fallback image object itself reported an error loading from: "
                                                                        + fallbackPath + ". Error: "
                                                                        + fallbackImage.getException());
                                } else {
                                        System.out.println("SUCCESS: Final fallback image set for patient: "
                                                        + patientName);
                                }
                        } catch (Exception fallbackEx) {
                                System.err.println(
                                                "CRITICAL ERROR: Could not load ANY image (original or fallback) for: "
                                                                + patientName + ". Exception: "
                                                                + fallbackEx.getMessage());
                                fallbackEx.printStackTrace();
                        }
                }

                imageView.setFitHeight(80);
                imageView.setFitWidth(80);
                imageView.setSmooth(true);
                imageView.setPreserveRatio(true);
                imageView.setClip(new javafx.scene.shape.Circle(40, 40, 40));

                VBox infoBox = new VBox(8);
                infoBox.setAlignment(Pos.CENTER_LEFT);

                Label nameLabel = new Label(patientName);
                nameLabel.setFont(Font.font("Arial", 18));
                nameLabel.setTextFill(Color.web("#222222"));
                nameLabel.setStyle("-fx-font-weight: bold;");

                if (prescriptionData.containsKey("age")) {
                        Label ageLabel = new Label("Age: " + prescriptionData.get("age"));
                        ageLabel.setTextFill(Color.web("#555555"));
                        infoBox.getChildren().add(ageLabel);
                }
                if (prescriptionData.containsKey("gender")) {
                        Label genderLabel = new Label("Gender: " + prescriptionData.get("gender"));
                        genderLabel.setTextFill(Color.web("#555555"));
                        infoBox.getChildren().add(genderLabel);
                }
                if (prescriptionData.containsKey("diagnosis")) {
                        Label diagnosisLabel = new Label("Diagnosis: " + prescriptionData.get("diagnosis"));
                        diagnosisLabel.setTextFill(Color.web("#555555"));
                        infoBox.getChildren().add(diagnosisLabel);
                }

                infoBox.getChildren().add(0, nameLabel);

                VBox buttonBox = new VBox(10);
                buttonBox.setAlignment(Pos.CENTER_RIGHT);

                Button prescriptionBtn = new Button("View Prescription");
                prescriptionBtn.setStyle("-fx-background-color: #007bff; -fx-text-fill: white; -fx-font-weight: bold;");
                prescriptionBtn.setPrefWidth(140);

                prescriptionBtn.setOnAction(e -> {
                        Alert alert = new Alert(Alert.AlertType.INFORMATION);
                        alert.setTitle("Prescription for " + patientName);
                        alert.setHeaderText("Prescription Details:");
                        StringBuilder content = new StringBuilder();

                        for (Map.Entry<String, Object> entry : prescriptionData.entrySet()) {
                                String key = entry.getKey();
                                Object value = entry.getValue();

                                // You might want to format specific keys differently, e.g., medications
                                if (key.equalsIgnoreCase("medications") && value instanceof List) {
                                        content.append("• Medications:\n");
                                        for (Object med : (List<?>) value) {
                                                content.append("    - ").append(med.toString()).append("\n");
                                        }
                                }
                                // --- THIS IS THE CORRECTED LINE ---
                                // Exclude age, gender, and imageUrl from being listed in the alert content.
                                else if (!key.equalsIgnoreCase("age") && !key.equalsIgnoreCase("gender")
                                                && !key.equalsIgnoreCase("imageUrl")) {
                                        content.append("• ").append(key).append(": ").append(value.toString())
                                                        .append("\n");
                                }
                        }

                        alert.setContentText(content.toString());
                        alert.setResizable(true);
                        alert.getDialogPane().setMinHeight(Region.USE_PREF_SIZE);
                        alert.showAndWait();

                        FileChooser fileChooser = new FileChooser();
                        fileChooser.setTitle("Save Prescription");
                        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Text Files", "*.txt"));
                        fileChooser.setInitialFileName(patientName.replaceAll(" ", "_") + "_Prescription.txt");
                        File file = fileChooser.showSaveDialog(null);

                        if (file != null) {
                                try (PrintWriter writer = new PrintWriter(file)) {
                                        writer.println("Prescription for " + patientName);
                                        writer.println("-----------------------------");
                                        writer.println(content.toString());
                                        Alert saved = new Alert(Alert.AlertType.INFORMATION,
                                                        "Prescription saved successfully.");
                                        saved.setHeaderText(null);
                                        saved.showAndWait();
                                } catch (Exception ex) {
                                        Alert fail = new Alert(Alert.AlertType.ERROR, "Failed to save prescription.");
                                        fail.setHeaderText(null);
                                        fail.showAndWait();
                                        ex.printStackTrace();
                                }
                        }
                });

                Button chatBtn = new Button("💬 Chat");
                chatBtn.setStyle("-fx-background-color: #28a745; -fx-text-fill: white; -fx-font-weight: bold;");
                chatBtn.setPrefWidth(140);

                buttonBox.getChildren().addAll(prescriptionBtn, chatBtn);

                Region spacer = new Region();
                HBox.setHgrow(spacer, Priority.ALWAYS);

                card.getChildren().addAll(imageView, infoBox, spacer, buttonBox);
                return card;
        }
}