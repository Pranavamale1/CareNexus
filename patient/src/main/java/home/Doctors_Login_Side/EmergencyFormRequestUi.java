package home.Doctors_Login_Side;

import javafx.geometry.*;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class EmergencyFormRequestUi {

    private VBox listContainer;

    public Parent getView(String userEmail) {
        BorderPane root = new BorderPane();
        root.setPadding(new Insets(20));

        Button emergencyButton = new Button("Show Emergency Requests");
        styleButton(emergencyButton);
        emergencyButton.setOnAction(e -> showEmergencyRequestList());

        VBox topSection = new VBox(emergencyButton);
        topSection.setAlignment(Pos.CENTER);
        topSection.setPadding(new Insets(0, 0, 30, 0));

        listContainer = new VBox(15);
        listContainer.setAlignment(Pos.TOP_CENTER);

        ScrollPane scrollPane = new ScrollPane(listContainer);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent;");

        root.setTop(topSection);
        root.setCenter(scrollPane);

        root.setPrefHeight(1400);
        return root;
    }

    private void styleButton(Button button) {
        button.setStyle("-fx-background-color: #1196efff; -fx-text-fill: white; -fx-font-weight: bold;");
        button.setPadding(new Insets(10, 20, 10, 20));
    }

    private void showEmergencyRequestList() {
        listContainer.getChildren().clear();
        listContainer.getChildren().addAll(
                createRow("Rajesh Pillai"),
                createRow("Sneha Kulkarni"),
                createRow("Anil Deshmukh"),
                createRow("Meena Joshi"));
    }

    private HBox createRow(String name) {
        HBox row = new HBox(20);
        row.setPadding(new Insets(12));
        row.setAlignment(Pos.CENTER_LEFT);
        row.setMaxWidth(600);
        row.setMaxHeight(150);
        row.setStyle(
                "-fx-background-color: #ebf2f6ff; -fx-background-radius: 10; -fx-border-radius: 10; -fx-border-color: #2286e3ff; -fx-border-width: 1.5;");
        row.setEffect(new DropShadow(3, Color.rgb(0, 0, 0, 0.2)));

        Text nameText = new Text(name);
        nameText.setFont(Font.font("Arial", FontWeight.BOLD, 14));

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button viewBtn = new Button("View");
        viewBtn.setStyle("-fx-background-color: #0981f9ff; -fx-text-fill: white; -fx-font-weight: bold;");
        viewBtn.setPrefWidth(70);
        viewBtn.setOnAction(e -> showEmergencyPopup(name));

        row.getChildren().addAll(nameText, spacer, viewBtn);
        return row;
    }

    private void showEmergencyPopup(String name) {
        Stage popup = new Stage();
        popup.initModality(Modality.APPLICATION_MODAL);
        popup.setTitle("Emergency Request Detail");

        VBox infoBox = new VBox(10);
        infoBox.setPadding(new Insets(20));
        infoBox.setAlignment(Pos.CENTER_LEFT);
        infoBox.setStyle(
                "-fx-border-color: #36b7f2ff;" +
                        "-fx-border-width: 2;" +
                        "-fx-border-radius: 10;" +
                        "-fx-background-color: #ffffff;" +
                        "-fx-background-radius: 10;");

        infoBox.getChildren().addAll(
                createPopupText("🚨 Incident Type: Road Accident"),
                createPopupText("📍 Incident Location: NH-48 Highway, Mumbai"),
                createPopupText("⏰ Time of Incident: 03:45 PM"),
                createPopupText("👶 Patient Age: 45"),
                createPopupText("🚻 Gender: Male"),
                createPopupText("🙋‍♂ Your Name: Rajesh Sharma"),
                createPopupText("📞 Your Phone: 9876543210"),
                createPopupText("📝 Note: Patient is unconscious and needs immediate help."));

        Button closeBtn = new Button("Close");
        styleButton(closeBtn);
        closeBtn.setOnAction(e -> popup.close());

        VBox layout = new VBox(20, infoBox, closeBtn);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(20));
        layout.setStyle(
                "-fx-background-color: #e4edf8ff; -fx-background-radius: 15; -fx-border-radius: 15; -fx-border-width: 2;");

        Scene scene = new Scene(layout, 500, 500);
        popup.setScene(scene);
        popup.showAndWait();
    }

    private Text createPopupText(String content) {
        Text text = new Text(content);
        text.setFont(Font.font("Arial", 14));
        return text;
    }
}