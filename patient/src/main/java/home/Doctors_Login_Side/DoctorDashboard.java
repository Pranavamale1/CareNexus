package home.Doctors_Login_Side;

import java.util.Map;

import javafx.geometry.*;
import javafx.scene.Parent;
import javafx.scene.chart.*;
import javafx.scene.control.*;
import javafx.scene.image.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.*;

public class DoctorDashboard {

        Map<String, String> myMap;

        public Parent getView(Map<String, String> myMap) {

                this.myMap = myMap;

                VBox root = new VBox(30);
                root.setPadding(new Insets(20));
                root.setStyle("-fx-background-color: #f9f9ff;");

                // === Main Doctor Card ===
                HBox profileSection = new HBox(20);
                profileSection.setPadding(new Insets(20));
                profileSection.setAlignment(Pos.CENTER_LEFT);
                profileSection.setPrefHeight(220);
                profileSection.setStyle(
                                "-fx-background-color: white;" +
                                                "-fx-background-radius: 15;" +
                                                "-fx-border-color: #dcdcff;" +
                                                "-fx-border-width: 1;" +
                                                "-fx-effect: dropshadow(two-pass-box, rgba(0,0,0,0.05), 10, 0, 0, 4);");

                // === Doctor Image with Blue Border & Rounded Corners ===
                ImageView doctorImage = new ImageView(new Image("/Assets/DoctorCards/img2.jpg"));
                doctorImage.setFitWidth(250);
                doctorImage.setFitHeight(180);

                Rectangle clip = new Rectangle(250, 180);
                clip.setArcWidth(20);
                clip.setArcHeight(20);
                doctorImage.setClip(clip);

                Rectangle border = new Rectangle(250, 180);
                border.setArcWidth(20);
                border.setArcHeight(20);
                border.setFill(null);
                border.setStroke(Color.web("#4a4aff"));
                border.setStrokeWidth(3);

                StackPane imageWrapper = new StackPane();
                imageWrapper.getChildren().addAll(border, doctorImage);
                imageWrapper.setPadding(new Insets(0, 20, 0, 0)); // right margin

                // === Doctor Info (Left Aligned) ===
                VBox doctorInfo = new VBox(6);
                doctorInfo.setAlignment(Pos.TOP_LEFT);

                Label available = new Label("Available");
                available.setStyle(
                                "-fx-background-color: #d6d8ff; -fx-text-fill: #4255ff; -fx-padding: 4 10; -fx-background-radius: 10;");
                Label greeting = new Label("Good Morning,");
                greeting.setFont(Font.font("Arial", FontWeight.NORMAL, 14));
                Label name = new Label(myMap.get("name"));
                name.setFont(Font.font("Arial", FontWeight.BOLD, 20));
                Label title = new Label(myMap.get("qualification"));
                Label lang = new Label("Speaks: English, and French");

                HBox stars = new HBox(3);
                for (int i = 0; i < 5; i++) {
                        Label star = new Label("★");
                        star.setStyle("-fx-text-fill: #ffb234;");
                        stars.getChildren().add(star);
                }
                Label reviews = new Label("3860");
                reviews.setFont(Font.font("Arial", FontWeight.BOLD, 14));
                stars.getChildren().add(reviews);

                doctorInfo.getChildren().addAll(available, greeting, name, title, lang, stars);

                // === Right Side Stat Cards ===
                HBox statsBox = new HBox(20);
                statsBox.setAlignment(Pos.CENTER);
                statsBox.getChildren().addAll(
                                createStatCard("680", "Total Patients", "20% Higher than last week.",
                                                "/Assets/DoctorDashboard/icon1.png"),
                                createStatCard("30", "Surgeries", "30% Higher than last week.",
                                                "/Assets/DoctorDashboard/icon2.png"),
                                createStatCard("$980", "Earnings", "60% Higher than last week.",
                                                "/Assets/DoctorDashboard/icon3.png"));

                Region spacer = new Region();
                HBox.setHgrow(spacer, Priority.ALWAYS);

                profileSection.getChildren().addAll(imageWrapper, doctorInfo, spacer, statsBox);

                // === Appointments Chart ===
                VBox chartSection = new VBox(10);
                chartSection.setStyle(
                                "-fx-background-color: white;" +
                                                "-fx-padding: 20;" +
                                                "-fx-background-radius: 15;" +
                                                "-fx-border-color: #05050fff;" +
                                                "-fx-border-width: 1.5;" +
                                                "-fx-effect: dropshadow(two-pass-box, rgba(0,0,0,0.08), 10, 0, 0, 4);");

                chartSection.setPrefHeight(300);

                Label chartTitle = new Label("Appointments");
                chartTitle.setFont(Font.font("Arial", FontWeight.BOLD, 16));
                Label chartNote = new Label("21% higher than last year.");
                chartNote.setStyle(
                                "-fx-background-color: #eef0ff; -fx-padding: 4 10; -fx-background-radius: 8; -fx-text-fill: #4255ff;");

                CategoryAxis xAxis = new CategoryAxis();
                xAxis.setCategories(javafx.collections.FXCollections.observableArrayList(
                                "Jan", "Feb", "Mar", "Apr", "May", "Jun",
                                "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"));
                NumberAxis yAxis = new NumberAxis();

                BarChart<String, Number> barChart = new BarChart<>(xAxis, yAxis);
                barChart.setLegendVisible(false);
                barChart.setAnimated(false);
                barChart.setCategoryGap(15);
                barChart.setBarGap(15);
                barChart.setStyle("-fx-bar-fill: WHITE");
                barChart.setVerticalGridLinesVisible(false);
                barChart.setHorizontalGridLinesVisible(false);

                XYChart.Series<String, Number> series = new XYChart.Series<>();
                int[] appointments = { 50, 70, 65, 45, 50, 30, 45, 35, 60, 40, 30, 55 };
                String[] months = { "Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov",
                                "Dec" };
                for (int i = 0; i < 12; i++) {
                        series.getData().add(new XYChart.Data<>(months[i], appointments[i]));
                }
                barChart.getData().add(series);
                barChart.setPrefHeight(200);

                HBox chartHeader = new HBox(10, chartTitle, chartNote);
                chartHeader.setAlignment(Pos.CENTER_LEFT);

                chartSection.getChildren().addAll(chartHeader, barChart);

                // === Final Layout ===
                root.getChildren().addAll(
                                profileSection,
                                chartSection,
                                createPatientLineChartSection(),
                                createReviewAndIncomeSection());

                ScrollPane scrollPane = new ScrollPane(root);
                scrollPane.setFitToWidth(true);
                scrollPane.setStyle("-fx-background-color:transparent;");

                return scrollPane;
        }

