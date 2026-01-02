/*package home.Home;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

public class Ambulance_button {

    public Parent buildAmbulanceView(Runnable backHandler) {
        VBox mainContainer = new VBox(20);
        mainContainer.setPadding(new Insets(30));
        mainContainer.setStyle("-fx-background-color: #F4F6F9;");

        // Title
        Label heading = new Label("🚑 Ambulance Services");
        heading.setFont(Font.font("Arial", 28));
        heading.setTextFill(Color.web("#333333"));

        // Description
        Label desc = new Label("Book an ambulance for emergency pickup or hospital visit.");
        desc.setFont(Font.font("Arial", 16));
        desc.setTextFill(Color.web("#555555"));

        // Back Button
        Button backBtn = new Button("⬅ Back to Home");
        backBtn.setFont(Font.font("Arial", 14));
        backBtn.setStyle("-fx-background-color: white; -fx-border-color: #2F80ED; -fx-text-fill: #2F80ED; -fx-padding: 6 14; -fx-background-radius: 8; -fx-border-radius: 8;");
        backBtn.setOnAction(e -> {
            if (backHandler != null) {
                backHandler.run();
            }
        });

        VBox ambulanceList = new VBox(15);
        ambulanceList.setPadding(new Insets(20, 0, 0, 0));

        // Sample cards (You can replace with dynamic content)
        for (int i = 1; i <= 3; i++) {
            VBox card = createAmbulanceCard("Ambulance #" + i, "Fast Response", "Available in your area");
            ambulanceList.getChildren().add(card);
        }

        mainContainer.getChildren().addAll(backBtn, heading, desc, ambulanceList);

        ScrollPane scrollPane = new ScrollPane(mainContainer);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background: transparent; -fx-border-color: transparent;");

        return scrollPane;
    }

    private VBox createAmbulanceCard(String title, String speed, String status) {
        Label titleLabel = new Label(title);
        titleLabel.setFont(Font.font("Arial", 18));
        titleLabel.setTextFill(Color.web("#2F80ED"));

        Label speedLabel = new Label(speed);
        speedLabel.setFont(Font.font("Arial", 14));
        speedLabel.setTextFill(Color.web("#555555"));

        Label statusLabel = new Label(status);
        statusLabel.setFont(Font.font("Arial", 14));
        statusLabel.setTextFill(Color.web("#888888"));

        Button bookBtn = new Button("Book Now");
        bookBtn.setFont(Font.font("Arial", 13));
        bookBtn.setStyle("-fx-background-color: #2F80ED; -fx-text-fill: white; -fx-background-radius: 6; -fx-padding: 5 12;");
        bookBtn.setOnAction(e -> {
            System.out.println("Booking " + title);
        });

        VBox content = new VBox(5, titleLabel, speedLabel, statusLabel, bookBtn);
        content.setPadding(new Insets(15));
        content.setBackground(new Background(new BackgroundFill(Color.WHITE, new CornerRadii(12), Insets.EMPTY)));
        content.setStyle("-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 6, 0.3, 0, 2);");

        return content;
    }
}
*/



//try below code 

/*package home.Home;

import javafx.geometry.*;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.*;
import javafx.scene.paint.*;
import javafx.scene.shape.Circle;
import javafx.scene.text.*;
import javafx.util.Duration;

public class AmbulanceView {

    public Parent getAmbulanceScene(Runnable backHandler) {
        VBox layout = new VBox(20);
        layout.setPadding(new Insets(20));
        layout.setStyle("-fx-background-color: #f8f8f8;");

        Button backBtn = new Button("← Back");
        backBtn.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        backBtn.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white; -fx-background-radius: 3;");
        backBtn.setOnAction(e -> backHandler.run());

        GridPane grid = new GridPane();
        grid.setHgap(80);
        grid.setVgap(40);
        grid.setPadding(new Insets(20));
        grid.setAlignment(Pos.TOP_CENTER);

        for (int i = 0; i < 12; i++) {
            boolean available = (i % 2 == 0);
            grid.add(createAmbulanceCard("MH42 01" + (i + 1), available), i % 3, i / 3);
        }

        ScrollPane scrollPane = new ScrollPane(grid);
        scrollPane.setFitToWidth(true);
        scrollPane.setPadding(new Insets(10));
        scrollPane.setStyle("-fx-background-color: transparent;");

        layout.getChildren().addAll(backBtn, scrollPane);
        return layout;
    }

    private StackPane createAmbulanceCard(String ambulanceNumber, boolean available) {
        VBox card = new VBox();
        card.setPrefWidth(360);
        card.setStyle("-fx-background-color: white; -fx-background-radius: 20; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 10, 0.2, 0, 4);");

        Circle statusDot = new Circle(8, available ? Color.LIMEGREEN : Color.RED);
        statusDot.setEffect(new DropShadow(12, statusDot.getFill()));
        Tooltip tooltip = new Tooltip(available ? "Available" : "Busy");
        tooltip.setShowDelay(Duration.millis(100));
        Tooltip.install(statusDot, tooltip);

        StackPane glowPane = new StackPane(statusDot);
        glowPane.setAlignment(Pos.TOP_RIGHT);
        glowPane.setPadding(new Insets(8));

        VBox info = new VBox(10,
                createRow("Owner Name:", "Dr. Sameer Pawar"),
                createRow("Contact No:", "+91 9876543210"),
                createRow("Hospital:", "CityCare Emergency Hospital"),
                createRow("Address:", "📍 MG Road, Pune"),
                createRow("Ambulance No:", ambulanceNumber));

        Button bookBtn = new Button("Book");
        bookBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-weight: bold;");

        VBox content = new VBox(
                new StackPane(new VBox(new Text("🚑") {{ setFont(Font.font(55)); }})),
                info,
                bookBtn,
                new VBox(new Text("📞 Emergency Contact"), new Text("0987654321")) {{
                    setAlignment(Pos.CENTER);
                    setBackground(new Background(new BackgroundFill(new LinearGradient(0, 0, 1, 1, true, CycleMethod.NO_CYCLE, new Stop(0, Color.web("#FF8A80")), new Stop(1, Color.web("#D32F2F"))), new CornerRadii(10), Insets.EMPTY)));
                    setPadding(new Insets(12));
                }}
        );
        content.setPadding(new Insets(15));

        card.getChildren().add(content);
        return new StackPane(card, glowPane);
    }

    private HBox createRow(String labelText, String valueText) {
        Text label = new Text(labelText);
        label.setFont(Font.font("Arial", FontWeight.BOLD, 13));
        Text value = new Text(valueText);
        value.setFont(Font.font("Arial", 13));
        return new HBox(5, label, value);
    }
}*/
