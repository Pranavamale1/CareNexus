// package home.Home;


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

//     public static Parent getView() {
//         VBox card = new VBox();
//         card.setStyle("-fx-background-color: white; -fx-background-radius: 12; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 2);");
//         card.setPadding(new Insets(0));

//         Label title = new Label("Appointments");
//         title.setFont(Font.font("System", FontWeight.BOLD, 25));
//         title.setPadding(new Insets(20, 20, 10, 20));

//         HBox header = createTableHeader();

//         String[][] data = {
//             {"001", "Willian Mathews", "21", "   10:30AM", "Heart Attack", "General", "/Assets/Images/patient1.png"},
//             {"002", "Adam Bradley", "   36", "     10:45AM", "Diabetes", "Consulting", "/Assets/Images/patient2.png"},
//             {"003", "Mayra Hatfield", " 82", "   11:00AM", "Chancroid", "General", "/Assets/Images/patient3.png"},
//             {"004", "Nicole Sellers", "   29", "      11:15AM", "Pediatric", "Consulting", "/Assets/Images/patient4.png"},
//             {"005", "Roseann Kane", "   58", "      11:45AM", "Alphaviruses", "General", "/Assets/Images/patient5.png"},
//         };

//         VBox rows = new VBox(0);
//         rows.setPadding(new Insets(0));

//         for (String[] row : data) {
//             HBox rowBox = new HBox(10);
//             rowBox.setPadding(new Insets(12, 10, 12, 10));
//             rowBox.setStyle("-fx-border-color: #ececec; -fx-border-width: 0 0 1 0; -fx-background-color: white;");
//             rowBox.setOnMouseEntered(e -> rowBox.setStyle("-fx-border-color: #ececec; -fx-border-width: 0 0 1 0; -fx-background-color: #f1f5ff;"));
//             rowBox.setOnMouseExited(e -> rowBox.setStyle("-fx-border-color: #ececec; -fx-border-width: 0 0 1 0; -fx-background-color: white;"));

//             rowBox.getChildren().addAll(
//                 createCenteredCell(row[0]),
//                 createPatientCell(row[6], row[1]),
//                 createCenteredCell(row[2]),
//                 createCenteredCell(row[3]),
//                 createCenteredCell(row[4]),
//                 createTypeTag(row[5]),
//                 createActions()
//             );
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

//         VBox fullContent = new VBox(title, header, rows, footer, createPatientCards());
//         fullContent.setSpacing(10);

//         ScrollPane scrollPane = new ScrollPane(fullContent);
//         scrollPane.setFitToWidth(true);
//         scrollPane.setStyle("-fx-background-color: #f9f9f9;");

//         return scrollPane;
//     }

//     private static StackPane createCenteredCell(String content) {
//         Label label = new Label(content);
//         label.setStyle("-fx-font-size: 16px;");
//         StackPane cell = new StackPane(label);
//         cell.setAlignment(Pos.CENTER_LEFT);
//         HBox.setHgrow(cell, Priority.ALWAYS);
//         return cell;
//     }

//     private static HBox createPatientCell(String imagePath, String name) {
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

//     private static HBox createTypeTag(String type) {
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

//     private static HBox createActions() {
//     Button reject = new Button("Reject");
//     Button accept = new Button("Accept");

//     String baseStyle = "-fx-background-color: #d4c7f0ff;" +
//             "-fx-border-color: #af34e0ff;" +
//             "-fx-border-width: 1;" +
//             "-fx-background-radius: 6;" +
//             "-fx-font-size: 13px;" +
//             "-fx-font-family: 'Arial';" +
//             "-fx-text-fill: black;" +
//             "-fx-padding: 6 16;" +
//             "-fx-min-width: 80px;" +
//             "-fx-alignment: center;" +
//             "-fx-cursor: hand;";

//     reject.setStyle(baseStyle);
//     accept.setStyle(baseStyle);