        private VBox createStatCard(String value, String title, String subtitle, String iconPath) {
                VBox card = new VBox(10);
                card.setAlignment(Pos.CENTER);
                card.setPadding(new Insets(20));
                card.setPrefSize(180, 180);
                card.setStyle(
                                "-fx-background-color: white;" +
                                                "-fx-background-radius: 20;" +
                                                "-fx-border-color: #dcdcff;" +
                                                "-fx-border-width: 1;" +
                                                "-fx-border-radius: 20;" +
                                                "-fx-effect: dropshadow(two-pass-box, rgba(0,0,0,0.05), 6, 0, 0, 2);");

                // Circular Icon
                ImageView icon = new ImageView(new Image(iconPath));
                icon.setFitWidth(30);
                icon.setFitHeight(30);
                Circle iconCircle = new Circle(25, Color.TRANSPARENT);
                iconCircle.setStroke(Color.web("#4a4aff"));
                iconCircle.setStrokeWidth(1.5);

                StackPane iconWrapper = new StackPane(iconCircle, icon);
                iconWrapper.setPrefSize(50, 50);

                Label val = new Label(value);
                val.setFont(Font.font("Arial", FontWeight.BOLD, 24));
                val.setTextFill(Color.web("#4a4aff"));

                Label ttl = new Label(title);
                ttl.setFont(Font.font("Arial", FontWeight.BOLD, 14));
                ttl.setTextFill(Color.web("#222"));

                Label sub = new Label(subtitle);
                sub.setFont(Font.font("Arial", 12));
                sub.setTextFill(Color.web("#4a4aff"));
                sub.setWrapText(true);
                sub.setTextAlignment(TextAlignment.CENTER);

                card.getChildren().addAll(iconWrapper, val, ttl, sub);
                return card;
        }

