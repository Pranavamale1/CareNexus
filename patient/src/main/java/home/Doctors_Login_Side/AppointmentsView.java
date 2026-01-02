// package home.Doctors_Login_Side;

// import javafx.geometry.*;
// import javafx.scene.Parent;
// //import javafx.scene.Scene;
// import javafx.scene.control.*;
// //import javafx.scene.effect.DropShadow;
// import javafx.scene.image.*;
// import javafx.scene.layout.*;
// import javafx.scene.paint.Color;
// import javafx.scene.shape.Circle;
// import javafx.scene.text.*;

// public class AppointmentsView {

//     public  Parent getView() {
//         VBox card = new VBox();
//         card.setStyle(
//                 "-fx-background-color: white; -fx-background-radius: 12; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 2);");
//         card.setPadding(new Insets(0));

//         Label title = new Label("Appointments");
//         title.setFont(Font.font("System", FontWeight.BOLD, 25));
//         title.setPadding(new Insets(20, 20, 10, 20));

//         HBox header = createTableHeader();

//         String[][] data = {
//                 { "001", "Willian Mathews", "21", "   10:30AM", "Heart Attack", "General",
//                         "/Assets/Images/patient1.png" },
//                 { "002", "Adam Bradley", "   36", "     10:45AM", "Diabetes", "Consulting",
//                         "/Assets/Images/patient2.png" },
//                 { "003", "Mayra Hatfield", " 82", "   11:00AM", "Chancroid", "General", "/Assets/Images/patient3.png" },
//                 { "004", "Nicole Sellers", "   29", "      11:15AM", "Pediatric", "Consulting",
//                         "/Assets/Images/patient4.png" },
//                 { "005", "Roseann Kane", "   58", "      11:45AM", "Alphaviruses", "General",
//                         "/Assets/Images/patient5.png" },
//         };

//         VBox rows = new VBox(0);
//         rows.setPadding(new Insets(0));

//         for (String[] row : data) {
//             HBox rowBox = new HBox(10);
//             rowBox.setPadding(new Insets(12, 10, 12, 10));
//             rowBox.setStyle("-fx-border-color: #ececec; -fx-border-width: 0 0 1 0; -fx-background-color: white;");
//             rowBox.setOnMouseEntered(e -> rowBox
//                     .setStyle("-fx-border-color: #ececec; -fx-border-width: 0 0 1 0; -fx-background-color: #f1f5ff;"));
//             rowBox.setOnMouseExited(e -> rowBox
//                     .setStyle("-fx-border-color: #ececec; -fx-border-width: 0 0 1 0; -fx-background-color: white;"));

//             rowBox.getChildren().addAll(
//                     createCenteredCell(row[0]),
//                     createPatientCell(row[6], row[1]),
//                     createCenteredCell(row[2]),
//                     createCenteredCell(row[3]),
//                     createCenteredCell(row[4]),
//                     createTypeTag(row[5]),
//                     createActions());
//             rows.getChildren().add(rowBox);
//         }

//         // Pagination Footer
//         HBox footer = new HBox(10);
//         footer.setPadding(new Insets(15, 20, 15, 20));
//         footer.setAlignment(Pos.CENTER_LEFT);
//         Label pageInfo = new Label("Showing Page 1 of 1");
//         pageInfo.setStyle("-fx-font-size: 14px;");
//         Region spacer = new Region();
//         HBox.setHgrow(spacer, Priority.ALWAYS);
//         Button prev = new Button("Previous");
//         Button page = new Button("1");
//         Button next = new Button("Next");

//         prev.setStyle("-fx-background-color: white; -fx-border-color: #d0d0d0; -fx-padding: 5 15;");
//         next.setStyle("-fx-background-color: white; -fx-border-color: #d0d0d0; -fx-padding: 5 15;");
//         page.setStyle("-fx-background-color: #5e6dfd; -fx-text-fill: white; -fx-padding: 5 15;");
//         footer.getChildren().addAll(pageInfo, spacer, prev, page, next);

//         VBox fullContent = new VBox(title,
//          header,
//          rows, footer,
//         createPatientCards()
//         );
//         fullContent.setSpacing(10);
//         fullContent.setMaxWidth(1300);

//         ScrollPane scrollPane = new ScrollPane(fullContent);
//         scrollPane.setFitToWidth(true);
//         scrollPane.setStyle("-fx-background-color: #f9f9f9;");

