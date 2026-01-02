// package home.Pharmacy_Login_Side;

// import javafx.beans.property.SimpleStringProperty;
// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.Parent;
// import javafx.scene.control.*;
// import javafx.scene.image.Image;
// import javafx.scene.image.ImageView;
// import javafx.scene.layout.*;
// import javafx.scene.paint.Color;
// import javafx.scene.text.Font;
// import javafx.scene.text.FontWeight;

// import java.io.InputStream;

// public class PharmacyDashboardView {

//     public static class Order {
//         private final SimpleStringProperty orderId;
//         private final SimpleStringProperty customer;
//         private final SimpleStringProperty status;

//         public Order(String orderId, String customer, String status) {
//             this.orderId = new SimpleStringProperty(orderId);
//             this.customer = new SimpleStringProperty(customer);
//             this.status = new SimpleStringProperty(status);
//         }

//         public String getOrderId() {
//             return orderId.get();
//         }

//         public String getCustomer() {
//             return customer.get();
//         }

//         public String getStatus() {
//             return status.get();
//         }
//     }

//     public Parent getView() {
//         VBox root = new VBox(15);
//         root.setPadding(new Insets(20));
//         root.setStyle("-fx-background-color: #F9FAFD;");

//         Label greeting = new Label("👋 Welcome, Pharmacist");
//         greeting.setFont(Font.font("Arial", FontWeight.BOLD, 24));
//         greeting.setTextFill(Color.web("#2196F3"));

//         HBox statsRow = new HBox(20);
//         statsRow.setPadding(new Insets(10, 0, 20, 0));
//         statsRow.getChildren().addAll(
//                 createStatCard("💊", "Total Medicines", "125", "#BBDEFB"),
//                 createStatCard("📦", "Pending Orders", "8", "#FFCDD2"),
//                 createStatCard("🧾", "Prescriptions Today", "27", "#FFF9C4"),
//                 createStatCard("✅", "Delivered", "112", "C8E6C9"));

//         HBox actionsRow = new HBox(20);
//         actionsRow.setPadding(new Insets(10, 0, 20, 0));
//         actionsRow.getChildren().addAll(
//                 createActionCard("🔄", "Reorder Stock", "#56CCF2"),
//                 createActionCard("🧮", "Manage Inventory", "#27AE60"),
//                 createActionCard("➕", "Add Medicine", "#F2994A"));

//         Label recentTitle = new Label("📋 Recent Orders");
//         recentTitle.setFont(Font.font("Arial", FontWeight.BOLD, 20));

//         TableView<Order> orderTable = new TableView<>();
//         orderTable.setPrefHeight(200);
//         orderTable.setMaxWidth(400);

//         TableColumn<Order, String> col1 = new TableColumn<>("Order ID");
//         col1.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getOrderId()));
//         TableColumn<Order, String> col2 = new TableColumn<>("Customer");
//         col2.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getCustomer()));
//         TableColumn<Order, String> col3 = new TableColumn<>("Status");
//         col3.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getStatus()));
//         orderTable.getColumns().addAll(col1, col2, col3);
//         orderTable.setPlaceholder(new Label("No recent orders."));

//         orderTable.getItems().addAll(
//                 new Order("ORD001", "Rahul Devkar", "Delivered"),
//                 new Order("ORD002", "Prince Kumar", "Pending"),
//                 new Order("ORD003", "Neha S.", "In Progress"));

//         ImageView icon = new ImageView(safeLoadImage("/Assets/icons/statoscopeIcon.png"));
//         icon.setFitWidth(24);
//         icon.setFitHeight(24);
//         Label catTitle = new Label("Doctor Categories");
//         catTitle.setFont(Font.font("Arial", FontWeight.BOLD, 20));
//         catTitle.setGraphic(icon);
//         catTitle.setGraphicTextGap(10);

//         HBox categoryCards = new HBox(15);
//         categoryCards.setPadding(new Insets(10));