        private VBox createPatientLineChartSection() {
                VBox chartSection = new VBox(10);
                chartSection.setStyle(
                                "-fx-background-color: #e0e0f7ff;" +
                                                "-fx-background-radius: 15;" +
                                                "-fx-border-color: #05050fff;" +
                                                "-fx-border-width: 1.5;" +
                                                "-fx-padding: 20;" +
                                                "-fx-effect: dropshadow(two-pass-box, rgba(0,0,0,0.08), 10, 0, 0, 4);");

                chartSection.setPrefHeight(320);

                Label chartTitle = new Label("Patients");
                chartTitle.setFont(Font.font("Arial", FontWeight.BOLD, 16));

                Label chartNote = new Label("20% higher than last year.");
                chartNote.setStyle(
                                "-fx-background-color: #eef0ff; -fx-padding: 4 10; -fx-background-radius: 8; -fx-text-fill: #4255ff;");

                HBox chartHeader = new HBox(10, chartTitle, chartNote);
                chartHeader.setAlignment(Pos.CENTER_LEFT);

                // Chart Setup
                CategoryAxis xAxis = new CategoryAxis();
                xAxis.setCategories(javafx.collections.FXCollections.observableArrayList(
                                "Jan", "Feb", "Mar", "Apr", "May", "Jun",
                                "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"));
                NumberAxis yAxis = new NumberAxis();

                LineChart<String, Number> lineChart = new LineChart<>(xAxis, yAxis);
                lineChart.setLegendVisible(true);
                lineChart.setCreateSymbols(false);
                lineChart.setAnimated(false);
                lineChart.setVerticalGridLinesVisible(false);
                lineChart.setHorizontalGridLinesVisible(false);
                lineChart.setPrefHeight(220);
                lineChart.setStyle(
                                "-fx-background-color: transparent;" +
                                                "CHART_COLOR_1: #08d7eeff; " + // New Patients - light blue
                                                "CHART_COLOR_2: #89b2f6;" // Return Patients - slightly darker light
                                                                          // blue
                );

                // Series 1: New Patients
                XYChart.Series<String, Number> newPatients = new XYChart.Series<>();
                newPatients.setName("New Patients");
                int[] newPts = { 10, 30, 25, 40, 30, 35, 45, 40, 50, 55, 60, 70 };
                for (int i = 0; i < 12; i++) {
                        newPatients.getData().add(new XYChart.Data<>(xAxis.getCategories().get(i), newPts[i]));
                }

                // Series 2: Return Patients
                XYChart.Series<String, Number> returnPatients = new XYChart.Series<>();
                returnPatients.setName("Return Patients");
                int[] returnPts = { 8, 20, 18, 28, 24, 27, 35, 32, 42, 48, 53, 62 };
                for (int i = 0; i < 12; i++) {
                        returnPatients.getData().add(new XYChart.Data<>(xAxis.getCategories().get(i), returnPts[i]));
                }

                lineChart.getData().addAll(newPatients, returnPatients);

                chartSection.getChildren().addAll(chartHeader, lineChart);
                return chartSection;
        }