//     HBox box = new HBox(10);
//     box.setAlignment(Pos.CENTER);
//     box.setPadding(new Insets(0, 10, 0, 10));
//     HBox.setHgrow(box, Priority.ALWAYS);

//     // Add buttons initially
//     box.getChildren().addAll(reject, accept);

//     // Create accepted/rejected wrappers with same layout
//     Label acceptedLabel = new Label("        ✔ Accepted          ");
//     acceptedLabel.setStyle("-fx-text-fill: green; -fx-font-size: 14px; -fx-font-weight: bold;");
//     HBox acceptedBox = new HBox(acceptedLabel);
//     acceptedBox.setAlignment(Pos.CENTER);
//     acceptedBox.setPadding(new Insets(0, 10, 0, 10));
//     HBox.setHgrow(acceptedBox, Priority.ALWAYS);

//     Label rejectedLabel = new Label("        ✖ Rejected            ");
//     rejectedLabel.setStyle("-fx-text-fill: red; -fx-font-size: 14px; -fx-font-weight: bold;");
//     HBox rejectedBox = new HBox(rejectedLabel);
//     rejectedBox.setAlignment(Pos.CENTER);
//     rejectedBox.setPadding(new Insets(0, 10, 0, 10));
//     HBox.setHgrow(rejectedBox, Priority.ALWAYS);

//     accept.setOnAction(e -> {
//         box.getChildren().setAll(acceptedBox);
//     });

//     reject.setOnAction(e -> {
//         box.getChildren().setAll(rejectedBox);
//     });

//     return box;
//     }


//     private static HBox createTableHeader() {
//         String[] headers = {"#", "Patient Name", "Age", "Time", "Diagnosis", "Type","               Actions"};
//         HBox headerRow = new HBox();
//         headerRow.setStyle("-fx-background-color: #5e6dfd; -fx-background-radius: 8 8 0 0;");
//         headerRow.setPadding(new Insets(10));
//         headerRow.setSpacing(10);
//         headerRow.setPrefWidth(Double.MAX_VALUE);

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

//     private static VBox createPatientCards() {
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

//         ToggleButton[] buttons = {activeBtn, inactiveBtn};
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
//             {"#PT0001", "Janine Gomez", "32", "Female", "O+", "/Assets/Images/patient1.png"},
//         {"#PT0002", "Graciela Chase", "39", "Female", "B+", "/Assets/Images/patient2.png"},
//         {"#PT0003", "Rose Lindsey", "32", "Female", "AB+", "/Assets/Images/patient3.png"},
//         {"#PT0004", "Alba Mathews", "65", "Female", "A-", "/Assets/Images/patient4.png"},
//         {"#PT0005", "Jacob Calderon", "23", "Male", "O-", "/Assets/Images/patient5.png"},
//         {"#PT0006", "Cyrus Henson", "48", "Male", "B+", "/Assets/Images/patient6.png"},
//         {"#PT0002", "Graciela Chase", "39", "Female", "B+", "/Assets/Images/patient2.png"},
//         {"#PT0003", "Rose Lindsey", "32", "Female", "AB+", "/Assets/Images/patient3.png"},
//         };

//         String[][] inactiveData = {
//             {"#PT0003", "Rose Lindsey", "32", "Female", "AB+", "/Assets/Images/patient3.png"},
//         {"#PT0004", "Alba Mathews", "65", "Female", "A-", "/Assets/Images/patient4.png"},
//         {"#PT0001", "Janine Gomez", "32", "Female", "O+", "/Assets/Images/patient1.png"},
//         {"#PT0002", "Graciela Chase", "39", "Female", "B+", "/Assets/Images/patient2.png"},
//         {"#PT0001", "Janine Gomez", "32", "Female", "O+", "/Assets/Images/patient1.png"},
//         {"#PT0001", "Janine Gomez", "32", "Female", "O+", "/Assets/Images/patient1.png"},
//         {"#PT0002", "Graciela Chase", "39", "Female", "B+", "/Assets/Images/patient2.png"},
//         {"#PT0003", "Rose Lindsey", "32", "Female", "AB+", "/Assets/Images/patient3.png"},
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


