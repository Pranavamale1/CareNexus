package home.Doctors_Login_Side;

import javafx.geometry.*;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;

import java.awt.Desktop;
import java.io.IOException;
import java.net.URI;

public class EYantraHealthUI {

    public Parent getView(BorderPane borderPane) {
        BorderPane main = new BorderPane();
        main.setPadding(new Insets(40));
        main.setStyle("-fx-background-color: #f0f4ff;");

        // Wrapper pane with rounded border and shadow
        HBox wrapper = new HBox(50);
        wrapper.setPadding(new Insets(40));
        wrapper.setAlignment(Pos.CENTER_LEFT);
        wrapper.setStyle("""
                    -fx-background-color: #f7f8ff;
                    -fx-background-radius: 20;
                    -fx-border-radius: 20;
                    -fx-border-color: #3d63ff;
                    -fx-border-width: 1.5;
                    -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 15, 0, 0, 10);
                """);

        // LEFT: Logo + Headline + Desc + Button
        VBox leftBox = new VBox(20);
        leftBox.setAlignment(Pos.TOP_LEFT);

        // // Logo
        // ImageView logoView = new ImageView(new
        // Image("/Assets/AboutUs/e_yantra.jpg"));
        // logoView.setFitWidth(150);
        // logoView.setFitHeight(100);
        // logoView.setPreserveRatio(true);

        // Headline
        Label heading = new Label("e-Yantra: Making Health\nCare Better Together");
        heading.setFont(Font.font("Arial", FontWeight.EXTRA_BOLD, 34));
        heading.setTextFill(Color.web("#111"));

        // Description
        Label desc = new Label(
                """
                            In a new era of proactive healthcare, our remote patient monitoring system is revolutionizing the way doctors and patients connect. This innovative solution leverages a compact ESP32 device, worn by the patient, to seamlessly transmit vital signs like heart rate in real-time. The data is instantly available on a web-based dashboard, offering doctors continuous, live insights for better diagnostics and more personalized treatment plans. This isn't just about tracking health; it's about transforming it, providing peace of mind and empowering both patients and clinicians with intelligent, actionable data.
                        """);
        // desc.setFont(Font.font("Arial", 14));
        desc.setFont(Font.font("Arial", FontWeight.NORMAL, 15));
        // desc.setTextFill(Color.web("#555"));

        desc.setTextFill(Color.web("#333"));

        desc.setStyle("-fx-line-spacing: 8px; -fx-padding: 10 0 0 0;");

        desc.setWrapText(true);
        desc.setMaxWidth(480);

        // ✅ e-YANTRA link button
        Button eyantraButton = new Button("e-YANTRA");
        eyantraButton.setStyle("""
                    -fx-background-color: #1465ff;
                    -fx-text-fill: white;
                    -fx-background-radius: 8;
                    -fx-padding: 10 20;
                """);
        eyantraButton.setFont(Font.font("Arial", FontWeight.BOLD, 14));

        // Open the link in browser on click
        eyantraButton.setOnAction(event -> {
            try {
                Desktop.getDesktop().browse(URI.create("http://10.47.142.154/"));
            } catch (IOException e) {
                e.printStackTrace();
            }
        });

        leftBox.getChildren().addAll(heading, desc, eyantraButton);

        // RIGHT: Main image
        ImageView rightImage = new ImageView(new Image("/Assets/AboutUs/etantra_heart1-removebg-preview.png"));
        rightImage.setFitWidth(530);
        rightImage.setFitHeight(700);
        rightImage.setPreserveRatio(true);
        rightImage.setSmooth(true);

        wrapper.getChildren().addAll(leftBox, rightImage);
        main.setCenter(wrapper);

        main.setPrefHeight(1400);
        return main;
    }
}