        private HBox createReviewAndIncomeSection() {
                HBox container = new HBox(20);
                container.setAlignment(Pos.TOP_CENTER);
                container.setPadding(new Insets(10));

                // === Patient Reviews Card (Left 50%) ===
                VBox reviewsCard = new VBox(15);
                reviewsCard.setPadding(new Insets(20));
                reviewsCard.setStyle(
                                "-fx-background-color: #f6f6f7ff;" +
                                                "-fx-background-radius: 15;" +
                                                "-fx-border-color: #0a0ae9ff;" +
                                                "-fx-border-width: 1.5;" +
                                                "-fx-effect: dropshadow(two-pass-box, rgba(0,0,0,0.08), 10, 0, 0, 4);");

                reviewsCard.setMaxWidth(Double.MAX_VALUE);
                HBox.setHgrow(reviewsCard, Priority.ALWAYS);

                Label reviewTitle = new Label("Patient Reviews");
                reviewTitle.setFont(Font.font("Arial", FontWeight.BOLD, 16));

                VBox reviewList = new VBox(20);
                reviewList.setPadding(new Insets(10));

                // Sample reviews
                reviewList.getChildren().addAll(
                                createReview("/Assets/DoctorDashboard/patient1.png", "Wendi Combs",
                                                "I had a very good experience here. I got a best psychiatrist and a therapist. They analysed my case very deeply and there medicines helped me a lot."),
                                createReview("/Assets/DoctorDashboard/patient2.png", "Nick Morrow",
                                                "Dr.Rachell listens to you very patiently & gives you sufficient time to say your problems. She diagnosed in no time & i was able to recover quickly, not just diagnosing correctly, she helped me in changing my lifestyle habits."),
                                createReview("/Assets/DoctorDashboard/patient3.png", "Alice Moore",
                                                "Highly recommend! The staff was friendly and the doctor very experienced."),
                                createReview("/Assets/DoctorDashboard/patient4.png", "James Avery",
                                                "Everything was professional and the consultation was helpful."),
                                createReview("/Assets/DoctorDashboard/patient5.png", "Wendi Combs",
                                                "I had a very good experience here. I got a best psychiatrist and a therapist. They analysed my case very deeply and there medicines helped me a lot."),
                                createReview("/Assets/DoctorDashboard/patient6.png", "Nick Morrow",
                                                "Dr.Rachell listens to you very patiently & gives you sufficient time to say your problems. She diagnosed in no time & i was able to recover quickly, not just diagnosing correctly, she helped me in changing my lifestyle habits."),
                                createReview("/Assets/DoctorDashboard/patient1.png", "Alice Moore",
                                                "Highly recommend! The staff was friendly and the doctor very experienced."),
                                createReview("/Assets/DoctorDashboard/patient2.png", "James Avery",
                                                "Everything was professional and the consultation was helpful.")

                );

                ScrollPane scrollPane = new ScrollPane(reviewList);
                scrollPane.setFitToWidth(true);
                scrollPane.setStyle("-fx-background-color: #ececeeff;");

                scrollPane.setPrefHeight(250);
                scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);

                reviewsCard.getChildren().addAll(reviewTitle, scrollPane);

                // === Income Chart Card (Right 50%) ===
                VBox incomeCard = new VBox(10);
                incomeCard.setPadding(new Insets(20));
                incomeCard.setStyle(
                                "-fx-background-color: #e8e8f4ff;;" +
                                                "-fx-background-radius: 15;" +
                                                "-fx-border-color: #1212e7ff;" +
                                                "-fx-border-width: 1.5;" +
                                                "-fx-effect: dropshadow(two-pass-box, rgba(0,0,0,0.08), 10, 0, 0, 4);");

                incomeCard.setMaxWidth(Double.MAX_VALUE);
                HBox.setHgrow(incomeCard, Priority.ALWAYS);

                Label incomeTitle = new Label("Income");
                incomeTitle.setFont(Font.font("Arial", FontWeight.BOLD, 16));

                CategoryAxis xAxis = new CategoryAxis();
                xAxis.setCategories(javafx.collections.FXCollections.observableArrayList(
                                "Jan", "Feb", "Mar", "Apr", "May", "Jun",
                                "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"));
                NumberAxis yAxis = new NumberAxis();

