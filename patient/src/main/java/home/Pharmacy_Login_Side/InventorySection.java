
// // package home.Pharmacy_Login_Side;

// // import javafx.geometry.Insets;
// // import javafx.geometry.Pos;
// // import javafx.scene.Parent;
// // import javafx.scene.chart.PieChart;
// // import javafx.scene.control.Label;
// // import javafx.scene.control.ProgressBar;
// // import javafx.scene.control.ScrollPane;
// // import javafx.scene.layout.*;
// // import javafx.scene.paint.Color;

// // import java.util.List;

// // public class InventorySection {

// //     public Parent getView() {
// //         VBox inventoryBox = new VBox(20);
// //         inventoryBox.setPadding(new Insets(20));
// //         inventoryBox.setStyle("-fx-background-color: #f4f8fb;");

// //         Label title = new Label("📦 Live Inventory Dashboard");
// //         title.setStyle("-fx-font-size: 22px; -fx-font-weight: bold; -fx-text-fill: #333;");

// //         // Sample inventory data
// //         List<MedicineStock> medicineList = List.of(
// //                 new MedicineStock("Paracetamol", 8, 100),
// //                 new MedicineStock("Amoxicillin", 45, 100),
// //                 new MedicineStock("Ibuprofen", 12, 100),
// //                 new MedicineStock("Cetrizine", 3, 100));

// //         VBox stockCardsBox = new VBox(12);
// //         for (MedicineStock stock : medicineList) {
// //             stockCardsBox.getChildren().add(createStockCard(stock));
// //         }

// //         // Pie Chart for visual representation
// //         PieChart pieChart = new PieChart();
// //         pieChart.setTitle("Stock Distribution");

// //         for (MedicineStock stock : medicineList) {
// //             pieChart.getData().add(new PieChart.Data(stock.name, stock.currentStock));
// //         }

// //         HBox contentRow = new HBox(30, stockCardsBox, pieChart);
// //         contentRow.setAlignment(Pos.TOP_CENTER);

// //         inventoryBox.getChildren().addAll(title, contentRow);

// //         ScrollPane scrollPane = new ScrollPane(inventoryBox);
// //         scrollPane.setFitToWidth(true);
// //         scrollPane.setStyle("-fx-background-color: transparent;");
// //         return scrollPane;
// //     }

// //     private HBox createStockCard(MedicineStock stock) {
// //         HBox card = new HBox(15);
// //         card.setAlignment(Pos.CENTER_LEFT);
// //         card.setPadding(new Insets(10));
// //         card.setPrefHeight(60);
// //         card.setStyle(
// //                 "-fx-background-color: white; -fx-border-color: #dfe3e6; -fx-background-radius: 10; -fx-border-radius: 10;");

// //         Label name = new Label(stock.name);
// //         name.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

// //         Label quantity = new Label(stock.currentStock + " in stock");
// //         quantity.setTextFill(stock.currentStock < 10 ? Color.RED : Color.GREEN);
// //         quantity.setStyle("-fx-font-size: 14px;");

// //         ProgressBar stockBar = new ProgressBar((double) stock.currentStock / stock.maxStock);
// //         stockBar.setPrefWidth(200);
// //         stockBar.setStyle("-fx-accent: #3b82f6;");

// //         Region spacer = new Region();
// //         HBox.setHgrow(spacer, Priority.ALWAYS);

// //         card.getChildren().addAll(name, spacer, quantity, stockBar);
// //         return card;
// //     }

// //     // Inner class to hold medicine info
// //     static class MedicineStock {
// //         String name;
// //         int currentStock;
// //         int maxStock;

// //         MedicineStock(String name, int currentStock, int maxStock) {
// //             this.name = name;
// //             this.currentStock = currentStock;
// //             this.maxStock = maxStock;
// //         }
// //     }
// // }

// package home.Pharmacy_Login_Side;

// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.Parent;
// import javafx.scene.chart.PieChart;
// import javafx.scene.control.Label;
// import javafx.scene.control.ProgressBar;
// import javafx.scene.control.ScrollPane;
// import javafx.scene.effect.DropShadow;
// import javafx.scene.input.MouseEvent;
// import javafx.scene.layout.*;
// import javafx.scene.paint.Color;
// import javafx.scene.transform.Scale;

// import java.util.List;

// public class InventorySection {