//         return scrollPane;
//     }

//     private  StackPane createCenteredCell(String content) {
//         Label label = new Label(content);
//         label.setStyle("-fx-font-size: 16px;");
//         StackPane cell = new StackPane(label);
//         cell.setAlignment(Pos.CENTER_LEFT);
//         HBox.setHgrow(cell, Priority.ALWAYS);
//         return cell;
//     }

//     private  HBox createPatientCell(String imagePath, String name) {
//         Image image;
//         try {
//             image = new Image(AppointmentsView.class.getResource(imagePath).toExternalForm());
//         } catch (Exception e) {
//             image = new Image("https://via.placeholder.com/40");
//         }

//         ImageView imageView = new ImageView(image);
//         imageView.setFitWidth(40);
//         imageView.setFitHeight(40);
//         imageView.setClip(new Circle(20, 20, 20));

//         Label nameLabel = new Label(name);
//         nameLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: 600;");

//         HBox hBox = new HBox(10, imageView, nameLabel);
//         hBox.setAlignment(Pos.CENTER_LEFT);
//         HBox.setHgrow(hBox, Priority.ALWAYS);
//         return hBox;
//     }

//     private  HBox createTypeTag(String type) {
//         Label tag = new Label(type);
//         tag.setStyle("-fx-font-size: 14px; -fx-font-weight: 500; -fx-background-radius: 5; -fx-padding: 3 10;");
//         if (type.equals("General")) {
//             tag.setStyle(tag.getStyle() + "-fx-background-color: #fff4e5; -fx-text-fill: #f5a623;");
//         } else {
//             tag.setStyle(tag.getStyle() + "-fx-background-color: #eef0ff; -fx-text-fill: #6b7bff;");
//         }
//         HBox box = new HBox(tag);
//         box.setAlignment(Pos.CENTER_LEFT);
//         HBox.setHgrow(box, Priority.ALWAYS);
//         return box;
//     }

//     private  HBox createActions() {
//         Button reject = new Button("Reject");
//         Button accept = new Button("Accept");

//         String baseStyle = "-fx-background-color: #d4c7f0ff;" +
//                 "-fx-border-color: #af34e0ff;" +
//                 "-fx-border-width: 1;" +
//                 "-fx-background-radius: 6;" +
//                 "-fx-font-size: 13px;" +
//                 "-fx-font-family: 'Arial';" +
//                 "-fx-text-fill: black;" +
//                 "-fx-padding: 6 16;" +
//                 "-fx-min-width: 80px;" +
//                 "-fx-alignment: center;" +
//                 "-fx-cursor: hand;";

//         reject.setStyle(baseStyle);
//         accept.setStyle(baseStyle);

//         HBox box = new HBox(10);
//         box.setAlignment(Pos.CENTER);
//         box.setPadding(new Insets(0, 10, 0, 10));
//         HBox.setHgrow(box, Priority.ALWAYS);

//         // Add buttons initially
//         box.getChildren().addAll(reject, accept);

//         // Create accepted/rejected wrappers with same layout
//         Label acceptedLabel = new Label("        ✔ Accepted          ");
//         acceptedLabel.setStyle("-fx-text-fill: green; -fx-font-size: 14px; -fx-font-weight: bold;");
//         HBox acceptedBox = new HBox(acceptedLabel);
//         acceptedBox.setAlignment(Pos.CENTER);
//         acceptedBox.setPadding(new Insets(0, 10, 0, 10));
//         HBox.setHgrow(acceptedBox, Priority.ALWAYS);

//         Label rejectedLabel = new Label("        ✖ Rejected            ");
//         rejectedLabel.setStyle("-fx-text-fill: red; -fx-font-size: 14px; -fx-font-weight: bold;");
//         HBox rejectedBox = new HBox(rejectedLabel);
//         rejectedBox.setAlignment(Pos.CENTER);
//         rejectedBox.setPadding(new Insets(0, 10, 0, 10));
//         HBox.setHgrow(rejectedBox, Priority.ALWAYS);

//         accept.setOnAction(e -> {
//             box.getChildren().setAll(acceptedBox);
//         });

//         reject.setOnAction(e -> {
//             box.getChildren().setAll(rejectedBox);
//         });

//         return box;
//     }

