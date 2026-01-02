package home.Admin;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;

public class UserManagement implements BasePopup {

        @Override
        public Pane getPopup(StackPane rootStack) {
                BorderPane outer = new BorderPane();
                outer.setPrefSize(700, 600);

                // Card VBox
                VBox cardBox = new VBox(20);
                cardBox.setMaxSize(600, 500);
                cardBox.setPadding(new Insets(20));
                cardBox.setAlignment(Pos.TOP_LEFT);
                cardBox.setStyle("-fx-background-color: white; -fx-border-color: #DDDDDD; -fx-border-width: 1.5;" +
                                "-fx-background-radius: 14; -fx-border-radius: 14;" +
                                "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.08), 8, 0, 0, 2);");

                // ❌ Close Button INSIDE the card (top-right)
                Button closeBtn = new Button("✖");
                closeBtn.setStyle(
                                "-fx-background-color: transparent; -fx-text-fill: #555555; -fx-font-size: 16px;" +
                                                "-fx-font-weight: bold; -fx-cursor: hand;");
                closeBtn.setOnAction(e -> rootStack.getChildren().remove(outer));

                HBox closeBar = new HBox(closeBtn);
                closeBar.setAlignment(Pos.TOP_RIGHT);

                // Header
                Text title = new Text("👤 User Management");
                title.setFont(Font.font("Arial", FontWeight.BOLD, 24));
                title.setFill(Color.web("#5C2D91"));

                Text subtitle = new Text("Manage access levels and status for each user role:");
                subtitle.setFont(Font.font("Arial", 14));
                subtitle.setFill(Color.web("#666666"));

                // Role Cards VBox
                VBox roleList = new VBox(18);
                roleList.getChildren().addAll(
                                createRoleCard("Admin", "Full access to the system, settings, and logs."),
                                createRoleCard("Doctor", "Access to patient records, appointments, and prescriptions."),
                                createRoleCard("Patient", "Limited access to their own health data and appointments."));

                // Save Button
                Button saveBtn = new Button("💾 Save");
                saveBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;" +
                                "-fx-font-weight: bold; -fx-padding: 8px 18px; -fx-background-radius: 8;");
                saveBtn.setOnAction(e -> showToast("✅ Changes saved successfully!", rootStack));

                // Bottom bar
                HBox bottomBar = new HBox(saveBtn);
                bottomBar.setAlignment(Pos.CENTER_RIGHT);
                bottomBar.setPadding(new Insets(10, 0, 0, 0));

                // Add all to cardBox
                cardBox.getChildren().addAll(closeBar, title, subtitle, roleList, bottomBar);

                // Center the card in the outer layout
                StackPane center = new StackPane(cardBox);
                center.setPadding(new Insets(20));
                outer.setCenter(center);

                return outer;
        }

        private VBox createRoleCard(String role, String desc) {
                VBox box = new VBox(10);
                box.setPadding(new Insets(14));
                box.setSpacing(6);
                box.setPrefWidth(520);
                box.setStyle("-fx-background-color: #F7F7F7; -fx-background-radius: 10;" +
                                "-fx-border-color: #CCCCCC; -fx-border-width: 1;");

                Label roleLabel = new Label("Role:");
                roleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 13));

                TextField roleField = new TextField(role);
                roleField.setFont(Font.font("Arial", 13));

                Label descLabel = new Label("Description:");
                descLabel.setFont(Font.font("Arial", FontWeight.BOLD, 13));

                TextArea descArea = new TextArea(desc);
                descArea.setFont(Font.font("Arial", 13));
                descArea.setWrapText(true);
                descArea.setPrefRowCount(2);

                box.getChildren().addAll(roleLabel, roleField, descLabel, descArea);
                return box;
        }

        private void showToast(String message, StackPane rootStack) {
                Label toast = new Label(message);
                toast.setStyle(
                                "-fx-background-color: #333333; -fx-text-fill: white; -fx-padding: 10px 18px; -fx-background-radius: 20;");
                toast.setOpacity(0);
                StackPane.setAlignment(toast, Pos.BOTTOM_CENTER);
                rootStack.getChildren().add(toast);

                javafx.animation.FadeTransition fadeIn = new javafx.animation.FadeTransition(
                                javafx.util.Duration.seconds(0.5),
                                toast);
                fadeIn.setFromValue(0);
                fadeIn.setToValue(1);

                javafx.animation.FadeTransition fadeOut = new javafx.animation.FadeTransition(
                                javafx.util.Duration.seconds(1.2),
                                toast);
                fadeOut.setFromValue(1);
                fadeOut.setToValue(0);
                fadeOut.setDelay(javafx.util.Duration.seconds(2));
                fadeOut.setOnFinished(e -> rootStack.getChildren().remove(toast));

                fadeIn.play();
                fadeOut.play();
        }
}