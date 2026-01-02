package home.Pharmacy_Login_Side;

import javafx.geometry.*;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.control.Alert.AlertType;

public class Privacysecurity {

    private final String HARDCODED_CURRENT_PASSWORD = "Harshad7877";

    public Parent getView() {
        VBox mainLayout = new VBox(30);
        mainLayout.setPadding(new Insets(40));
        mainLayout.setStyle("-fx-background-color: white;"); // PURE WHITE BACKGROUND
        mainLayout.setAlignment(Pos.TOP_CENTER);

        Label title = new Label("🔒 Privacy & Security");
        title.setStyle("-fx-font-size: 26px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        VBox formBox = new VBox(30);
        formBox.setPadding(new Insets(40));
        formBox.setAlignment(Pos.CENTER);
        formBox.setMaxWidth(520); // Increased width
        formBox.setStyle("-fx-background-color: white; -fx-background-radius: 12; -fx-border-color: #dcdcdc; -fx-border-radius: 12;");

        ToggleField current = new ToggleField("Current Password");
        ToggleField newPwd = new ToggleField("New Password");
        ToggleField confirm = new ToggleField("Confirm New Password");

        Button updateBtn = new Button("Update Password");
        updateBtn.setStyle(
            "-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-size: 17px;" +
            "-fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 12 30;"
        );

        updateBtn.setOnAction(e -> {
            String currText = current.getText().trim();
            String newText = newPwd.getText().trim();
            String confirmText = confirm.getText().trim();

            if (currText.isEmpty() || newText.isEmpty() || confirmText.isEmpty()) {
                showAlert(AlertType.ERROR, "Please fill in all fields.");
            } else if (!currText.equals(HARDCODED_CURRENT_PASSWORD)) {
                showAlert(AlertType.ERROR, "Current password is incorrect.");
            } else if (!newText.equals(confirmText)) {
                showAlert(AlertType.WARNING, "New password and confirm password do not match.");
            } else if (newText.length() < 6) {
                showAlert(AlertType.WARNING, "New password should be at least 6 characters.");
            } else {
                showAlert(AlertType.INFORMATION, "✅ Password updated successfully!");
                current.clear();
                newPwd.clear();
                confirm.clear();
            }
        });

        formBox.getChildren().addAll(current.getField(), newPwd.getField(), confirm.getField(), updateBtn);
        mainLayout.getChildren().addAll(title, formBox);
        return mainLayout;
    }

    private void showAlert(AlertType type, String message) {
        Alert alert = new Alert(type);
        alert.setTitle("Password Update");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    // ToggleField with 👁 icon inside the box
    static class ToggleField {
        private final PasswordField passwordField = new PasswordField();
        private final TextField textField = new TextField();
        private final Button eyeButton = new Button("👁");
        private final StackPane container = new StackPane();

        ToggleField(String prompt) {
            passwordField.setPromptText(prompt);
            textField.setPromptText(prompt);

            for (TextInputControl field : new TextInputControl[]{passwordField, textField}) {
                field.setPrefHeight(48); // Increased height
                field.setPrefWidth(380); // Increased width
                field.setStyle(
                    "-fx-font-size: 16px; -fx-background-radius: 8; -fx-border-radius: 8;" +
                    "-fx-border-color: #cccccc; -fx-padding: 0 45 0 12;"
                );
            }

            textField.setVisible(false);

            eyeButton.setFont(Font.font(14));
            eyeButton.setStyle("-fx-background-color: transparent; -fx-cursor: hand;");
            eyeButton.setFocusTraversable(false);
            eyeButton.setPrefSize(34, 34);

            eyeButton.setOnAction(e -> {
                if (textField.isVisible()) {
                    passwordField.setText(textField.getText());
                    textField.setVisible(false);
                    passwordField.setVisible(true);
                } else {
                    textField.setText(passwordField.getText());
                    textField.setVisible(true);
                    passwordField.setVisible(false);
                }
            });

            container.setAlignment(Pos.CENTER_RIGHT);
            container.setMaxWidth(380);
            container.getChildren().addAll(passwordField, textField, eyeButton);
            StackPane.setMargin(eyeButton, new Insets(0, 12, 0, 0));
        }

        public StackPane getField() {
            return container;
        }

        public String getText() {
            return passwordField.isVisible() ? passwordField.getText() : textField.getText();
        }

        public void clear() {
            passwordField.clear();
            textField.clear();
        }
    }
}