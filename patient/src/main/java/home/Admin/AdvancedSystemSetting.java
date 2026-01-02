package home.Admin;

import javafx.animation.FadeTransition;
import javafx.geometry.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import javafx.util.Duration;

public class AdvancedSystemSetting implements BasePopup {

    @Override
    public Pane getPopup(StackPane rootStack) {
        BorderPane card = new BorderPane();
        card.setMaxWidth(500);
        card.setMaxHeight(320);
        card.setStyle("-fx-background-color: white; -fx-border-color: purple; -fx-border-width: 2px; " +
                "-fx-border-radius: 14px; -fx-background-radius: 14px; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 10, 0, 0, 2);");

        // === Header Bar ===
        HBox header = new HBox();
        Label title = new Label("🔐 Security Settings");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        title.setTextFill(Color.PURPLE);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button closeBtn = new Button("✖");
        closeBtn.setStyle("-fx-background-color: transparent; -fx-font-size: 14px; -fx-text-fill: purple;");
        closeBtn.setOnAction(e -> rootStack.getChildren().remove(rootStack.getChildren().size() - 1));

        header.getChildren().addAll(title, spacer, closeBtn);
        header.setAlignment(Pos.CENTER_LEFT);
        header.setPadding(new Insets(10, 10, 5, 10));

        // === Content ===
        VBox contentBox = new VBox(15);
        contentBox.setPadding(new Insets(5, 20, 15, 20));

        Label subtitle = new Label("Manage Two-Factor Authentication, Password Changes, and Login Alerts.");
        subtitle.setFont(Font.font("Arial", FontWeight.NORMAL, 14));
        subtitle.setTextFill(Color.DIMGRAY);
        subtitle.setWrapText(true);

        // Change Password Row
        HBox passwordRow = new HBox(10);
        Label passwordLabel = new Label("Change Password");
        Button editBtn = new Button("Edit");
        styleToggleBtn(editBtn, "#800080");
        passwordLabel.setFont(Font.font("Arial", 14));
        passwordRow.getChildren().addAll(passwordLabel, editBtn);
        passwordRow.setAlignment(Pos.CENTER_LEFT);

        // Checkboxes
        CheckBox twoFactor = new CheckBox("Enable");
        Label twoFactorLbl = new Label("Two-Factor Authentication");
        twoFactorLbl.setFont(Font.font("Arial", 14));

        CheckBox loginAlerts = new CheckBox("Enable");
        Label loginAlertLbl = new Label("Login Alerts");
        loginAlertLbl.setFont(Font.font("Arial", 14));

        styleCheckBox(twoFactor);
        styleCheckBox(loginAlerts);

        HBox tfRow = new HBox(10, twoFactorLbl, twoFactor);
        HBox loginRow = new HBox(10, loginAlertLbl, loginAlerts);

        tfRow.setAlignment(Pos.CENTER_LEFT);
        loginRow.setAlignment(Pos.CENTER_LEFT);

        // Save Button
        Button saveBtn = new Button("Save");
        saveBtn.setStyle(
                "-fx-background-color: #00C853; -fx-text-fill: white; -fx-font-size: 14; -fx-font-weight: bold; -fx-background-radius: 8;");
        saveBtn.setOnMouseEntered(e -> saveBtn.setStyle(
                "-fx-background-color: #00B248; -fx-text-fill: white; -fx-font-size: 14; -fx-font-weight: bold; -fx-background-radius: 8;"));
        saveBtn.setOnMouseExited(e -> saveBtn.setStyle(
                "-fx-background-color: #00C853; -fx-text-fill: white; -fx-font-size: 14; -fx-font-weight: bold; -fx-background-radius: 8;"));

        saveBtn.setOnAction(e -> {
            showToast("✔ Settings saved successfully!", rootStack);
        });

        HBox saveBtnBox = new HBox(saveBtn);
        saveBtnBox.setAlignment(Pos.CENTER_RIGHT);
        saveBtnBox.setPadding(new Insets(10, 0, 0, 0));

        contentBox.getChildren().addAll(subtitle, passwordRow, tfRow, loginRow, saveBtnBox);
        card.setTop(header);
        card.setCenter(contentBox);

        StackPane wrapper = new StackPane(card);
        wrapper.setPadding(new Insets(30));
        wrapper.setStyle("-fx-background-color: #ffffff");

        return wrapper;
    }

    private void styleCheckBox(CheckBox cb) {
        cb.setStyle("-fx-text-fill: #333; -fx-font-size: 13px;");
    }

    private void styleToggleBtn(Button btn, String color) {
        btn.setStyle("-fx-background-color: " + color
                + "; -fx-text-fill: white; -fx-font-size: 12px; -fx-background-radius: 8;");
        btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color: derive(" + color
                + ", 20%); -fx-text-fill: white; -fx-font-size: 12px; -fx-background-radius: 8;"));
        btn.setOnMouseExited(e -> btn.setStyle("-fx-background-color: " + color
                + "; -fx-text-fill: white; -fx-font-size: 12px; -fx-background-radius: 8;"));
    }

    private void showToast(String message, StackPane rootStack) {
        Label toast = new Label(message);
        toast.setStyle(
                "-fx-background-color: #323232; -fx-text-fill: white; -fx-padding: 10px 20px; -fx-background-radius: 20;");
        toast.setOpacity(0);
        toast.setTranslateY(80);
        StackPane.setAlignment(toast, Pos.BOTTOM_CENTER);
        rootStack.getChildren().add(toast);

        FadeTransition fadeIn = new FadeTransition(Duration.millis(300), toast);
        fadeIn.setFromValue(0);
        fadeIn.setToValue(1);
        fadeIn.setOnFinished(event -> {
            FadeTransition fadeOut = new FadeTransition(Duration.millis(1500), toast);
            fadeOut.setFromValue(1);
            fadeOut.setToValue(0);
            fadeOut.setDelay(Duration.seconds(1.5));
            fadeOut.setOnFinished(e -> rootStack.getChildren().remove(toast));
            fadeOut.play();
        });
        fadeIn.play();
    }
}