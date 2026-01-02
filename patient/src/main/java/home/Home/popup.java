package home.Home;

import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
//import javafx.scene.text.Text;
import javafx.stage.*;
import javafx.scene.paint.Color;
import javafx.scene.effect.DropShadow;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.ArrayList;

public class popup {

        public VBox getVitalsPopup(String title, StackPane rootStack) {
                VBox overlay = new VBox();
                overlay.setStyle("-fx-background-color: rgba(0,0,0,0.3);");
                overlay.setAlignment(Pos.CENTER);
                overlay.setPadding(new Insets(30));

                // ❌ Cross button at top-left
                Label closeIcon = new Label("❌");
                closeIcon.setFont(Font.font("Arial", FontWeight.BOLD, 20));
                closeIcon.setTextFill(Color.RED);
                closeIcon.setStyle("-fx-cursor: hand;");
                closeIcon.setOnMouseClicked(e -> rootStack.getChildren().remove(overlay));

                // Align it top-left in HBox
                HBox topBar = new HBox(closeIcon);
                topBar.setAlignment(Pos.TOP_LEFT);

                VBox mainBox = new VBox(15);
                mainBox.setPadding(new Insets(25));
                mainBox.setAlignment(Pos.TOP_CENTER);
                mainBox.setMaxWidth(600);
                mainBox.setStyle("-fx-background-color: #fefefe; -fx-background-radius: 12;");

                Label heading = new Label("🩺 " + title + " History from Birth");
                heading.setFont(Font.font("Arial", 22));
                heading.setStyle("-fx-text-fill: #1b5e20; -fx-font-weight: bold;");
                heading.setWrapText(true);
                heading.setMaxWidth(550);

                ScrollPane scrollPane = new ScrollPane();
                scrollPane.setFitToWidth(true);
                scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
                scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
                scrollPane.setStyle("-fx-background-color: transparent;");
                scrollPane.setPrefHeight(350);

                VBox recordContainer = new VBox(12);
                recordContainer.setPadding(new Insets(10, 5, 10, 5));

                List<String> records = loadVitalsFromJSON(title);
                for (String record : records) {
                        Label recordLabel = new Label("• " + record);
                        recordLabel.setWrapText(true);
                        recordLabel.setMaxWidth(520);
                        recordLabel.setPadding(new Insets(14));
                        recordLabel.setStyle(
                                        "-fx-background-color: white; -fx-border-color: #0a55eaff; -fx-border-radius: 12; -fx-background-radius: 12;");
                        recordLabel.setFont(Font.font("Arial", 14));
                        recordLabel.setEffect(new DropShadow(2, Color.rgb(0, 0, 0, 0.07)));

                        recordLabel.setOnMouseEntered(e -> recordLabel.setStyle(
                                        "-fx-background-color: #dae6f9ff; -fx-border-color: #4507ffff; -fx-border-width: 1.5; -fx-border-radius: 12; -fx-background-radius: 12;"));
                        recordLabel.setOnMouseExited(e -> recordLabel.setStyle(
                                        "-fx-background-color: white; -fx-border-color: #2504fbff; -fx-border-radius: 12; -fx-background-radius: 12;"));

                        recordContainer.getChildren().add(recordLabel);
                }

                scrollPane.setContent(recordContainer);

                // Button editBtn = new Button("Edit");
                // editBtn.setStyle("-fx-background-color: #8bbb8dff; -fx-text-fill: white;
                // -fx-font-size: 14px; -fx-font-weight: bold; -fx-background-radius: 10;");
                // editBtn.setOnMouseEntered(e -> editBtn.setStyle("-fx-background-color:
                // #388e3c; -fx-text-fill: white; -fx-font-size: 14px; -fx-font-weight: bold;
                // -fx-background-radius: 10;"));
                // editBtn.setOnMouseExited(e -> editBtn.setStyle("-fx-background-color:
                // #43a047; -fx-text-fill: white; -fx-font-size: 14px; -fx-font-weight: bold;
                // -fx-background-radius: 10;"));

                // ✅ Save Button
                Button saveBtn = new Button("Save");
                saveBtn.setStyle(
                                "-fx-background-color: #4d4a69ff; -fx-text-fill: white; -fx-font-size: 14px; -fx-font-weight: bold; -fx-background-radius: 10;");
                saveBtn.setOnMouseEntered(e -> saveBtn.setStyle(
                                "-fx-background-color: #0a00d6; -fx-text-fill: white; -fx-font-size: 14px; -fx-font-weight: bold; -fx-background-radius: 10;"));
                saveBtn.setOnMouseExited(e -> saveBtn.setStyle(
                                "-fx-background-color: #2109fbff; -fx-text-fill: white; -fx-font-size: 14px; -fx-font-weight: bold; -fx-background-radius: 10;"));

                saveBtn.setOnAction(e -> {
                        // popupStage.close();
                        showToast("✅ Saved Successfully", rootStack);
                        rootStack.getChildren().remove(overlay); // ✅ Auto close popup
                });

                // ✅ Add Button
                Button Addbtn = new Button("Add");
                Addbtn.setStyle("-fx-background-color:purple; -fx-text-fill: white; -fx-font-size: 14px; -fx-font-weight: bold; -fx-background-radius: 10;");
                Addbtn.setOnMouseEntered(e -> Addbtn.setStyle(
                                "-fx-background-color: #91c4f1ff; -fx-text-fill: white; -fx-font-size: 14px; -fx-font-weight: bold; -fx-background-radius: 10;"));
                Addbtn.setOnMouseExited(e -> Addbtn.setStyle(
                                "-fx-background-color: #0aa8ddff; -fx-text-fill: white; -fx-font-size: 14px; -fx-font-weight: bold; -fx-background-radius: 10;"));

                Addbtn.setOnAction(e -> {
                        TextField newEntryField = new TextField();
                        newEntryField.setPromptText("Enter detail...");
                        newEntryField.setMaxWidth(520);
                        newEntryField.setPadding(new Insets(14));
                        newEntryField.setFont(Font.font("Arial", 14));
                        newEntryField.setStyle(
                                        "-fx-background-color: white; -fx-border-color: #0a55eaff; -fx-border-radius: 12; -fx-background-radius: 12;");
                        newEntryField.setEffect(new DropShadow(2, Color.rgb(0, 0, 0, 0.07)));

                        // Hover effect like a card
                        newEntryField.setOnMouseEntered(ev -> newEntryField.setStyle(
                                        "-fx-background-color: #dae6f9ff; -fx-border-color: #4507ffff; -fx-border-width: 1.5; -fx-border-radius: 12; -fx-background-radius: 12;"));
                        newEntryField.setOnMouseExited(ev -> newEntryField.setStyle(
                                        "-fx-background-color: white; -fx-border-color: #2504fbff; -fx-border-radius: 12; -fx-background-radius: 12;"));

                        recordContainer.getChildren().add(newEntryField);
                });

                saveBtn.setOnAction(e -> showToast("✅ Saved Successfully", rootStack));

                HBox buttonBox = new HBox(20, saveBtn, Addbtn);
                buttonBox.setAlignment(Pos.CENTER);

                mainBox.getChildren().addAll(topBar, heading, scrollPane, buttonBox);
                overlay.getChildren().add(mainBox);

                return overlay;
        }

