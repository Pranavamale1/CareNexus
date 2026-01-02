package home.Admin;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;

public class view {
    public Pane getPopup(StackPane rootStack) {
        BorderPane mainPane = new BorderPane();
        mainPane.setStyle("-fx-background-color: #ffffffff;");

        VBox popupBox = new VBox(30);
        popupBox.setPadding(new Insets(40));
        popupBox.setStyle("-fx-background-color: #d5dff8ff; -fx-background-radius: 16; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 16, 0.2, 4, 4);");
        popupBox.setMaxWidth(550);
        popupBox.setMaxHeight(600);

        popupBox.getChildren().addAll(
            createSettingButton("🔔 Notification Settings", () -> showPopup(new NotificationSetting(), rootStack)),
            createSettingButton("👤 User Management", () -> showPopup(new UserManagement(), rootStack)),
            createSettingButton("🎨 Theme Settings", () -> showPopup(new ThemeSetting(), rootStack)),
            createSettingButton("🔒 Security Settings", () -> showPopup(new SecuritySetting(), rootStack)),
            createSettingButton("🚨 Emergency Form Settings", () -> showPopup(new EmergencyFormSetting(), rootStack)),
            createSettingButton("🗑 Delete Login Settings", () -> showPopup(new DeleteLoginSetting(), rootStack)),
            createSettingButton("⚙ Advanced System Settings", () -> showPopup(new AdvancedSystemSetting(), rootStack))
        );

        mainPane.setCenter(popupBox);
       
        BorderPane.setMargin(popupBox, new Insets(50));

        return mainPane;
    }

    private Button createSettingButton(String text, Runnable onClick) {
        Button btn = new Button(text);
        btn.setPrefWidth(450);
        btn.setAlignment(Pos.CENTER_LEFT);
        btn.setStyle("-fx-font-size: 16px; -fx-background-color: #d5dff8ff; -fx-text-fill: black; -fx-padding: 10 20; -fx-background-radius: 12; -fx-border-color: purple;");

        // Blue shadow effect
        DropShadow shadow = new DropShadow();
        shadow.setColor(Color.web("#1155f3ff"));
        shadow.setRadius(10);

        // Hover animation
        btn.setOnMouseEntered(e -> {
            btn.setEffect(shadow);
            btn.setScaleX(1.05);
            btn.setScaleY(1.05);
        });
        btn.setOnMouseExited(e -> {
            btn.setEffect(null);
            btn.setScaleX(1);
            btn.setScaleY(1);
        });

        btn.setOnAction(e -> onClick.run());
        return btn;
    }

    private void showPopup(BasePopup popup, StackPane rootStack) {
        rootStack.getChildren().add(popup.getPopup(rootStack));
    }
}