//     private HBox createTableHeader() {
//         String[] headers = { "#", "Patient Name", "Age", "Time", "Diagnosis", "Type", "               Actions" };
//         HBox headerRow = new HBox();
//         headerRow.setStyle("-fx-background-color: #5e6dfd; -fx-background-radius: 8 8 0 0;");
//         headerRow.setPadding(new Insets(10));
//         headerRow.setSpacing(10);
//         headerRow.setMaxWidth(800);
//         headerRow.setMaxHeight(700);
//         //headerRow.setPrefWidth(Double.MAX_VALUE);

//         for (String h : headers) {
//             Label label = new Label(h);
//             label.setTextFill(Color.WHITE);
//             label.setFont(Font.font("System", FontWeight.BOLD, 18));
//             StackPane wrapper = new StackPane(label);
//             wrapper.setAlignment(Pos.CENTER_LEFT);
//             HBox.setHgrow(wrapper, Priority.ALWAYS);
//             headerRow.getChildren().add(wrapper);
//         }

//         return headerRow;
//     }

//     private  VBox createPatientCards() {
//         VBox container = new VBox(20);
//         container.setPadding(new Insets(40, 20, 40, 20));

//         HBox topBar = new HBox(10);
//         topBar.setAlignment(Pos.CENTER_LEFT);
//         Label sectionTitle = new Label("My Patients List");
//         sectionTitle.setFont(Font.font("System", FontWeight.BOLD, 24));
//         Region spacer = new Region();
//         HBox.setHgrow(spacer, Priority.ALWAYS);

//         ToggleGroup group = new ToggleGroup();
//         ToggleButton activeBtn = new ToggleButton("Active Patients");
//         ToggleButton inactiveBtn = new ToggleButton("Inactive Patients");
//         activeBtn.setToggleGroup(group);
//         inactiveBtn.setToggleGroup(group);
//         activeBtn.setSelected(true);

//         ToggleButton[] buttons = { activeBtn, inactiveBtn };
//         for (ToggleButton btn : buttons) {
//             btn.setPrefHeight(42);
//             btn.setPrefWidth(180);
//             btn.setStyle("-fx-background-color: #dfe2ff; -fx-text-fill: #333;" +
//                     "-fx-font-size: 15px; -fx-font-weight: 600; -fx-background-radius: 8;" +
//                     "-fx-border-color: #5e6dfd; -fx-border-width: 2;");
//         }

//         topBar.getChildren().addAll(sectionTitle, spacer, activeBtn, inactiveBtn);

//         TilePane tilePane = new TilePane(20, 20);
//         tilePane.setPrefColumns(3);
//         tilePane.setTileAlignment(Pos.TOP_CENTER);
//         tilePane.setAlignment(Pos.CENTER);

//         String[][] activeData = {
//                 { "#PT0001", "Janine Gomez", "32", "Female", "O+", "/Assets/Images/patient1.png" },
//                 { "#PT0002", "Graciela Chase", "39", "Female", "B+", "/Assets/Images/patient2.png" },
//                 { "#PT0003", "Rose Lindsey", "32", "Female", "AB+", "/Assets/Images/patient3.png" },
//                 { "#PT0004", "Alba Mathews", "65", "Female", "A-", "/Assets/Images/patient4.png" },
//                 { "#PT0005", "Jacob Calderon", "23", "Male", "O-", "/Assets/Images/patient5.png" },
//                 { "#PT0006", "Cyrus Henson", "48", "Male", "B+", "/Assets/Images/patient6.png" },
//                 { "#PT0002", "Graciela Chase", "39", "Female", "B+", "/Assets/Images/patient2.png" },
//                 { "#PT0003", "Rose Lindsey", "32", "Female", "AB+", "/Assets/Images/patient3.png" },
//         };

//         String[][] inactiveData = {
//                 { "#PT0003", "Rose Lindsey", "32", "Female", "AB+", "/Assets/Images/patient3.png" },
//                 { "#PT0004", "Alba Mathews", "65", "Female", "A-", "/Assets/Images/patient4.png" },
//                 { "#PT0001", "Janine Gomez", "32", "Female", "O+", "/Assets/Images/patient1.png" },
//                 { "#PT0002", "Graciela Chase", "39", "Female", "B+", "/Assets/Images/patient2.png" },
//                 { "#PT0001", "Janine Gomez", "32", "Female", "O+", "/Assets/Images/patient1.png" },
//                 { "#PT0001", "Janine Gomez", "32", "Female", "O+", "/Assets/Images/patient1.png" },
//                 { "#PT0002", "Graciela Chase", "39", "Female", "B+", "/Assets/Images/patient2.png" },
//                 { "#PT0003", "Rose Lindsey", "32", "Female", "AB+", "/Assets/Images/patient3.png" },
//         };

