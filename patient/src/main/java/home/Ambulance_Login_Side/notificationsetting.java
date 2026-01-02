package home.Ambulance_Login_Side;

import javafx.application.Platform;
import javafx.geometry.*;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class notificationsetting {

    public Parent getView() {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: white;");

        VBox layout = new VBox(25);
        layout.setPadding(new Insets(40));
        layout.setAlignment(Pos.TOP_CENTER);
        layout.setStyle(
                "-fx-background-color: white;" +
                        "-fx-border-color: #e0e0e0; -fx-border-width: 1; -fx-border-radius: 12;" +
                        "-fx-background-radius: 12;");
        layout.setMaxWidth(600);

        Label title = new Label("🔔 Notification Settings");
        title.setStyle("-fx-font-size: 22px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        VBox card = new VBox(20);
        card.setAlignment(Pos.TOP_LEFT);

        CheckBox appointmentCB = createStyledCheckbox("📅 Enable Appointment Reminders");
        CheckBox medicineCB = createStyledCheckbox("💊 Enable Medicine Alerts");
        CheckBox chatCB = createStyledCheckbox("💬 Enable Chat Notifications");
        CheckBox sosCB = createStyledCheckbox("🆘 Emergency SOS Alerts");
        CheckBox tipsCB = createStyledCheckbox("💡 Daily Health Tips");

        Button saveBtn = new Button("💾 Save Preferences");
        saveBtn.setStyle(
                "-fx-background-color: #4CAF50; -fx-text-fill: white;" +
                        "-fx-font-size: 15px; -fx-padding: 10 20; -fx-background-radius: 8;");

        Label toast = new Label();
        toast.setStyle("-fx-text-fill: green; -fx-font-size: 14px; -fx-font-weight: bold;");
        toast.setVisible(false);

        saveBtn.setOnAction(e -> {
            toast.setText("✅ Preferences saved successfully!");
            toast.setVisible(true);

            new Thread(() -> {
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException ignored) {
                }
                Platform.runLater(() -> toast.setVisible(false));
            }).start();
        });

        card.getChildren().addAll(
                appointmentCB, medicineCB, chatCB, sosCB, tipsCB,
                saveBtn, toast);

        layout.getChildren().addAll(title, card);

        VBox wrapper = new VBox(layout);
        wrapper.setAlignment(Pos.TOP_CENTER);
        wrapper.setPadding(new Insets(50));

        root.setCenter(wrapper);
        return root;
    }

    private CheckBox createStyledCheckbox(String text) {
        CheckBox cb = new CheckBox(text);
        cb.setStyle(
                "-fx-font-size: 15px;" +
                        "-fx-text-fill: #2c3e50;" +
                        "-fx-padding: 8 0;" +
                        "-fx-cursor: hand;");
        return cb;
    }
}