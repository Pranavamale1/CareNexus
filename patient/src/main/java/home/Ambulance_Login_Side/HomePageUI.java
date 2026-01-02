package home.Ambulance_Login_Side;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.geometry.*;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import javafx.util.Duration;

public class HomePageUI {

        BorderPane borderPane;
        String userEmail;

        public BorderPane getUI(BorderPane borderPane,String userEmail) {
               
                this.borderPane = borderPane;
                this.userEmail = userEmail;
                
                BorderPane root = new BorderPane();
                root.setPadding(new Insets(40));
                root.setStyle("-fx-background-color: linear-gradient(to bottom, #f7fbff, #cfe8ff);");

                HBox mainContent = new HBox(50, createLeftSection(), createRightSection());
                mainContent.setPadding(new Insets(40));
                mainContent.setAlignment(Pos.CENTER_LEFT);

                StackPane topCard = new StackPane(mainContent);
                topCard.setPadding(new Insets(20));
                topCard.setAlignment(Pos.CENTER);
                topCard.setMaxHeight(250);
                topCard.setMaxWidth(1000);
                topCard.setStyle(
                                "-fx-background-color: white;" +
                                                "-fx-background-radius: 20;" +
                                                "-fx-border-radius: 20;" +
                                                "-fx-border-color: #0077cc;" + // 🔵 Border color
                                                "-fx-border-width: 2px;" + // 🔲 Border thickness
                                                "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 12, 0, 0, 6);");

                VBox mainLayout = new VBox(40, topCard, createAmbulanceInfoCards(), createImageCarousel());
                mainLayout.setAlignment(Pos.CENTER);
                mainLayout.setPadding(new Insets(20));

                ScrollPane scrollPane = new ScrollPane(mainLayout);
                scrollPane.setFitToWidth(true);
                scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent;");
                scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);

