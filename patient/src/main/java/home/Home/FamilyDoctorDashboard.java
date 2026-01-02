package home.Home;

import home.dao.FirebasePatient;
import javafx.geometry.*;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.*;
import javafx.stage.Screen;

public class FamilyDoctorDashboard {

        private HBox cardOnly;
        public String currentFamilyDoctor;

        public ScrollPane getView() {
                
                FirebasePatient fp = new FirebasePatient();

                Label heading = new Label("My Family Doctor");
                heading.setFont(Font.font("Segoe UI", FontWeight.BOLD, 32));
                heading.setTextFill(Color.DARKBLUE);

                cardOnly = createMainDoctorCard(
                                "Dr. Nayan Kumar",
                                "Pune, Maharashtra",
                                "\u2B50 4.8 (150 reviews)",
                                "/Assets/FamilyDoctorImages/Doctor2.png",
                                "12 years");

                Region spacer = new Region();
                HBox.setHgrow(spacer, Priority.ALWAYS);

                HBox doctorRow = new HBox(15, cardOnly, spacer);
                doctorRow.setAlignment(Pos.CENTER_LEFT);
                doctorRow.setPadding(new Insets(10, 0, 10, 20));

                VBox familySection = new VBox(10, heading, doctorRow);
                familySection.setPadding(new Insets(15, 30, 15, 30));
                familySection.setStyle("-fx-background-color: #e3f2fd; -fx-background-radius: 10;");

                Label recentHeading = new Label("Add Family Doctor");
                recentHeading.setFont(Font.font("Segoe UI", FontWeight.BOLD, 24));
                recentHeading.setTextFill(Color.DARKSLATEGRAY);

                FlowPane recentCards = new FlowPane(40, 30);
                recentCards.setPrefWrapLength(Screen.getPrimary().getVisualBounds().getWidth() - 100);
                recentCards.setAlignment(Pos.TOP_CENTER);
                recentCards.setPadding(new Insets(20));
                recentCards.getChildren().addAll(
                                createRecentDoctorCard("Dr. Neha Sharma", "Pune", "\u2B50 4.6 (98)",
                                                "/Assets/FamilyDoctorImages/Doctor1.png",
                                                "9 years"),
                                createRecentDoctorCard("Dr. Amit Verma", "Katraj", "\u2B50 4.7 (123)",
                                                "/Assets/FamilyDoctorImages/Doctor4.png",
                                                "11 years"),
                                createRecentDoctorCard("Dr. Kavita Rao", "Pimpri-chinchwad", "\u2B50 4.5 (77)",
                                                "/Assets/FamilyDoctorImages/doctor5.png", "7 years"),
                                createRecentDoctorCard("Dr. Reshma Mehta", "Manapa", "\u2B50 4.9 (105)",
                                                "/Assets/FamilyDoctorImages/Doctor6.png",
                                                "10 years"),
                                createRecentDoctorCard("Dr. Sneha Patil", "Akurdi", "\u2B50 4.4 (64)",
                                                "/Assets/FamilyDoctorImages/Doctor7.png",
                                                "6 years"),
                                createRecentDoctorCard("Dr. Mohan Das", "kondhwa", "\u2B50 4.8 (99)",
                                                "/Assets/FamilyDoctorImages/Doctor8.png",
                                                "15 years"),
                                createRecentDoctorCard("Dr. Neha Sharma", "hadapsar", "\u2B50 4.6 (98)",
                                                "/Assets/FamilyDoctorImages/Doctor10.png",
                                                "9 years"),
                                createRecentDoctorCard("Dr. Amita Verma", "Balewadi", "\u2B50 4.7 (123)",
                                                "/Assets/FamilyDoctorImages/Doctor13.png",
                                                "13 years"),
                                createRecentDoctorCard("Dr. Amit Rao", "Baner", "\u2B50 4.5 (77)",
                                                "/Assets/FamilyDoctorImages/Doctor12.png",
                                                "8 years"));

                VBox recentSection = new VBox(10, recentHeading, recentCards);
                recentSection.setPadding(new Insets(15));
                recentSection.setStyle("-fx-background-color: #fce4ec; -fx-background-radius: 10;");

                VBox contentBox = new VBox(20, familySection, recentSection);
                contentBox.setPadding(new Insets(20, 20, 20, 40));
                contentBox.setStyle("-fx-background-color: #f4f6f8;");

                ScrollPane scrollPane = new ScrollPane(contentBox);
                scrollPane.setFitToWidth(true);
                // scrollPane.setFitToHeight(true);

                return scrollPane;
        }

        private void updateMainDoctorCard(String name, String location, String reviews, String imagePath,
                        String experience) {
                HBox newCard = createMainDoctorCard(name, location, reviews, imagePath, experience);
                int index = ((HBox) cardOnly.getParent()).getChildren().indexOf(cardOnly);
                ((HBox) cardOnly.getParent()).getChildren().set(index, newCard);
                cardOnly = newCard;
                currentFamilyDoctor = name;
        }

