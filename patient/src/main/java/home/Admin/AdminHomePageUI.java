package home.Admin;

import javafx.geometry.*;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import javafx.stage.Stage;

public class AdminHomePageUI {

    public Parent getView() {
        VBox mainLayout = new VBox(40);
        mainLayout.setPadding(new Insets(40));
        mainLayout.setAlignment(Pos.TOP_CENTER);
        mainLayout.setStyle("-fx-background-color: #f9f9f9;");

        // ======= Top Static Welcome Banner =======
        StackPane topBanner = new StackPane();
        topBanner.setPrefHeight(150);
        topBanner.setStyle("-fx-background-color: linear-gradient(to right, #3498db, #2ecc71);");

        VBox welcomeBox = new VBox(10);
        welcomeBox.setAlignment(Pos.CENTER);

        Label topWelcomeText = new Label("Welcome to the Healthcare Admin Portal");
        topWelcomeText.setFont(Font.font("Arial", FontWeight.EXTRA_BOLD, 30));
        topWelcomeText.setTextFill(Color.WHITE);

        Label subMessage = new Label("Manage doctors, patients, hospitals, and services with ease.");
        subMessage.setFont(Font.font("Arial", FontWeight.NORMAL, 18));
        subMessage.setTextFill(Color.WHITE);

        welcomeBox.getChildren().addAll(topWelcomeText, subMessage);
        topBanner.getChildren().add(welcomeBox);

        // ===== About Section =====
        Label aboutTitle = new Label("About the Admin Panel");
        aboutTitle.setFont(Font.font("Arial", FontWeight.BOLD, 26));
        aboutTitle.setTextFill(Color.web("#000000ff"));

        Label aboutDesc1 = new Label("This portal helps you manage the operations of the healthcare system.");
        Label aboutDesc2 = new Label(
                "You can add new doctors, manage hospitals, monitor ambulance services, and handle patient queries.");
        aboutDesc1.setFont(Font.font("Arial", 18));
        aboutDesc2.setFont(Font.font("Arial", 18));

        VBox aboutBox = new VBox(10, aboutTitle, aboutDesc1, aboutDesc2);
        aboutBox.setAlignment(Pos.CENTER);

        // ===== Banner Image with Border and Resize =====
        ImageView banner = new ImageView(new Image("/Assets/AppointmentsView/img1.png"));
        banner.setFitHeight(300);
        banner.setFitWidth(700);
        banner.setPreserveRatio(false);
        banner.setStyle(
                "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.30), 10, 0, 3, 3); -fx-border-color: #12171aff; -fx-border-width: 3;");

        HBox bannerBox = new HBox(banner);
        bannerBox.setAlignment(Pos.CENTER);

        // ===== Key Features =====
        Label keyTitle = new Label("Key Features");
        keyTitle.setFont(Font.font("Arial", FontWeight.BOLD, 26));
        keyTitle.setTextFill(Color.web("#000000ff"));

        FlowPane featureGrid = new FlowPane(Orientation.HORIZONTAL);
        featureGrid.setHgap(30);
        featureGrid.setVgap(30);
        featureGrid.setAlignment(Pos.CENTER);
        featureGrid.setPadding(new Insets(10));

        String[] features = {
                "✅ Doctor Registration & Verification",
                "🧑‍⚕ Manage Patient Records",
                "🏥 Add / Edit Hospitals & Clinics",
                "🚑 Track Ambulance Services",
                "📅 Oversee Appointment Requests",
                "🔔 Handle Emergency Requests",
                "📋 Manage Health Reports and Labs"
        };

        for (String text : features) {
            Label lbl = new Label(text);
            lbl.setFont(Font.font("Arial", FontWeight.BOLD, 20));
            lbl.setTextFill(Color.web("#2C3E50"));

            StackPane featureCard = new StackPane(lbl);
            featureCard.setPadding(new Insets(20));
            featureCard.setStyle(
                    "-fx-background-color: #96cdedff;" +
                            " -fx-background-radius: 10;" +
                            " -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 6, 0, 2, 2);");
            featureCard.setPrefSize(320, 80);

            featureGrid.getChildren().add(featureCard);
        }

        // ===== Quick Access Buttons =====
        Label quickAccessTitle = new Label("Quick Access");
        quickAccessTitle.setFont(Font.font("Arial", FontWeight.BOLD, 26));
        quickAccessTitle.setTextFill(Color.web("#000000ff"));

        HBox quickButtons = new HBox(30);
        quickButtons.setAlignment(Pos.CENTER);

        String[] buttons = {
                "➕ Add Doctor",
                "🏥 Add Hospital/Clinic",
                "👁 View All Patients",
                "🆘 Emergency Requests",
                "🔐 Admin Settings"
        };

        for (String label : buttons) {
            Button btn = new Button(label);
            btn.setFont(Font.font("Arial", FontWeight.BOLD, 18));
            btn.setStyle("-fx-background-color: #5DADE2; -fx-text-fill: white; -fx-background-radius: 10;");
            btn.setPadding(new Insets(15, 25, 15, 25));
            quickButtons.getChildren().add(btn);
        }

        // ===== System Notices =====
        Label noticesTitle = new Label("System Overview & Notices");
        noticesTitle.setFont(Font.font("Arial", FontWeight.BOLD, 26));
        noticesTitle.setTextFill(Color.web("#000000ff"));

        VBox notices = new VBox(15);
        notices.setAlignment(Pos.CENTER);

        String[] systemNotices = {
                "🗓 System Update scheduled on August 5, 2025",
                "📢 New feature: Online Doctor KYC Verification enabled",
                "🛡 All data is secured and encrypted under HIPAA compliance."
        };

        for (String note : systemNotices) {
            Label lbl = new Label(note);
            lbl.setFont(Font.font("Arial", FontWeight.NORMAL, 18));
            lbl.setTextFill(Color.web("#2C3E50"));
            lbl.setStyle("-fx-background-color: #FDEBD0; -fx-background-radius: 10; -fx-padding: 10;");
            notices.getChildren().add(lbl);
        }

        // ===== Footer =====
        HBox footer = new HBox();
        footer.setAlignment(Pos.CENTER);
        Label footerText = new Label("© 2025 Healthcare System | About | Help | Contact | Terms | Privacy Policy");
        footerText.setFont(Font.font("Arial", FontWeight.NORMAL, 14));
        footerText.setTextFill(Color.GRAY);
        footer.getChildren().add(footerText);
        footer.setPadding(new Insets(20));

        // ===== Content VBox (All Sections) =====
        VBox content = new VBox(40,
                topBanner,
                aboutBox,
                bannerBox,
                keyTitle,
                featureGrid,
                quickAccessTitle,
                quickButtons,
                noticesTitle,
                notices,
                footer);
        content.setAlignment(Pos.TOP_CENTER);

        // ===== Scrollable Scene =====
        ScrollPane scrollPane = new ScrollPane(content);
        scrollPane.setFitToWidth(true);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollPane.setStyle("-fx-background-color: transparent; -fx-padding: 0;");

        // Scene scene = new Scene(scrollPane, 1300, 830);
        // primaryStage.setTitle("Healthcare Admin Homepage");
        // primaryStage.setScene(scene);
        // primaryStage.show();
        return scrollPane;
    }
}