        private void showToast(String message, StackPane rootStack) {
                Label toast = new Label(message);
                toast.setStyle("-fx-background-color: #323232; -fx-text-fill: white; -fx-padding: 10px 20px; -fx-background-radius: 20;");
                toast.setOpacity(0);
                toast.setTranslateY(300); // start slightly lower
                StackPane.setAlignment(toast, Pos.BOTTOM_CENTER);
                toast.setTranslateY(300); // Adjust Y to position just below your popup

                rootStack.getChildren().add(toast);

                // Fade In + Slide Up
                javafx.animation.FadeTransition fadeIn = new javafx.animation.FadeTransition(
                                javafx.util.Duration.seconds(0.3), toast);
                fadeIn.setFromValue(0);
                fadeIn.setToValue(1);

                javafx.animation.TranslateTransition slideIn = new javafx.animation.TranslateTransition(
                                javafx.util.Duration.seconds(0.3), toast);
                slideIn.setFromY(30);
                slideIn.setToY(0);

                javafx.animation.ParallelTransition appear = new javafx.animation.ParallelTransition(fadeIn, slideIn);

                // Stay for a while
                javafx.animation.PauseTransition stay = new javafx.animation.PauseTransition(
                                javafx.util.Duration.seconds(1.5));

                // Fade Out + Slide Down
                javafx.animation.FadeTransition fadeOut = new javafx.animation.FadeTransition(
                                javafx.util.Duration.seconds(0.3), toast);
                fadeOut.setFromValue(1);
                fadeOut.setToValue(0);

                javafx.animation.TranslateTransition slideOut = new javafx.animation.TranslateTransition(
                                javafx.util.Duration.seconds(0.3), toast);
                slideOut.setFromY(0);
                slideOut.setToY(30);

                javafx.animation.ParallelTransition disappear = new javafx.animation.ParallelTransition(fadeOut,
                                slideOut);
                disappear.setOnFinished(e -> rootStack.getChildren().remove(toast));

                // Play the full toast animation sequence
                new javafx.animation.SequentialTransition(appear, stay, disappear).play();
        }

        // JSON loader
        private List<String> loadVitalsFromJSON(String title) {
                List<String> dataList = new ArrayList<>();
                try {
                        InputStream is = getClass().getResourceAsStream("/vital_history.json");
                        if (is == null) {
                                System.out.println("❌ JSON file not found!");
                                return dataList;
                        }

                        String jsonText = new String(is.readAllBytes(), StandardCharsets.UTF_8);
                        JSONObject json = new JSONObject(jsonText);

                        if (json.has(title)) {
                                JSONArray array = json.getJSONArray(title);
                                for (int i = 0; i < array.length(); i++) {
                                        dataList.add(array.getString(i));
                                }
                        } else {
                                dataList.add("No records available for " + title);
                        }
                } catch (Exception e) {
                        e.printStackTrace();
                        dataList.add("⚠ Error loading data.");
                }
                return dataList;
        }
}