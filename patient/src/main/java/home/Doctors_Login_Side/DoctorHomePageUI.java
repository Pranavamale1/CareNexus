// package home.Doctors_Login_Side;

// import javafx.geometry.*;
// import javafx.scene.Parent;
// import javafx.scene.control.Button;
// import javafx.scene.image.Image;
// import javafx.scene.image.ImageView;
// import javafx.scene.layout.*;
// import javafx.scene.paint.Color;
// import javafx.scene.text.*;

// public class DoctorHomeUi {

//         public Parent getView() {
//                 // === Main Background ===
//                 StackPane root = new StackPane();
//                 root.setStyle("-fx-background-color: #f4f6fa;");

//                 // === Rectangular Card with border, shadow, and rounded corners ===
//                 HBox card = new HBox(50);
//                 card.setPadding(new Insets(40));
//                 card.setAlignment(Pos.CENTER);
//                 card.setMaxWidth(1100);
//                 card.setMaxHeight(600);

//                 // Set background, border, and rounded corners
//                 card.setStyle(
//                                 "-fx-background-color: #f2f3feff;;" +
//                                                 "-fx-border-color: #3345ecff;" + // Light gray border
//                                                 "-fx-border-width: 2;" +
//                                                 "-fx-border-radius: 15;" +
//                                                 "-fx-background-radius: 15;");

//                 // Add drop shadow
//                 card.setEffect(new javafx.scene.effect.DropShadow(20, Color.gray(0.4)));

//                 // === Left Text Section ===
//                 VBox textSection = new VBox(20);
//                 textSection.setAlignment(Pos.CENTER_LEFT);

//                 Text heading1 = new Text("Making Health \nCare Better Together");
//                 heading1.setFont(Font.font("Arial", FontWeight.BOLD, 38));
//                 heading1.setFill(Color.web("#000000"));
//                 VBox.setMargin(heading1, new Insets(0, 0, 10, 0)); // Optional padding to left

//                 Text description = new Text(
//                                 "Also you dry creeping beast multiply fourth abundantly our itself signs bring our.\n"
//                                                 + "Won form living. Whose dry you seasons divide given gathering great in whose you'll\n"
//                                                 + "greater let living firm beast sinthete better together these place absolute right.");
//                 description.setFont(Font.font("Arial", FontWeight.NORMAL, 15));
//                 description.setFill(Color.GRAY);
//                 description.setWrappingWidth(400);

//                 Button registerButton = new Button("Register Now");
//                 registerButton.setStyle(
//                                 "-fx-background-color: #0057ff; -fx-text-fill: white; -fx-font-size: 14px;" +
//                                                 " -fx-padding: 10 25 10 25; -fx-background-radius: 5;");

//                 // === Hover Effect on Button ===
//                 registerButton.setOnMouseEntered(e -> registerButton.setStyle(
//                                 "-fx-background-color: #0047d4; -fx-text-fill: white; -fx-font-size: 14px;" +
//                                                 " -fx-padding: 10 25 10 25; -fx-background-radius: 5;"));
//                 registerButton.setOnMouseExited(e -> registerButton.setStyle(
//                                 "-fx-background-color: #0057ff; -fx-text-fill: white; -fx-font-size: 14px;" +
//                                                 " -fx-padding: 10 25 10 25; -fx-background-radius: 5;"));

//                 // === Button Click Action ===
//                 registerButton.setOnAction(e -> {
//                         System.out.println("Register button clicked!");
//                         // You can open a new window or scene here
//                 });
//                 VBox.setMargin(registerButton, new Insets(20, 0, 0, 0)); // Top padding for button

//                 textSection.getChildren().addAll(heading1, description, registerButton);

//                 // === Right Image Section ===
//                 ImageView doctorImage = new ImageView(new Image("/Assets/DoctorCards/11.jpg")); // Use your local image
//                                                                                                 // path
//                 doctorImage.setFitWidth(500);
//                 doctorImage.setFitHeight(700);
//                 doctorImage.setPreserveRatio(true);

//                 card.getChildren().addAll(textSection, doctorImage);

//                 // === Center the Card ===
//                 root.getChildren().add(card);

//                 // Scene scene = new Scene(root, 1100, 600);
//                 // stage.setTitle("Healthcare Homepage");
//                 // stage.setScene(scene);
//                 // stage.show();

