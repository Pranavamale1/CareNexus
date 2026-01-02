// // package home.Home;

// // import javafx.geometry.Insets;
// // import javafx.geometry.Pos;
// // import javafx.scene.control.*;
// // import javafx.scene.image.Image;
// // import javafx.scene.image.ImageView;
// // import javafx.scene.layout.*;
// // import javafx.scene.text.Font;
// // import java.io.InputStream;

// // public class Patient_History {

// //     private VBox contentArea;

// //     private final String[][] VITAL_RECORDS = {
// //             { "Vaccination", "/Assets/Images/vaccine.png" },
// //             { "Allergies", "/Assets/Images/allergies.png" },
// //             { "Surgeries", "/Assets/Images/surgery.png" },
// //             { "Medicines", "/Assets/Images/surgery.png" },
// //             { "Vitamin Deficiency", "/Assets/Images/surgery.png" },
// //             { "Blood Pressure", "/Assets/Images/surgery.png" },
// //             { "Chronic Disease", "/Assets/Images/surgery.png" },
// //             { "Vision", "/Assets/Images/surgery.png" },
// //             { "Hearing", "/Assets/Images/surgery.png" }
// //     };

// //     public VBox getView() {
// //         VBox root = new VBox();
// //         root.setStyle("-fx-background-color:rgb(245, 237, 237);");
// //         contentArea = new VBox();
// //         contentArea.setPadding(new Insets(0));

// //         ScrollPane scroll = new ScrollPane(buildVitalHistoryGrid());
// //         scroll.setFitToWidth(true);
// //         scroll.setStyle("-fx-background-color: transparent; -fx-padding: 0; -fx-border-color: transparent;");
// //         scroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
// //         scroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

// //         contentArea.getChildren().add(scroll);
// //         root.getChildren().add(contentArea);
// //         return root;
// //     }

// //     private VBox buildVitalHistoryGrid() {
// //         VBox root = new VBox(30);
// //         root.setPadding(new Insets(30));
// //         root.setStyle("-fx-background-color: rgb(180, 214, 248);");

// //         Label title = new Label("Your Vital History");
// //         title.setFont(Font.font("Arial", 28));
// //         title.setStyle("-fx-font-weight: bold; -fx-text-fill: rgb(18, 18, 19);");

// //         GridPane grid = new GridPane();
// //         grid.setHgap(30);
// //         grid.setVgap(30);
// //         grid.setAlignment(Pos.TOP_CENTER);

// //         int col = 0, row = 0;
// //         for (String[] record : VITAL_RECORDS) {
// //             VBox card = createVitalCard(record[0], record[1]);
// //             grid.add(card, col, row);
// //             col++;
// //             if (col == 3) {
// //                 col = 0;
// //                 row++;
// //             }
// //         }

// //         root.getChildren().addAll(title, grid);
// //         return root;
// //     }

// //     private VBox createVitalCard(String title, String imagePath) {
// //         VBox card = new VBox(10);
// //         card.setAlignment(Pos.CENTER);
// //         card.setPrefSize(220, 200);
// //         card.setPadding(new Insets(20));
// //         card.setStyle(
// //             "-fx-background-color: #ffffff; -fx-background-radius: 12; -fx-border-color: #E0E0E0; -fx-border-radius: 12;"
// //             + "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.05), 10, 0.3, 0, 4);"
// //         );

// //         ImageView img = new ImageView();
// //         try {
// //             InputStream is = getClass().getResourceAsStream(imagePath);
// //             if (is != null) {
// //                 img.setImage(new Image(is));
// //             }
// //         } catch (Exception e) {
// //             System.out.println("Image not found: " + imagePath);
// //         }

// //         img.setFitWidth(100);
// //         img.setFitHeight(100);
// //         img.setPreserveRatio(true);

// //         Label nameLabel = new Label(title);
// //         nameLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #333;");

// //         card.getChildren().addAll(img, nameLabel);

// //         card.setOnMouseClicked(e -> {
// //             contentArea.getChildren().clear();
// //             ScrollPane scroll = new ScrollPane(buildVitalDetailView(title));
// //             scroll.setFitToWidth(true);
// //             scroll.setStyle("-fx-background-color: transparent; -fx-padding: 0; -fx-border-color: transparent;");
// //             contentArea.getChildren().add(scroll);
// //         });

