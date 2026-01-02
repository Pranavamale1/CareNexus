package home.Admin;

import javafx.geometry.*;
import javafx.scene.Cursor;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;

public class DeleteLoginSetting implements BasePopup {

    @Override
    public Pane getPopup(StackPane rootStack) {
        VBox container = new VBox();
        container.setMaxSize(600, 400);
        container.setAlignment(Pos.CENTER);
        container.setPadding(new Insets(30));

        VBox popup = new VBox(20);
        popup.setAlignment(Pos.TOP_LEFT);
        popup.setPadding(new Insets(30));
        popup.setMaxSize(600, 400);
        popup.setStyle(
                "-fx-background-color: white; -fx-background-radius: 16; -fx-border-color: #800080; -fx-border-width: 2;");
        popup.setEffect(new DropShadow(10, Color.rgb(128, 0, 128, 0.4)));

        // ✖ Close button
        Button closeBtn = new Button("✖");
        closeBtn.setStyle("-fx-background-color: transparent; -fx-font-size: 18px; -fx-text-fill: #800080;");
        closeBtn.setCursor(Cursor.HAND);
        closeBtn.setOnAction(e -> rootStack.getChildren().remove(container));

        // ⚠ Title
        Text title = new Text("⚠ Delete Login Account");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        title.setFill(Color.web("#800080"));

        // Info
        Label info = new Label("This action is irreversible. All your login data will be deleted.");
        info.setWrapText(true);
        info.setFont(Font.font("Arial", 14));
        info.setTextFill(Color.web("#333"));

        // Input field (Reason)
        VBox reasonBox = new VBox(5);
        Label reasonLabel = new Label("Reason:");
        reasonLabel.setFont(Font.font("Arial", FontWeight.SEMI_BOLD, 13));

        TextField reasonField = new TextField();
        reasonField.setPromptText("Optional: Why are you deleting your account?");
        reasonField.setPrefHeight(35);
        reasonField.setStyle(
                "-fx-background-color: #f5f5f5; -fx-border-color: #ccc; -fx-background-radius: 6; -fx-border-radius: 6;");

        reasonBox.getChildren().addAll(reasonLabel, reasonField);

        // Buttons: Delete + Cancel
        Button deleteBtn = new Button("Delete");
        deleteBtn.setStyle(
                "-fx-background-color: #d9534f; -fx-text-fill: white; -fx-background-radius: 8; -fx-padding: 8px 16px;");
        deleteBtn.setCursor(Cursor.HAND);

        deleteBtn.setOnAction(e -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Account Deleted");
            alert.setHeaderText(null);
            alert.setContentText("Your account has been permanently deleted.");
            alert.showAndWait();
            rootStack.getChildren().remove(container);
        });

        Button cancelBtn = new Button("Cancel");
        cancelBtn.setStyle(
                "-fx-background-color: #6c757d; -fx-text-fill: white; -fx-background-radius: 8; -fx-padding: 8px 16px;");
        cancelBtn.setCursor(Cursor.HAND);
        cancelBtn.setOnAction(e -> rootStack.getChildren().remove(container));

        HBox buttonBox = new HBox(10, cancelBtn, deleteBtn);
        buttonBox.setAlignment(Pos.CENTER_RIGHT);

        VBox content = new VBox(15, title, info, reasonBox, buttonBox);
        content.setAlignment(Pos.TOP_LEFT);

        popup.getChildren().add(content);

        StackPane innerStack = new StackPane(popup);
        innerStack.getChildren().add(closeBtn);
        StackPane.setAlignment(closeBtn, Pos.TOP_RIGHT);

        container.getChildren().add(innerStack);

        return container;
    }
}