//         Runnable loadCards = () -> {
//             tilePane.getChildren().clear();
//             String[][] selected = activeBtn.isSelected() ? activeData : inactiveData;
//             for (String[] p : selected) {
//                 VBox card = new VBox(10);
//                 card.setStyle("-fx-background-color: white; -fx-border-color: #dcdcdc; -fx-border-radius: 10;" +
//                         "-fx-padding: 15; -fx-background-radius: 10; -fx-effect: dropshadow(gaussian, #babcc3ff, 10, 0.3, 0, 4);");
//                 card.setPrefWidth(300);

//                 Image img;
//                 try {
//                     img = new Image(AppointmentsView.class.getResource(p[5]).toExternalForm());
//                 } catch (Exception e) {
//                     img = new Image("https://via.placeholder.com/60");
//                 }

//                 ImageView iv = new ImageView(img);
//                 iv.setFitWidth(60);
//                 iv.setFitHeight(60);
//                 iv.setClip(new Circle(30, 30, 30));

//                 Label id = new Label(p[0]);
//                 id.setTextFill(Color.web("#5e6dfd"));
//                 id.setFont(Font.font("System", FontWeight.NORMAL, 13));

//                 Label name = new Label(p[1]);
//                 name.setFont(Font.font("System", FontWeight.BOLD, 16));

//                 Label info = new Label("Age: " + p[2] + "   " + p[3] + "   " + p[4]);
//                 info.setFont(Font.font(14));

//                 Label diagnosis = new Label("Diagnosis");
//                 diagnosis.setFont(Font.font("System", FontWeight.BOLD, 14));
//                 diagnosis.setTextFill(Color.web("#3246D3"));

//                 Label desc = new Label("The process of identifying a disease, condition, ...");
//                 desc.setFont(Font.font(13));
//                 desc.setWrapText(true);

//                 Label lastVisit = new Label("Last Visit: 06/06/2024 at 2:30PM");
//                 lastVisit.setFont(Font.font("System", FontPosture.ITALIC, 12));
//                 lastVisit.setTextFill(Color.web("#5e6dfd"));

//                 card.getChildren().addAll(iv, id, name, info, new Separator(), diagnosis, desc, lastVisit);
//                 tilePane.getChildren().add(card);
//             }
//         };

//         activeBtn.setOnAction(e -> loadCards.run());
//         inactiveBtn.setOnAction(e -> loadCards.run());

//         loadCards.run();
//         container.getChildren().addAll(topBar, tilePane);
//         return container;
//     }
// }

package home.Doctors_Login_Side;

import javafx.geometry.*;
import javafx.scene.Parent;
//import javafx.scene.Scene;
import javafx.scene.control.*;
//import javafx.scene.effect.DropShadow;
import javafx.scene.image.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.*;

public class AppointmentsView {

