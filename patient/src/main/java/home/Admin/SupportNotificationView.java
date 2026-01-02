package home.Admin;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.layout.*;

import java.util.List;

import home.modal.SupportModal;

public class SupportNotificationView {

    BorderPane borderPane;

    public Parent getView(List<SupportModal> messages, BorderPane borderPane) {

        this.borderPane = borderPane;

        VBox mainLayout = new VBox(20);
        mainLayout.setPadding(new Insets(30));
        mainLayout.setStyle("-fx-background-color: #f5f8ff;");
        mainLayout.setAlignment(Pos.TOP_CENTER);

        Label title = new Label("🔔 Support Notifications");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        VBox messageList = new VBox(15);
        messageList.setPrefWidth(600);

        for (SupportModal msg : messages) {
            VBox card = createCard(msg.getEmail(), msg.getIssue(), msg.getMessage());
            messageList.getChildren().add(card);
        }

        mainLayout.getChildren().addAll(title, messageList);
        mainLayout.setPrefHeight(1400);
        return mainLayout;
    }

    private VBox createCard(String email, String issue, String message) {
        VBox card = new VBox(8);
        card.setPadding(new Insets(15));
        card.setStyle(
                "-fx-background-color: white;" +
                        "-fx-border-color: #d1dce5;" +
                        "-fx-border-radius: 15;" +
                        "-fx-background-radius: 15;" +
                        "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.05), 5, 0, 0, 2);");
        card.setMaxWidth(600);

        Label emailLabel = new Label("📧 " + email);
        Label issueLabel = new Label("❗ " + issue);
        Label messageLabel = new Label("💬 " + message);
        messageLabel.setWrapText(true);

        // Styling labels
        emailLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 14px; -fx-text-fill: #2c3e50;");
        issueLabel.setStyle(
                "-fx-font-weight: semi-bold; -fx-font-size: 13px; -fx-text-fill: " + getIssueColor(issue) + ";");
        messageLabel.setStyle("-fx-font-size: 13px; -fx-text-fill: #444;");

        card.getChildren().addAll(emailLabel, issueLabel, messageLabel);

        // Hover effect
        card.setOnMouseEntered(e -> card.setStyle(
                "-fx-background-color: #e7f0ff;" +
                        "-fx-border-color: #a3bffa;" +
                        "-fx-border-radius: 15;" +
                        "-fx-background-radius: 15;" +
                        "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 8, 0, 0, 4);"));
        card.setOnMouseExited(e -> card.setStyle(
                "-fx-background-color: white;" +
                        "-fx-border-color: #d1dce5;" +
                        "-fx-border-radius: 15;" +
                        "-fx-background-radius: 15;" +
                        "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.05), 5, 0, 0, 2);"));

        return card;
    }

    // Helper to get color code by issue type
    private String getIssueColor(String issue) {
        if (issue == null)
            return "#34495e"; // default dark color
        switch (issue.toLowerCase()) {
            case "technical issue":
                return "#e74c3c"; // red
            case "feedback":
                return "#27ae60"; // green
            case "account problem":
                return "#f39c12"; // orange
            default:
                return "#34495e"; // dark gray
        }
    }
}