package home.Home;


import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class AppointmentsView {

    public Parent getView() {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #111111;");

        HBox tabBar = new HBox(20);
        tabBar.setPadding(new Insets(20));
        tabBar.setAlignment(Pos.CENTER_LEFT);

        Button btnUpcoming = new Button("Upcoming");
        Button btnRecent = new Button("Recent");
        Button btnPending = new Button("Pending");
        Button btnCancelled = new Button("Cancelled");

        btnUpcoming.setStyle(buttonStyle("#2196F3"));
        btnRecent.setStyle(buttonStyle("#8403f4ff"));
        btnPending.setStyle(buttonStyle("#FFC107"));
        btnCancelled.setStyle(buttonStyle("#0df480ff"));

        tabBar.getChildren().addAll(btnUpcoming, btnRecent, btnPending, btnCancelled);
        tabBar.setStyle("-fx-background-color:white;");

        VBox contentBox = new VBox(25);
        contentBox.setAlignment(Pos.TOP_CENTER);
        contentBox.setPadding(new Insets(10, 0, 30, 0));

        ScrollPane scroll = new ScrollPane(contentBox);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background-color:white;");

        btnUpcoming.setOnAction(e -> {
            contentBox.getChildren().clear();
            contentBox.getChildren().addAll(
                createCard("Dr. Meena Shah", "MBBS, MD", "Cardiologist", "Nexus Heart Care", "APT-1001", "Ayaan Verma", "24 July 2025", "10:30 AM", 4.7, 120, "Confirmed", "₹1200", true, true, "upcoming"),
                createCard("Dr. Rajiv Nair", "MBBS, MS", "Orthopedic", "City Bone Clinic", "APT-1002", "Rohan Desai", "25 July 2025", "11:00 AM", 4.5, 98, "Confirmed", "₹950", true, true, "upcoming"),
                createCard("Dr. Anjali Verma", "MBBS, DGO", "Gynecologist", "Women's Wellness Center", "APT-1003", "Swati Joshi", "26 July 2025", "09:45 AM", 4.9, 200, "Confirmed", "₹1400", true, true, "upcoming"),
                createCard("Dr. Ravi Gupta", "MBBS, MD", "General Physician", "Green Valley Clinic", "APT-1004", "Mohit Sharma", "27 July 2025", "02:00 PM", 4.2, 75, "Confirmed", "₹700", true, true, "upcoming")
            );
        });

        btnRecent.setOnAction(e -> {
            contentBox.getChildren().clear();
            contentBox.getChildren().addAll(
                createCard("Dr. Sameer Rathi", "MBBS, MD", "Physician", "Sunshine Hospital", "APT-1005", "Priya Kulkarni", "18 July 2025", "03:00 PM", 4.6, 132, "Completed", "₹800", true, false, "recent"),
                createCard("Dr. Pooja Malhotra", "MBBS, MS", "ENT Specialist", "Care ENT Clinic", "APT-1006", "Shreya Pillai", "17 July 2025", "12:30 PM", 4.8, 165, "Completed", "₹1000", true, false, "recent"),
                createCard("Dr. Deepak Rao", "MBBS, DM", "Neurologist", "NeuroPlus", "APT-1007", "Rahul Patil", "16 July 2025", "01:15 PM", 4.4, 89, "Completed", "₹2000", true, false, "recent"),
                createCard("Dr. Kavita Singh", "MBBS, MS", "Dermatologist", "SkinGlow Clinic", "APT-1008", "Ananya Jain", "15 July 2025", "10:00 AM", 4.7, 110, "Completed", "₹850", true, false, "recent")
            );
        });

        btnPending.setOnAction(e -> {
            contentBox.getChildren().clear();
            contentBox.getChildren().addAll(
                createCard("Dr. Kavita Menon", "MBBS", "Dermatologist", "SkinGlow Clinic", "APT-1009", "Sahil Anand", "27 July 2025", "10:00 AM", 4.7, 110, "Pending", "₹850", false, false, "pending"),
                createCard("Dr. Arjun Das", "MBBS, MS", "Urologist", "UroLife Hospital", "APT-1010", "Naina Sinha", "28 July 2025", "11:15 AM", 4.1, 60, "Pending", "₹1800", false, false, "pending"),
                createCard("Dr. Sneha Pillai", "MBBS, DNB", "Psychiatrist", "MindCare Center", "APT-1011", "Reema Bhatt", "29 July 2025", "04:00 PM", 4.9, 95, "Pending", "₹1100", false, false, "pending"),
                createCard("Dr. Anil Kumar", "MBBS, MD", "Pulmonologist", "BreatheWell Clinic", "APT-1012", "Omkar Gupta", "30 July 2025", "11:45 AM", 4.3, 80, "Pending", "₹900", false, false, "pending")
            );
        });

        btnCancelled.setOnAction(e -> {
            contentBox.getChildren().clear();
            contentBox.getChildren().addAll(
                createCard("Dr. Tarun Kaul", "MBBS, MS", "Surgeon", "City Surgical Center", "APT-1013", "Ishaan Varma", "15 July 2025", "09:00 AM", 4.5, 100, "Cancelled", "₹1000", false, false, "cancelled"),
                createCard("Dr. Nisha Shetty", "MBBS, MD", "Pediatrician", "Child Health Hub", "APT-1014", "Simran Kaur", "14 July 2025", "10:30 AM", 4.6, 130, "Cancelled", "₹950", false, false, "cancelled"),
                createCard("Dr. Amit Grover", "MBBS, DNB", "Radiologist", "ImageScan Diagnostics", "APT-1015", "Vikram Singh", "13 July 2025", "02:00 PM", 4.4, 90, "Cancelled", "₹800", false, false, "cancelled"),
                createCard("Dr. Seema Joshi", "MBBS, MD", "Endocrinologist", "LifeCare Hospital", "APT-1016", "Kirti Rao", "12 July 2025", "03:30 PM", 4.7, 140, "Cancelled", "₹1200", false, false, "cancelled")
            );
        });

        btnUpcoming.fire();

        root.setTop(tabBar);
        root.setCenter(scroll);
        root.setStyle("-fx-background-color: #edf0f5ff;");
        return root;
    }

    // For tab buttons
    private String buttonStyle(String bgColor) {
        return "-fx-background-color: " + bgColor + "; -fx-text-fill: white; -fx-font-size: 14px; -fx-padding: 8px 20px; -fx-background-radius: 10;";
    }

    // Create the main card for the doctor/appointment
    // Create the main card for the doctor/appointment
private VBox createCard(String name, String qualification, String specialization, String hospital,
                        String appointmentId, String patientName, String date, String time, double rating, int reviewCount, String status, String amount, boolean chat, boolean prescriptionOrCancel, String category) {
    VBox cardContainer = new VBox(10);
    cardContainer.setPadding(new Insets(16));
    cardContainer.setMaxWidth(750);
    cardContainer.setStyle("-fx-background-color: white; -fx-border-color: #0D47A1; -fx-border-width: 2.5; -fx-border-radius: 16; -fx-background-radius: 16;");

    HBox card = new HBox(18);
    card.setAlignment(Pos.CENTER_LEFT);

    // Image section
    ImageView profileImage = new ImageView();
    try {
        String imageName = name.replace("Dr. ", "").replaceAll(" ", "_").toLowerCase();
        Image img = new Image("file:images/" + imageName + ".png", 72, 72, true, true);
        profileImage.setImage(img);
    } catch (Exception ex) {
        Image placeholder = new Image("file:images/doctor2.png", 72, 72, true, true);
        profileImage.setImage(placeholder);
    }
    profileImage.setFitWidth(72);
    profileImage.setFitHeight(72);
    profileImage.setStyle("-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 4, 0.3, 0, 1); -fx-background-radius: 12; -fx-border-radius: 12;");

    VBox infoBox = new VBox(6);
    infoBox.setAlignment(Pos.TOP_LEFT);

    // Top row: Name and Date/Time
    HBox nameRow = new HBox(20);
    nameRow.setAlignment(Pos.BASELINE_LEFT);
    nameRow.getChildren().addAll(
        styledText(name, 18, true),
        styledText("Date: " + date, 13, false),
        styledText("Time: " + time, 13, false)
    );

    infoBox.getChildren().addAll(
        nameRow,
        styledText(qualification + " - " + specialization, 14, false),
        styledText("Hospital: " + hospital, 14, false),
        styledText("Appointment ID: " + appointmentId, 13, false),
        styledText("Status: " + status, 13, false),
        styledText("Paid: " + amount, 13, false)
    );

    // Review section
    HBox reviewsBox = new HBox(3);
    int fullStars = (int) rating;
    boolean halfStar = (rating - fullStars) >= 0.5;
    for (int i = 0; i < fullStars; i++) {
        Label star = new Label("\u2605");
        star.setTextFill(Color.web("#FFD700"));
        star.setFont(Font.font("Arial", FontWeight.BOLD, 13));
        reviewsBox.getChildren().add(star);
    }
    if (halfStar) {
        Label star = new Label("\u2BEA");
        star.setTextFill(Color.web("#FFD700"));
        star.setFont(Font.font("Arial", FontWeight.BOLD, 13));
        reviewsBox.getChildren().add(star);
    }
    int emptyStars = 5 - fullStars - (halfStar ? 1 : 0);
    for (int i = 0; i < emptyStars; i++) {
        Label star = new Label("\u2606");
        star.setTextFill(Color.web("#FFD700"));
        star.setFont(Font.font("Arial", FontWeight.BOLD, 13));
        reviewsBox.getChildren().add(star);
    }
    reviewsBox.getChildren().add(styledText("(" + reviewCount + " reviews)", 12, false));
    infoBox.getChildren().add(reviewsBox);

    card.getChildren().addAll(profileImage, infoBox);

    // Action Buttons
    HBox buttons = new HBox(15);
    buttons.setAlignment(Pos.CENTER_LEFT);
    switch (category) {
        case "upcoming" -> {
            Button chatBtn = new Button("Chat");
            chatBtn.setStyle(buttonStyleCustom("#4CAF50"));
            Button cancelBtn = new Button("Cancel");
            cancelBtn.setStyle(buttonStyleCustom("#2196F3"));
            buttons.getChildren().addAll(chatBtn, cancelBtn);
        }
        case "recent" -> {
            Button chatBtn = new Button("Chat");
            chatBtn.setStyle(buttonStyleCustom("#4CAF50"));
            Button viewBtn = new Button("View Prescription");
            viewBtn.setStyle(buttonStyleCustom("#2196F3"));
            buttons.getChildren().addAll(chatBtn, viewBtn);
        }
        case "pending" -> {
            Label pending = styledText("Awaiting Confirmation", 14, true);
            pending.setTextFill(Color.web("#ff9500"));
            buttons.getChildren().add(pending);
        }
        case "cancelled" -> {
            Label cancelled = styledText("Cancelled", 14, true);
            cancelled.setTextFill(Color.web("#7e7e7e"));
            buttons.getChildren().add(cancelled);
        }
    }

    cardContainer.getChildren().addAll(card, buttons);
    return cardContainer;
}

    private String buttonStyleCustom(String bgColor) {
        return "-fx-background-color: " + bgColor + "; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 6 16;";
    }

    private Label styledText(String text, int size, boolean bold) {
        Label lbl = new Label(text);
        lbl.setFont(Font.font("Arial", bold ? FontWeight.BOLD : FontWeight.NORMAL, size));
        lbl.setTextFill(Color.web("#111111"));
        return lbl;
    }
}