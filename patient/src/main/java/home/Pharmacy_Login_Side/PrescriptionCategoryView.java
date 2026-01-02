// package home.Pharmacy_Login_Side;

// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.control.Label;
// import javafx.scene.control.ScrollPane;
// import javafx.scene.image.Image;
// import javafx.scene.image.ImageView;
// import javafx.scene.layout.*;
// import javafx.scene.paint.Color;
// import javafx.scene.text.Font;
// import javafx.scene.text.FontWeight;

// public class PrescriptionCategoryView {
//     private final String category;

//     public PrescriptionCategoryView(String category) {
//         this.category = category;
//     }

//     BorderPane borderPane;

//     public BorderPane getView(BorderPane borderPane) {

//         this.borderPane = borderPane;

//         BorderPane root = new BorderPane();
//         root.setPadding(new Insets(20));

//         // === Header ===
//         Label title = new Label(category + " - Preferred Prescriptions");
//         title.setFont(Font.font("Arial", FontWeight.BOLD, 22));
//         title.setTextFill(Color.web("#0078D7"));
//         root.setTop(title);
//         BorderPane.setAlignment(title, Pos.CENTER);
//         BorderPane.setMargin(title, new Insets(10, 0, 20, 0));

//         // === Scrollable Prescription List ===
//         VBox cardList = new VBox(20);
//         cardList.setPadding(new Insets(10));
//         cardList.setAlignment(Pos.TOP_CENTER);

//         for (int i = 1; i <= 6; i++) {
//             VBox card = createPrescriptionCard(
//                 "Prescription " + i,
//                 "Recommended by Dr. Sharma",
//                 ""
//             );
//             cardList.getChildren().add(card);
//         }

//         ScrollPane scrollPane = new ScrollPane(cardList);
//         scrollPane.setFitToWidth(true);
//         scrollPane.setStyle("-fx-background-color: transparent;");

//         root.setCenter(scrollPane);
//         return root;
//     }

//     private VBox createPrescriptionCard(String title, String subtitle, String imagePath) {
//         VBox card = new VBox(5);
//         card.setPadding(new Insets(15));
//         card.setSpacing(8);
//         card.setPrefWidth(450);
//         card.setStyle("-fx-background-color: #f9f9f9; -fx-background-radius: 12; -fx-effect: dropshadow(two-pass-box, rgba(0,0,0,0.08), 4, 0, 2, 2);");

//         HBox top = new HBox(10);
//         ImageView image = new ImageView(new Image(getClass().getResourceAsStream(imagePath)));
//         image.setFitHeight(50);
//         image.setFitWidth(50);
//         image.setClip(new javafx.scene.shape.Circle(25, 25, 25));

//         VBox text = new VBox(
//             new Label(title),
//             new Label(subtitle)
//         );
//         text.getChildren().get(0).setStyle("-fx-font-weight: bold; -fx-font-size: 14;");
//         text.getChildren().get(1).setStyle("-fx-text-fill: gray;");

//         top.getChildren().addAll(image, text);
//         top.setAlignment(Pos.CENTER_LEFT);

//         card.getChildren().add(top);
//         return card;
//     }
// }
package home.Pharmacy_Login_Side;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
// import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
// import javafx.stage.Stage;
import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.nio.file.StandardCopyOption;
import java.nio.file.Files;
//import java.nio.file.StandardCopyOption;

public class PrescriptionCategoryView {
    private final String category;

    public PrescriptionCategoryView(String category) {
        this.category = category;
    }

    BorderPane borderPane;

