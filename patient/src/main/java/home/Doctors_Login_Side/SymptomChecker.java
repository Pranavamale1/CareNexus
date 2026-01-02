
package home.Doctors_Login_Side;

import com.google.gson.*;
import javafx.animation.TranslateTransition;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;

import javafx.util.Duration;
import org.apache.hc.client5.http.classic.methods.HttpPost;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.http.io.entity.StringEntity;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class SymptomChecker {

    BorderPane borderPane;

    private static final String API_KEY = "AIzaSyAfjRRfgby3je9vkBlnEUvcYbwuV5JzQT4";
    private static final String API_URL = "https://generativelanguage.googleapis.com/v1beta/models/gemini-1.5-flash:generateContent?key="
            + API_KEY;

    private VBox chatBox;
    private ScrollPane scrollPane;
    private TextField userInput;

    String userEmail;

    public VBox createChatUIVBox(BorderPane borderPane,String userEmail) {

        this.userEmail = userEmail;

        chatBox = new VBox(10);
        chatBox.setPadding(new Insets(10));

        scrollPane = new ScrollPane(chatBox);
        scrollPane.setFitToWidth(true);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setStyle("-fx-background-color: transparent;");
        scrollPane.setPrefHeight(600);

        userInput = new TextField();
        userInput.setPromptText("Describe your symptoms...");
        userInput.setFont(Font.font(16));
        userInput.setPrefHeight(45);
        userInput.setStyle("-fx-background-radius: 8;");

        Button sendButton = new Button("Send ➤");
        sendButton.setFont(Font.font(16));
        sendButton.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;");
        sendButton.setPrefHeight(45);

        sendButton.setOnAction(e -> {
            String question = userInput.getText().trim();
            if (!question.isEmpty()) {
                addUserMessage(question);
                userInput.clear();
                new Thread(() -> {
                    try {
                        String reply = askGemini(question);
                        addBotMessage(reply);
                    } catch (Exception ex) {
                        addBotMessage("Error: " + ex.getMessage());
                    }
                }).start();
            }
        });

        Button closeBtn = new Button("❌");
        closeBtn.setStyle("-fx-background-color: transparent; -fx-font-size: 16px;");
        closeBtn.setOnAction(e -> {
            DoctorHomePageUI page = new DoctorHomePageUI();
            ScrollPane sc = new ScrollPane(page.getView(borderPane,userEmail));
            sc.setFitToHeight(true);
            sc.setFitToWidth(true);
            sc.setStyle("-fx-background-color: transparent;");

            borderPane.setCenter(sc);

        });

        HBox titleBar = new HBox(new Label("💬 Symptom Checker"), new Region(), closeBtn);
        HBox.setHgrow(titleBar.getChildren().get(1), Priority.ALWAYS);
        titleBar.setPadding(new Insets(10));
        titleBar.setAlignment(Pos.CENTER_LEFT);

        HBox inputBox = new HBox(10, userInput, sendButton);
        inputBox.setPadding(new Insets(10));
        inputBox.setAlignment(Pos.CENTER);

        VBox chatCard = new VBox(titleBar, scrollPane, inputBox);
        chatCard.setPadding(new Insets(15));
        chatCard.setStyle("""
                    -fx-background-color: white;
                    -fx-background-radius: 20;
                    -fx-border-radius: 20;
                    -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 15, 0.2, 0, 5);
                """);
        chatCard.setPrefSize(700, 700);
        chatCard.setAlignment(Pos.CENTER);

        animatePopup(chatCard);
        return chatCard;
    }

    private void animatePopup(Node node) {
        TranslateTransition slide = new TranslateTransition(Duration.millis(400), node);
        slide.setFromY(100);
        slide.setToY(0);
        slide.play();
    }

    private void addUserMessage(String msg) {
        Platform.runLater(() -> {
            Label label = new Label(msg);
            label.setWrapText(true);
            label.setPadding(new Insets(10));
            label.setFont(Font.font(16));
            label.setStyle("-fx-background-color: #DCF8C6; -fx-background-radius: 10;");
            HBox bubble = new HBox(label);
            bubble.setAlignment(Pos.CENTER_RIGHT);
            bubble.setPadding(new Insets(5, 10, 5, 50));
            chatBox.getChildren().add(bubble);
            scrollPane.setVvalue(1.0);
        });
    }

    private void addBotMessage(String msg) {
        Platform.runLater(() -> {
            Label label = new Label(msg);
            label.setWrapText(true);
            label.setPadding(new Insets(10));
            label.setFont(Font.font(16));
            label.setStyle("-fx-background-color: #ECECEC; -fx-background-radius: 10;");
            HBox bubble = new HBox(label);
            bubble.setAlignment(Pos.CENTER_LEFT);
            bubble.setPadding(new Insets(5, 50, 5, 10));
            chatBox.getChildren().add(bubble);
            scrollPane.setVvalue(1.0);
        });
    }

    private String askGemini(String question) throws Exception {
        JsonObject part = new JsonObject();
        part.addProperty("text", question);

        JsonObject content = new JsonObject();
        JsonArray partsArray = new JsonArray();
        partsArray.add(part);
        content.add("parts", partsArray);

        JsonArray contentsArray = new JsonArray();
        contentsArray.add(content);

        JsonObject payload = new JsonObject();
        payload.add("contents", contentsArray);

        try (CloseableHttpClient client = HttpClients.createDefault()) {
            HttpPost request = new HttpPost(API_URL);
            request.setHeader("Content-Type", "application/json");
            request.setEntity(new StringEntity(payload.toString()));

            String result = client.execute(request, response -> {
                BufferedReader reader = new BufferedReader(new InputStreamReader(response.getEntity().getContent()));
                StringBuilder sb = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null)
                    sb.append(line);
                return sb.toString();
            });

            JsonObject json = JsonParser.parseString(result).getAsJsonObject();
            JsonArray candidates = json.getAsJsonArray("candidates");
            if (candidates != null && candidates.size() > 0) {
                JsonObject firstCandidate = candidates.get(0).getAsJsonObject();
                JsonObject contentObj = firstCandidate.getAsJsonObject("content");
                JsonArray responseParts = contentObj.getAsJsonArray("parts");
                if (responseParts != null && responseParts.size() > 0) {
                    return responseParts.get(0).getAsJsonObject().get("text").getAsString();
                }
            }
            return "No response from Gemini.";
        }
    }
}