                root.setCenter(scrollPane);
                return root;
        }

        private VBox createLeftSection() {
                VBox leftBox = new VBox(20);
                leftBox.setAlignment(Pos.TOP_LEFT);

                Text heading1 = new Text("ONLINE");
                heading1.setFont(Font.font("Arial", FontWeight.BOLD, 28));
                heading1.setFill(Color.DARKBLUE);

                Text heading2 = new Text("AMBULANCE");
                heading2.setFont(Font.font("Arial", FontWeight.EXTRA_BOLD, 34));
                heading2.setFill(Color.DARKRED);

                Text paragraph = new Text(
                                "- Emergency? One click to care — your ambulance is ready.\n" +
                                                "- Emergency support at your fingertips — because timing saves lives.\n"
                                                +
                                                "- Your lifeline in traffic — Online Ambulance, 24/7 at your service.\n"
                                                +
                                                "- When every second counts, we're already on the way.");
                paragraph.setFont(Font.font("Arial", FontWeight.NORMAL, 14));
                paragraph.setWrappingWidth(350);
                paragraph.setFill(Color.DIMGRAY);

                Button learnMore = new Button("Get Started");
                learnMore.setStyle(
                                "-fx-background-color: navy; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 20;");
                learnMore.setPadding(new Insets(10, 20, 10, 20));
                learnMore.setOnAction(e -> {
                        AmbulanceRegistrationPage registerPage = new AmbulanceRegistrationPage();
                        ScrollPane sc = new ScrollPane(registerPage.getView(borderPane, userEmail));
                        sc.setFitToHeight(true);
                        sc.setFitToWidth(true);

                        sc.setStyle(
                                        "-fx-background-color: white; -fx-text-fill: #2F80ED; -fx-background-radius: 18; -fx-font-weight: bold; -fx-padding: 6 18;");

                        borderPane.setCenter(sc);
                });

                leftBox.getChildren().addAll(heading1, heading2, paragraph, learnMore);
                return leftBox;

        }

        private StackPane createRightSection() {
                StackPane rightPane = new StackPane();
                rightPane.setPrefWidth(500);
                rightPane.setPadding(new Insets(20));

                ImageView ambulanceView = new ImageView(
                                new Image("/Assets/AmbulanceHomePageUi/2.jpg", 450, 220, true, true));
                StackPane.setAlignment(ambulanceView, Pos.TOP_RIGHT);
                rightPane.getChildren().add(ambulanceView);
                return rightPane;
        }

        private FlowPane createAmbulanceInfoCards() {
                FlowPane flowPane = new FlowPane();
                flowPane.setHgap(40); // horizontal gap between cards
                flowPane.setVgap(30); // vertical gap between rows
                flowPane.setAlignment(Pos.CENTER);
                flowPane.setPadding(new Insets(10));

                // Create 3 cards
                VBox card1 = createInfoCard("🚑 Ambulance",
                                "- Transport patients in emergency situations",
                                "- Provide on-site medical aid",
                                "- Transfer between hospitals",
                                "- Support disaster and accident response");

                VBox card2 = createInfoCard("📌 Importance of Ambulance",
                                "- Saves critical time during emergencies",
                                "- Ensures safe and fast transport",
                                "- Provides pre-hospital care on the move",
                                "- Acts as a mobile ICU when needed");

                VBox card3 = createInfoCard("✅ Ambulance Services",
                                "- 24/7 availability",
                                "- Trained medical professionals onboard",
                                "- GPS-enabled real-time tracking",
                                "- Equipped with advanced life support systems");

                flowPane.getChildren().addAll(card1, card2, card3);
                return flowPane;
        }

        private VBox createInfoCard(String title, String... points) {
                VBox card = new VBox(10);
                card.setPadding(new Insets(20));
                card.setMaxWidth(500);
                card.setStyle(
                                "-fx-background-color: #39c0f0ff;" +
                                                "-fx-background-radius: 15;" +
                                                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 6, 0, 0, 3);");

                Label heading = new Label(title);
                heading.setFont(Font.font("Arial", FontWeight.BOLD, 16));
                heading.setTextFill(Color.BLACK);
                card.getChildren().add(heading);

                for (String point : points) {
                        Label lbl = new Label(point);
                        lbl.setFont(Font.font("Arial", FontWeight.NORMAL, 13));
                        lbl.setTextFill(Color.BLACK);
                        card.getChildren().add(lbl);
                }

                return card;
        }

        // 👇 NEW: Horizontal Image Carousel
        private VBox createImageCarousel() {
                HBox imageBox = new HBox(30);
                imageBox.setPadding(new Insets(20));
                imageBox.setAlignment(Pos.CENTER_LEFT);

                // Load 3 images (update paths if needed)
                ImageView img1 = new ImageView(new Image("/Assets/AmbulanceHomePageUi/8.jpg", 300, 200, true, true));
                ImageView img2 = new ImageView(new Image("/Assets/AmbulanceHomePageUi/5.jpg", 300, 200, true, true));
                ImageView img3 = new ImageView(new Image("/Assets/AmbulanceHomePageUi/10.jpg", 300, 200, true, true));
                ImageView img4 = new ImageView(new Image("/Assets/AmbulanceHomePageUi/11.jpg", 300, 200, true, true));
                ImageView img5 = new ImageView(new Image("/Assets/AmbulanceHomePageUi/8.jpg", 300, 200, true, true));
                ImageView img6 = new ImageView(new Image("/Assets/AmbulanceHomePageUi/5.jpg", 300, 200, true, true));
                ImageView img7 = new ImageView(new Image("/Assets/AmbulanceHomePageUi/10.jpg", 300, 200, true, true));
                ImageView img8 = new ImageView(new Image("/Assets/AmbulanceHomePageUi/11.jpg", 300, 200, true, true));

                imageBox.getChildren().addAll(img1, img2, img3, img4, img5, img6, img7, img8);

                ScrollPane scrollPane = new ScrollPane(imageBox);
                scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
                scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
                scrollPane.setStyle("-fx-background-color: transparent;");
                scrollPane.setPrefViewportHeight(220);
                scrollPane.setPrefViewportWidth(800);
                scrollPane.setFitToHeight(true);

                // Auto-scroll Timeline
                Timeline timeline = new Timeline(
                                new KeyFrame(Duration.seconds(0), e -> scrollPane.setHvalue(0)),
                                new KeyFrame(Duration.seconds(2), e -> scrollPane.setHvalue(0.5)),
                                new KeyFrame(Duration.seconds(4), e -> scrollPane.setHvalue(1)));
                timeline.setCycleCount(Timeline.INDEFINITE);
                timeline.play();

                Label titleLabel = new Label("Ambulance Awareness");
                titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));
                titleLabel.setTextFill(Color.BLACK);

                VBox wrapper = new VBox(10, titleLabel, scrollPane);
                wrapper.setAlignment(Pos.CENTER);
                wrapper.setPadding(new Insets(10));

                return wrapper;
        }

}