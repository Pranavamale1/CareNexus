package home.Ambulance_Login_Side;


import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;

import javafx.scene.chart.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;

import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;


public class AmbulanceDashboard {

        public Parent getView() {
                BorderPane root = new BorderPane();
                root.setStyle("-fx-background-color: #ffffffff;");

                VBox mainBox = new VBox(20);
                mainBox.setPadding(new Insets(20));

                // Top Cards
                HBox topCards = new HBox(20);
                topCards.setAlignment(Pos.CENTER);
                topCards.getChildren().addAll(
                                createInfoCard("🎁", "Total Requests", "24", "#dceeff", "#71b5ff"),
                                createInfoCard("✔", "Completed Trips", "18", "#e6ffee", "#5bbd81"),
                                createInfoCard("⭐", "Ratings", "4.5/5", "#fff9e6", "#f4d35e"),
                                createInfoCard("📈", "Visits", "154", "#f3e6ff", "#c59fff"));

                // Center Section (Chart + Recent Activities)
                HBox centerBox = new HBox(20);
                centerBox.setAlignment(Pos.TOP_CENTER);

                VBox analyticsBox = new VBox(10);
                Label analyticsTitle = new Label("📊 Analytics Overview");
                analyticsTitle.setFont(Font.font("Arial", FontWeight.BOLD, 14));
                analyticsBox.getChildren().addAll(analyticsTitle, createBarChart());
                analyticsBox.setPadding(new Insets(15));
                analyticsBox.setStyle("-fx-background-color: white; -fx-background-radius: 10;");
                analyticsBox.setPrefWidth(550);

                VBox activityBox = new VBox(10);
                Label activityTitle = new Label("🕒 Recent Activities");
                activityTitle.setFont(Font.font("Arial", FontWeight.BOLD, 14));
                activityBox.getChildren().addAll(
                                activityTitle,
                                createActivity("✔", "Pickup completed for Priya Sharma", "Just now", "#e8f7e4"),
                                createActivity("❗", "Emergency alert from Rahul Verma", "5 min ago", "#fce5e5"),
                                createActivity("📦", "New pickup from Anjali Mehta", "10 min ago", "#e4f0ff"),
                                createActivity("📝", "Doctor Deshmukh updated status", "15 min ago", "#e8f7e4"));
                activityBox.setPadding(new Insets(15));
                activityBox.setStyle("-fx-background-color: white; -fx-background-radius: 10;");
                activityBox.setPrefWidth(500);

                centerBox.getChildren().addAll(analyticsBox, activityBox);

                // Bottom Tables
                HBox bottomBox = new HBox(20);
                bottomBox.setAlignment(Pos.CENTER);

                VBox responseBox = new VBox(10);
                Label responseTitle = new Label("🚑 Response Times");
                responseTitle.setFont(Font.font("Arial", FontWeight.BOLD, 14));
                responseBox.getChildren().addAll(
                                responseTitle,
                                createResponseTable());
                responseBox.setPadding(new Insets(15));
                responseBox.setStyle("-fx-background-color: #ffffffff; -fx-background-radius: 10;");
                responseBox.setPrefWidth(550);

                VBox patientBox = new VBox(10);
                Label patientTitle = new Label("🧍 Patient Information");
                patientTitle.setFont(Font.font("Arial", FontWeight.BOLD, 14));
                patientBox.getChildren().addAll(
                                patientTitle,
                                createPatientTable());
                patientBox.setPadding(new Insets(15));
                patientBox.setStyle("-fx-background-color: white; -fx-background-radius: 10;");
                patientBox.setPrefWidth(500);

                bottomBox.getChildren().addAll(responseBox, patientBox);

                mainBox.getChildren().addAll(topCards, centerBox, bottomBox);
                root.setCenter(mainBox);

                

                return root;
        }

