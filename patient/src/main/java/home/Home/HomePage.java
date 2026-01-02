package home.Home;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class HomePage {
    public BorderPane homePage() {
        BorderPane bp = new BorderPane();
        bp.setPadding(new Insets(30));

        // === Profile Image ===
        ImageView profileImage = new ImageView(new Image("Assets/Images/patient2.png"));
        profileImage.setFitWidth(120);
        profileImage.setFitHeight(120);
        profileImage.setPreserveRatio(true);
        profileImage.setClip(new Circle(60, 60, 60));

        // === Top Section ===
        VBox topSection = new VBox(profileImage);
        topSection.setAlignment(Pos.CENTER);
        topSection.setPadding(new Insets(10));
        bp.setTop(topSection);

        // === Center Info ===
        Label name = new Label("Prince Devkar");
        name.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        Label email = new Label("prince@example.com");
        email.setFont(Font.font("Arial", 14));
        Label phone = new Label("+91 9876543210");
        phone.setFont(Font.font("Arial", 14));

        VBox infoSection = new VBox(8, name, email, phone);
        infoSection.setAlignment(Pos.CENTER);
        infoSection.setPadding(new Insets(20));
        bp.setCenter(infoSection);

        // === Edit Button ===
        Button editButton = new Button("Edit Profile");
        editButton.setStyle("-fx-background-color: #0078D7; -fx-text-fill: white; -fx-padding: 8 20;");
        VBox bottomSection = new VBox(editButton);
        bottomSection.setAlignment(Pos.CENTER);
        bottomSection.setPadding(new Insets(20));
        bp.setBottom(bottomSection);

        return bp;
    }
}
