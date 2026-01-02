package home.Home;

import javafx.geometry.*;
//import javafx.scene.Scene;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
//import javafx.scene.input.KeyCode;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;


public class HospitalProfilePage {

    public ScrollPane showProfile( BorderPane borderPane,String name, String specialty, String serviceYears, String rating, String imagePath,
                             String address, String contact, String location, String services, String specialties, String facilities,
                             int employees, int doctors, int icuRooms, int beds, int dailyPrice) {

        //stage.setTitle(name + " - Profile");

        // Hospital Image Section
        ImageView imageView = new ImageView(new Image(HospitalProfilePage.class.getResourceAsStream(imagePath)));
        imageView.setFitWidth(520);
        imageView.setFitHeight(320);
        imageView.setPreserveRatio(false);
        imageView.setSmooth(true);
        imageView.setStyle("-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 16, 0, 0, 4); -fx-background-radius: 10; -fx-border-radius: 10; -fx-border-color: #90caf9; -fx-border-width: 2px;");

        VBox imageSection = new VBox(10);
        imageSection.setAlignment(Pos.CENTER);
        imageSection.setPadding(new Insets(30, 60, 10, 30));
        imageSection.getChildren().addAll(imageView, createHospitalTitle(name));

        // Back Button
javafx.scene.control.Button backButton = new javafx.scene.control.Button("Back");
backButton.setFont(Font.font("Arial", FontWeight.BOLD, 14));
backButton.setTextFill(Color.WHITE);
backButton.setStyle("-fx-background-color: #0d47a1; -fx-background-radius: 8;");
backButton.setPadding(new Insets(6, 14, 6, 14));

// Action to close or go back
backButton.setOnAction(e->{
    HospitalCardsPage hospitalCardsPage=new HospitalCardsPage();
    borderPane.setCenter(hospitalCardsPage.getView(borderPane));
}
//  stage.close()
                
);

// Place Back Button in top-left
HBox topBar = new HBox(backButton);
topBar.setAlignment(Pos.CENTER_LEFT);
topBar.setPadding(new Insets(10, 0, 0, 30));


        // Create Info Cards
        FlowPane cardsLayout = new FlowPane();
        cardsLayout.setHgap(20);
        cardsLayout.setVgap(20);
        cardsLayout.setPadding(new Insets(10, 30, 30, 30));
        cardsLayout.setAlignment(Pos.TOP_CENTER);

        cardsLayout.getChildren().addAll(
            createInfoCard("📞 Contact", contact),
            createInfoCard("📍 Address", address),
            createInfoCard("📌 Location", location),
            createInfoCard("🛎 Services Offered", services),
            createInfoCard("🧬 Specialties", specialties),
            createInfoCard("🛠 Facilities", facilities),
            createInfoCard("💼 Employees", String.valueOf(employees)),
            createInfoCard("👨‍⚕ Doctors", String.valueOf(doctors)),
            createInfoCard("🏥 ICU Rooms", String.valueOf(icuRooms)),
            createInfoCard("🛏 Beds", String.valueOf(beds)),
            createInfoCard("💰 Daily Price", "₹" + dailyPrice + "/day"),
            createInfoCard("🩺 Doctors & Staff", "Dr. Anil Kumar, Dr. Neha Sharma"),
            createInfoCard("📅 Visiting Hours", "10AM-12PM & 5PM-7PM"),
            createInfoCard("📢 News", "Blood Donation Camp on July 25"),
            createInfoCard("📋 Insurance", "National & Private Plans")
        );

       VBox fullLayout = new VBox(10, topBar, imageSection, cardsLayout);

        fullLayout.setPadding(new Insets(20));
        fullLayout.setStyle("-fx-background-color: white;");

        ScrollPane scrollPane = new ScrollPane(fullLayout);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background: transparent; -fx-border-color: transparent;");

        return scrollPane;

        // Scene scene = new Scene(scrollPane, 1200, 800);

        // // Disable ESC key closing full-screen
        // scene.setOnKeyPressed(event -> {
        //     if (event.getCode() == KeyCode.ESCAPE) {
        //         event.consume();
        //     }
        // });

        // stage.setScene(scene);
        //  stage.setFullScreenExitHint("");
        // stage.setFullScreen(true);
        // // Removes the default hint text

        // stage.show();
    }

    private VBox createInfoCard(String title, String content) {
        VBox card = new VBox(10);
        card.setPadding(new Insets(15));
        card.setAlignment(Pos.TOP_LEFT);
        card.setPrefSize(320, 120);
        card.setStyle(
            "-fx-background-color: #e3f2fd;" +
            "-fx-border-color: #90caf9;" +
            "-fx-border-radius: 12;" +
            "-fx-background-radius: 12;" +
            "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.08), 8, 0, 0, 4);"
        );

        Text titleText = new Text(title);
        titleText.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        titleText.setFill(Color.web("#0d47a1"));

        Text contentText = new Text(content);
        contentText.setFont(Font.font("Arial", 14));
        contentText.setWrappingWidth(280);

        card.getChildren().addAll(titleText, contentText);
        return card;
    }

    private Text createHospitalTitle(String name) {
        Text title = new Text(name);
        title.setFont(Font.font("Arial", FontWeight.BOLD, 28));
        title.setFill(Color.web("#0d47a1"));
        return title;
    }
}