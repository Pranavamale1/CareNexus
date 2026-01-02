package home.Admin;

import javafx.animation.FadeTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*; 
import javafx.util.Duration;

public class ThemeSetting implements BasePopup {

    @Override
    public Pane getPopup(StackPane rootStack) {
        BorderPane outer = new BorderPane();
        outer.setPrefSize(700, 600);

        VBox card = new VBox(25);
        card.setPadding(new Insets(30));
        card.setMaxSize(600, 500);
        card.setStyle("-fx-background-color: white; -fx-border-color: #DDDDDD; -fx-border-width: 1.5;" +
                "-fx-background-radius: 14; -fx-border-radius: 14;" +
                "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.08), 8, 0, 0, 2);");
        card.setAlignment(Pos.TOP_LEFT);

        // Close Button ❌
        Button closeBtn = new Button("✖");
        closeBtn.setStyle("-fx-background-color: transparent; -fx-text-fill: #555555; -fx-font-size: 16px;");
        closeBtn.setOnAction(e -> rootStack.getChildren().remove(outer));
        HBox closeBox = new HBox(closeBtn);
        closeBox.setAlignment(Pos.TOP_RIGHT);

        // Title
        Text title = new Text("🎨 Theme Settings");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        title.setFill(Color.web("#5C2D91"));

        // Subtitle
        Text subtitle = new Text("Switch between themes and customize your UI preferences:");
        subtitle.setFont(Font.font("Arial", 14));
        subtitle.setFill(Color.web("#666666"));

        // Settings controls
        VBox settingsList = new VBox(16);
        settingsList.getChildren().addAll(
                createToggleSetting("🌗 Dark Mode", "Enable or disable dark theme."),
                createToggleSetting("🟡 High Contrast", "Improves visibility for color blindness."),
                createToggleSetting("🔠 Large Font", "Use larger font size across UI."));

        // Save Button
        Button saveBtn = new Button("💾 Save");
        saveBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;" +
                "-fx-font-weight: bold; -fx-padding: 8px 18px; -fx-background-radius: 8;");
        saveBtn.setOnAction(e -> showToast("✅ Theme preferences saved!", rootStack));

        HBox bottomBar = new HBox(saveBtn);
        bottomBar.setAlignment(Pos.CENTER_RIGHT);

        card.getChildren().addAll(closeBox, title, subtitle, settingsList, bottomBar);

        StackPane center = new StackPane(card);
        center.setPadding(new Insets(20));
        outer.setCenter(center);

        return outer;
    }

    private VBox createToggleSetting(String titleText, String descriptionText) {
        VBox setting = new VBox(6);
        setting.setPadding(new Insets(14));
        setting.setStyle(
                "-fx-background-color: #F8F8F8; -fx-background-radius: 10; -fx-border-color: #DDDDDD; -fx-border-width: 1;");

        Label title = new Label(titleText);
        title.setFont(Font.font("Arial", FontWeight.BOLD, 14));

        Label desc = new Label(descriptionText);
        desc.setFont(Font.font("Arial", 13));
        desc.setTextFill(Color.web("#555"));

        ToggleGroup group = new ToggleGroup();
        RadioButton enable = new RadioButton("Enable");
        RadioButton disable = new RadioButton("Disable");
        enable.setToggleGroup(group);
        disable.setToggleGroup(group);
        enable.setSelected(true);

        HBox toggle = new HBox(12, enable, disable);
        toggle.setAlignment(Pos.CENTER_LEFT);

        setting.getChildren().addAll(title, desc, toggle);
        return setting;
    }

    private void showToast(String message, StackPane rootStack) {
        Label toast = new Label(message);
        toast.setStyle(
                "-fx-background-color: #333333; -fx-text-fill: white; -fx-padding: 10px 18px; -fx-background-radius: 20;");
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