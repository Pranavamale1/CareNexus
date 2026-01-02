package home.Home;

import javafx.geometry.*;
import javafx.scene.Parent;
//import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.net.URL;
import java.util.List;

public class MainView {
        BorderPane borderPane;
        String userEmail;
        public Parent getView(BorderPane borderPane,String userEmail) {

                this.borderPane = borderPane;
                this.userEmail = userEmail;

                System.out.println("in categories->doctor card");

                Button backButton = new Button("Back");
                backButton.setStyle("-fx-background-color: #2196F3;" + "-fx-text-fill: white;");
                backButton.setOnAction(e -> {

                        DoctorCategoriesView view = new DoctorCategoriesView();
                        ScrollPane sc = new ScrollPane(view.getView(borderPane,userEmail));
                        sc.setFitToHeight(true);
                        sc.setFitToWidth(true);
                        sc.setStyle("-fx-background-color: transparent;");
                        borderPane.setCenter(sc);
                });

                HBox h1 = new HBox(backButton);

              

                StackPane rootPane = new StackPane();
                BorderPane mainLayout = new BorderPane();

                // ===== Search Filters =====
                HBox filters = new HBox(15);
                filters.setPadding(new Insets(20, 20, 10, 260));
                filters.setAlignment(Pos.CENTER_LEFT);

                Label nameLabel = new Label("Doctor Name");
                nameLabel.setFont(Font.font("Arial", 15));
                nameLabel.setStyle("-fx-font-weight: bold;");

                TextField nameSearch = new TextField();
                nameSearch.setPromptText("Search By Doctor’s Name");
                nameSearch.setFont(Font.font("Arial", 14));
                nameSearch.setStyle("-fx-font-weight: bold;");
                nameSearch.setPrefWidth(220);
                nameSearch.setPrefHeight(40);

                Label deptLabel = new Label("Department");
                deptLabel.setFont(Font.font("Arial", 15));
                deptLabel.setStyle("-fx-font-weight: bold;");

                TextField deptSearch = new TextField();
                deptSearch.setPromptText("Search By Department");
                deptSearch.setFont(Font.font("Arial", 14));
                deptSearch.setStyle("-fx-font-weight: bold;");
                deptSearch.setPrefWidth(220);
                deptSearch.setPrefHeight(40);

                Button searchBtn = new Button("Search");
                searchBtn.setFont(Font.font(14));
                searchBtn.setPrefWidth(110);
                searchBtn.setPrefHeight(40);
                searchBtn.setStyle("-fx-background-color: #4e73df; -fx-text-fill: white; -fx-font-weight: bold;");

                filters.getChildren().addAll(nameLabel, nameSearch, deptLabel, deptSearch, searchBtn);

                // ===== Grid of Doctor Cards =====
                GridPane cardGrid = new GridPane();
                cardGrid.setPadding(new Insets(10));
                cardGrid.setHgap(20);
                cardGrid.setVgap(20);
                cardGrid.setAlignment(Pos.CENTER);

                List<Doctor> doctors = List.of(
                                new Doctor("Dr. Keith Coleman", "Multi-Specialist", "8 Years Experience", "9 AM - 1 PM",
                                                "4.8",
                                                "/Assets/DoctorCards/img1.png"),
                                new Doctor("Dr. Smith White", "Multi-Specialist", "6 Years Experience", "11 AM - 4 PM",
                                                "4.6",
                                                "/Assets/DoctorCards/img2.jpg"),
                                new Doctor("Dr. Gilbert Sandoval", "Multi-Specialist", "12 Years Experience",
                                                "2 PM - 6 PM", "4.9",
                                                "/Assets/DoctorCards/img3.jpg"),
                                new Doctor("Dr. Bernardo James", "Multi-Specialist", "9 Years Experience",
                                                "10 AM - 1 PM", "4.7",
                                                "/Assets/DoctorCards/img4.jpg"),
                                new Doctor("Dr. Ronald Sullivam", "Multi-Specialist", "5 Years Experience",
                                                "3 PM - 7 PM", "4.7",
                                                "/Assets/DoctorCards/img5.jpg"),
                                new Doctor("Dr. Taylor Melon", "Multi-Specialist", "7 Years Experience", "8 AM - 11 AM",
                                                "4.9",
                                                "/Assets/DoctorCards/img6.jpg"),
                                new Doctor("Dr. Georgr Bailey", "Multi-Specialist", "9 Years Experience", "1 PM - 4 PM",
                                                "4.8",
                                                "/Assets/DoctorCards/img7.jpg"),
                                new Doctor("Dr. Andria Lalema", "Multi-Specialist", "9 Years Experience",
                                                "10 AM - 2 PM", "4.7",
                                                "/Assets/DoctorCards/img8.jpg"),
                                new Doctor("Dr. Bshton Cozei", "Multi-Specialist", "11 Years Experience",
                                                "12 PM - 5 PM", "4.4",
                                                "/Assets/DoctorCards/img9.jpg"));

                int col = 0;
                int row = 0;
                for (Doctor doc : doctors) {
                        VBox card = new VBox(10);
                        card.setAlignment(Pos.CENTER);
                        card.setPrefWidth(250);
                        card.setStyle(
                                        "-fx-background-color: white; -fx-border-color: #e0e0e0; -fx-padding: 10; -fx-background-radius: 10; -fx-border-radius: 10;");

                        Image image;
                        URL imageUrl = getClass().getResource(doc.imagePath());
                        if (imageUrl != null) {
                                image = new Image(imageUrl.toExternalForm());
                        } else {
                                image = new Image("https://via.placeholder.com/250x160.png?text=No+Image", 250, 160,
                                                false, true);
                        }

                        ImageView imageView = new ImageView(image);
                        imageView.setFitWidth(250);
                        imageView.setFitHeight(160);

                        StackPane imagePane = new StackPane(imageView);

                        Label name = new Label(doc.name());
                        name.setFont(Font.font("Arial", 15));
                        name.setStyle("-fx-font-weight: bold;");

                        Label dept = new Label(doc.department());
                        dept.setFont(Font.font("Arial", 13));
                        dept.setStyle("-fx-font-weight: bold; -fx-text-fill: #555;");

                        Label exp = new Label(doc.experience());
                        exp.setFont(Font.font("Arial", 12));
                        exp.setStyle("-fx-text-fill: #777;");

                        Label rating = new Label("★ " + doc.rating());
                        rating.setFont(Font.font("Arial", 12));
                        rating.setStyle("-fx-background-color: #e0e0ff; -fx-padding: 2 5; -fx-background-radius: 6;");

                        Label time = new Label("Time: " + doc.availableTime());
                        time.setFont(Font.font("Arial", 12));
                        time.setStyle("-fx-text-fill: #444;");

                        Button bookBtn = new Button("Book Appointment");
                        bookBtn.setFont(Font.font(13));
                        bookBtn.setStyle("-fx-background-color: #4e73df; -fx-text-fill: white;");
                        bookBtn.setOnMouseEntered(
                                        e -> bookBtn.setStyle(
                                                        "-fx-background-color: #2e59d9; -fx-text-fill: white; -fx-cursor: hand;"));
                        bookBtn.setOnMouseExited(
                                        e -> bookBtn.setStyle("-fx-background-color: #4e73df; -fx-text-fill: white;"));
                        bookBtn.setPrefWidth(200);

                        // Button bookBtn = new Button("Book Appointment");
                        bookBtn.setOnAction(e -> {
                                // new BookAppointmentForm().showForm(((Stage) bookBtn.getScene().getWindow()));

                                BookAppointmentForm book = new BookAppointmentForm();
                                borderPane.setCenter(book.showForm(borderPane,userEmail));

                        });

                        card.getChildren().addAll(imagePane, name, dept, exp, time, rating, bookBtn);
                        cardGrid.add(card, col++, row);
                        if (col == 3) {
                                col = 0;
                                row++;
                        }
                }

                VBox centerContent = new VBox(20, h1, filters, cardGrid);
                centerContent.setPadding(new Insets(10));
                centerContent.setAlignment(Pos.TOP_CENTER);

                ScrollPane scrollPane = new ScrollPane(centerContent);
                scrollPane.setFitToWidth(true);
                mainLayout.setCenter(scrollPane);

                rootPane.getChildren().add(mainLayout);
                return rootPane;
        }

        public record Doctor(String name, String department, String experience, String availableTime,
                        String rating, String imagePath) {
        }
}