package home.Pharmacy_Login_Side;

import javafx.geometry.*;
// import javafx.scene.Scene;
import javafx.scene.chart.*;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.*;
// import javafx.util.Duration;
// import javafx.scene.Node;
import javafx.scene.Parent;
// import javafx.scene.image.ImageView;
// import javafx.scene.image.Image;

public class DashboardView {

    public Parent getView() {
        BorderPane root = new BorderPane();
        VBox mainContainer = new VBox(30);
        mainContainer.setPadding(new Insets(20));
        mainContainer.setAlignment(Pos.CENTER);

        // Top Stats Cards
        HBox statsBox = new HBox(30);
        statsBox.setAlignment(Pos.CENTER);
        statsBox.getChildren().addAll(
                createStatCard("👥", "Total Customer", "120", Color.web("#4e73df"), "#e8f0fe"),
                createStatCard("🛒", "Total Sales", "234", Color.web("#1cc88a"), "#eafaf1"),
                createStatCard("💰", "Total Profit", "$456", Color.web("#f6c23e"), "#fff6e5"),
                createStatCard("📦", "Out of Stock", "56", Color.web("#e74a3b"), "#fdeeee"));

        // Table Section
        HBox tableSection = new HBox(30);
        tableSection.setAlignment(Pos.CENTER);
        tableSection.getChildren().addAll(
                createExpiringListTable(),
                createRecentOrdersTable());

        // Charts Section
        HBox chartSection = new HBox(30);
        chartSection.setAlignment(Pos.CENTER);
        chartSection.getChildren().addAll(
                createBarChart(),
                createDonutChart());

        mainContainer.getChildren().addAll(statsBox, tableSection, chartSection);
        root.setCenter(mainContainer);

        return root;
    }

    private static VBox createStatCard(String icon, String title, String value, Color iconColor, String bgColor) {
        VBox box = new VBox(8);
        box.setPadding(new Insets(15));
        box.setAlignment(Pos.TOP_LEFT);
        box.setPrefSize(280, 140);
        box.setCursor(javafx.scene.Cursor.HAND);
        box.setStyle(
                "-fx-background-color: " + bgColor + ";" +
                        "-fx-background-radius: 12;" +
                        "-fx-border-radius: 12;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0.3, 0, 6);");

        Circle circle = new Circle(20, iconColor);
        Label iconLabel = new Label(icon);
        iconLabel.setTextFill(Color.WHITE);
        iconLabel.setFont(new Font(18));
        StackPane iconCircle = new StackPane(circle, iconLabel);

        Label titleLabel = new Label(title);
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        titleLabel.setTextFill(Color.DARKGRAY);

        Label valueLabel = new Label(value);
        valueLabel.setFont(Font.font("Arial", FontWeight.EXTRA_BOLD, 28));
        valueLabel.setTextFill(Color.BLACK);

        Label subText = new Label("Show Details");
        subText.setFont(Font.font("Arial", FontWeight.SEMI_BOLD, 12));
        subText.setTextFill(iconColor);

        box.getChildren().addAll(iconCircle, titleLabel, valueLabel, subText);

        box.setOnMouseEntered(e -> box.setStyle(
                "-fx-background-color: " + bgColor + ";" +
                        "-fx-background-radius: 12;" +
                        "-fx-border-radius: 12;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 14, 0.5, 0, 8);" +
                        "-fx-scale-x: 1.02; -fx-scale-y: 1.02;"));
        box.setOnMouseExited(e -> box.setStyle(
                "-fx-background-color: " + bgColor + ";" +
                        "-fx-background-radius: 12;" +
                        "-fx-border-radius: 12;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0.3, 0, 6);"));

        box.setOnMouseClicked(e -> System.out.println(title + " clicked!"));

        return box;
    }