//     public Parent getView() {
//         VBox inventoryBox = new VBox(25);
//         inventoryBox.setPadding(new Insets(25));
//         inventoryBox.setStyle("-fx-background-color: linear-gradient(to bottom right, #f2f7fc, #ffffff);");

//         Label title = new Label("📦 Live Inventory Dashboard");
//         title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #1f2937;");

//         // Sample medicine data
//         List<MedicineStock> medicineList = List.of(
//                 new MedicineStock("💊 Paracetamol", 8, 100),
//                 new MedicineStock("🦠 Amoxicillin", 45, 100),
//                 new MedicineStock("🧪 Ibuprofen", 12, 100),
//                 new MedicineStock("🤧 Cetrizine", 3, 100)
//         );

//         VBox cardContainer = new VBox(15);
//         for (MedicineStock stock : medicineList) {
//             cardContainer.getChildren().add(createStockCard(stock));
//         }

//         // PieChart Styling
//         PieChart pieChart = new PieChart();
//         pieChart.setTitle("📊 Stock Distribution");
//         pieChart.setLabelsVisible(true);
//         pieChart.setLegendVisible(false);

//         for (MedicineStock stock : medicineList) {
//             pieChart.getData().add(new PieChart.Data(stock.name.replace("💊", "").replace("🦠", "")
//                     .replace("🧪", "").replace("🤧", ""), stock.currentStock));
//         }

//         pieChart.setStyle("-fx-pie-label-visible: true;");

//         HBox contentRow = new HBox(40, cardContainer, pieChart);
//         contentRow.setAlignment(Pos.TOP_CENTER);

//         inventoryBox.getChildren().addAll(title, contentRow);

//         ScrollPane scrollPane = new ScrollPane(inventoryBox);
//         scrollPane.setFitToWidth(true);
//         scrollPane.setStyle("-fx-background-color: transparent;");
//         return scrollPane;
//     }

//     private HBox createStockCard(MedicineStock stock) {
//         HBox card = new HBox(15);
//         card.setAlignment(Pos.CENTER_LEFT);
//         card.setPadding(new Insets(15));
//         card.setPrefHeight(70);
//         card.setMaxWidth(450);
//         card.setStyle(
//                 "-fx-background-color: white; " +
//                 "-fx-background-radius: 16; " +
//                 "-fx-border-radius: 16; " +
//                 "-fx-border-color: #e5e7eb; " +
//                 "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 5, 0, 2, 2);"
//         );

//         // Hover animation
//         Scale scale = new Scale(1, 1);
//         card.getTransforms().add(scale);

//         card.addEventHandler(MouseEvent.MOUSE_ENTERED, e -> scale.setX(1.02));
//         card.addEventHandler(MouseEvent.MOUSE_ENTERED, e -> scale.setY(1.02));
//         card.addEventHandler(MouseEvent.MOUSE_EXITED, e -> scale.setX(1.0));
//         card.addEventHandler(MouseEvent.MOUSE_EXITED, e -> scale.setY(1.0));

//         Label name = new Label(stock.name);
//         name.setStyle("-fx-font-size: 16px; -fx-font-weight: 600; -fx-text-fill: #374151;");

//         Label quantity = new Label(stock.currentStock + " in stock");
//         quantity.setStyle("-fx-font-size: 14px;");
//         quantity.setTextFill(stock.currentStock < 10 ? Color.RED : Color.DARKGREEN);

//         ProgressBar stockBar = new ProgressBar((double) stock.currentStock / stock.maxStock);
//         stockBar.setPrefWidth(180);
//         stockBar.setStyle("-fx-accent: linear-gradient(to right, #3b82f6, #06b6d4);");

//         Region spacer = new Region();
//         HBox.setHgrow(spacer, Priority.ALWAYS);

//         card.getChildren().addAll(name, spacer, quantity, stockBar);
//         return card;
//     }

//     static class MedicineStock {
//         String name;
//         int currentStock;
//         int maxStock;