    public Parent getView() {
        VBox card = new VBox();
        card.setStyle(
                "-fx-background-color: white; -fx-background-radius: 12; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 2);");
        card.setPadding(new Insets(0));

        Label title = new Label("Appointments");
        title.setFont(Font.font("System", FontWeight.BOLD, 25));
        title.setPadding(new Insets(20, 20, 10, 5));

        HBox header = createTableHeader();

        String[][] data = {
                { "001", "Willian Mathews", "21", "   10:30AM", "Heart Attack", "General",
                        "/Assets/PrescriptionPageImages/patient1.png" },
                { "002", "Adam Bradley", "   36", "     10:45AM", "Diabetes", "Consulting",
                        "/Assets/PrescriptionPageImages/patient2.png" },
                { "003", "Mayra Hatfield", " 82", "   11:00AM", "Chancroid", "General",
                        "/Assets/PrescriptionPageImages/patient3.png" },
                { "004", "Nicole Sellers", "   29", "      11:15AM", "Pediatric", "Consulting",
                        "/Assets/PrescriptionPageImages/patient4.png" },
                { "005", "Roseann Kane", "   58", "      11:45AM", "Alphaviruses", "General",
                        "/Assets/PrescriptionPageImages/patient5.png" },
        };

        VBox rows = new VBox(0);
        rows.setPadding(new Insets(0));

        for (String[] row : data) {
            HBox rowBox = new HBox(10);
            rowBox.setPadding(new Insets(12, 10, 12, 10));
            rowBox.setStyle("-fx-border-color: #ececec; -fx-border-width: 0 0 1 0; -fx-background-color: white;");
            rowBox.setOnMouseEntered(e -> rowBox
                    .setStyle("-fx-border-color: #ececec; -fx-border-width: 0 0 1 0; -fx-background-color: #f1f5ff;"));
            rowBox.setOnMouseExited(e -> rowBox
                    .setStyle("-fx-border-color: #ececec; -fx-border-width: 0 0 1 0; -fx-background-color: white;"));

            rowBox.getChildren().addAll(
                    createCenteredCell(row[0]),
                    createPatientCell(row[6], row[1]),
                    createCenteredCell(row[2]),
                    createCenteredCell(row[3]),
                    createCenteredCell(row[4]),
                    createTypeTag(row[5]),
                    createActions());
            rows.getChildren().add(rowBox);
        }

        // Pagination Footer
        HBox footer = new HBox(10);
        footer.setPadding(new Insets(15, 20, 15, 20));
        footer.setAlignment(Pos.CENTER_LEFT);
        Label pageInfo = new Label("Showing Page 1 of 1");
        pageInfo.setStyle("-fx-font-size: 14px;");
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        Button prev = new Button("Previous");
        Button page = new Button("1");
        Button next = new Button("Next");

        prev.setStyle("-fx-background-color: white; -fx-border-color: #d0d0d0; -fx-padding: 5 15;");
        next.setStyle("-fx-background-color: white; -fx-border-color: #d0d0d0; -fx-padding: 5 15;");
        page.setStyle("-fx-background-color: #5e6dfd; -fx-text-fill: white; -fx-padding: 5 15;");
        footer.getChildren().addAll(pageInfo, spacer, prev, page, next);

        VBox fullContent = new VBox(title, header, rows, footer, createPatientCards());
        fullContent.setSpacing(10);
        fullContent.setPadding(new Insets(0,20,0,20));

        ScrollPane scrollPane = new ScrollPane(fullContent);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: #f9f9f9;");

        return scrollPane;
    }

    private StackPane createCenteredCell(String content) {
        Label label = new Label(content);
        label.setStyle("-fx-font-size: 16px;");
        StackPane cell = new StackPane(label);
        cell.setAlignment(Pos.CENTER_LEFT);
        HBox.setHgrow(cell, Priority.ALWAYS);
        return cell;
    }

    private HBox createPatientCell(String imagePath, String name) {
        Image image;
        try {
            image = new Image(AppointmentsView.class.getResource(imagePath).toExternalForm());
        } catch (Exception e) {
            image = new Image("https://via.placeholder.com/40");
        }

        ImageView imageView = new ImageView(image);
        imageView.setFitWidth(40);
        imageView.setFitHeight(40);
        imageView.setClip(new Circle(20, 20, 20));

        Label nameLabel = new Label(name);
        nameLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: 600;");

        HBox hBox = new HBox(10, imageView, nameLabel);
        hBox.setAlignment(Pos.CENTER_LEFT);
        HBox.setHgrow(hBox, Priority.ALWAYS);
        return hBox;
    }

    private HBox createTypeTag(String type) {
        Label tag = new Label(type);
        tag.setStyle("-fx-font-size: 14px; -fx-font-weight: 500; -fx-background-radius: 5; -fx-padding: 3 10;");
        if (type.equals("General")) {
            tag.setStyle(tag.getStyle() + "-fx-background-color: #fff4e5; -fx-text-fill: #f5a623;");
        } else {
            tag.setStyle(tag.getStyle() + "-fx-background-color: #eef0ff; -fx-text-fill: #6b7bff;");
        }
        HBox box = new HBox(tag);
        box.setAlignment(Pos.CENTER_LEFT);
        HBox.setHgrow(box, Priority.ALWAYS);
        return box;
    }

