package home.Home;

import javafx.geometry.*;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class logoutpage {

    Scene LoginPageScene;
    Stage myStage;

    public Parent getView(Stage myStage, Scene LoginPageScene) {
        this.myStage = myStage;
        this.LoginPageScene = LoginPageScene;
        HBox root = new HBox();
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: white;"); // clean white background
        root.setPadding(new Insets(80));

        VBox card = new VBox(40); // Increased spacing between elements
        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(50)); // Increased padding
        card.setMaxWidth(520); // Wider box
        card.setStyle(
                "-fx-background-color: #ffffff;" +
                        "-fx-border-color: #dddddd;" +
                        "-fx-border-radius: 12;" +
                        "-fx-background-radius: 12;" +
                        "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.08), 10, 0, 0, 6);");

        Label question = new Label("🚪 Are you sure you want to logout?");
        question.setStyle("-fx-font-size: 22px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");
        question.setWrapText(true);
        question.setAlignment(Pos.CENTER);
        question.setMaxWidth(400);
        question.setTextAlignment(javafx.scene.text.TextAlignment.CENTER);

        Button yesBtn = new Button("✅ Yes, Logout");
        yesBtn.setStyle(
                "-fx-background-color: #e53935;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 17px;" + // Bigger font
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 8;" +
                        "-fx-padding: 12 28;" // Bigger button

        );

        Button cancelBtn = new Button("❌ Cancel");
        cancelBtn.setStyle(
                "-fx-background-color: #e0e0e0;" +
                        "-fx-font-size: 17px;" + // Bigger font
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: #333;" +
                        "-fx-background-radius: 8;" +
                        "-fx-padding: 12 28;" // Bigger button
        );

        yesBtn.setOnAction(e -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION, "You have been logged out.", ButtonType.OK);
            alert.showAndWait();
            myStage.setScene(LoginPageScene);
        });

        cancelBtn.setOnAction(e -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION, "Logout canceled.", ButtonType.OK);
            alert.showAndWait();
        });

        HBox buttonRow = new HBox(25, yesBtn, cancelBtn);
        buttonRow.setAlignment(Pos.CENTER);

        
        card.getChildren().addAll(question, buttonRow);
        root.getChildren().add(card);

        return root;
    }
}