    private static VBox createExpiringListTable() {
        Label title = new Label("Expiring Medicines");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        Label seeAll = new Label("See All");
        seeAll.setFont(Font.font("Arial", FontWeight.BOLD, 12));
        seeAll.setTextFill(Color.web("#4e73df"));

        HBox titleBar = new HBox(title, new Region(), seeAll);
        HBox.setHgrow(titleBar.getChildren().get(1), Priority.ALWAYS);

        TableView<ExpiringMedicine> table = new TableView<>();
        table.setPrefWidth(570);
        table.setPrefHeight(280);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        TableColumn<ExpiringMedicine, String> col1 = new TableColumn<>("Medicine Name");
        col1.setCellValueFactory(new PropertyValueFactory<>("name"));
        TableColumn<ExpiringMedicine, String> col2 = new TableColumn<>("Expire Date");
        col2.setCellValueFactory(new PropertyValueFactory<>("expiry"));
        TableColumn<ExpiringMedicine, Integer> col3 = new TableColumn<>("Quantity");
        col3.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        TableColumn<ExpiringMedicine, String> col4 = new TableColumn<>("Chart");
        col4.setCellValueFactory(new PropertyValueFactory<>("chart"));
        TableColumn<ExpiringMedicine, String> col5 = new TableColumn<>("Return");
        col5.setCellValueFactory(new PropertyValueFactory<>("returnable"));

        table.getColumns().addAll(col1, col2, col3, col4, col5);
        table.getItems().addAll(
                new ExpiringMedicine("Paracetamol", "2025-08-01", 120, "📈", "Yes"),
                new ExpiringMedicine("Amoxicillin", "2025-07-25", 80, "📉", "No"),
                new ExpiringMedicine("Cough Syrup", "2025-09-15", 30, "📈", "Yes"));

        table.setRowFactory(tv -> new TableRow<>() {
            @Override
            protected void updateItem(ExpiringMedicine item, boolean empty) {
                super.updateItem(item, empty);
                setStyle(!empty && getIndex() % 2 == 0 ? "-fx-background-color: #f9f9f9;"
                        : "-fx-background-color: white;");
            }
        });

        VBox box = new VBox(12, titleBar, table);
        box.setPadding(new Insets(15));
        box.setStyle(
                "-fx-background-color: #f0f7ff;" +
                        "-fx-background-radius: 12;" +
                        "-fx-border-radius: 12;" +
                        "-fx-padding: 10;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.08), 8, 0, 0, 4);" +
                        "-fx-border-color: rgba(0,0,0,0.05);");

        return box;
    }

    private static VBox createRecentOrdersTable() {
        Label title = new Label("Recent Orders");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        Label seeAll = new Label("See All");
        seeAll.setFont(Font.font("Arial", FontWeight.BOLD, 12));
        seeAll.setTextFill(Color.web("#4e73df"));

        HBox titleBar = new HBox(title, new Region(), seeAll);
        HBox.setHgrow(titleBar.getChildren().get(1), Priority.ALWAYS);

        TableView<RecentOrder> table = new TableView<>();
        table.setPrefWidth(570);
        table.setPrefHeight(280);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        TableColumn<RecentOrder, String> col1 = new TableColumn<>("Medicine Name");
        col1.setCellValueFactory(new PropertyValueFactory<>("name"));
        TableColumn<RecentOrder, String> col2 = new TableColumn<>("Batch No");
        col2.setCellValueFactory(new PropertyValueFactory<>("batch"));
        TableColumn<RecentOrder, Integer> col3 = new TableColumn<>("Quantity");
        col3.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        TableColumn<RecentOrder, String> col4 = new TableColumn<>("Status");
        col4.setCellValueFactory(new PropertyValueFactory<>("status"));
        TableColumn<RecentOrder, String> col5 = new TableColumn<>("Price");
        col5.setCellValueFactory(new PropertyValueFactory<>("price"));

        table.getColumns().addAll(col1, col2, col3, col4, col5);
        table.getItems().addAll(
                new RecentOrder("Ibuprofen", "B001", 50, "Delivered", "$150"),
                new RecentOrder("Vitamin C", "B004", 30, "Pending", "$90"),
                new RecentOrder("Antibiotic", "B006", 20, "Shipped", "$200"));

        VBox box = new VBox(12, titleBar, table);
        box.setPadding(new Insets(15));
        box.setStyle(
                "-fx-background-color: #f0f7ff;" +
                        "-fx-background-radius: 12;" +
                        "-fx-border-radius: 12;" +
                        "-fx-padding: 10;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.08), 8, 0, 0, 4);" +
                        "-fx-border-color: rgba(0,0,0,0.05);");

        return box;
    }