    private HBox createActions() {
        Button reject = new Button("Reject");
        Button accept = new Button("Accept");

        String baseStyle = "-fx-background-color: #d4c7f0ff;" +
                "-fx-border-color: #af34e0ff;" +
                "-fx-border-width: 1;" +
                "-fx-background-radius: 6;" +
                "-fx-font-size: 13px;" +
                "-fx-font-family: 'Arial';" +
                "-fx-text-fill: black;" +
                "-fx-padding: 6 16;" +
                "-fx-min-width: 80px;" +
                "-fx-alignment: center;" +
                "-fx-cursor: hand;";

        reject.setStyle(baseStyle);
        accept.setStyle(baseStyle);

        HBox box = new HBox(10);
        box.setAlignment(Pos.CENTER);
        box.setPadding(new Insets(0, 10, 0, 10));
        HBox.setHgrow(box, Priority.ALWAYS);

        // Add buttons initially
        box.getChildren().addAll(reject, accept);

        // Create accepted/rejected wrappers with same layout
        Label acceptedLabel = new Label("        ✔ Accepted          ");
        acceptedLabel.setStyle("-fx-text-fill: green; -fx-font-size: 14px; -fx-font-weight: bold;");
        HBox acceptedBox = new HBox(acceptedLabel);
        acceptedBox.setAlignment(Pos.CENTER);
        acceptedBox.setPadding(new Insets(0, 10, 0, 10));
        HBox.setHgrow(acceptedBox, Priority.ALWAYS);

        Label rejectedLabel = new Label("        ✖ Rejected            ");
        rejectedLabel.setStyle("-fx-text-fill: red; -fx-font-size: 14px; -fx-font-weight: bold;");
        HBox rejectedBox = new HBox(rejectedLabel);
        rejectedBox.setAlignment(Pos.CENTER);
        rejectedBox.setPadding(new Insets(0, 10, 0, 10));
        HBox.setHgrow(rejectedBox, Priority.ALWAYS);

        accept.setOnAction(e -> {
            box.getChildren().setAll(acceptedBox);
        });

        reject.setOnAction(e -> {
            box.getChildren().setAll(rejectedBox);
        });

        return box;
    }

    private HBox createTableHeader() {
        String[] headers = { "#", "Patient Name", "Age", "Time", "Diagnosis", "Type", "               Actions" };
        HBox headerRow = new HBox();
        headerRow.setStyle("-fx-background-color: #5e6dfd; -fx-background-radius: 8 8 0 0;");
        headerRow.setPadding(new Insets(10));
        headerRow.setSpacing(10);
        headerRow.setPrefWidth(Double.MAX_VALUE);

        for (String h : headers) {
            Label label = new Label(h);
            label.setTextFill(Color.WHITE);
            label.setFont(Font.font("System", FontWeight.BOLD, 18));
            StackPane wrapper = new StackPane(label);
            wrapper.setAlignment(Pos.CENTER_LEFT);
            HBox.setHgrow(wrapper, Priority.ALWAYS);
            headerRow.getChildren().add(wrapper);
        }

        return headerRow;
    }

