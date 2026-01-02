package home.Home;

import javafx.geometry.*;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class SettingView {
    String userEmail;
    Scene LoginPageScene;
    Stage myStage;
    private BorderPane root;

    public Parent getView(Scene LoginPageScene, Stage myStage, String userEmail) {
        this.LoginPageScene = LoginPageScene;
        this.myStage = myStage;
        this.userEmail = userEmail;

        root = new BorderPane();
        root.setStyle("-fx-background-color: white;");
        showMainSettings();
        root.setPrefHeight(900);
        return root;
    }

    private void showMainSettings() {
        // VBox topBox = new VBox();
        // topBox.setPadding(new Insets(30, 0, 10, 40));

        // Label title = new Label("⚙ Settings");
        // title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill:
        // #2c3e50;");

        // topBox.getChildren().add(title);
        // root.setTop(topBox);

        Button notificationBtn = createSettingsButton("🔔 Notification Settings");
        Button editProfileBtn = createSettingsButton("👤 Edit Profile");
        Button privacyBtn = createSettingsButton("🔒 Privacy & Security");
        Button supportBtn = createSettingsButton("📞 Contact Support");
        Button logoutBtn = createSettingsButton("🚪 Logout");

        // These should link to your actual views
        notificationBtn.setOnAction(e -> showSubScreen(new notificationsetting().getView()));
        // editProfileBtn.setOnAction(e -> showSubScreen(new EditProfile().getView()));
        privacyBtn.setOnAction(e -> showSubScreen(new privacysecurity().getView()));
        supportBtn.setOnAction(e -> showSubScreen(new contactsupport().getView(userEmail)));
        logoutBtn.setOnAction(e -> {
            showSubScreen(new logoutpage().getView(myStage, LoginPageScene));

            // myStage.setScene(LoginPageScene);
        });

        VBox buttonBox = new VBox(20, notificationBtn, editProfileBtn, privacyBtn, supportBtn, logoutBtn);
        buttonBox.setPadding(new Insets(30));
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.setStyle(
                "-fx-background-color: white;" +
                        "-fx-border-color: rgb(205, 224, 245); -fx-border-radius: 12; -fx-border-width: 1;");
        buttonBox.setMaxWidth(600);

        for (Button btn : buttonBox.getChildren().filtered(n -> n instanceof Button).toArray(Button[]::new)) {
            btn.setPrefWidth(500);
            btn.setMinHeight(100);
        }

        VBox container = new VBox(buttonBox);
        container.setAlignment(Pos.TOP_CENTER);
        container.setPadding(new Insets(20));
        root.setCenter(container);
    }

    private void showSubScreen(Parent subPageView) {
        VBox wrapper = new VBox(20);
        wrapper.setPadding(new Insets(20));
        wrapper.setStyle("-fx-background-color: white;");
        wrapper.setAlignment(Pos.TOP_LEFT);

        Button backBtn = new Button("← Back");
        backBtn.setStyle(
                "-fx-background-color: #2196F3;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 16px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 6;" +
                        "-fx-padding: 8 20;");

        backBtn.setOnAction(e -> showMainSettings());

        wrapper.getChildren().addAll(backBtn, subPageView);
        root.setTop(null);
        root.setCenter(wrapper);
    }

    private Button createSettingsButton(String text) {
        Button btn = new Button(text);
        btn.setStyle(
                "-fx-background-color: rgb(190, 215, 242); " +
                        "-fx-text-fill: #2c3e50; " +
                        "-fx-font-size: 16px; -fx-font-weight: bold; " +
                        "-fx-background-radius: 10; -fx-border-color: #ffffff; -fx-border-radius: 10;");

        btn.setOnMouseEntered(e -> btn.setStyle(
                "-fx-background-color: rgb(160, 195, 232); " +
                        "-fx-text-fill: #2c3e50; " +
                        "-fx-font-size: 16px; -fx-font-weight: bold; " +
                        "-fx-background-radius: 10; -fx-border-color: #ffffff; -fx-border-radius: 10;"));
        btn.setOnMouseExited(e -> btn.setStyle(
                "-fx-background-color: rgb(190, 215, 242); " +
                        "-fx-text-fill: #2c3e50; " +
                        "-fx-font-size: 16px; -fx-font-weight: bold; " +
                        "-fx-background-radius: 10; -fx-border-color: #ffffff; -fx-border-radius: 10;"));

        return btn;
    }
}