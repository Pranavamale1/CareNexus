package home.Doctors_Login_Side;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class DoctorProfile extends Application {

    @Override
    public void start(Stage primaryStage) {
        System.out.println("In docttor Profile");
        VBox root = new VBox(20);
        root.setPadding(new Insets(20));
        root.setStyle("-fx-background-color: #f7f7f7;");

        // ------------------ Profile Header ---------------------
        HBox profileHeader = new HBox(15);
        profileHeader.setAlignment(Pos.CENTER_LEFT);
        profileHeader.setPadding(new Insets(15));
        profileHeader.setBackground(new Background(new BackgroundFill(Color.WHITE, new CornerRadii(10), Insets.EMPTY)));
        profileHeader.setStyle("-fx-border-color: #ccc; -fx-border-radius: 10;");

        // Profile Picture
        ImageView profilePic = new ImageView(new Image("file:assets/doctor1.png")); // Update path
        profilePic.setFitHeight(80);
        profilePic.setFitWidth(80);
        profilePic.setPreserveRatio(true);
        profilePic.setClip(new javafx.scene.shape.Circle(40, 40, 40)); // Make it circular

        // Name & Title
        VBox nameBox = new VBox(5);
        Text name = new Text("Dr. Prince Kumar");
        name.setFont(Font.font("Arial", 20));
        Text degree = new Text("Cardiologist, MBBS, MD");
        degree.setFill(Color.GRAY);
        Text experience = new Text("10+ Years Experience");
        experience.setFill(Color.GRAY);

        nameBox.getChildren().addAll(name, degree, experience);
        profileHeader.getChildren().addAll(profilePic, nameBox);

        // ------------------ Info Section ---------------------
        VBox infoBox = new VBox(10);
        infoBox.setPadding(new Insets(15));
        infoBox.setBackground(new Background(new BackgroundFill(Color.WHITE, new CornerRadii(10), Insets.EMPTY)));
        infoBox.setStyle("-fx-border-color: #ccc; -fx-border-radius: 10;");

        infoBox.getChildren().addAll(
                createInfoText("🏥 Hospital: ", "Apollo Clinic, Pune"),
                createInfoText("📍 Location: ", "Pune, Maharashtra"),
                createInfoText("💰 Fee: ", "₹600"),
                createInfoText("🕒 Timing: ", "Mon-Sat, 10 AM - 4 PM"),
                createInfoText("🗣️ Languages: ", "English, Hindi, Marathi"),
                createInfoText("🧾 Services: ", "ECG, Health Checkup, Diagnosis"));

        // ------------------ Buttons ---------------------
        HBox buttonBox = new HBox(20);
        buttonBox.setAlignment(Pos.CENTER_RIGHT);
        buttonBox.setPadding(new Insets(10, 0, 0, 0));

        Button editBtn = new Button("Edit Profile");
        Button changePicBtn = new Button("Change Picture");
        Button logoutBtn = new Button("Logout");

        editBtn.setStyle(btnStyle("#4CAF50"));
        changePicBtn.setStyle(btnStyle("#2196F3"));
        logoutBtn.setStyle(btnStyle("#F44336"));

        buttonBox.getChildren().addAll(editBtn, changePicBtn, logoutBtn);

        // ------------------ Assemble Everything ---------------------
        root.getChildren().addAll(profileHeader, infoBox, buttonBox);

        Scene scene = new Scene(root, 600, 500);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Doctor Profile");
        primaryStage.show();
    }

    // Utility to create labeled info rows
    private HBox createInfoText(String icon, String value) {
        HBox box = new HBox(5);
        Text iconText = new Text(icon);
        iconText.setFont(Font.font("Arial", 14));
        Text val = new Text(value);
        val.setFont(Font.font("Arial", 14));
        val.setFill(Color.DIMGRAY);
        box.getChildren().addAll(iconText, val);
        return box;
    }

    // Button styling helper
    private String btnStyle(String color) {
        return "-fx-background-color: " + color + ";" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 13px;" +
                "-fx-background-radius: 20;" +
                "-fx-padding: 6 14;";
    }

    
}
