package home.Admin;

import javafx.geometry.*;
import javafx.scene.Cursor;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import javafx.util.Duration;
import javafx.animation.FadeTransition;

public class SecuritySetting implements BasePopup {

    @Override
    public Pane getPopup(StackPane rootStack) {
        VBox container = new VBox();
        container.setMaxSize(600, 500);
        container.setAlignment(Pos.CENTER);
        container.setPadding(new Insets(30));

        VBox popup = new VBox(25);
        popup.setAlignment(Pos.TOP_LEFT);
        popup.setPadding(new Insets(30));
        popup.setMaxSize(600, 500);
        popup.setStyle(
                "-fx-background-color: white; -fx-background-radius: 16; -fx-border-color: #800080; -fx-border-width: 2;");
        popup.setEffect(new DropShadow(10, Color.rgb(128, 0, 128, 0.4)));

        // ✖ Cross Button
        Button closeBtn = new Button("✖");
        closeBtn.setStyle("-fx-background-color: transparent; -fx-font-size: 18px; -fx-text-fill: #800080;");
        closeBtn.setCursor(Cursor.HAND);
        closeBtn.setOnAction(e -> rootStack.getChildren().remove(container));

        // 🔐 Title
        Text title = new Text("🔐 Security Settings");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 26));
        title.setFill(Color.web("#800080"));

        // 📃 Description
        Text desc = new Text("Manage Two-Factor Authentication, Password Changes, and Login Alerts.");
        desc.setFont(Font.font("Arial", 15));
        desc.setFill(Color.web("#333333"));

        // 🔑 Change Password
        HBox passwordBox = new HBox(10);
        passwordBox.setAlignment(Pos.CENTER_LEFT);
        Label passwordLabel = new Label("Change Password");
        passwordLabel.setFont(Font.font("Arial", FontWeight.SEMI_BOLD, 14));
        Button changeBtn = new Button("Edit");
        changeBtn.setStyle("-fx-background-color: #800080; -fx-text-fill: white; -fx-background-radius: 8;");
        passwordBox.getChildren().addAll(passwordLabel, changeBtn);

        // 🔐 2FA
        HBox twoFaBox = new HBox(10);
        twoFaBox.setAlignment(Pos.CENTER_LEFT);
        Label twoFaLabel = new Label("Two-Factor Authentication");
        twoFaLabel.setFont(Font.font("Arial", FontWeight.SEMI_BOLD, 14));
        CheckBox twoFaToggle = new CheckBox("Enable");
        twoFaBox.getChildren().addAll(twoFaLabel, twoFaToggle);

        // 🔔 Login Alerts
        HBox alertBox = new HBox(10);
        alertBox.setAlignment(Pos.CENTER_LEFT);
        Label alertLabel = new Label("Login Alerts");
        alertLabel.setFont(Font.font("Arial", FontWeight.SEMI_BOLD, 14));
        CheckBox alertToggle = new CheckBox("Enable");
        alertBox.getChildren().addAll(alertLabel, alertToggle);

        VBox settingsList = new VBox(20, passwordBox, twoFaBox, alertBox);
        settingsList.setPadding(new Insets(20, 0, 0, 0));

        // ✅ Save Button
        Button saveBtn = new Button("Save");
        saveBtn.setStyle(
                "-fx-background-color: #09c26bff; -fx-text-fill: white; -fx-background-radius: 10; -fx-padding: 8px 16px;");
        saveBtn.setCursor(Cursor.HAND);
        saveBtn.setOnAction(e -> showToast("Settings Saved Successfully!", rootStack));

        HBox btnBox = new HBox(saveBtn);
        btnBox.setAlignment(Pos.CENTER_RIGHT);
        btnBox.setPadding(new Insets(20, 0, 0, 0));

        VBox content = new VBox(15, title, desc, settingsList, btnBox);
        content.setAlignment(Pos.TOP_LEFT);

        popup.getChildren().addAll(content);

        StackPane innerStack = new StackPane(popup);
        innerStack.getChildren().add(closeBtn);
        StackPane.setAlignment(closeBtn, Pos.TOP_RIGHT);

        container.getChildren().add(innerStack);
        return container;
    }

    private void showToast(String message, StackPane rootStack) {
        Label toast = new Label(message);
        toast.setStyle(
                "-fx-background-color: #515050ff; -fx-text-fill: white; -fx-padding: 10px 20px; -fx-background-radius: 20;");
        toast.setOpacity(0);
        StackPane.setAlignment(toast, Pos.BOTTOM_CENTER);
        rootStack.getChildren().add(toast);

        FadeTransition fadeIn = new FadeTransition(Duration.seconds(0.5), toast);
        fadeIn.setFromValue(0);
        fadeIn.setToValue(1);

        FadeTransition fadeOut = new FadeTransition(Duration.seconds(0.5), toast);
        fadeOut.setFromValue(1);
        fadeOut.setToValue(0);
        fadeOut.setDelay(Duration.seconds(2));

        fadeIn.setOnFinished(event -> fadeOut.play());
        fadeOut.setOnFinished(event -> rootStack.getChildren().remove(toast));
        fadeIn.play();
    }
}