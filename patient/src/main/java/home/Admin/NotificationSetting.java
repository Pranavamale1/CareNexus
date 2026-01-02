package home.Admin;

import javafx.animation.FadeTransition;
import javafx.animation.ScaleTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import javafx.util.Duration;

import java.util.HashMap;

public class NotificationSetting implements BasePopup {

    private final HashMap<String, Boolean> notificationStatus = new HashMap<>();

    @Override
    public Pane getPopup(StackPane rootStack) {
        BorderPane outer = new BorderPane();
        outer.setMaxSize(700, 600);

        // White card in center
        VBox cardBox = new VBox(25);
        cardBox.setMaxSize(600, 500);
        cardBox.setPadding(new Insets(25));
        cardBox.setAlignment(Pos.TOP_LEFT);
        cardBox.setStyle("-fx-background-color: white; -fx-border-color: #DDDDDD; -fx-border-width: 1.5;" +
                "-fx-background-radius: 14; -fx-border-radius: 14;" +
                "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 10, 0, 0, 3);");

        // ❌ Close Button (inside top right)
        Button closeBtn = new Button("✖");
        closeBtn.setStyle("-fx-background-color: transparent; -fx-text-fill: #555555; -fx-font-size: 16px;");
        closeBtn.setOnAction(e -> rootStack.getChildren().remove(outer));
        HBox closeBox = new HBox(closeBtn);
        closeBox.setAlignment(Pos.TOP_RIGHT);

        // 🔔 Title
        Text title = new Text("🔔 Notification Settings");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        title.setFill(Color.web("#5C2D91"));

        Text subtitle = new Text("Manage what notifications the user should receive:");
        subtitle.setFont(Font.font("Arial", 14));
        subtitle.setFill(Color.web("#666666"));

        // Notification Rows
        VBox rows = new VBox(16);
        rows.getChildren().addAll(
                createNotificationRow("📧 Email Alerts"),
                createNotificationRow("📱 SMS Notifications"),
                createNotificationRow("📲 App Push Notifications"),
                createNotificationRow("⏰ Health Reminders"),
                createNotificationRow("🚨 Emergency Alerts"));

        // Save Button
        Button saveBtn = new Button("💾 Save");
        styleGreenButton(saveBtn);

        Label savedMsg = new Label("");
        savedMsg.setTextFill(Color.web("#28A745"));
        savedMsg.setFont(Font.font("Arial", FontWeight.BOLD, 14));

        saveBtn.setOnAction(e -> {
            savedMsg.setText("✅ Settings saved successfully!");
            showToast(savedMsg, rootStack);
        });

        // Save Area
        HBox btnArea = new HBox(saveBtn);
        btnArea.setAlignment(Pos.CENTER_RIGHT);

        // Add everything to card
        cardBox.getChildren().addAll(closeBox, title, subtitle, rows, btnArea);

        StackPane center = new StackPane(cardBox);
        center.setPadding(new Insets(20));
        outer.setCenter(center);

        return outer;
    }

    private VBox createNotificationRow(String labelText) {
        VBox box = new VBox(8);
        box.setPadding(new Insets(12));
        box.setStyle(
                "-fx-background-color: #F8F8F8; -fx-background-radius: 10; -fx-border-color: #DDDDDD; -fx-border-width: 1;");

        Label label = new Label(labelText);
        label.setFont(Font.font("Arial", FontWeight.BOLD, 14));

        HBox toggle = new HBox(10);
        toggle.setAlignment(Pos.CENTER_LEFT);

        Button enableBtn = createToggleButton("Enable", true);
        Button disableBtn = createToggleButton("Disable", false);

        enableBtn.setOnAction(e -> {
            enableBtn.setStyle(activeButtonStyle());
            disableBtn.setStyle(inactiveButtonStyle());
            notificationStatus.put(labelText, true);
        });

        disableBtn.setOnAction(e -> {
            disableBtn.setStyle(activeButtonStyle());
            enableBtn.setStyle(inactiveButtonStyle());
            notificationStatus.put(labelText, false);
        });

        enableBtn.setStyle(activeButtonStyle());
        disableBtn.setStyle(inactiveButtonStyle());
        notificationStatus.put(labelText, true);

        toggle.getChildren().addAll(enableBtn, disableBtn);
        box.getChildren().addAll(label, toggle);
        return box;
    }

    private Button createToggleButton(String text, boolean isEnable) {
        Button btn = new Button(text);
        btn.setPrefWidth(90);
        btn.setFont(Font.font("Arial", FontWeight.BOLD, 13));
        btn.setStyle(inactiveButtonStyle());
        return btn;
    }

    private void styleGreenButton(Button btn) {
        btn.setStyle("-fx-background-color: #28A745; -fx-background-radius: 6;");
        btn.setTextFill(Color.WHITE);
        btn.setFont(Font.font("Arial", FontWeight.BOLD, 13));

        ScaleTransition hoverIn = new ScaleTransition(Duration.millis(150), btn);
        hoverIn.setToX(1.1);
        hoverIn.setToY(1.1);
        ScaleTransition hoverOut = new ScaleTransition(Duration.millis(150), btn);
        hoverOut.setToX(1.0);
        hoverOut.setToY(1.0);
        btn.setOnMouseEntered(e -> hoverIn.playFromStart());
        btn.setOnMouseExited(e -> hoverOut.playFromStart());
    }

    private String activeButtonStyle() {
        return "-fx-background-color: green; -fx-text-fill: white; -fx-background-radius: 6;";
    }

    private String inactiveButtonStyle() {
        return "-fx-background-color: #CCCCCC; -fx-text-fill: #333333; -fx-background-radius: 6;";
    }

    private void showToast(Label toast, StackPane rootStack) {
        toast.setOpacity(0);
        StackPane.setAlignment(toast, Pos.BOTTOM_CENTER);
        rootStack.getChildren().add(toast);

        FadeTransition fadeIn = new FadeTransition(Duration.seconds(0.5), toast);
        fadeIn.setFromValue(0);
        fadeIn.setToValue(1);

        FadeTransition fadeOut = new FadeTransition(Duration.seconds(1.2), toast);
        fadeOut.setFromValue(1);
        fadeOut.setToValue(0);
        fadeOut.setDelay(Duration.seconds(2));
        fadeOut.setOnFinished(e -> rootStack.getChildren().remove(toast));

        fadeIn.play();
        fadeOut.play();
    }
}