//         String[][] categories = {
//                 { "Gynecologist", "/Assets/DoctorCategoriesImages/Gynecologist.jpg" },
//                 { "Cardiologist", "/Assets/DoctorCategoriesImages/Gynecologist.jpg" },
//                 { "Dentist", "/Assets/DoctorCategoriesImages/Dentist.png" },
//                 { "Pediatrician", "/Assets/DoctorCategoriesImages/Pediatrician.webp" },
//                 { "General Physician", "/Assets/DoctorCategoriesImages/GeneralPhysician.png" },
//                 { "Dermatologist", "/Assets/DoctorCategoriesImages/Gynecologist.jpg" },
//                 { "Gastroenterologist", "/Assets/DoctorCategoriesImages/Gynecologist.jpg" },
//                 { "Neurologist", "/Assets/FamilyDoctorImages/Neurologist.png" },
//                 { "Ophthalmologist", "/Assets/DoctorCategoriesImages/ophthalmologist.png" },
//                 { "Psychiatrist", "/Assets/FamilyDoctorImages/psychiatrist.png" },
//                 { "Orthopedic", "/Assets/DoctorCategoriesImages/Orthopedic.png" },
//                 { "ENT Specialist", "/Assets/DoctorCategoriesImages/ENTspecialist.png" }
//         };

//         for (String[] cat : categories) {
//             categoryCards.getChildren().add(createCategoryCard(cat[0], cat[1]));
//         }

//         ScrollPane horizontalScroll = new ScrollPane(categoryCards);
//         horizontalScroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
//         horizontalScroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
//         horizontalScroll.setFitToHeight(true);
//         horizontalScroll.setPannable(true);
//         horizontalScroll.setStyle("-fx-background-color: transparent;" +
//                 "-fx-padding: 0;" +
//                 "-fx-background-insets: 0;" +
//                 "-fx-background-radius: 0;" +
//                 "-fx-border-width: 0;" +
//                 "-fx-focus-color: transparent;" +
//                 "-fx-faint-focus-color: transparent;");
//         horizontalScroll.setPrefHeight(180);
//         horizontalScroll.setPrefWidth(1000);

//         root.getChildren().addAll(greeting, statsRow, actionsRow, recentTitle, orderTable, catTitle, horizontalScroll);

//         ScrollPane mainScroll = new ScrollPane(root);
//         mainScroll.setFitToWidth(true);
//         mainScroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
//         mainScroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
//         mainScroll.setStyle("-fx-background-color: transparent;");

//         return mainScroll;
//     }

//     private VBox createStatCard(String icon, String label, String value, String color) {
//         VBox box = new VBox(5);
//         box.setPadding(new Insets(15));
//         box.setPrefSize(160, 100);
//         box.setAlignment(Pos.TOP_LEFT);
//         box.setStyle("-fx-background-color: " + color + "; " +
//                 "-fx-background-radius: 12; " +
//                 "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 4, 0, 0, 2);");

//         Label iconLabel = new Label(icon);
//         iconLabel.setFont(Font.font(24));

//         Label valueLabel = new Label(value);
//         valueLabel.setFont(Font.font("Arial", FontWeight.BOLD, 20));

//         Label title = new Label(label);
//         title.setFont(Font.font("Arial", 13));
//         title.setTextFill(Color.GRAY);

//         box.getChildren().addAll(iconLabel, valueLabel, title);
//         return box;
//     }

//     private VBox createActionCard(String icon, String label, String color) {
//         VBox card = new VBox(8);
//         card.setPadding(new Insets(12));
//         card.setAlignment(Pos.CENTER);
//         card.setPrefSize(140, 100);
//         card.setStyle("-fx-background-color: " + color + "; -fx-background-radius: 12;");

//         Label iconLabel = new Label(icon);
//         iconLabel.setFont(Font.font(30));
//         iconLabel.setTextFill(Color.WHITE);