    private VBox createPatientCards() {
        VBox container = new VBox(20);
        container.setPadding(new Insets(40, 20, 40, 20));

        HBox topBar = new HBox(10);
        topBar.setAlignment(Pos.CENTER_LEFT);
        Label sectionTitle = new Label("My Patients List");
        sectionTitle.setFont(Font.font("System", FontWeight.BOLD, 24));
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        ToggleGroup group = new ToggleGroup();
        ToggleButton activeBtn = new ToggleButton("Active Patients");
        ToggleButton inactiveBtn = new ToggleButton("Inactive Patients");
        activeBtn.setToggleGroup(group);
        inactiveBtn.setToggleGroup(group);
        activeBtn.setSelected(true);

        ToggleButton[] buttons = { activeBtn, inactiveBtn };
        for (ToggleButton btn : buttons) {
            btn.setPrefHeight(42);
            btn.setPrefWidth(180);
            btn.setStyle("-fx-background-color: #dfe2ff; -fx-text-fill: #333;" +
                    "-fx-font-size: 15px; -fx-font-weight: 600; -fx-background-radius: 8;" +
                    "-fx-border-color: #5e6dfd; -fx-border-width: 2;");
        }

        topBar.getChildren().addAll(sectionTitle, spacer, activeBtn, inactiveBtn);

        TilePane tilePane = new TilePane(20, 20);
        tilePane.setPrefColumns(3);
        tilePane.setTileAlignment(Pos.TOP_CENTER);
        tilePane.setAlignment(Pos.CENTER);

        String[][] activeData = {
                { "#PT0001", "Janine Gomez", "32", "Female", "O+", "/Assets/PrescriptionPageImages/patient1.png" },
                { "#PT0002", "Graciela Chase", "39", "Female", "B+", "/Assets/PrescriptionPageImages/patient2.png" },
                { "#PT0003", "Rose Lindsey", "32", "Female", "AB+", "/Assets/PrescriptionPageImages/patient3.png" },
                { "#PT0004", "Alba Mathews", "65", "Female", "A-", "/Assets/PrescriptionPageImages/patient4.png" },
                { "#PT0005", "Jacob Calderon", "23", "Male", "O-", "/Assets/PrescriptionPageImages/patient5.png" },
                { "#PT0006", "Cyrus Henson", "48", "Male", "B+", "/Assets/PrescriptionPageImages/patient2.png" },
                { "#PT0002", "Graciela Chase", "39", "Female", "B+", "/Assets/PrescriptionPageImages/patient3.png" },
                { "#PT0003", "Rose Lindsey", "32", "Female", "AB+", "/Assets/PrescriptionPageImages/patient1.png" },
        };

        String[][] inactiveData = {
                { "#PT0003", "Rose Lindsey", "32", "Female", "AB+", "/Assets/PrescriptionPageImages/patient3.png" },
                { "#PT0004", "Alba Mathews", "65", "Female", "A-", "/Assets/PrescriptionPageImages/patient4.png" },
                { "#PT0001", "Janine Gomez", "32", "Female", "O+", "/Assets/PrescriptionPageImages/patient3.png" },
                { "#PT0002", "Graciela Chase", "39", "Female", "B+", "/Assets/PrescriptionPageImages/patient2.png" },
                { "#PT0001", "Janine Gomez", "32", "Female", "O+", "/Assets/PrescriptionPageImages/patient4.png" },
                { "#PT0001", "Janine Gomez", "32", "Female", "O+", "/Assets/PrescriptionPageImages/patient2.png" },
                { "#PT0002", "Graciela Chase", "39", "Female", "B+", "/Assets/PrescriptionPageImages/patient4.png" },
                { "#PT0003", "Rose Lindsey", "32", "Female", "AB+", "/Assets/PrescriptionPageImages/patient1.png" },
        };

        Runnable loadCards = () -> {
            tilePane.getChildren().clear();
            String[][] selected = activeBtn.isSelected() ? activeData : inactiveData;
            for (String[] p : selected) {
                VBox card = new VBox(10);
                card.setStyle("-fx-background-color: white; -fx-border-color: #dcdcdc; -fx-border-radius: 10;" +
                        "-fx-padding: 15; -fx-background-radius: 10; -fx-effect: dropshadow(gaussian, #babcc3ff, 10, 0.3, 0, 4);");
                card.setPrefWidth(300);

                Image img;
                try {
                    img = new Image(AppointmentsView.class.getResource(p[5]).toExternalForm());
                } catch (Exception e) {
                    img = new Image("https://via.placeholder.com/60");
                }

                ImageView iv = new ImageView(img);
                iv.setFitWidth(60);
                iv.setFitHeight(60);
                iv.setClip(new Circle(30, 30, 30));

                Label id = new Label(p[0]);
                id.setTextFill(Color.web("#5e6dfd"));
                id.setFont(Font.font("System", FontWeight.NORMAL, 13));

                Label name = new Label(p[1]);
                name.setFont(Font.font("System", FontWeight.BOLD, 16));

                Label info = new Label("Age: " + p[2] + "   " + p[3] + "   " + p[4]);
                info.setFont(Font.font(14));

                Label diagnosis = new Label("Diagnosis");
                diagnosis.setFont(Font.font("System", FontWeight.BOLD, 14));
                diagnosis.setTextFill(Color.web("#3246D3"));

                Label desc = new Label("The process of identifying a disease, condition, ...");
                desc.setFont(Font.font(13));
                desc.setWrapText(true);

                Label lastVisit = new Label("Last Visit: 06/06/2024 at 2:30PM");
                lastVisit.setFont(Font.font("System", FontPosture.ITALIC, 12));
                lastVisit.setTextFill(Color.web("#5e6dfd"));

                card.getChildren().addAll(iv, id, name, info, new Separator(), diagnosis, desc, lastVisit);
                tilePane.getChildren().add(card);
            }
        };

        activeBtn.setOnAction(e -> loadCards.run());
        inactiveBtn.setOnAction(e -> loadCards.run());

        loadCards.run();
        container.getChildren().addAll(topBar, tilePane);
        return container;
    }
}