    private static VBox createBarChart() {
        CategoryAxis xAxis = new CategoryAxis();
        NumberAxis yAxis = new NumberAxis();
        BarChart<String, Number> barChart = new BarChart<>(xAxis, yAxis);
        Label chartTitle = new Label("Monthly Progress");
        chartTitle.setFont(Font.font("Arial", FontWeight.EXTRA_BOLD, 16));
        chartTitle.setTextFill(Color.web("#4e73df"));

        barChart.setLegendVisible(false);
        XYChart.Series<String, Number> data = new XYChart.Series<>();
        data.getData().add(new XYChart.Data<>("Jan", 80));
        data.getData().add(new XYChart.Data<>("Feb", 65));
        data.getData().add(new XYChart.Data<>("Mar", 70));
        data.getData().add(new XYChart.Data<>("Apr", 60));
        data.getData().add(new XYChart.Data<>("May", 90));

        barChart.getData().add(data);

        VBox box = new VBox(10, chartTitle, barChart);
        box.setPrefSize(570, 320);
        box.setStyle(
                "-fx-background-color: #f0f7ff;" +
                        "-fx-background-radius: 12;" +
                        "-fx-border-radius: 12;" +
                        "-fx-padding: 10;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.08), 8, 0, 0, 4);" +
                        "-fx-border-color: rgba(0,0,0,0.05);");

        return box;
    }

    private static VBox createDonutChart() {
        PieChart pieChart = new PieChart();
        Label chartTitle = new Label("Today's Report");
        chartTitle.setFont(Font.font("Arial", FontWeight.EXTRA_BOLD, 16));
        chartTitle.setTextFill(Color.web("#4e73df"));

        pieChart.setLegendVisible(true);
        pieChart.getData().addAll(
                new PieChart.Data("Total Purchase", 30),
                new PieChart.Data("Cash Received", 25),
                new PieChart.Data("Bank Receive", 20),
                new PieChart.Data("Total Service", 25));

        Label earnings = new Label("Total Earning\n$5098.00");
        earnings.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        earnings.setTextFill(Color.BLACK);

        VBox box = new VBox(10, chartTitle, pieChart, earnings);
        box.setPrefSize(600, 320);
        box.setAlignment(Pos.CENTER);
        box.setStyle(
                "-fx-background-color: #f0f7ff;" +
                        "-fx-background-radius: 12;" +
                        "-fx-border-radius: 12;" +
                        "-fx-padding: 10;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.08), 8, 0, 0, 4);" +
                        "-fx-border-color: rgba(0,0,0,0.05);");

        return box;
    }

    // ========== Model Classes ==========
    public static class ExpiringMedicine {
        private final String name, expiry, chart, returnable;
        private final int quantity;

        public ExpiringMedicine(String name, String expiry, int quantity, String chart, String returnable) {
            this.name = name;
            this.expiry = expiry;
            this.quantity = quantity;
            this.chart = chart;
            this.returnable = returnable;
        }

        public String getName() {
            return name;
        }

        public String getExpiry() {
            return expiry;
        }

        public int getQuantity() {
            return quantity;
        }

        public String getChart() {
            return chart;
        }

        public String getReturnable() {
            return returnable;
        }
    }

    public static class RecentOrder {
        private final String name, batch, status, price;
        private final int quantity;

        public RecentOrder(String name, String batch, int quantity, String status, String price) {
            this.name = name;
            this.batch = batch;
            this.quantity = quantity;
            this.status = status;
            this.price = price;
        }

        public String getName() {
            return name;
        }

        public String getBatch() {
            return batch;
        }

        public int getQuantity() {
            return quantity;
        }

        public String getStatus() {
            return status;
        }

        public String getPrice() {
            return price;
        }
    }
}