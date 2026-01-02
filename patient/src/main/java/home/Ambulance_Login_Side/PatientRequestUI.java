package home.Ambulance_Login_Side;

import javafx.application.Application;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.*;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;

public class PatientRequestUI {


    // @Override
    // public void start(Stage primaryStage) {
    //     Scene scene = new Scene(getView(), 950, 650);
    //     primaryStage.setScene(scene);
    //     primaryStage.setTitle("Ambulance - Patient Requests");
    //     primaryStage.show();
    // }

    public  Parent getView() {
        VBox root = new VBox(20);
        root.setPadding(new Insets(25));
        root.setAlignment(Pos.TOP_CENTER);
        root.setStyle("-fx-background-color: #f7fdfc;");

        List<String[]> patients = new ArrayList<>();
        patients.add(new String[] { "Kuldeep Rahul Devkar", "karan@37gmail.com", "20", "Male", "A+", "7498890007",
                "Pune", "patient\\src\\main\\resources\\Assets\\PrescriptionPageImages\\patient5.png" });
        patients.add(new String[] { "Neha Patil", "neha.patil@gmail.com", "22", "Female", "O+", "9876543210", "Mumbai",
                "patient\\src\\main\\resources\\Assets\\PrescriptionPageImages\\patient5.png" });

        for (String[] p : patients) {
            root.getChildren().add(createCard(p));
        }

        return root;
    }

    private  VBox createCard(String[] patient) {
        VBox card = new VBox(15);
        card.setPadding(new Insets(18));
        card.setSpacing(12);
        card.setPrefWidth(800);
        card.setStyle("-fx-background-color: #ffffff; " +
                "-fx-background-radius: 14; " +
                "-fx-border-color: #00B894; " +
                "-fx-border-width: 2; " +
                "-fx-border-radius: 14; " +
                "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.08), 10, 0, 0, 4);");

        // 🚑 Emergency Title with Red-White Gradient
        Text title = new Text("🚑 New Emergency Request");
        title.setFont(Font.font("Segoe UI", 24));

        Stop[] stops = new Stop[] {
                new Stop(0, Color.web("#d00000")), // Deep Red
                new Stop(1, Color.web("#2d2dedff")) // Light Pink

        };

        LinearGradient gradient = new LinearGradient(
                0, 0, 1, 0,
                true,
                CycleMethod.NO_CYCLE,
                stops);

        title.setFill(gradient);

        HBox titleBox = new HBox(title);
        titleBox.setAlignment(Pos.CENTER_LEFT);

        HBox content = new HBox(20);
        content.setAlignment(Pos.TOP_LEFT);

        // Image
        ImageView imageView = new ImageView();
        try {
            Image image = new Image(new FileInputStream(patient[7]));
            imageView.setImage(image);
            imageView.setFitWidth(120);
            imageView.setFitHeight(120);
            imageView.setPreserveRatio(true);
            imageView.setStyle("-fx-background-radius: 50;");
        } catch (FileNotFoundException e) {
            System.out.println("Image not found: " + patient[7]);
        }

        // Info Grid
        GridPane grid = new GridPane();
        grid.setHgap(30);
        grid.setVgap(10);
        grid.setPadding(new Insets(5));

        grid.add(createLabel("👤 Name:"), 0, 0);
        grid.add(createBold(patient[0]), 1, 0);

        grid.add(createLabel("📧 Email:"), 0, 1);
        grid.add(createBold(patient[1]), 1, 1);

        grid.add(createLabel("🎂 Age:"), 0, 2);
        grid.add(createBold(patient[2]), 1, 2);

        grid.add(createLabel("⚧ Gender:"), 2, 0);
        grid.add(createBold(patient[3]), 3, 0);

        grid.add(createLabel("🩸 Blood Group:"), 2, 1);
        grid.add(createBold(patient[4]), 3, 1);

        grid.add(createLabel("📞 Contact:"), 2, 2);
        grid.add(createBold(patient[5]), 3, 2);

        grid.add(createLabel("📍 Address:"), 0, 3);
        grid.add(createBold(patient[6]), 1, 3, 3, 1);

        content.getChildren().addAll(imageView, grid);

        HBox buttonBox = new HBox(12);
        buttonBox.setAlignment(Pos.CENTER_RIGHT);
        buttonBox.setPadding(new Insets(5, 0, 0, 0));

        Button acceptBtn = new Button("Accept");
        Button rejectBtn = new Button("Reject");

        acceptBtn.setStyle("-fx-background-color: #2ecc71; -fx-text-fill: white; -fx-font-weight: bold;");
        rejectBtn.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white; -fx-font-weight: bold;");

        acceptBtn.setOnAction(e -> {
            buttonBox.getChildren().clear();
            Text tick = new Text("✔ Accepted");
            tick.setFill(Color.GREEN);
            tick.setFont(Font.font("Arial", 16));
            buttonBox.getChildren().add(tick);
        });

        rejectBtn.setOnAction(e -> {
            buttonBox.getChildren().clear();
            Text cross = new Text("✖ Rejected");
            cross.setFill(Color.RED);
            cross.setFont(Font.font("Arial", 16));
            buttonBox.getChildren().add(cross);
        });

        buttonBox.getChildren().addAll(acceptBtn, rejectBtn);

        card.getChildren().addAll(titleBox, content, buttonBox);
        return card;
    }

    private  Text createLabel(String text) {
        Text label = new Text(text);
        label.setFont(Font.font("Segoe UI", 14));
        label.setFill(Color.web("#555"));
        return label;
    }

    private  Text createBold(String text) {
        Text label = new Text(text);
        label.setFont(Font.font("Segoe UI Semibold", 14));
        label.setFill(Color.web("#222"));
        return label;
    }
}