// //         return card;
// //     }

// //     private VBox buildVitalDetailView(String title) {
// //         VBox detail = new VBox(30);
// //         detail.setPadding(new Insets(30));
// //         detail.setStyle("-fx-background-color: rgb(138, 188, 250);");

// //         Button backBtn = new Button("\u2B05 Back");
// //         backBtn.setStyle(
// //             "-fx-background-color: #ffffff; -fx-border-color: #556EE6; -fx-text-fill: #556EE6; -fx-font-weight: bold;"
// //         );
// //         backBtn.setOnAction(ev -> {
// //             contentArea.getChildren().clear();
// //             ScrollPane scroll = new ScrollPane(buildVitalHistoryGrid());
// //             scroll.setFitToWidth(true);
// //             scroll.setStyle("-fx-background-color: transparent; -fx-padding: 0; -fx-border-color: transparent;");
// //             contentArea.getChildren().add(scroll);
// //         });

// //         Label heading = new Label("Detailed History: " + title);
// //         heading.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: rgb(138, 188, 250);");

// //         HBox descriptionBox = new HBox(15);
// //         descriptionBox.setPadding(new Insets(10));
// //         descriptionBox.setStyle("-fx-background-color: #FFFFFF; -fx-border-color: #D0D0D0; -fx-background-radius: 8; -fx-border-radius: 8;");
// //         descriptionBox.setPrefHeight(120);

// //         String descText = switch (title) {
// //             case "Allergies" -> "Pollen, Dust, Penicillin, Nuts, Shellfish, Latex, Mold, Insect bites, Pet dander";
// //             case "Surgeries" -> "Appendix, Knee, Gallbladder, Tonsils, C-section, Hernia, Dental, Heart, Eye";
// //             case "Medicines" -> "Insulin, Paracetamol, Ibuprofen, Vitamin C, Antacids, Antibiotics, Painkillers, Statins, Thyroxine";
// //             case "Blood Pressure" -> "120/80, 130/85, 140/90, 150/95, 135/88, 145/92, 128/82, 132/85, 138/89";
// //             case "Chronic Disease" -> "Diabetes, Hypertension, Asthma, Arthritis, COPD, Heart disease, Kidney disease, Thyroid, Epilepsy";
// //             case "Vitamin Deficiency" -> "Vitamin D, Vitamin B12, Iron, Calcium, Zinc, Magnesium, Folate, Potassium, Iodine";
// //             case "Vaccination" -> "COVID-19, Hepatitis B, MMR, Polio, Tetanus, Flu, HPV, Chickenpox, Typhoid";
// //             case "Vision" -> "Myopia, Hyperopia, Astigmatism, Presbyopia, Cataract, Glaucoma, Color Blindness, Floaters, Dry Eyes";
// //             case "Hearing" -> "Sensorineural, Conductive, Tinnitus, Earwax buildup, Age-related, Infection, Injury, Noise-induced, Congenital";
// //             default -> "No description available.";
// //         };

// //         for (String part : descText.split(",")) {
// //             Label tagLabel = new Label(part.trim());
// //             tagLabel.setStyle("-fx-text-fill: white; -fx-font-size: 14px;");

// //             StackPane tagContainer = new StackPane(tagLabel);
// //             tagContainer.setStyle("-fx-background-color: #556EE6; -fx-background-radius: 20;");
// //             tagContainer.setMinWidth(140);

// //             descriptionBox.getChildren().add(tagContainer);
// //         }

// //         ScrollPane hScroll = new ScrollPane(descriptionBox);
// //         hScroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
// //         hScroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
// //         hScroll.setFitToHeight(true);
// //         hScroll.setStyle("-fx-background-color: transparent;");
// //         hScroll.setPrefHeight(120);

// //         VBox historyList = new VBox(15);
// //         historyList.setStyle(
// //             "-fx-background-color: #ffffff; -fx-background-radius: 12; -fx-padding: 20; -fx-border-color: #ccc;"
// //         );

// //         String[] realisticDates = {
// //             "2024-06-15", "2024-03-10", "2023-12-01", "2023-08-25", "2023-05-11",
// //             "2022-12-18", "2022-07-30", "2021-11-22", "2020-09-05"
// //         };