//         Label textLabel = new Label(label);
//         textLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
//         textLabel.setTextFill(Color.WHITE);

//         card.getChildren().addAll(iconLabel, textLabel);
//         return card;
//     }

//     private VBox createCategoryCard(String name, String imagePath) {
//         VBox card = new VBox(8);
//         card.setAlignment(Pos.CENTER);
//         card.setPadding(new Insets(10));
//         card.setPrefSize(120, 140);
//         card.setStyle("-fx-background-color: white; -fx-background-radius: 16; " +
//                 "-fx-border-color: #E0E0E0; -fx-border-radius: 16;");

//         Image image = safeLoadImage(imagePath);
//         ImageView imageView = new ImageView(image);
//         imageView.setFitWidth(60);
//         imageView.setFitHeight(60);

//         Label label = new Label(name);
//         label.setFont(Font.font("Arial", FontWeight.NORMAL, 12));

//         card.getChildren().addAll(imageView, label);

//         card.setOnMouseEntered(e -> card.setStyle("-fx-background-color: #E3F2FD; -fx-background-radius: 16; " +
//                 "-fx-border-color: #2196F3; -fx-border-radius: 16;"));
//         card.setOnMouseExited(e -> card.setStyle("-fx-background-color: white; -fx-background-radius: 16; " +
//                 "-fx-border-color: #E0E0E0; -fx-border-radius: 16;"));
//         card.setOnMouseClicked(e -> System.out.println("Clicked on: " + name));

//         return card;
//     }

//     // ✅ Safe image loader
//     private Image safeLoadImage(String path) {
//         InputStream is = getClass().getResourceAsStream(path);
//         if (is == null) {
//             System.err.println("⚠️ Image not found: " + path);
//             return new Image("https://via.placeholder.com/60"); // Optional fallback
//         }
//         return new Image(is);
//     }
// }

package home.Pharmacy_Login_Side;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.beans.property.SimpleStringProperty;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.Node;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javafx.util.Duration;
import java.util.ArrayList;
import java.util.List;

public class PharmacyDashboardView {
    BorderPane borderPane;

    public static class Order {
        private final SimpleStringProperty orderId;
        private final SimpleStringProperty customer;
        private final SimpleStringProperty status;

        public Order(String orderId, String customer, String status) {
            this.orderId = new SimpleStringProperty(orderId);
            this.customer = new SimpleStringProperty(customer);
            this.status = new SimpleStringProperty(status);
        }

        public String getOrderId() {
            return orderId.get();
        }

        public String getCustomer() {
            return customer.get();
        }

        public String getStatus() {
            return status.get();
        }

        public void setStatus(String status) {
            this.status.set(status);
        }
    }