        private VBox createInfoCard(String icon, String title, String value, String bgColor, String borderColor) {
                VBox box = new VBox(5);
                box.setAlignment(Pos.CENTER);
                box.setPadding(new Insets(20));
                box.setPrefWidth(240);
                box.setStyle(
                                "-fx-background-color:" + bgColor +
                                                "; -fx-border-color:" + borderColor +
                                                "; -fx-border-radius: 12; -fx-background-radius: 12; -fx-border-width: 2;");

                Label iconLabel = new Label(icon);
                iconLabel.setFont(Font.font(28));

                Label titleLabel = new Label(title);
                titleLabel.setFont(Font.font("Arial", FontWeight.NORMAL, 14));

                Label valueLabel = new Label(value);
                valueLabel.setFont(Font.font("Arial", FontWeight.BOLD, 24));

                box.getChildren().addAll(iconLabel, titleLabel, valueLabel);
                return box;
        }

        private BarChart<String, Number> createBarChart() {
                CategoryAxis xAxis = new CategoryAxis();
                NumberAxis yAxis = new NumberAxis();
                xAxis.setLabel("Month");
                yAxis.setLabel("Trips");

                BarChart<String, Number> chart = new BarChart<>(xAxis, yAxis);
                chart.setLegendVisible(false);
                chart.setPrefSize(450, 250);
                chart.setVerticalGridLinesVisible(false);

                XYChart.Series<String, Number> data = new XYChart.Series<>();
                data.getData().add(new XYChart.Data<>("Jan", 40));
                data.getData().add(new XYChart.Data<>("Feb", 60));
                data.getData().add(new XYChart.Data<>("Mar", 100));
                data.getData().add(new XYChart.Data<>("Apr", 85));
                data.getData().add(new XYChart.Data<>("May", 140));
                data.getData().add(new XYChart.Data<>("Jun", 90));
                data.getData().add(new XYChart.Data<>("Jul", 20));

                chart.getData().add(data);
                return chart;
        }

        private VBox createActivity(String icon, String text, String time, String bgColor) {
                VBox box = new VBox(2);
                box.setStyle("-fx-background-color:" + bgColor + "; -fx-background-radius: 8;");
                box.setPadding(new Insets(10));

                Label message = new Label(icon + " " + text);
                message.setFont(Font.font("Arial", FontWeight.BOLD, 13));

                Label timeLabel = new Label(time);
                timeLabel.setFont(Font.font("Arial", FontWeight.NORMAL, 11));
                box.getChildren().addAll(message, timeLabel);

                return box;
        }

        private TableView<String[]> createResponseTable() {
                TableView<String[]> table = new TableView<>();
                table.setStyle("-fx-background-color: white;");
                table.setPrefHeight(150);
                table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS);

                TableColumn<String[], String> col1 = new TableColumn<>("Dispatch to Arrival");
                col1.setCellValueFactory(param -> new ReadOnlyStringWrapper(param.getValue()[0]));

                TableColumn<String[], String> col2 = new TableColumn<>("Arrival to Pickup");
                col2.setCellValueFactory(param -> new ReadOnlyStringWrapper(param.getValue()[1]));

                table.getColumns().addAll(col1, col2);

                table.getItems().addAll(
                                new String[] { "5 min", "3 min" },
                                new String[] { "7 min", "4 min" },
                                new String[] { "6 min", "2 min" });

                return table;
        }

        private TableView<String[]> createPatientTable() {
                TableView<String[]> table = new TableView<>();
                table.setStyle("-fx-background-color: white;");
                table.setPrefHeight(150);
                table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS);

                TableColumn<String[], String> col1 = new TableColumn<>("Name");
                col1.setCellValueFactory(param -> new ReadOnlyStringWrapper(param.getValue()[0]));

                TableColumn<String[], String> col2 = new TableColumn<>("Age");
                col2.setCellValueFactory(param -> new ReadOnlyStringWrapper(param.getValue()[1]));

                TableColumn<String[], String> col3 = new TableColumn<>("Gender");
                col3.setCellValueFactory(param -> new ReadOnlyStringWrapper(param.getValue()[2]));

                TableColumn<String[], String> col4 = new TableColumn<>("Status");
                col4.setCellValueFactory(param -> new ReadOnlyStringWrapper(param.getValue()[3]));

                table.getColumns().addAll(col1, col2, col3, col4);

                table.getItems().addAll(
                                new String[] { "Ravi Sharma", "45", "Male", "Stable" },
                                new String[] { "Anita Desai", "30", "Female", "Critical" },
                                new String[] { "Mohit Verma", "60", "Male", "Stable" });

                return table;
        }
}