                BarChart<String, Number> barChart = new BarChart<>(xAxis, yAxis);
                barChart.setLegendVisible(true);
                barChart.setAnimated(false);
                barChart.setVerticalGridLinesVisible(false);
                barChart.setHorizontalGridLinesVisible(false);
                barChart.setCategoryGap(5);
                barChart.setBarGap(2);
                barChart.setPrefHeight(250);
                barChart.setStyle(".chart-bar { -fx-bar-fill: #d0dfff; }");

                XYChart.Series<String, Number> appointments = new XYChart.Series<>();
                appointments.setName("Appointments");
                XYChart.Series<String, Number> surgeries = new XYChart.Series<>();
                surgeries.setName("Surgeries");

                int[] appData = { 5, 15, 8, 17, 5, 12, 10, 6, 14, 18, 20, 10 };
                int[] surgData = { 2, 4, 6, 5, 3, 6, 7, 2, 4, 6, 10, 5 };

                for (int i = 0; i < 12; i++) {
                        appointments.getData().add(new XYChart.Data<>(xAxis.getCategories().get(i), appData[i]));
                        surgeries.getData().add(new XYChart.Data<>(xAxis.getCategories().get(i), surgData[i]));
                }

                barChart.getData().addAll(appointments, surgeries);

                Label note = new Label("22% income has increase that last year.");
                note.setStyle(
                                "-fx-background-color: #4a4aff; -fx-text-fill: white; -fx-padding: 4 10; -fx-background-radius: 5;");

                incomeCard.getChildren().addAll(incomeTitle, barChart, note);

                // Add both to container
                container.getChildren().addAll(reviewsCard, incomeCard);
                return container;
        }

        private HBox createSingleReview(String name, String text) {
                HBox box = new HBox(10);
                box.setAlignment(Pos.TOP_LEFT);

                // Replace with your avatar image paths
                ImageView avatar = new ImageView(new Image("/Assets/DoctorDashboard/icon1.png"));
                avatar.setFitWidth(60);
                avatar.setFitHeight(60);
                Rectangle clip = new Rectangle(60, 60);
                clip.setArcWidth(10);
                clip.setArcHeight(10);
                avatar.setClip(clip);

                VBox info = new VBox(5);
                Label user = new Label(name);
                user.setFont(Font.font("Arial", FontWeight.BOLD, 14));
                Label msg = new Label(text);
                msg.setWrapText(true);

                HBox stars = new HBox(2);
                for (int i = 0; i < 5; i++) {
                        Label star = new Label("★");
                        star.setStyle("-fx-text-fill: #ffb234;");
                        stars.getChildren().add(star);
                }

                info.getChildren().addAll(user, msg, stars);

                box.getChildren().addAll(avatar, info);
                return box;
        }

        private HBox createReview(String imagePath, String name, String reviewText) {
                HBox review = new HBox(15);
                review.setAlignment(Pos.TOP_LEFT);
                review.setPadding(new Insets(10));
                review.setStyle(
                                "-fx-background-color: #f9faff;" + // light background
                                                "-fx-background-radius: 10;" +
                                                "-fx-border-color: #1748e9ff;" +
                                                "-fx-border-radius: 10;" +
                                                "-fx-border-width: 1;" +
                                                "-fx-effect: dropshadow(two-pass-box, rgba(0,0,0,0.08), 10, 0, 0, 4);");

                ImageView img = new ImageView(new Image(imagePath));
                img.setFitWidth(50);
                img.setFitHeight(50);
                img.setClip(new Circle(25, 25, 25));

                VBox textBox = new VBox(6);

                Label nameLabel = new Label(name);
                nameLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));

                Label reviewLabel = new Label(reviewText);
                reviewLabel.setFont(Font.font("Arial", 12));
                reviewLabel.setWrapText(true);

                HBox stars = new HBox(3);
                for (int i = 0; i < 5; i++) {
                        Label star = new Label("★");
                        star.setStyle("-fx-text-fill: #ffb234;");
                        stars.getChildren().add(star);
                }

                textBox.getChildren().addAll(nameLabel, reviewLabel, stars);

                review.getChildren().addAll(img, textBox);
                return review;
        }

}