// //         for (String date : realisticDates) {
// //             String note = title + " update recorded on " + date;
// //             historyList.getChildren().add(createHistoryRow(date, note));
// //         }

// //         detail.getChildren().addAll(backBtn, heading, hScroll, historyList);
// //         return detail;
// //     }

// //     public BorderPane createHistoryRow(String date, String notes) {
// //         VBox row = new VBox(5);
// //         Label dateLabel = new Label(date);
// //         dateLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 15px;");
// //         Label noteLabel = new Label(notes);
// //         noteLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: #555;");
// //         row.getChildren().addAll(dateLabel, noteLabel);
// //         row.setStyle("-fx-padding: 0;");
// //         return new BorderPane(row);
// //     }
// // }

// package home.Home;

// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.Parent;
// import javafx.scene.control.Label;
// import javafx.scene.control.ScrollPane;
// import javafx.scene.image.Image;
// import javafx.scene.image.ImageView;
// import javafx.scene.layout.*;
// import javafx.scene.paint.Color;
// import javafx.scene.text.Font;
// import javafx.scene.text.FontWeight;

// import java.io.InputStream;

// public class view {

//     private final String[][] VITAL_RECORDS = {
//             {"Vaccination", "/Assets/icons/vaccine.png"},
//             {"Allergies", "/Assets/icons/allergy.png"},
//             {"Surgeries", "/Assets/icons/surgery.png"},
//             {"Medicines", "/Assets/icons/medicine.png"},
//             {"Vitamin Deficiency", "/Assets/icons/vitamin.png"},
//             {"Blood Pressure", "/Assets/icons/bp.png"},
//             {"Chronic Disease", "/Assets/icons/chronic.png"},
//             {"Vision", "/Assets/icons/vision.png"},
//             {"Hearing", "/Assets/icons/hearing.png"}
//     };

//     public Parent getView(StackPane rootStack) {
//         VBox contentBox = new VBox(30);
//         contentBox.setPadding(new Insets(30));
//         contentBox.setBackground(new Background(new BackgroundFill(Color.rgb(222, 234, 248, 1), null, null)));

//         GridPane grid = new GridPane();
//         grid.setHgap(30);
//         grid.setVgap(30);
//         grid.setAlignment(Pos.TOP_CENTER);

//         int col = 0, row = 0;
//         for (String[] record : VITAL_RECORDS) {
//             VBox card = createVitalCard(record[0], record[1], rootStack);
//             grid.add(card, col, row);
//             col++;
//             if (col == 3) {
//                 col = 0;
//                 row++;
//             }
//         }

//         contentBox.getChildren().addAll( grid);

//         // ScrollPane scroll = new ScrollPane(contentBox);
//         // scroll.setFitToWidth(true);
//         // scroll.setPannable(true);
//         // scroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
//         // scroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
//         // scroll.setBackground(new Background(new BackgroundFill(Color.web("#ffffffff"), null, null)));

//         return contentBox;
//     }

//     private VBox createVitalCard(String title, String imagePath, StackPane rootStack) {
//         VBox card = new VBox(10);
//         card.setAlignment(Pos.CENTER);
//         card.setPrefSize(220, 200);
//         card.setPadding(new Insets(20));
//         card.setStyle("-fx-background-color: white; -fx-background-radius: 12; -fx-border-color: #9875f0ff; -fx-border-radius: 12;");

//         ImageView img = new ImageView();
//         try (InputStream is = getClass().getResourceAsStream(imagePath)) {
//             if (is != null) {
//                 img.setImage(new Image(is));
//             }
//         } catch (Exception e) {
//             System.out.println("Image not found: " + imagePath);
//         }

//         img.setFitWidth(100);
//         img.setFitHeight(100);
//         img.setPreserveRatio(true);

//         Label nameLabel = new Label(title);
//         nameLabel.setFont(Font.font("System", FontWeight.BOLD, 16));
//         nameLabel.setTextFill(Color.web("#333333"));

//         card.getChildren().addAll(img, nameLabel);

//         // ✅ Popup trigger

//      // popup obj = new popup();
//         // card.setOnMouseClicked(e -> {
//         //     VBox popupView = obj.getVitalsPopup(title, rootStack);
//         //     rootStack.getChildren().add(popupView);
//         // });