    public BorderPane getView(BorderPane borderPane) {
        this.borderPane = borderPane;

        BorderPane root = new BorderPane();
        root.setPadding(new Insets(20));

        // === Header ===
        Label title = new Label(category + " - Preferred Prescriptions");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 22));
        title.setTextFill(Color.web("#0078D7"));
        root.setTop(title);
        BorderPane.setAlignment(title, Pos.CENTER);
        BorderPane.setMargin(title, new Insets(10, 0, 20, 0));

        // === Scrollable Prescription List ===
        VBox cardList = new VBox(25);
        cardList.setPadding(new Insets(10));
        cardList.setAlignment(Pos.TOP_CENTER);

        for (int i = 1; i <= 6; i++) {
            VBox card = createPrescriptionCard(
                    "Prescription #" + i,
                    "Dr. Neha Sharma " + "(" + category + ")",
                    "/Assets/PrescriptionPageImages/patient5.png",
                    "Atorvastatin",
                    "Used to lower cholesterol and reduce risk of heart disease.",
                    "Duration: 30 days\nDosage: 1 tablet/day");
            cardList.getChildren().add(card);
        }

        ScrollPane scrollPane = new ScrollPane(cardList);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: transparent;");

        root.setCenter(scrollPane);
        return root;
    }

    private VBox createPrescriptionCard(String cardTitle, String doctorInfo, String doctorImagePath,
            String medicineName, String usageInfo, String dosageInfo) {
        VBox card = new VBox(12);
        card.setPadding(new Insets(18));
        card.setSpacing(10);
        card.setPrefWidth(520);
        card.setStyle("""
                    -fx-background-color: #ffffff;
                    -fx-background-radius: 16;
                    -fx-border-radius: 16;
                    -fx-border-color: #dddddd;
                    -fx-effect: dropshadow(two-pass-box, rgba(0,0,0,0.08), 6, 0, 4, 4);
                """);

        // Top: Doctor Info
        HBox top = new HBox(15);
        ImageView image = new ImageView(new Image(getClass().getResourceAsStream(doctorImagePath)));
        image.setFitHeight(55);
        image.setFitWidth(55);
        image.setClip(new javafx.scene.shape.Circle(27.5, 27.5, 27.5));

        VBox doctorBox = new VBox(
                new Label(cardTitle),
                new Label(doctorInfo));
        doctorBox.getChildren().get(0).setStyle("-fx-font-weight: bold; -fx-font-size: 16;");
        doctorBox.getChildren().get(1).setStyle("-fx-text-fill: #555;");
        top.getChildren().addAll(image, doctorBox);
        top.setAlignment(Pos.CENTER_LEFT);

        // Middle: Medicine Info
        Label medicineLabel = new Label("Medicine: " + medicineName);
        medicineLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));

        Label usageLabel = new Label(usageInfo);
        usageLabel.setWrapText(true);
        usageLabel.setStyle("-fx-text-fill: #666666;");

        Label dosageLabel = new Label(dosageInfo);
        dosageLabel.setStyle("-fx-text-fill: #444; -fx-font-style: italic;");

        // Bottom: Action Buttons
        HBox buttonRow = new HBox(15);
        Button viewButton = new Button("View Full");
        viewButton.setOnAction(e -> {
            try {
                // ✅ Replace with your actual desktop PDF path
                File file = new File("C:/Users/hp/Desktop/Clinical_Report_Shruti_More (3).pdf");

                if (file.exists()) {
                    Desktop.getDesktop().open(file);
                    System.out.println("Prescription opened successfully.");
                } else {
                    System.out.println("File not found at: " + file.getAbsolutePath());
                }
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        });
        Button downloadButton = new Button("Download");
        downloadButton.setOnAction(e -> {
            try {
                // Source file (your original PDF)
                File sourceFile = new File("C:/Users/hp/Desktop/Clinical_Report_Shruti_More (3).pdf");

                // Target directory (Downloads folder)
                String userHome = System.getProperty("user.home");
                File targetDir = new File(userHome + "/Downloads");
                if (!targetDir.exists()) {
                    targetDir.mkdirs();
                }

                // Target file path
                File targetFile = new File(targetDir, sourceFile.getName());

                // Copy file
                Files.copy(sourceFile.toPath(), targetFile.toPath(), StandardCopyOption.REPLACE_EXISTING);

                // Confirmation
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Download Successful");
                alert.setHeaderText(null);
                alert.setContentText("Prescription downloaded to your Downloads folder.");
                alert.showAndWait();

            } catch (IOException ex) {
                ex.printStackTrace();
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Download Failed");
                alert.setHeaderText(null);
                alert.setContentText("An error occurred while downloading the file.");
                alert.showAndWait();
            }
        });

        Button cartButton = new Button("Add to Cart");
        cartButton.setOnAction(e -> {
            System.out.println("Prescription added to cart!");

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Cart");
            alert.setHeaderText(null);
            alert.setContentText("Prescription added to cart successfully!");
            alert.showAndWait();
        });

        for (Button b : new Button[] { viewButton, downloadButton, cartButton }) {
            b.setStyle("""
                        -fx-background-color: #0078D7;
                        -fx-text-fill: white;
                        -fx-background-radius: 6;
                        -fx-padding: 6 12;
                    """);
        }

        buttonRow.getChildren().addAll(viewButton, downloadButton, cartButton);
        buttonRow.setAlignment(Pos.CENTER_RIGHT);

        // Add everything to card
        card.getChildren().addAll(top, medicineLabel, usageLabel, dosageLabel, buttonRow);
        return card;
    }
}