//                 return root;
//         }
// }

package home.Doctors_Login_Side;

import javafx.geometry.*;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import javafx.stage.Stage;

public class DoctorHomePageUI {

        BorderPane borderPane;
        String userEmail;

        public Parent getView(BorderPane borderPane, String userEmail) {

                this.borderPane = borderPane;
                this.userEmail = userEmail;

                VBox root = new VBox(30);
                root.setStyle("-fx-background-color: #f4f6fa;");
                root.setAlignment(Pos.TOP_CENTER);
                root.setPadding(new Insets(40));

                // === Top Main Card ===
                HBox card = new HBox(50);
                card.setPadding(new Insets(40));
                card.setAlignment(Pos.CENTER);
                card.setMaxWidth(1100);
                card.setMaxHeight(600);
                card.setStyle(
                                "-fx-background-color: #f2f3fe;" +
                                                "-fx-border-color: #3345ec;" +
                                                "-fx-border-width: 2;" +
                                                "-fx-border-radius: 15;" +
                                                "-fx-background-radius: 15;");
                card.setEffect(new javafx.scene.effect.DropShadow(20, Color.gray(0.4)));

                // === Left Text Section ===
                VBox textSection = new VBox(20);
                textSection.setAlignment(Pos.CENTER_LEFT);

                Text heading1 = new Text("Making Health \nCare Better Together");
                heading1.setFont(Font.font("Arial", FontWeight.BOLD, 38));
                heading1.setFill(Color.web("#000000"));

                Text description = new Text(
                                "Also you dry creeping beast multiply fourth abundantly our itself signs bring our.\n"
                                                + "Won form living. Whose dry you seasons divide given gathering great in whose you'll\n"
                                                + "greater let living firm beast sinthete better together these place absolute right.");
                description.setFont(Font.font("Arial", FontWeight.NORMAL, 15));
                description.setFill(Color.GRAY);
                description.setWrappingWidth(400);

                Button registerButton = new Button("Register Now");
                registerButton.setStyle(
                                "-fx-background-color: #0057ff; -fx-text-fill: white; -fx-font-size: 14px;" +
                                                " -fx-padding: 10 25 10 25; -fx-background-radius: 5;");
                registerButton.setOnMouseEntered(e -> registerButton.setStyle(
                                "-fx-background-color: #0047d4; -fx-text-fill: white; -fx-font-size: 14px;" +
                                                " -fx-padding: 10 25 10 25; -fx-background-radius: 5;"));
                registerButton.setOnMouseExited(e -> registerButton.setStyle(
                                "-fx-background-color: #0057ff; -fx-text-fill: white; -fx-font-size: 14px;" +
                                                " -fx-padding: 10 25 10 25; -fx-background-radius: 5;"));

                registerButton.setOnAction(e -> {

                        System.out.println("register clicked");
                        DoctorRegisterPage registerPage = new DoctorRegisterPage();
                        ScrollPane sc = new ScrollPane(registerPage.getView(borderPane, userEmail));
                        sc.setStyle("-fx-background-color: transparent;");
                        sc.setFitToHeight(true);
                        sc.setFitToWidth(true);
                        sc.setStyle(
                                        "-fx-background-color: white; -fx-text-fill: #2F80ED; -fx-background-radius: 18; -fx-font-weight: bold; -fx-padding: 6 18;");

                        borderPane.setCenter(sc);
                });

                textSection.getChildren().addAll(heading1, description, registerButton);

                // === Right Image ===
                ImageView doctorImage = new ImageView(new Image("/Assets/DoctorHomePAgeImages/11.jpg"));
                doctorImage.setFitWidth(500);
                doctorImage.setFitHeight(700);
                doctorImage.setPreserveRatio(true);

                card.getChildren().addAll(textSection, doctorImage);
                root.getChildren().add(card);

                // === Bottom Info Cards (3 in a row) ===
                HBox infoCards = new HBox(30);
                infoCards.setAlignment(Pos.CENTER);
                infoCards.setPadding(new Insets(40, 0, 0, 0));

                infoCards.getChildren().addAll(
                                createInfoCard("/Assets/DoctorHomePAgeImages/img7.jpg", "4.9/5 Rating",
                                                "Thousands of patients left our clinical\nteams excellent reviews after receiving the\nvirtual care they needed."),
                                createInfoCard("/Assets/DoctorHomePAgeImages/img2.jpg", "24/7 Availability",
                                                "Our virtual urgent care providers are here\n24/7/365 for support. Or, book a visit with\na therapist or psychiatrist night or day,\nduring the week or on the weekend."),
                                createInfoCard("/Assets/DoctorHomePAgeImages/img3.jpg", "100% Confidential",
                                                "Our app lets you see board-certified\ndoctors, psychiatrists, and providers in a\nsecure, confidential, and HIPAA-compliant\nonline experience."));

                root.getChildren().add(infoCards);

                // === Final Message Section ===
                VBox messageBox = new VBox(10);
                messageBox.setAlignment(Pos.CENTER);
                messageBox.setPadding(new Insets(50, 0, 30, 0));
                messageBox.setMaxWidth(800);
                messageBox.setStyle(
                                "-fx-background-color: white; -fx-background-radius: 15; -fx-border-color: #0057ff; -fx-border-radius: 15; -fx-border-width: 2;");

                Text footerTitle = new Text("Bringing expert care to your fingertips");
                footerTitle.setFont(Font.font("Arial", FontWeight.BOLD, 24));
                footerTitle.setFill(Color.web("#0047d4"));

                Text footerDesc = new Text("Connect with doctors, track health, and take control of your well-being.");
                footerDesc.setFont(Font.font("Arial", FontWeight.NORMAL, 16));
                footerDesc.setFill(Color.GRAY);
                footerDesc.setTextAlignment(TextAlignment.CENTER);

                messageBox.getChildren().addAll(footerTitle, footerDesc);

                VBox messageBox1 = new VBox(10);
                messageBox1.setAlignment(Pos.CENTER);
                messageBox1.setPadding(new Insets(50, 0, 30, 0));
                messageBox1.setMaxWidth(800);
                messageBox1.setStyle(
                                "-fx-background-color: white; -fx-background-radius: 15; -fx-border-color: #0057ff; -fx-border-radius: 15; -fx-border-width: 2;");

                Text footerTitle1 = new Text("Better health starts with better communication.");
                footerTitle1.setFont(Font.font("Arial", FontWeight.BOLD, 24));
                footerTitle1.setFill(Color.web("#0047d4"));

                Text footerDesc1 = new Text("Let’s walk the journey to wellness together.");
                footerDesc1.setFont(Font.font("Arial", FontWeight.NORMAL, 16));
                footerDesc1.setFill(Color.GRAY);
                footerDesc1.setTextAlignment(TextAlignment.CENTER);

                messageBox1.getChildren().addAll(footerTitle1, footerDesc1);

                root.getChildren().addAll(messageBox, messageBox1);

                // === Wrap everything in a ScrollPane ===
                ScrollPane scrollPane = new ScrollPane(root);
                scrollPane.setFitToWidth(true);
                scrollPane.setPadding(new Insets(0));
                scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent;");

                // === Final Scene Setup ===
                // Scene scene = new Scene(scrollPane, 1300, 830);
                // stage.setTitle("Healthcare Homepage");
                // stage.setScene(scene);
                // stage.show();

                return scrollPane;
        }

        private VBox createInfoCard(String imagePath, String title, String bodyText) {
                VBox card = new VBox(15);
                card.setAlignment(Pos.TOP_CENTER);
                card.setPadding(new Insets(20));
                card.setMaxWidth(300);
                card.setStyle(
                                "-fx-background-color: white;" +
                                                "-fx-background-radius: 15;" +
                                                "-fx-border-radius: 15;" +
                                                "-fx-border-color: #578bf1ff;" +
                                                "-fx-border-width: 2;" +
                                                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 4);");

                ImageView icon = new ImageView(new Image(imagePath));
                icon.setFitWidth(200);
                icon.setFitHeight(150);
                icon.setPreserveRatio(true);

                Text heading = new Text(title);
                heading.setFont(Font.font("Arial", FontWeight.BOLD, 18));
                heading.setFill(Color.web("#0047d4"));

                Text description = new Text(bodyText);
                description.setFont(Font.font("Arial", 14));
                description.setFill(Color.web("#333333"));
                description.setTextAlignment(TextAlignment.CENTER);
                description.setLineSpacing(5);

                card.getChildren().addAll(icon, heading, description);
                return card;
        }
}