//         // ✨ Hover Animation
//        card.setOnMouseEntered(e -> {
//     card.setScaleX(1.03);
//     card.setScaleY(1.03);
//     card.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12; -fx-border-color: #1411e8ff; -fx-border-radius: 12;" +
//                   "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 10, 0.2, 0, 4);");
// });

// card.setOnMouseExited(e -> {
//     card.setScaleX(1.0);
//     card.setScaleY(1.0);
//     card.setStyle("-fx-background-color: white; -fx-background-radius: 12; -fx-border-color: #3504fcff; -fx-border-radius: 12;");
// });

//         return  card;
//     }
// }

package home.Home;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

import java.io.InputStream;

public class Patient_History {

    private final String[][] VITAL_RECORDS = {
            { "Vaccination", "/Assets/Images/vaccine.png" },
            { "Allergies", "/Assets/Images/allergies.png" },
            { "Surgeries", "/Assets/Images/surgery.png" },
            { "Medicines", "/Assets/Images/mediciness.png" },
            { "Vitamin Deficiency", "/Assets/Images/vitamin.png" },
            { "Blood Pressure", "/Assets/Images/bp5.png" },
            { "Chronic Disease", "/Assets/Images/chronic.png" },
            { "Vision", "/Assets/Images/vision.png" },
            { "Hearing", "/Assets/Images/hearing.png" }
    };

    private StackPane rootStack; // ✅ Store here

    public Parent getView() {
        VBox contentBox = new VBox(30);
        contentBox.setPadding(new Insets(30));
        contentBox.setBackground(new Background(new BackgroundFill(Color.rgb(222, 234, 248, 1), null, null)));

        GridPane grid = new GridPane();
        grid.setHgap(30);
        grid.setVgap(30);
        grid.setAlignment(Pos.TOP_CENTER);

        int col = 0, row = 0;
        for (String[] record : VITAL_RECORDS) {
            VBox card = createVitalCard(record[0], record[1]);
            grid.add(card, col, row);
            col++;
            if (col == 3) {
                col = 0;
                row++;
            }
        }

        contentBox.getChildren().add(grid);

        rootStack = new StackPane(contentBox); // ✅ So popup can be added on top
        return rootStack;
    }

    private VBox createVitalCard(String title, String imagePath) {
        VBox card = new VBox(10);
        card.setAlignment(Pos.CENTER);
        card.setPrefSize(220, 200);
        card.setPadding(new Insets(20));
        card.setStyle(
                "-fx-background-color: white; -fx-background-radius: 12; -fx-border-color: #9875f0ff; -fx-border-radius: 12;");

        ImageView img = new ImageView();
        try (InputStream is = getClass().getResourceAsStream(imagePath)) {
            if (is != null) {
                img.setImage(new Image(is));
            }
        } catch (Exception e) {
            System.out.println("Image not found: " + imagePath);
        }

        img.setFitWidth(100);
        img.setFitHeight(100);
        img.setPreserveRatio(true);

        Label nameLabel = new Label(title);
        nameLabel.setFont(Font.font("System", FontWeight.BOLD, 16));
        nameLabel.setTextFill(Color.web("#333333"));

        card.getChildren().addAll(img, nameLabel);

        // ✅ Popup trigger
        popup obj = new popup();
        card.setOnMouseClicked(e -> {
            VBox popupView = obj.getVitalsPopup(title, rootStack);
            rootStack.getChildren().add(popupView);
        });

        // ✨ Hover Animation
        card.setOnMouseEntered(e -> {
            card.setScaleX(1.03);
            card.setScaleY(1.03);
            card.setStyle(
                    "-fx-background-color: #ffffff; -fx-background-radius: 12; -fx-border-color: #1411e8ff; -fx-border-radius: 12;"
                            +
                            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 10, 0.2, 0, 4);");
        });

        card.setOnMouseExited(e -> {
            card.setScaleX(1.0);
            card.setScaleY(1.0);
            card.setStyle(
                    "-fx-background-color: white; -fx-background-radius: 12; -fx-border-color: #3504fcff; -fx-border-radius: 12;");
        });

        return card;
    }
}