//         MedicineStock(String name, int currentStock, int maxStock) {
//             this.name = name;
//             this.currentStock = currentStock;
//             this.maxStock = maxStock;
//         }
//     }
// }
package home.Pharmacy_Login_Side;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.chart.PieChart;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class InventorySection {

    private PieChart pieChart;

    public Parent getView() {
        System.out.println("method get called");
        VBox inventoryBox = new VBox(25);
        inventoryBox.setPadding(new Insets(25));
        inventoryBox.setStyle("-fx-background-color: linear-gradient(to bottom right, #f4fafe, #ffffff);");

        Label title = new Label("\uD83D\uDCBC Live Inventory Dashboard");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #111827;");

        List<MedicineStock> medicineList = List.of(
                new MedicineStock("Paracetamol", "\uD83D\uDC8A Tablet", 8, 100, LocalDate.now().plusDays(10)),
                new MedicineStock("Amoxicillin", "\uD83E\uDDEA Syrup", 45, 100, LocalDate.now().plusDays(60)),
                new MedicineStock("Ibuprofen", "\uD83D\uDC89 Injection", 12, 100, LocalDate.now().minusDays(5)),
                new MedicineStock("Cetrizine", "\uD83D\uDC8A Tablet", 3, 100, LocalDate.now().plusDays(3)),
                new MedicineStock("Azithromycin", "\uD83D\uDC8A Tablet", 60, 100, LocalDate.now().plusDays(25)),
                new MedicineStock("Metformin", "\uD83D\uDC8A Tablet", 18, 100, LocalDate.now().plusDays(5)),
                new MedicineStock("Omeprazole", "\uD83D\uDC8A Tablet", 5, 100, LocalDate.now().plusDays(8)),
                new MedicineStock("Dolo-650", "\uD83D\uDC8A Tablet", 2, 100, LocalDate.now().plusDays(4)),
                new MedicineStock("Aspirin", "\uD83D\uDC8A Tablet", 28, 100, LocalDate.now().plusDays(90)),
                new MedicineStock("Loratadine", "\uD83D\uDC8A Tablet", 14, 100, LocalDate.now().plusDays(60)));

        // --- Pie Chart ---
        pieChart = new PieChart();
        pieChart.setTitle("📊 Stock Overview");
        pieChart.setLegendVisible(false);
        Map<String, PieChart.Data> pieDataMap = new HashMap<>();

        for (MedicineStock stock : medicineList) {
            PieChart.Data data = new PieChart.Data(stock.name, stock.currentStock);
            pieChart.getData().add(data);
            pieDataMap.put(stock.name, data);
        }

        pieChart.setStyle("-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 10, 0, 0, 4);");

        HBox chartRow = new HBox(pieChart);
        chartRow.setAlignment(Pos.CENTER);
        chartRow.setPadding(new Insets(10, 0, 20, 0));

        // --- Cards (Vertical) ---
        VBox cardContainer = new VBox(18);
        for (MedicineStock stock : medicineList) {
            cardContainer.getChildren().add(createStockCard(stock));
        }

        HBox cardRow = new HBox(cardContainer);
        cardRow.setAlignment(Pos.CENTER);

        // --- Add to Main VBox ---
        inventoryBox.getChildren().addAll(title, chartRow, cardRow);

        ScrollPane scrollPane = new ScrollPane(inventoryBox);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: transparent;");
        return scrollPane;
    }

    private VBox createStockCard(MedicineStock stock) {
        VBox card = new VBox(10);
        card.setAlignment(Pos.TOP_LEFT);
        card.setPadding(new Insets(15));
        card.setPrefWidth(450);
        card.setStyle(
                "-fx-background-color: white; -fx-background-radius: 14; -fx-border-radius: 14; -fx-border-color: #e5e7eb; -fx-effect: dropshadow(two-pass-box, rgba(0,0,0,0.06), 4, 0, 2, 2);");

        HBox header = new HBox(10);
        header.setAlignment(Pos.CENTER_LEFT);

        Label icon = new Label(stock.typeIcon);
        icon.setStyle(
                "-fx-font-size: 22px; -fx-background-color: #e0f2fe; -fx-background-radius: 50%; -fx-padding: 8;");
        Label name = new Label(stock.name);
        name.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #1f2937;");
        header.getChildren().addAll(icon, name);

        Label stockLabel = new Label(stock.currentStock + " in stock");
        stockLabel.setStyle("-fx-font-size: 14px;");

        ProgressBar stockBar = new ProgressBar((double) stock.currentStock / stock.maxStock);
        stockBar.setPrefWidth(220);

        if (stock.currentStock < 10) {
            stockLabel.setTextFill(Color.RED);
            stockBar.setStyle("-fx-accent: red;");
        } else if (stock.currentStock < 30) {
            stockLabel.setTextFill(Color.ORANGE);
            stockBar.setStyle("-fx-accent: orange;");
        } else {
            stockLabel.setTextFill(Color.GREEN);
            stockBar.setStyle("-fx-accent: green;");
        }

        Label lowStockLabel = new Label("Low Stock!");
        lowStockLabel.setStyle(
                "-fx-font-size: 12px; -fx-text-fill: red; -fx-background-color: #fee2e2; -fx-padding: 2 6 2 6; -fx-background-radius: 6;");

        HBox stockLine = new HBox(10, stockLabel, stockBar);
        stockLine.setAlignment(Pos.CENTER_LEFT);

        if (stock.currentStock < 10) {
            stockLine.getChildren().add(lowStockLabel);
        }

        Label expiryLabel = new Label();
        long daysToExpire = ChronoUnit.DAYS.between(LocalDate.now(), stock.expiryDate);
        if (daysToExpire < 0) {
            expiryLabel.setText("\u26A0\uFE0F Expired on " + stock.expiryDate);
            expiryLabel.setTextFill(Color.RED);
        } else {
            expiryLabel.setText("\uD83D\uDCCB Expiry: " + stock.expiryDate + " (" + daysToExpire + " days left)");
            expiryLabel.setTextFill(daysToExpire < 10 ? Color.ORANGE : Color.GRAY);
        }
        expiryLabel.setStyle("-fx-font-size: 13px;");

        Button restockBtn = new Button("Restock");
        restockBtn.setStyle(
                "-fx-background-color: #3b82f6; -fx-text-fill: white; -fx-background-radius: 8; -fx-font-weight: bold;");
        restockBtn.setOnAction(e -> {
            TextInputDialog dialog = new TextInputDialog();
            dialog.setTitle("Restock Medicine");
            dialog.setHeaderText("Restock " + stock.name);
            dialog.setContentText("Enter quantity to add:");

            Optional<String> result = dialog.showAndWait();
            result.ifPresent(qtyStr -> {
                try {
                    int addedQty = Integer.parseInt(qtyStr.trim());
                    if (addedQty <= 0) {
                        showAlert(Alert.AlertType.ERROR, "Please enter a positive number.");
                        return;
                    }

                    // Update local stock
                    stock.setStock(stock.getStock() + addedQty);
                    stockLabel.setText(stock.getStock() + " in stock");
                    stockBar.setProgress(stock.getStock() / 100.0);

                    int updated = stock.getStock();
                    if (updated < 10) {
                        stockLabel.setTextFill(Color.RED);
                        stockBar.setStyle("-fx-accent: red;");
                        if (!stockLine.getChildren().contains(lowStockLabel)) {
                            stockLine.getChildren().add(lowStockLabel);
                        }
                    } else if (updated < 30) {
                        stockLabel.setTextFill(Color.ORANGE);
                        stockBar.setStyle("-fx-accent: orange;");
                        stockLine.getChildren().remove(lowStockLabel);
                    } else {
                        stockLabel.setTextFill(Color.GREEN);
                        stockBar.setStyle("-fx-accent: green;");
                        stockLine.getChildren().remove(lowStockLabel);
                    }

                    // ✅ Update PieChart
                    for (PieChart.Data data : pieChart.getData()) {
                        if (data.getName().equals(stock.name)) {
                            data.setPieValue(stock.getStock());
                            break;
                        }
                    }

                } catch (NumberFormatException ex) {
                    showAlert(Alert.AlertType.ERROR, "Invalid input! Please enter a number.");
                }
            });
        });

        HBox actionRow = new HBox(restockBtn);
        actionRow.setAlignment(Pos.CENTER_RIGHT);

        card.getChildren().addAll(header, stockLine, expiryLabel, actionRow);
        return card;
    }

    private void showAlert(Alert.AlertType type, String message) {
        Alert alert = new Alert(type);
        alert.setTitle("Notice");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    static class MedicineStock {
        String name;
        String typeIcon;
        int currentStock;
        int maxStock;
        LocalDate expiryDate;

        MedicineStock(String name, String typeIcon, int currentStock, int maxStock, LocalDate expiryDate) {
            this.name = name;
            this.typeIcon = typeIcon;
            this.currentStock = currentStock;
            this.maxStock = maxStock;
            this.expiryDate = expiryDate;
        }

        public int getStock() {
            return currentStock;
        }

        public void setStock(int stock) {
            this.currentStock = stock;
        }
    }
}