    public Parent getView(BorderPane borderPane) {

        this.borderPane = borderPane;

        VBox root = new VBox(15);
        root.setPadding(new Insets(20));
        root.setStyle("-fx-background-color: #F9FAFD;");

        Label greeting = new Label("\uD83D\uDC4B Welcome, Pharmacist");
        greeting.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        greeting.setTextFill(Color.web("#2196F3"));

        // HBox statsRow = new HBox(20);
        // statsRow.setPadding(new Insets(10, 0, 20, 0));
        // statsRow.getChildren().addAll(
        // createStatCard("\uD83D\uDC8A", "Total Medicines", "125", "#BBDEFB"),
        // createStatCard("\uD83D\uDCE6", "Pending Orders", "8", "#FFCDD2"),
        // createStatCard("\uD83E\uDFBE", "Prescriptions Today", "27", "#FFF9C4"),
        // createStatCard("\u2705", "Delivered", "112", "C8E6C9"));
        HBox statsRow = new HBox(20);
        statsRow.setPadding(new Insets(20));
        statsRow.setAlignment(Pos.CENTER_LEFT);

        // Create cards and assign actions
        VBox totalMedicinesCard = createStatCard("\uD83D\uDC8A", "Total Medicines", "125", "#BBDEFB");
        VBox pendingOrdersCard = createStatCard("\uD83D\uDCE6", "Pending Orders", "8", "#FFCDD2");
        VBox prescriptionsTodayCard = createStatCard("\uD83E\uDFBE", "Prescriptions Today", "27", "#FFF9C4");
        VBox deliveredCard = createStatCard("\u2705", "Delivered", "112", "#C8E6C9");

        // 🔹 Set on click actions
        totalMedicinesCard.setOnMouseClicked(e -> {
            System.out.println("Total Medicines card clicked!");
            // Load total medicines view in center
            // borderPane.setCenter(new MedicineListView().getView());
            MedicineCardView med = new MedicineCardView();
            ScrollPane sc = new ScrollPane(med.getView());
            sc.setFitToHeight(true);
            sc.setFitToWidth(true);
            sc.setStyle("-fx-background-color: transparent;");

            borderPane.setCenter(sc);

        });

        pendingOrdersCard.setOnMouseClicked(e -> {
            System.out.println("Pending Orders card clicked!");
            // Show pending orders list
            // borderPane.setCenter(new PendingOrdersView().getView());
        });

        prescriptionsTodayCard.setOnMouseClicked(e -> {
            System.out.println("Prescriptions Today card clicked!");
            // Show today's prescriptions
            // borderPane.setCenter(new TodaysPrescriptionView().getView());
        });

        deliveredCard.setOnMouseClicked(e -> {
            System.out.println("Delivered card clicked!");
            // Show delivered history
            // borderPane.setCenter(new DeliveredOrdersView().getView());
        });

        // Add all to the row
        statsRow.getChildren().addAll(
                totalMedicinesCard,
                pendingOrdersCard,
                prescriptionsTodayCard,
                deliveredCard);

        // HBox actionsRow = new HBox(20);
        // actionsRow.setPadding(new Insets(10, 0, 20, 0));
        // actionsRow.getChildren().addAll(
        // createActionCard("\uD83D\uDD04", "Reorder Stock", "#56CCF2"),
        // createActionCard("\uD83E\uDDFE", "Manage Inventory", "#27AE60"),
        // createActionCard("➕", "Add Medicine", "#F2994A"));

        VBox reorderCard = createActionCard("\uD83D\uDD04", "Reorder Stock", "#56CCF2");
        reorderCard.setOnMouseClicked(e -> {

            System.out.println("Reorder Stock Clicked");

            // borderPane.setCenter(new ReorderStockView().getView(borderPane)); //

        });

        VBox manageCard = createActionCard("\uD83E\uDDFE", "Manage Inventory", "#27AE60");
        manageCard.setOnMouseClicked(e -> {
            System.out.println("Manage Inventory Clicked");
            InventorySection inv = new InventorySection();
            ScrollPane sc = new ScrollPane(inv.getView());
            sc.setFitToHeight(true);
            sc.setFitToWidth(true);
            sc.setStyle("-fx-background-color: transparent;");
            borderPane.setCenter(sc);
            System.out.println("Reorder Stock Clicked");

            // borderPane.setCenter(new ManageInventoryView().getView(borderPane)); //
            // Uncomment if implemented
        });

        VBox addCard = createActionCard("➕", "Add Medicine", "#F2994A");
        addCard.setOnMouseClicked(e -> {
            System.out.println("Add Medicine Clicked");
            // borderPane.setCenter(new AddMedicineView().getView(borderPane)); // Uncomment
            // if implemented
        });

        HBox actionsRow = new HBox(20);
        actionsRow.setPadding(new Insets(10, 0, 20, 0));
        actionsRow.getChildren().addAll(reorderCard, manageCard, addCard);

        Label recentTitle = new Label("\uD83D\uDCCB Recent Orders");
        recentTitle.setFont(Font.font("Arial", FontWeight.BOLD, 20));

        TableView<Order> orderTable = new TableView<>();
        orderTable.setPrefHeight(200);
        orderTable.setPrefWidth(550);

        TableColumn<Order, String> col1 = new TableColumn<>("Order ID");
        col1.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getOrderId()));
        col1.setPrefWidth(183);
        col1.setResizable(false);

        TableColumn<Order, String> col2 = new TableColumn<>("Customer");
        col2.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getCustomer()));
        col2.setPrefWidth(183);
        col2.setResizable(false);

        TableColumn<Order, String> col3 = new TableColumn<>("Status");
        col3.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getStatus()));
        col3.setPrefWidth(183);
        col3.setResizable(false);
        col3.setCellFactory(TextFieldTableCell.forTableColumn());
        col3.setOnEditCommit(event -> {
            Order order = event.getRowValue();
            order.setStatus(event.getNewValue());
            updateStatusInDatabase(order.getOrderId(), event.getNewValue());
        });

        orderTable.setEditable(true);
        orderTable.getColumns().addAll(col1, col2, col3);
        orderTable.setPlaceholder(new Label("No recent orders."));
        orderTable.getItems().addAll(
                new Order("ORD001", "Rahul Devkar", "Delivered"),
                new Order("ORD002", "Prince Kumar", "Pending"),
                new Order("ORD003", "Neha S.", "In Progress"));

        HBox tableAndChart = new HBox(30);
        tableAndChart.setPadding(new Insets(10));
        tableAndChart.setAlignment(Pos.CENTER_LEFT);

        VBox scrollImageBox = createSlideshowBox();
        tableAndChart.getChildren().addAll(orderTable, scrollImageBox);

        ImageView icon = new ImageView(safeLoadImage("/Assets/icons/statoscopeIcon.png"));
        icon.setFitWidth(24);
        icon.setFitHeight(24);
        Label catTitle = new Label("Doctor Categories");
        catTitle.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        catTitle.setGraphic(icon);
        catTitle.setGraphicTextGap(10);

        HBox categoryCards = new HBox(15);
        categoryCards.setPadding(new Insets(10));

        String[][] categories = {
                { "Gynecologist", "/Assets/DoctorCategoriesImages/Gynecologist.jpg" },
                { "Cardiologist", "/Assets/DOCTORCATEGORIES/Cardiologist.png" },
                { "Dentist", "/Assets/DoctorCategoriesImages/Dentist.png" },
                { "Pediatrician", "/Assets/DoctorCategoriesImages/Pediatric.jpg" },
                { "General Physician", "/Assets/DoctorCategoriesImages/GeneralPhysician.png" },
                { "Dermatologist", "/Assets/DOCTORCATEGORIES/dermatology.png" },
                { "Gastroenterologist", "/Assets/DOCTORCATEGORIES/gastro.jpg" },
                { "Neurologist", "/Assets/DoctorCategoriesImages/neuro.png" },
                { "Ophthalmologist", "/Assets/DoctorCategoriesImages/ophthalmologist.png" },
                { "Psychiatrist", "/Assets/FamilyDoctorImages/psychiatrist.png" },
                { "Orthopedic", "/Assets/DoctorCategoriesImages/Orthopedic.png" },
                { "ENT Specialist", "/Assets/DoctorCategoriesImages/ENTspecialist.png" }
        };

        for (String[] cat : categories) {
            categoryCards.getChildren().add(createCategoryCard(cat[0], cat[1]));
        }

        ScrollPane horizontalScroll = new ScrollPane(categoryCards);
        horizontalScroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        horizontalScroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        horizontalScroll.setFitToHeight(true);
        horizontalScroll.setPannable(true);
        horizontalScroll.setStyle("-fx-background-color: transparent;");
        horizontalScroll.setPrefHeight(180);
        horizontalScroll.setPrefWidth(1000);

        root.getChildren().addAll(greeting, statsRow, actionsRow, recentTitle, tableAndChart, catTitle,
                horizontalScroll);

        ScrollPane mainScroll = new ScrollPane(root);
        mainScroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        mainScroll.setFitToWidth(true);
        mainScroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        mainScroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        mainScroll.setStyle("-fx-background-color: transparent;");

        mainScroll.setPrefWidth(1280);
        return mainScroll;
    }

    private void updateStatusInDatabase(String orderId, String newStatus) {
        String url = "jdbc:mysql://localhost:3306/your_database_name"; // Replace with your DB URL
        String username = "your_username"; // Replace with your DB username
        String password = "your_password"; // Replace with your DB password

        String updateQuery = "UPDATE orders SET status = ? WHERE order_id = ?";

        try (Connection conn = DriverManager.getConnection(url, username, password);
                PreparedStatement stmt = conn.prepareStatement(updateQuery)) {

            stmt.setString(1, newStatus);
            stmt.setString(2, orderId);

            int rowsUpdated = stmt.executeUpdate();
            if (rowsUpdated > 0) {
                System.out.println("Order status updated successfully.");
            } else {
                System.out.println("Order not found or update failed.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Error updating order status: " + e.getMessage());
        }
    }

    private VBox createStatCard(String icon, String label, String value, String color) {
        VBox box = new VBox(8);
        box.setPadding(new Insets(20));
        box.setPrefSize(200, 130);
        box.setAlignment(Pos.TOP_LEFT);
        box.setStyle("-fx-background-color: " + color + ";" +
                "-fx-background-radius: 16;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 8, 0, 0, 4);" +
                "-fx-cursor: hand;");

        Label iconLabel = new Label(icon);
        iconLabel.setFont(Font.font(30));

        Label valueLabel = new Label(value);
        valueLabel.setFont(Font.font("Arial", FontWeight.BOLD, 26));

        Label title = new Label(label);
        title.setFont(Font.font("Arial", 14));
        title.setTextFill(Color.DARKGRAY);

        box.getChildren().addAll(iconLabel, valueLabel, title);

        // Hover effect
        box.setOnMouseEntered(e -> {
            box.setScaleX(1.05);
            box.setScaleY(1.05);
            box.setRotate(-1.2);
            box.setStyle("-fx-background-color: " + color + ";" +
                    "-fx-background-radius: 16;" +
                    "-fx-effect: dropshadow(gaussian, rgba(33,150,243,0.4), 12, 0, 0, 6);" +
                    "-fx-cursor: hand;");
        });

        box.setOnMouseExited(e -> {
            box.setScaleX(1);
            box.setScaleY(1);
            box.setRotate(0);
            box.setStyle("-fx-background-color: " + color + ";" +
                    "-fx-background-radius: 16;" +
                    "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 8, 0, 0, 4);" +
                    "-fx-cursor: hand;");
        });

        return box;
    }

    private VBox createActionCard(String icon, String label, String color) {
        VBox card = new VBox(10);
        card.setPadding(new Insets(18));
        card.setAlignment(Pos.CENTER);
        card.setPrefSize(180, 120);
        card.setStyle("-fx-background-color: " + color + ";" +
                "-fx-background-radius: 16;" +
                "-fx-cursor: hand;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 6, 0, 0, 4);");

        Label iconLabel = new Label(icon);
        iconLabel.setFont(Font.font(36));
        iconLabel.setTextFill(Color.WHITE);

        Label textLabel = new Label(label);
        textLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        textLabel.setTextFill(Color.WHITE);

        card.getChildren().addAll(iconLabel, textLabel);

        // Hover animation
        card.setOnMouseEntered(e -> {
            card.setScaleX(1.05);
            card.setScaleY(1.05);
            card.setRotate(1.2); // slight tilt
            card.setStyle("-fx-background-color: " + color + ";" +
                    "-fx-background-radius: 16;" +
                    "-fx-effect: dropshadow(gaussian, rgba(33,150,243,0.4), 12, 0, 0, 6);" +
                    "-fx-cursor: hand;");
        });

        card.setOnMouseExited(e -> {
            card.setScaleX(1);
            card.setScaleY(1);
            card.setRotate(0);
            card.setStyle("-fx-background-color: " + color + ";" +
                    "-fx-background-radius: 16;" +
                    "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 6, 0, 0, 4);" +
                    "-fx-cursor: hand;");
        });

        // card.setOnMouseClicked(event -> {
        // System.out.println("Card clicked: ");
        // UnifiedHomeUI ui = new UnifiedHomeUI();
        // borderPane.setCenter(ui.getView(borderPane));
        // });

        return card;
    }

    private VBox createCategoryCard(String name, String imagePath) {
        VBox card = new VBox(8);
        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(10));
        card.setPrefSize(120, 140);
        card.setStyle("-fx-background-color: white; -fx-background-radius: 16; " +
                "-fx-border-color: #E0E0E0; -fx-border-radius: 16;");

        Image image = safeLoadImage(imagePath);
        ImageView imageView = new ImageView(image);
        imageView.setFitWidth(60);
        imageView.setFitHeight(60);

        Label label = new Label(name);
        label.setFont(Font.font("Arial", FontWeight.NORMAL, 12));

        card.getChildren().addAll(imageView, label);

        card.setOnMouseEntered(e -> card.setStyle("-fx-background-color: #E3F2FD; -fx-background-radius: 16; " +
                "-fx-border-color: #2196F3; -fx-border-radius: 16;"));
        card.setOnMouseExited(e -> card.setStyle("-fx-background-color: white; -fx-background-radius: 16; " +
                "-fx-border-color: #E0E0E0; -fx-border-radius: 16;"));
        card.setOnMouseClicked(e -> {
            System.out.println("Clicked on: " + name);
            PrescriptionCategoryView page = new PrescriptionCategoryView(name);
            borderPane.setCenter(page.getView(borderPane));
        });

        return card;
    }

    // ✅ Safe image loader
    private Image safeLoadImage(String path) {
        InputStream is = getClass().getResourceAsStream(path);
        if (is == null) {
            System.err.println("⚠ Image not found: " + path);
            return new Image("https://via.placeholder.com/60"); // Optional fallback
        }
        return new Image(is);
    }

    public VBox createSlideshowBox() {
        VBox slideshowBox = new VBox();
        slideshowBox.setPadding(new Insets(10));
        slideshowBox.setAlignment(Pos.CENTER);
        slideshowBox.setStyle(
                "-fx-background-color: #ffffff; -fx-border-color: lightgray; -fx-border-radius: 10; -fx-background-radius: 10;");
        slideshowBox.setPrefWidth(550);

        // 👇 ImageView Setup
        ImageView imageView = new ImageView();
        imageView.setFitWidth(550);
        imageView.setFitHeight(300);
        imageView.setPreserveRatio(true);
        imageView.setSmooth(true);
        imageView.setStyle("-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.3), 10, 0, 0, 0);");

        // 👇 Load images from resources
        List<Image> images = List.of(
                new Image(getClass().getResource("/Assets/Scroll Images/scroll1.png").toExternalForm()),
                new Image(getClass().getResource("/Assets/Scroll Images/scroll2.png").toExternalForm()),
                new Image(getClass().getResource("/Assets/Scroll Images/scroll3.jpg").toExternalForm()));

        // 👇 Show first image initially
        imageView.setImage(images.get(0));

        // 👇 Slideshow Timeline
        final int[] currentIndex = { 0 };
        Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(3), e -> {
            currentIndex[0] = (currentIndex[0] + 1) % images.size();
            imageView.setImage(images.get(currentIndex[0]));
        }));
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();

        slideshowBox.getChildren().add(imageView);
        return slideshowBox;
    }
}