        private HBox createMainDoctorCard(String name, String location, String reviews, String imagePath,
                        String experience) {
                Image imgLoaded = new Image(getClass().getResourceAsStream(imagePath), 100, 100, true, true);
                ImageView img = new ImageView(imgLoaded);
                img.setFitWidth(100);
                img.setFitHeight(100);

                Circle clip = new Circle(50, 50, 50);
                img.setClip(clip);

                StackPane imageHolder = new StackPane(img);
                imageHolder.setPrefSize(100, 100);
                imageHolder.setStyle(
                                "-fx-border-color: #2196f3; -fx-border-width: 2px; -fx-border-radius: 50; -fx-background-radius: 50;");

                Label nameLabel = new Label(name);
                nameLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));

                Label locationLabel = new Label(location);
                locationLabel.setTextFill(Color.DARKGRAY);

                Label reviewsLabel = new Label(reviews);
                reviewsLabel.setTextFill(Color.DARKBLUE);

                Label degreeLabel = new Label("\uD83C\uDF93 MBBS, MD");
                degreeLabel.setTextFill(Color.DIMGRAY);

                Label experienceLabel = new Label("\u23F3 " + experience + " experience");
                experienceLabel.setTextFill(Color.DIMGRAY);

                VBox info = new VBox(4, nameLabel, degreeLabel, locationLabel, reviewsLabel, experienceLabel);
                info.setAlignment(Pos.CENTER_LEFT);

                Button chat = new Button("\uD83D\uDCAC Chat");
                Button call = new Button("\uD83D\uDCDE Call");

                styleButton(chat, "#e3f2fd", "#1565c0");
                styleButton(call, "#e8f5e9", "#2e7d32");

                HBox btnBox = new HBox(10, chat, call);
                btnBox.setAlignment(Pos.CENTER_LEFT);

                Region spacer = new Region();
                HBox.setHgrow(spacer, Priority.ALWAYS);

                HBox box = new HBox(20, imageHolder, info, spacer, btnBox);
                box.setAlignment(Pos.CENTER_LEFT);
                box.setPadding(new Insets(15));
                box.setStyle(
                                "-fx-background-color: white; -fx-border-color: #ccc; -fx-border-radius: 10; -fx-background-radius: 10;");
               
               
                System.out.println(currentFamilyDoctor);
                return box;
        }

        private VBox createRecentDoctorCard(String name, String location, String reviews, String imagePath,
                        String experience) {
                Image image = new Image(getClass().getResourceAsStream(imagePath), 100, 100, true, true);
                ImageView imageView = new ImageView(image);
                imageView.setFitWidth(100);
                imageView.setFitHeight(100);

                Circle clip = new Circle(50, 50, 50);
                imageView.setClip(clip);

                Label nameLabel = new Label(name);
                nameLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));

                Label degreeLabel = new Label("\uD83C\uDF93 MBBS, MD");
                degreeLabel.setTextFill(Color.GRAY);

                Label locLabel = new Label(location);
                Label reviewsLabel = new Label(reviews);
                Label experienceLabel = new Label("\u23F3 " + experience + " experience");

                VBox info = new VBox(3, nameLabel, degreeLabel, locLabel, reviewsLabel, experienceLabel);
                info.setAlignment(Pos.CENTER);

                Button chat = new Button("\uD83D\uDCAC Chat");
                Button call = new Button("\uD83D\uDCDE Call");
                Button add = new Button("\u2795 Add");

                styleButton(chat, "#e3f2fd", "#1565c0");
                styleButton(call, "#e8f5e9", "#2e7d32");
                styleButton(add, "#fce4ec", "#ad1457");

                add.setOnAction(e -> updateMainDoctorCard(name, location, reviews, imagePath, experience));

                HBox btns = new HBox(10, chat, call, add);
                btns.setAlignment(Pos.CENTER);

                VBox card = new VBox(15, imageView, info, btns);
                card.setPadding(new Insets(15));
                card.setPrefWidth(380);
                card.setAlignment(Pos.TOP_CENTER);
                card.setStyle(
                                "-fx-background-color: white; -fx-border-color: #ccc; -fx-border-radius: 10; -fx-background-radius: 10;");
                return card;
        }

        private void styleButton(Button btn, String bg, String border) {
                btn.setStyle("-fx-background-color: " + bg + ";" +
                                "-fx-border-color: " + border + ";" +
                                "-fx-border-radius: 5;" +
                                "-fx-background-radius: 5;" +
                                "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 4, 0, 2, 2);");
                btn.setCursor(javafx.scene.Cursor.HAND);

                String hover = switch (border) {
                        case "#1565c0" -> "#0d47a1";
                        case "#2e7d32" -> "#1b5e20";
                        case "#ad1457" -> "#880e4f";
                        default -> border;
                };

                btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color: " + hover + ";" +
                                "-fx-border-color: " + border + ";" +
                                "-fx-border-radius: 5;" +
                                "-fx-background-radius: 5;" +
                                "-fx-text-fill: white;" +
                                "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.4), 6, 0, 3, 3);"));

                btn.setOnMouseExited(e -> btn.setStyle("-fx-background-color: " + bg + ";" +
                                "-fx-border-color: " + border + ";" +
                                "-fx-border-radius: 5;" +
                                "-fx-background-radius: 5;" +
                                "-fx-text-fill: black;" +
                                "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 4, 0, 2, 2);"));
        }
}