package home.dao;

import com.google.api.core.ApiFuture;
import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.firestore.*;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.cloud.FirestoreClient;

import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;

import javafx.scene.control.*;
import javafx.scene.layout.*;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.List;
import java.util.Map;

import java.util.concurrent.ExecutionException;

public class DummChat {

    private Firestore db = FirebaseInitialize.getFirestoreObject();
    private VBox chatBox;
    public String currentUser;
    private final String chatId = "patient_123_pharmacy_456";

    public void getChatViewInDialog(String currentUser) {
        this.currentUser = currentUser;

        Dialog<Void> dialog = new Dialog<>();
        dialog.setTitle("Chat with Pharmacy");
        dialog.setResizable(true);

        chatBox = new VBox(10);
        chatBox.setPadding(new Insets(10));

        ScrollPane scrollPane = new ScrollPane(chatBox);
        scrollPane.setFitToWidth(true);
        scrollPane.setPrefHeight(400);

        // scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

        TextField messageField = new TextField();
        messageField.setPromptText("Type a message...");
        messageField.setPrefWidth(250);

        Button sendButton = new Button("Send");
        sendButton.setDefaultButton(true);

        sendButton.setOnAction(e -> {
            String message = messageField.getText().trim();
            if (!message.isEmpty()) {
                sendMessage(currentUser, message); // You must define this
                messageField.clear();
            }
        });

        HBox inputBox = new HBox(10, messageField, sendButton);
        inputBox.setPadding(new Insets(10));
        inputBox.setAlignment(Pos.CENTER);

        VBox content = new VBox(scrollPane, inputBox);
        content.setSpacing(10);
        content.setPadding(new Insets(10));

        DialogPane dialogPane = dialog.getDialogPane();
        dialogPane.setContent(content);

        // Add a Close button to the dialog (to dismiss it)
        dialog.getDialogPane().getButtonTypes().add(ButtonType.CLOSE);

        // Load and listen to messages after UI setup
        loadMessages(); // You must define this method
        listenForNewMessages(); // You must define this method

        dialog.show();
    }

    private void initializeFirebase() throws IOException {
        FileInputStream serviceAccount = new FileInputStream(
                "carenexus_1\\patient\\src\\main\\resources\\carenexus-60b2d-firebase-adminsdk-fbsvc-ca11fd01bb.json");
        FirebaseOptions options = new FirebaseOptions.Builder()
                .setCredentials(GoogleCredentials.fromStream(serviceAccount))
                .build();
        if (FirebaseApp.getApps().isEmpty()) {
            FirebaseApp.initializeApp(options);
        }
        db = FirestoreClient.getFirestore();
    }

    private void sendMessage(String senderId, String text) {
        DocumentReference chatRef = db.collection("chats")
                .document(chatId)
                .collection("messages")
                .document();

        chatRef.set(Map.of(
                "senderId", senderId,
                "text", text,
                "timestamp", FieldValue.serverTimestamp()));
    }

    private void loadMessages() {
        new Thread(() -> {
            try {
                ApiFuture<QuerySnapshot> future = db.collection("chats")
                        .document(chatId)
                        .collection("messages")
                        .orderBy("timestamp")
                        .get();

                List<QueryDocumentSnapshot> documents = future.get().getDocuments();

                Platform.runLater(() -> {
                    chatBox.getChildren().clear();
                    for (QueryDocumentSnapshot doc : documents) {
                        addMessageToUI(doc.getString("senderId"), doc.getString("text"));
                    }
                });
            } catch (InterruptedException | ExecutionException e) {
                e.printStackTrace();
            }
        }).start();
    }

    private void listenForNewMessages() {
        db.collection("chats")
                .document(chatId)
                .collection("messages")
                .orderBy("timestamp")
                .addSnapshotListener((snapshots, e) -> {
                    if (e != null || snapshots == null)
                        return;
                    Platform.runLater(() -> {
                        chatBox.getChildren().clear();
                        for (DocumentSnapshot doc : snapshots.getDocuments()) {
                            addMessageToUI(doc.getString("senderId"), doc.getString("text"));
                        }
                    });
                });
    }

    private void addMessageToUI(String senderId, String text) {
        VBox messageContainer = new VBox(3); // spacing between name and bubble
        messageContainer.setPadding(new Insets(5, 10, 5, 10));

        Label senderLabel = new Label(senderId);
        senderLabel.setStyle("-fx-font-size: 11px; -fx-text-fill: #888888;");

        Label messageLabel = new Label(text);
        messageLabel.setWrapText(true);
        messageLabel.setMaxWidth(300); // Max width cap
        messageLabel.setPadding(new Insets(10));
        messageLabel.setStyle("-fx-background-radius: 14; -fx-font-size: 14px;");
        messageLabel.setAlignment(Pos.CENTER_LEFT); // Default alignment inside label

        // 🔄 Instead of StackPane, use HBox for bubble alignment
        HBox bubbleWrapper = new HBox(messageLabel);
        bubbleWrapper.setMaxWidth(Region.USE_COMPUTED_SIZE); // Shrink to fit
        bubbleWrapper.setPadding(new Insets(2));
        bubbleWrapper.setAlignment(senderId.equals(currentUser) ? Pos.CENTER_RIGHT : Pos.CENTER_LEFT);

        VBox alignmentWrapper = new VBox(3, senderLabel, bubbleWrapper);
        alignmentWrapper.setMaxWidth(Region.USE_COMPUTED_SIZE); // shrink to fit content

        if (senderId.equals(currentUser)) {
            messageLabel.setStyle(messageLabel.getStyle() + "-fx-background-color: #dcf8c6;");
            alignmentWrapper.setAlignment(Pos.CENTER_RIGHT);
        } else {
            messageLabel.setStyle(messageLabel.getStyle() + "-fx-background-color: #ffffff;");
            alignmentWrapper.setAlignment(Pos.CENTER_LEFT);
        }

        messageContainer.getChildren().add(alignmentWrapper);
        chatBox.getChildren().add(messageContainer);

        // Scroll to latest message
        Platform.runLater(() -> chatBox.layout());
    }

}