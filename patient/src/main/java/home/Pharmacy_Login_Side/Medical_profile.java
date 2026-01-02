// // package home.Pharmacy_Login_Side;

// // import javafx.geometry.Insets;
// // import javafx.geometry.Pos;
// // //import javafx.scene.Scene;
// // import javafx.scene.control.*;
// // import javafx.scene.image.Image;
// // import javafx.scene.image.ImageView;
// // import javafx.scene.layout.*;
// // import javafx.scene.paint.Color;
// // import javafx.scene.shape.Rectangle;
// // import javafx.scene.text.Font;
// // import javafx.scene.text.FontWeight;
// // import javafx.stage.FileChooser;

// // import java.io.File;
// // import java.util.HashMap;
// // import java.util.List;
// // import java.util.Map;

// // import com.google.cloud.firestore.QueryDocumentSnapshot;

// // import home.dao.FirebasePatient;
// // import home.dao.FirebasePharmacy;

// // // ... [package and imports remain unchanged]

// // public class Medical_profile {
// //         Map<String,Object> pharmacyProfile = new HashMap<>();
// //          FirebasePharmacy fPharmacy = new FirebasePharmacy();

// //          FirebasePatient fp = new FirebasePatient();

// //         private static VBox editPopup;
// //         private static Label nameLabel, phoneLabel, emailLabel, addressLabel, GenderLabel,ageLabel;
// //         private static VBox certCard;

// //         public VBox getModernProfileLayout() {
// //                 VBox root = new VBox(20);
// //                 root.setPadding(new Insets(30));
// //                 root.setStyle("-fx-background-color: #ffffff;");

// //                 // ===== Top Row =====
// //                 HBox topRow = new HBox(20);
// //                 topRow.setAlignment(Pos.CENTER_LEFT);
// //                 topRow.setPrefWidth(1500);

// //                 // -- Personal Info Card --
// //                 VBox personalInfoCard = new VBox(15);
// //                 personalInfoCard.setPadding(new Insets(20));
// //                 personalInfoCard.setStyle(
// //                                 "-fx-background-color: #f8fafc; -fx-border-color: #bfdbfe; -fx-border-radius: 20; -fx-background-radius: 20;");
// //                 personalInfoCard.setPrefHeight(200);
// //                 HBox.setHgrow(personalInfoCard, Priority.ALWAYS);

// //                 Label heading = new Label("👤 Personal Info ");
// //                 heading.setFont(Font.font("Arial", FontWeight.BOLD, 18));

// //                 nameLabel = new Label();
// //                 phoneLabel = new Label();
// //                 emailLabel = new Label();
// //                 addressLabel = new Label();
// //                 GenderLabel = new Label();
// //                 ageLabel = new Label();

// //                 VBox infoList = new VBox(10);
// //                 infoList.getChildren().addAll(
// //                                 makeInfoRow("https://cdn-icons-png.flaticon.com/512/1077/1077114.png", "Name:",
// //                                                 "",
// //                                                 nameLabel),
// //                                 makeInfoRow("https://cdn-icons-png.flaticon.com/512/126/126509.png", "Phone:",
// //                                                 "",
// //                                                 phoneLabel),
// //                                 makeInfoRow("https://cdn-icons-png.flaticon.com/512/561/561127.png", "Email:",
// //                                                 "", emailLabel),
// //                                 makeInfoRow("https://cdn-icons-png.flaticon.com/512/854/854878.png", "Address:",
// //                                                 "", addressLabel),
// //                                 makeInfoRow("https://cdn-icons-png.flaticon.com/512/599/599305.png", "Gender:",
// //                                                 "",
// //                                                 GenderLabel),
// //                                      makeInfoRow("https://cdn-icons-png.flaticon.com/512/3135/3135715.png", "Age:",
// //                                                 "",
// //                                                 ageLabel));            

// //                 personalInfoCard.getChildren().addAll(heading, infoList);

// //                 // -- Store Owner Image Box --
// //                 VBox imgBox = new VBox(10);
// //                 imgBox.setAlignment(Pos.CENTER);
// //                 imgBox.setStyle(
// //                                 "-fx-background-color: #f8fafc; -fx-border-color: #FF00FF; -fx-border-radius: 20; -fx-background-radius: 20;");
// //                 imgBox.setPadding(new Insets(0));
// //                 imgBox.setPrefWidth(180);

// //                 ImageView ownerImage = new ImageView(new Image("/Assets/DoctorCategoriesImages/panya2.jpg"));
// //                 ownerImage.setFitWidth(100);
// //                 ownerImage.setFitHeight(100);
// //                 ownerImage.setPreserveRatio(true);

// //                 Rectangle clip = new Rectangle(150, 150);
// //                 clip.setArcWidth(30);
// //                 clip.setArcHeight(30);
// //                 ownerImage.setClip(clip);

// //                 imgBox.getChildren().add(ownerImage);

// //                 // -- Action Buttons Box --
// //                 VBox rightMiniBox = new VBox(15);
// //                 rightMiniBox.setAlignment(Pos.TOP_CENTER);
// //                 rightMiniBox.setStyle(
// //                                 "-fx-background-color: #f8fafc; -fx-border-color: #bfdbfe; -fx-border-radius: 20; -fx-background-radius: 20;");
// //                 rightMiniBox.setPadding(new Insets(15));
// //                 rightMiniBox.setPrefWidth(220);

// //                 rightMiniBox.getChildren().addAll(
// //                                 createActionMiniBox("https://cdn-icons-png.flaticon.com/512/1828/1828911.png",
// //                                                 "Edit Profile"),
// //                                 createActionMiniBox("https://cdn-icons-png.flaticon.com/512/724/724933.png",
// //                                                 "Upload License"));

// //                 topRow.getChildren().addAll(personalInfoCard, imgBox, rightMiniBox);

// //                 // ===== Second Row =====
// //                 HBox secondRow = new HBox(20);
// //                 secondRow.setPrefWidth(1500);
// //                 secondRow.setMaxWidth(Double.MAX_VALUE);

// //                 certCard = makeCardWithIcon(
// //                                 "https://cdn-icons-png.flaticon.com/512/847/847969.png",
// //                                 "Certifications & Licenses",
// //                                 "✔ FDA Approved\n✔ Pharmacy Council Certified\n✔ ISO 9001:2015");

// //                 VBox awardsCard = makeCardWithIcon(
// //                                 "https://cdn-icons-png.flaticon.com/512/2583/2583447.png",
// //                                 "Awards & Achievements",
// //                                 "🏆 Best Pharmacy 2022\n🥇 Customer Choice Award\n🎖 ISO Excellence Award\n🌟 Local Health Hero");
// //                 awardsCard.setStyle(
// //                                 "-fx-background-color: #fef9c3; -fx-border-color: #fde047; -fx-border-radius: 15; -fx-background-radius: 15;");

// //                 VBox ratingsCard = makeCardWithIcon(
// //                                 "https://cdn-icons-png.flaticon.com/512/1484/1484878.png",
// //                                 "Ratings Summary",
// //                                 "★ 4.8 / 5\n👍 Highly Trusted by Locals\n💬 300+ Positive Reviews");
// //                 ratingsCard.setStyle(
// //                                 "-fx-background-color: #f3e8ff; -fx-border-color: #d8b4fe; -fx-border-radius: 15; -fx-background-radius: 15;");

// //                 secondRow.getChildren().addAll(certCard, awardsCard, ratingsCard);
// //                 secondRow.getChildren().forEach(node -> HBox.setHgrow(node, Priority.ALWAYS));

// //                 VBox container = new VBox(20, topRow, secondRow);
// //                 VBox.setVgrow(container, Priority.ALWAYS);

// //                 root.getChildren().add(container);

// //                 // Popup
// //                 editPopup = createEditPopup();
// //                 editPopup.setVisible(false);

// //                 StackPane layeredPane = new StackPane();
// //                 layeredPane.getChildren().addAll(root, editPopup);

// //                 return new VBox(layeredPane);

// //         }

// //         private static HBox makeInfoRow(String iconUrl, String label, String value, Label valueLabel) {
// //                 HBox row = new HBox(10);
// //                 row.setAlignment(Pos.CENTER_LEFT);

// //                 ImageView icon = new ImageView(new Image(iconUrl, 18, 18, true, true));
// //                 Label lbl = new Label(label);
// //                 lbl.setFont(Font.font("Arial", FontWeight.BOLD, 13));
// //                 valueLabel.setText(value);
// //                 valueLabel.setFont(Font.font("Arial", 13));

// //                 row.getChildren().addAll(icon, lbl, valueLabel);
// //                 return row;
// //         }

// //         private static VBox makeCardWithIcon(String iconUrl, String title, String content) {
// //                 VBox card = new VBox(10);
// //                 card.setPadding(new Insets(15));
// //                 card.setStyle(
// //                                 "-fx-background-color: #f0f9ff; -fx-border-color: #bae6fd; -fx-border-radius: 15; -fx-background-radius: 15;");
// //                 card.setPrefHeight(180);
// //                 card.setPrefWidth(420);

// //                 ImageView icon = new ImageView(new Image(iconUrl, 24, 24, true, true));
// //                 Label lblTitle = new Label(title);
// //                 lblTitle.setFont(Font.font("Arial", FontWeight.BOLD, 15));
// //                 Label lblContent = new Label(content);
// //                 lblContent.setFont(Font.font("Arial", 13));
// //                 lblContent.setTextFill(Color.DIMGRAY);

// //                 card.getChildren().addAll(icon, lblTitle, lblContent);
// //                 return card;
// //         }

// //         private static VBox makeMiniBox(String title, String value) {
// //                 VBox box = new VBox(5);
// //                 box.setAlignment(Pos.CENTER);
// //                 box.setPadding(new Insets(10));
// //                 box.setPrefWidth(100);
// //                 box.setStyle(
// //                                 "-fx-background-color: #e0f2fe; -fx-border-color: #7dd3fc; -fx-border-radius: 10; -fx-background-radius: 10;");

// //                 Label lblTitle = new Label(title);
// //                 lblTitle.setFont(Font.font("Arial", FontWeight.BOLD, 12));
// //                 Label lblValue = new Label(value);
// //                 lblValue.setFont(Font.font("Arial", 13));

// //                 box.getChildren().addAll(lblTitle, lblValue);
// //                 return box;
// //         }

// //         private static VBox createActionMiniBox(String iconUrl, String text) {
// //                 VBox box = new VBox(5);
// //                 box.setAlignment(Pos.CENTER);
// //                 box.setPadding(new Insets(10));
// //                 box.setPrefWidth(160);
// //                 box.setStyle(
// //                                 "-fx-background-color: #e0f2fe; -fx-border-color: #7dd3fc; -fx-border-radius: 10; -fx-background-radius: 10;");

// //                 ImageView icon = new ImageView(new Image(iconUrl, 20, 20, true, true));
// //                 Label label = new Label(text);
// //                 label.setFont(Font.font("Arial", 13));
// //                 box.getChildren().addAll(icon, label);

// //                 if (text.equals("Edit Profile")) {
// //                         box.setOnMouseClicked(e -> editPopup.setVisible(true));
// //                 } else if (text.equals("Upload License")) {
// //                         box.setOnMouseClicked(e -> {
// //                                 FileChooser fileChooser = new FileChooser();
// //                                 fileChooser.setTitle("Upload License or Certificate");
// //                                 fileChooser.getExtensionFilters().addAll(
// //                                                 new FileChooser.ExtensionFilter("Image Files", ".png", ".jpg", ".jpeg",
// //                                                                 ".gif", "*.bmp"));

// //                                 File selectedFile = fileChooser.showOpenDialog(null);
// //                                 if (selectedFile != null) {
// //                                         Image uploadedImage = new Image(selectedFile.toURI().toString(), 100, 100, true,
// //                                                         true);
// //                                         ImageView imageView = new ImageView(uploadedImage);

// //                                         Button deleteBtn = new Button("Delete");
// //                                         deleteBtn.setStyle("-fx-background-color: #ef4444; -fx-text-fill: white;");

// //                                         HBox uploadedRow = new HBox(10, imageView, deleteBtn);
// //                                         uploadedRow.setAlignment(Pos.CENTER_LEFT);
// //                                         uploadedRow.setPadding(new Insets(10));

// //                                         deleteBtn.setOnAction(ev -> certCard.getChildren().remove(uploadedRow));

// //                                         certCard.getChildren().add(uploadedRow);
// //                                 }
// //                         });
// //                 }

// //                 return box;
// //         }

// //         private   VBox createEditPopup() {

// //                 VBox popup = new VBox(10);
// //                 popup.setPadding(new Insets(20));
// //                 popup.setStyle(
// //                                 "-fx-background-color: white; -fx-border-color: #3b82f6; -fx-border-radius: 10; -fx-background-radius: 10;");
// //                 popup.setMaxWidth(400);
// //                 popup.setTranslateY(0);
// //                 popup.setAlignment(Pos.CENTER);

// //                 TextField nameField = new TextField(nameLabel.getText());
// //                 TextField phoneField = new TextField(phoneLabel.getText());
// //                 TextField emailField = new TextField(emailLabel.getText());
// //                 TextField addressField = new TextField(addressLabel.getText());
// //                 TextField genderField = new TextField(GenderLabel.getText());
// //                 TextField ageField = new TextField(ageLabel.getText()); 

// //                 VBox form = new VBox(8,
// //                                 new Label("Name:"), nameField,
// //                                 new Label("Phone:"), phoneField,
// //                                 new Label("Email:"), emailField,
// //                                 new Label("Address:"), addressField,
// //                                 new Label("Gender:"), genderField,
// //                                 new Label("Age:"),ageField
// //                                 );

// //                 HBox actions = new HBox(20);
// //                 actions.setAlignment(Pos.CENTER);

// //                 Button save = new Button("Save");
// //                 Button cancel = new Button("Cancel");

// //                 save.setOnAction(e -> {
// //                         nameLabel.setText(nameField.getText());
// //                         phoneLabel.setText(phoneField.getText());
// //                         emailLabel.setText(emailField.getText());
// //                         addressLabel.setText(addressField.getText());
// //                         GenderLabel.setText(genderField.getText());
// //                         ageLabel.setText(ageField.getText());

// //                         pharmacyProfile.put(Pharmacy_Profile_keys.name,nameField.getText().trim());
// //                         pharmacyProfile.put(Pharmacy_Profile_keys.Email,emailField.getText().trim());
// //                         pharmacyProfile.put(Pharmacy_Profile_keys.Phone,phoneField.getText().trim());
// //                         pharmacyProfile.put(Pharmacy_Profile_keys.address,addressField.getText().trim());
// //                         pharmacyProfile.put(Pharmacy_Profile_keys.Gender,genderField.getText().trim());
// //                          pharmacyProfile.put(Pharmacy_Profile_keys.age,ageField.getText().trim());

// //                          fPharmacy.PharmacyProfileData(pharmacyProfile);

// //                          try {
// //                                 System.out.print( fPharmacy.PharmacyDatafetch());
// //                                 System.out.println("Patient Data Fetched:"+fp.patientRegistrationDataFetch());
// //                         } catch (Exception e1) {
// //                                 // TODO Auto-generated catch block
// //                                 e1.printStackTrace();
// //                         }

// //                         popup.setVisible(false);

// //                 });

// //                 cancel.setOnAction(e -> popup.setVisible(false));
// //                 actions.getChildren().addAll(save, cancel);

// //                 popup.getChildren().addAll(form, actions);
// //                 return popup;
// //         }
// // }

// package home.Pharmacy_Login_Side;

// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.control.*;
// import javafx.scene.image.Image;
// import javafx.scene.image.ImageView;
// import javafx.scene.layout.*;
// import javafx.scene.paint.Color;
// import javafx.scene.shape.Rectangle;
// import javafx.scene.text.Font;
// import javafx.scene.text.FontWeight;
// import javafx.stage.FileChooser;
// import java.io.File;
// import java.util.HashMap;
// import java.util.Map;
// import home.dao.FirebasePharmacy;
// import home.keys.pharmacyRegistrationKeys;
// import home.modal.Pharmacy.PharmacyRegistrationModal;

// public class Medical_profile {
//         Map<String,Object> pharmacyProfileMap = new HashMap<>();
//         FirebasePharmacy fPharmacy = new FirebasePharmacy();
//         PharmacyRegistrationModal md = new PharmacyRegistrationModal();

//         private static VBox editPopup;
//         private static Label nameLabel, phoneLabel, emailLabel, addressLabel, licencLabel,qualificationLabel;
//         private static VBox certCard;
//         PharmacyRegistrationPage pr = new PharmacyRegistrationPage();

//         String userEmail;
//         Map<String,String> myMap;

//         public VBox getModernProfileLayout(Map<String, String> myMap,String userEmail) {
//                 this.myMap=myMap;
//                 this.userEmail = userEmail;

//                 System.out.println("Map in getModernProfileLayout : "+myMap);

//                 VBox root = new VBox(20);
//                 root.setPadding(new Insets(30));
//                 root.setStyle("-fx-background-color: #ffffff;");

//                 // ===== Top Row =====
//                 HBox topRow = new HBox(20);
//                 topRow.setAlignment(Pos.CENTER_LEFT);
//                 topRow.setPrefWidth(1500);

//                 // -- Personal Info Card --
//                 VBox personalInfoCard = new VBox(15);
//                 personalInfoCard.setPadding(new Insets(20));
//                 personalInfoCard.setStyle(
//                                 "-fx-background-color: #f8fafc; -fx-border-color: #bfdbfe; -fx-border-radius: 20; -fx-background-radius: 20;");
//                 personalInfoCard.setPrefHeight(200);
//                 HBox.setHgrow(personalInfoCard, Priority.ALWAYS);

//                 Label heading = new Label("👤 Personal Info ");
//                 heading.setFont(Font.font("Arial", FontWeight.BOLD, 18));

//                 nameLabel = new Label();
//                 phoneLabel = new Label();
//                 emailLabel = new Label();
//                 addressLabel = new Label();
//                 licencLabel = new Label();
//                 qualificationLabel = new Label();

//                 VBox infoList = new VBox(10);

//                 infoList.getChildren().addAll(
//                                 makeInfoRow("https://cdn-icons-png.flaticon.com/512/1077/1077114.png", "Name:",
//                                                 myMap.get("name"),
//                                                 nameLabel),
//                                 makeInfoRow("https://cdn-icons-png.flaticon.com/512/126/126509.png", "Phone:",
//                                                myMap.get("contact"),
//                                                 phoneLabel),
//                                 makeInfoRow("https://cdn-icons-png.flaticon.com/512/561/561127.png", "Email:",
//                                                 myMap.get("email"), emailLabel),
//                                 makeInfoRow("https://cdn-icons-png.flaticon.com/512/854/854878.png", "Pharmacy Name:",
//                                                 myMap.get("pharmacyName"), addressLabel),
//                                 makeInfoRow("https://cdn-icons-png.flaticon.com/512/599/599305.png", "Licence ID:",
//                                                 myMap.get("licence"),
//                                                 licencLabel),
//                                      makeInfoRow("https://cdn-icons-png.flaticon.com/512/3135/3135715.png", "Qualification:",
//                                                 myMap.get("qualification"),
//                                                 qualificationLabel));            

//                 personalInfoCard.getChildren().addAll(heading, infoList);

//                 // -- Store Owner Image Box --
//                 VBox imgBox = new VBox(10);
//                 imgBox.setAlignment(Pos.CENTER);
//                 imgBox.setStyle(
//                                 "-fx-background-color: #f8fafc; -fx-border-color: #FF00FF; -fx-border-radius: 20; -fx-background-radius: 20;");
//                 imgBox.setPadding(new Insets(0));
//                 imgBox.setPrefWidth(180);

//                 ImageView ownerImage = new ImageView(new Image("/Assets/DoctorCategoriesImages/panya2.jpg"));
//                 ownerImage.setFitWidth(100);
//                 ownerImage.setFitHeight(100);
//                 ownerImage.setPreserveRatio(true);

//                 Rectangle clip = new Rectangle(150, 150);
//                 clip.setArcWidth(30);
//                 clip.setArcHeight(30);
//                 ownerImage.setClip(clip);

//                 imgBox.getChildren().add(ownerImage);

//                 // -- Action Buttons Box --
//                 VBox rightMiniBox = new VBox(15);
//                 rightMiniBox.setAlignment(Pos.TOP_CENTER);
//                 rightMiniBox.setStyle(
//                                 "-fx-background-color: #f8fafc; -fx-border-color: #bfdbfe; -fx-border-radius: 20; -fx-background-radius: 20;");
//                 rightMiniBox.setPadding(new Insets(15));
//                 rightMiniBox.setPrefWidth(220);

//                 rightMiniBox.getChildren().addAll(
//                                 createActionMiniBox("https://cdn-icons-png.flaticon.com/512/1828/1828911.png",
//                                                 "Edit Profile"),
//                                 createActionMiniBox("https://cdn-icons-png.flaticon.com/512/724/724933.png",
//                                                 "Upload License"));

//                 topRow.getChildren().addAll(personalInfoCard, imgBox, rightMiniBox);

//                 // ===== Second Row =====
//                 HBox secondRow = new HBox(20);
//                 secondRow.setPrefWidth(1500);
//                 secondRow.setMaxWidth(Double.MAX_VALUE);

//                 certCard = makeCardWithIcon(
//                                 "https://cdn-icons-png.flaticon.com/512/847/847969.png",
//                                 "Certifications & Licenses",
//                                 "✔ FDA Approved\n✔ Pharmacy Council Certified\n✔ ISO 9001:2015");

//                 VBox awardsCard = makeCardWithIcon(
//                                 "https://cdn-icons-png.flaticon.com/512/2583/2583447.png",
//                                 "Awards & Achievements",
//                                 "🏆 Best Pharmacy 2022\n🥇 Customer Choice Award\n🎖 ISO Excellence Award\n🌟 Local Health Hero");
//                 awardsCard.setStyle(
//                                 "-fx-background-color: #fef9c3; -fx-border-color: #fde047; -fx-border-radius: 15; -fx-background-radius: 15;");

//                 VBox ratingsCard = makeCardWithIcon(
//                                 "https://cdn-icons-png.flaticon.com/512/1484/1484878.png",
//                                 "Ratings Summary",
//                                 "★ 4.8 / 5\n👍 Highly Trusted by Locals\n💬 300+ Positive Reviews");
//                 ratingsCard.setStyle(
//                                 "-fx-background-color: #f3e8ff; -fx-border-color: #d8b4fe; -fx-border-radius: 15; -fx-background-radius: 15;");

//                 secondRow.getChildren().addAll(certCard, awardsCard, ratingsCard);
//                 secondRow.getChildren().forEach(node -> HBox.setHgrow(node, Priority.ALWAYS));

//                 VBox container = new VBox(20, topRow, secondRow);
//                 VBox.setVgrow(container, Priority.ALWAYS);

//                 root.getChildren().add(container);

//                 // Popup
//                 editPopup = createEditPopup();
//                 editPopup.setVisible(false);

//                 StackPane layeredPane = new StackPane();
//                 layeredPane.getChildren().addAll(root, editPopup);

//                 return new VBox(layeredPane);

//         }

//         private static HBox makeInfoRow(String iconUrl, String label, String value, Label valueLabel) {
//                 HBox row = new HBox(10);
//                 row.setAlignment(Pos.CENTER_LEFT);

//                 ImageView icon = new ImageView(new Image(iconUrl, 18, 18, true, true));
//                 Label lbl = new Label(label);
//                 lbl.setFont(Font.font("Arial", FontWeight.BOLD, 13));
//                 valueLabel.setText(value);
//                 valueLabel.setFont(Font.font("Arial", 13));

//                 row.getChildren().addAll(icon, lbl, valueLabel);
//                 return row;
//         }

//         private static VBox makeCardWithIcon(String iconUrl, String title, String content) {
//                 VBox card = new VBox(10);
//                 card.setPadding(new Insets(15));
//                 card.setStyle(
//                                 "-fx-background-color: #f0f9ff; -fx-border-color: #bae6fd; -fx-border-radius: 15; -fx-background-radius: 15;");
//                 card.setPrefHeight(180);
//                 card.setPrefWidth(420);

//                 ImageView icon = new ImageView(new Image(iconUrl, 24, 24, true, true));
//                 Label lblTitle = new Label(title);
//                 lblTitle.setFont(Font.font("Arial", FontWeight.BOLD, 15));
//                 Label lblContent = new Label(content);
//                 lblContent.setFont(Font.font("Arial", 13));
//                 lblContent.setTextFill(Color.DIMGRAY);

//                 card.getChildren().addAll(icon, lblTitle, lblContent);
//                 return card;
//         }

//         private static VBox makeMiniBox(String title, String value) {
//                 VBox box = new VBox(5);
//                 box.setAlignment(Pos.CENTER);
//                 box.setPadding(new Insets(10));
//                 box.setPrefWidth(100);
//                 box.setStyle(
//                                 "-fx-background-color: #e0f2fe; -fx-border-color: #7dd3fc; -fx-border-radius: 10; -fx-background-radius: 10;");

//                 Label lblTitle = new Label(title);
//                 lblTitle.setFont(Font.font("Arial", FontWeight.BOLD, 12));
//                 Label lblValue = new Label(value);
//                 lblValue.setFont(Font.font("Arial", 13));

//                 box.getChildren().addAll(lblTitle, lblValue);
//                 return box;
//         }

//         private static VBox createActionMiniBox(String iconUrl, String text) {
//                 VBox box = new VBox(5);
//                 box.setAlignment(Pos.CENTER);
//                 box.setPadding(new Insets(10));
//                 box.setPrefWidth(160);
//                 box.setStyle(
//                                 "-fx-background-color: #e0f2fe; -fx-border-color: #7dd3fc; -fx-border-radius: 10; -fx-background-radius: 10;");

//                 ImageView icon = new ImageView(new Image(iconUrl, 20, 20, true, true));
//                 Label label = new Label(text);
//                 label.setFont(Font.font("Arial", 13));
//                 box.getChildren().addAll(icon, label);

//                 if (text.equals("Edit Profile")) {
//                         box.setOnMouseClicked(e -> editPopup.setVisible(true));
//                 } else if (text.equals("Upload License")) {
//                         box.setOnMouseClicked(e -> {
//                                 FileChooser fileChooser = new FileChooser();
//                                 fileChooser.setTitle("Upload License or Certificate");
//                                 fileChooser.getExtensionFilters().addAll(
//                                                 new FileChooser.ExtensionFilter("Image Files", ".png", ".jpg", ".jpeg",
//                                                                 ".gif", "*.bmp"));

//                                 File selectedFile = fileChooser.showOpenDialog(null);
//                                 if (selectedFile != null) {
//                                         Image uploadedImage = new Image(selectedFile.toURI().toString(), 100, 100, true,
//                                                         true);
//                                         ImageView imageView = new ImageView(uploadedImage);

//                                         Button deleteBtn = new Button("Delete");
//                                         deleteBtn.setStyle("-fx-background-color: #ef4444; -fx-text-fill: white;");

//                                         HBox uploadedRow = new HBox(10, imageView, deleteBtn);
//                                         uploadedRow.setAlignment(Pos.CENTER_LEFT);
//                                         uploadedRow.setPadding(new Insets(10));

//                                         deleteBtn.setOnAction(ev -> certCard.getChildren().remove(uploadedRow));

//                                         certCard.getChildren().add(uploadedRow);
//                                 }
//                         });
//                 }

//                 return box;
//         }

//         private   VBox createEditPopup() {

//                 VBox popup = new VBox(10);
//                 popup.setPadding(new Insets(20));
//                 popup.setStyle(
//                                 "-fx-background-color: white; -fx-border-color: #3b82f6; -fx-border-radius: 10; -fx-background-radius: 10;");
//                 popup.setMaxWidth(400);
//                 popup.setTranslateY(0);
//                 popup.setAlignment(Pos.CENTER);

//                 TextField nameField = new TextField(nameLabel.getText());
//                 TextField phoneField = new TextField(phoneLabel.getText());
//                 TextField emailField = new TextField(emailLabel.getText());
//                 TextField addressField = new TextField(addressLabel.getText());
//                 TextField licenceField = new TextField(licencLabel.getText());
//                 TextField qualificationField = new TextField(qualificationLabel.getText()); 

//                 VBox form = new VBox(8,
//                                 new Label("Name:"), nameField,
//                                 new Label("Phone:"), phoneField,
//                                 new Label("Email:"), emailField,
//                                 new Label("Address:"), addressField,
//                                 new Label("Gender:"), licenceField,
//                                 new Label("Age:"),qualificationField
//                                 );

//                 HBox actions = new HBox(20);
//                 actions.setAlignment(Pos.CENTER);

//                 Button save = new Button("Save");
//                 Button cancel = new Button("Cancel");

//                 save.setOnAction(e -> {
//                         nameLabel.setText(nameField.getText());
//                         phoneLabel.setText(phoneField.getText());
//                         emailLabel.setText(emailField.getText());
//                         addressLabel.setText(addressField.getText());
//                         licencLabel.setText(licenceField.getText());
//                         qualificationLabel.setText(qualificationField.getText());

//                         pharmacyProfileMap.put(pharmacyRegistrationKeys.name,nameField.getText());
//                         pharmacyProfileMap.put(pharmacyRegistrationKeys.contact, phoneField.getText());
//                         pharmacyProfileMap.put(pharmacyRegistrationKeys.email, emailField.getText());
//                         pharmacyProfileMap.put(pharmacyRegistrationKeys.licence, licenceField.getText());
//                         pharmacyProfileMap.put(pharmacyRegistrationKeys.qualification, qualificationField.getText());

//                        //FirebasePharmacy f2 =new FirebasePharmacy();
//                         fPharmacy.addPharmacyRegistrationDetails(pharmacyProfileMap, emailField.getText());
//                         popup.setVisible(false);

//                         popup.setVisible(false);

//                 });

//                 cancel.setOnAction(e -> popup.setVisible(false));
//                 actions.getChildren().addAll(save, cancel);

//                 popup.getChildren().addAll(form, actions);
//                 return popup;
//                 }
// }

package home.Pharmacy_Login_Side;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.FileChooser;
import java.io.File;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import home.dao.FirebasePharmacy;
import home.keys.pharmacyRegistrationKeys;
import home.modal.Pharmacy.PharmacyRegistrationModal;

public class Medical_profile {
        Map<String, Object> pharmacyProfileMap = new HashMap<>();
        FirebasePharmacy fPharmacy = new FirebasePharmacy();
        PharmacyRegistrationModal md = new PharmacyRegistrationModal();
        PharmacyRegistrationPage pg = new PharmacyRegistrationPage();

        private static VBox editPopup;
        private static Label nameLabel, phoneLabel, emailLabel, addressLabel, licencLabel, qualificationLabel;
        private static VBox certCard;
        PharmacyRegistrationPage pr = new PharmacyRegistrationPage();

        String userEmail;
        Map<String, String> myMap;
        public static String ownerImageMedical = "";

        public VBox getModernProfileLayout(Map<String, String> myMap, String userEmail) {
                this.myMap = myMap;
                this.userEmail = userEmail;

                String url = myMap.get("imageUrl");
                System.out.println("PHARMACY IMAGE-------------------------" + url);

                ownerImageMedical = myMap.get("imageUrl");

                {
                        System.out.println("Pharmacy Image URl : " + url);
                }

                System.out.println("Map in getModernProfileLayout : " + myMap);

                VBox root = new VBox(20);
                root.setPadding(new Insets(30));
                root.setStyle("-fx-background-color: #ffffff;");

                // ===== Top Row =====
                HBox topRow = new HBox(20);
                topRow.setAlignment(Pos.CENTER_LEFT);
                topRow.setPrefWidth(1500);

                // -- Personal Info Card --
                VBox personalInfoCard = new VBox(15);
                personalInfoCard.setPadding(new Insets(20));
                personalInfoCard.setStyle(
                                "-fx-background-color: #f8fafc; -fx-border-color: #bfdbfe; -fx-border-radius: 20; -fx-background-radius: 20;");
                personalInfoCard.setPrefHeight(200);
                HBox.setHgrow(personalInfoCard, Priority.ALWAYS);

                Label heading = new Label("👤 Personal Info ");
                heading.setFont(Font.font("Arial", FontWeight.BOLD, 18));

                nameLabel = new Label();
                phoneLabel = new Label();
                emailLabel = new Label();
                addressLabel = new Label();
                licencLabel = new Label();
                qualificationLabel = new Label();

                VBox infoList = new VBox(10);

                infoList.getChildren().addAll(
                                makeInfoRow("https://cdn-icons-png.flaticon.com/512/1077/1077114.png", "Name:",
                                                myMap.get("name"),
                                                nameLabel),
                                makeInfoRow("https://cdn-icons-png.flaticon.com/512/126/126509.png", "Phone:",
                                                myMap.get("contact"),
                                                phoneLabel),
                                makeInfoRow("https://cdn-icons-png.flaticon.com/512/561/561127.png", "Email:",
                                                myMap.get("email"), emailLabel),
                                makeInfoRow("https://cdn-icons-png.flaticon.com/512/854/854878.png", "Pharmacy Name:",
                                                myMap.get("pharmacyName"), addressLabel),
                                makeInfoRow("https://cdn-icons-png.flaticon.com/512/599/599305.png", "Licence ID:",
                                                myMap.get("licence"),
                                                licencLabel),
                                makeInfoRow("https://cdn-icons-png.flaticon.com/512/3135/3135715.png", "Qualification:",
                                                myMap.get("qualification"),
                                                qualificationLabel));

                personalInfoCard.getChildren().addAll(heading, infoList);

                // -- Store Owner Image Box --
                VBox imgBox = new VBox(10);
                imgBox.setAlignment(Pos.CENTER);
                imgBox.setStyle(
                                "-fx-background-color: #f8fafc; -fx-border-color: #FF00FF; -fx-border-radius: 20; -fx-background-radius: 20;");
                imgBox.setPadding(new Insets(0));
                imgBox.setPrefWidth(180);
                Image image;
                if (url == null || url.isEmpty()) {
                        // Fallback to local image if Firebase URL is missing
                        InputStream stream = getClass().getResourceAsStream("/Assets/icons/default emoji.jpg");
                        if (stream != null) {
                                image = new Image(stream);
                        } else {
                                System.out.println("⚠ Default image not found in resources.");
                                image = new Image("file:Assets/icons/default emoji.jpg"); // optional fallback
                        }
                } else {
                        image = new Image(url); // Firebase image URL
                }

                ImageView ownerImage = new ImageView(image);
                ownerImage.setFitWidth(100);
                ownerImage.setFitHeight(100);
                ownerImage.setPreserveRatio(true);

                Rectangle clip = new Rectangle(150, 150);
                clip.setArcWidth(30);
                clip.setArcHeight(30);
                ownerImage.setClip(clip);

                imgBox.getChildren().add(ownerImage);

                // -- Action Buttons Box --
                VBox rightMiniBox = new VBox(15);
                rightMiniBox.setAlignment(Pos.TOP_CENTER);
                rightMiniBox.setStyle(
                                "-fx-background-color: #f8fafc; -fx-border-color: #bfdbfe; -fx-border-radius: 20; -fx-background-radius: 20;");
                rightMiniBox.setPadding(new Insets(15));
                rightMiniBox.setPrefWidth(220);

                rightMiniBox.getChildren().addAll(
                                createActionMiniBox("https://cdn-icons-png.flaticon.com/512/1828/1828911.png",
                                                "Edit Profile"),
                                createActionMiniBox("https://cdn-icons-png.flaticon.com/512/724/724933.png",
                                                "Upload License"));

                topRow.getChildren().addAll(personalInfoCard, imgBox, rightMiniBox);

                // ===== Second Row =====
                HBox secondRow = new HBox(20);
                secondRow.setPrefWidth(1500);
                secondRow.setMaxWidth(Double.MAX_VALUE);

                certCard = makeCardWithIcon(
                                "https://cdn-icons-png.flaticon.com/512/847/847969.png",
                                "Certifications & Licenses",
                                "✔ FDA Approved\n✔ Pharmacy Council Certified\n✔ ISO 9001:2015");

                VBox awardsCard = makeCardWithIcon(
                                "https://cdn-icons-png.flaticon.com/512/2583/2583447.png",
                                "Awards & Achievements",
                                "🏆 Best Pharmacy 2022\n🥇 Customer Choice Award\n🎖 ISO Excellence Award\n🌟 Local Health Hero");
                awardsCard.setStyle(
                                "-fx-background-color: #fef9c3; -fx-border-color: #fde047; -fx-border-radius: 15; -fx-background-radius: 15;");

                VBox ratingsCard = makeCardWithIcon(
                                "https://cdn-icons-png.flaticon.com/512/1484/1484878.png",
                                "Ratings Summary",
                                "★ 4.8 / 5\n👍 Highly Trusted by Locals\n💬 300+ Positive Reviews");
                ratingsCard.setStyle(
                                "-fx-background-color: #f3e8ff; -fx-border-color: #d8b4fe; -fx-border-radius: 15; -fx-background-radius: 15;");

                secondRow.getChildren().addAll(certCard, awardsCard, ratingsCard);
                secondRow.getChildren().forEach(node -> HBox.setHgrow(node, Priority.ALWAYS));

                VBox container = new VBox(20, topRow, secondRow);
                VBox.setVgrow(container, Priority.ALWAYS);

                root.getChildren().add(container);

                // Popup
                editPopup = createEditPopup();
                editPopup.setVisible(false);

                StackPane layeredPane = new StackPane();
                layeredPane.getChildren().addAll(root, editPopup);

                return new VBox(layeredPane);

        }

        private static HBox makeInfoRow(String iconUrl, String label, String value, Label valueLabel) {
                HBox row = new HBox(10);
                row.setAlignment(Pos.CENTER_LEFT);

                ImageView icon = new ImageView(new Image(iconUrl, 18, 18, true, true));
                Label lbl = new Label(label);
                lbl.setFont(Font.font("Arial", FontWeight.BOLD, 13));
                valueLabel.setText(value);
                valueLabel.setFont(Font.font("Arial", 13));

                row.getChildren().addAll(icon, lbl, valueLabel);
                return row;
        }

        private static VBox makeCardWithIcon(String iconUrl, String title, String content) {
                VBox card = new VBox(10);
                card.setPadding(new Insets(15));
                card.setStyle(
                                "-fx-background-color: #f0f9ff; -fx-border-color: #bae6fd; -fx-border-radius: 15; -fx-background-radius: 15;");
                card.setPrefHeight(180);
                card.setPrefWidth(420);

                ImageView icon = new ImageView(new Image(iconUrl, 24, 24, true, true));
                Label lblTitle = new Label(title);
                lblTitle.setFont(Font.font("Arial", FontWeight.BOLD, 15));
                Label lblContent = new Label(content);
                lblContent.setFont(Font.font("Arial", 13));
                lblContent.setTextFill(Color.DIMGRAY);

                card.getChildren().addAll(icon, lblTitle, lblContent);
                return card;
        }

        private static VBox makeMiniBox(String title, String value) {
                VBox box = new VBox(5);
                box.setAlignment(Pos.CENTER);
                box.setPadding(new Insets(10));
                box.setPrefWidth(100);
                box.setStyle(
                                "-fx-background-color: #e0f2fe; -fx-border-color: #7dd3fc; -fx-border-radius: 10; -fx-background-radius: 10;");

                Label lblTitle = new Label(title);
                lblTitle.setFont(Font.font("Arial", FontWeight.BOLD, 12));
                Label lblValue = new Label(value);
                lblValue.setFont(Font.font("Arial", 13));

                box.getChildren().addAll(lblTitle, lblValue);
                return box;
        }

        private static VBox createActionMiniBox(String iconUrl, String text) {
                VBox box = new VBox(5);
                box.setAlignment(Pos.CENTER);
                box.setPadding(new Insets(10));
                box.setPrefWidth(160);
                box.setStyle(
                                "-fx-background-color: #e0f2fe; -fx-border-color: #7dd3fc; -fx-border-radius: 10; -fx-background-radius: 10;");

                ImageView icon = new ImageView(new Image(iconUrl, 20, 20, true, true));
                Label label = new Label(text);
                label.setFont(Font.font("Arial", 13));
                box.getChildren().addAll(icon, label);

                if (text.equals("Edit Profile")) {
                        box.setOnMouseClicked(e -> editPopup.setVisible(true));
                } else if (text.equals("Upload License")) {
                        box.setOnMouseClicked(e -> {
                                FileChooser fileChooser = new FileChooser();
                                fileChooser.setTitle("Upload License or Certificate");
                                fileChooser.getExtensionFilters().addAll(
                                                new FileChooser.ExtensionFilter("Image Files", ".png", ".jpg", ".jpeg",
                                                                ".gif", "*.bmp"));

                                File selectedFile = fileChooser.showOpenDialog(null);
                                if (selectedFile != null) {
                                        Image uploadedImage = new Image(selectedFile.toURI().toString(), 100, 100, true,
                                                        true);
                                        ImageView imageView = new ImageView(uploadedImage);

                                        Button deleteBtn = new Button("Delete");
                                        deleteBtn.setStyle("-fx-background-color: #ef4444; -fx-text-fill: white;");

                                        HBox uploadedRow = new HBox(10, imageView, deleteBtn);
                                        uploadedRow.setAlignment(Pos.CENTER_LEFT);
                                        uploadedRow.setPadding(new Insets(10));

                                        deleteBtn.setOnAction(ev -> certCard.getChildren().remove(uploadedRow));

                                        certCard.getChildren().add(uploadedRow);
                                }
                        });
                }

                return box;
        }

        private VBox createEditPopup() {

                VBox popup = new VBox(10);
                popup.setPadding(new Insets(20));
                popup.setStyle(
                                "-fx-background-color: white; -fx-border-color: #3b82f6; -fx-border-radius: 10; -fx-background-radius: 10;");
                popup.setMaxWidth(400);
                popup.setTranslateY(0);
                popup.setAlignment(Pos.CENTER);

                TextField nameField = new TextField(nameLabel.getText());
                TextField phoneField = new TextField(phoneLabel.getText());
                TextField emailField = new TextField(emailLabel.getText());
                TextField addressField = new TextField(addressLabel.getText());
                TextField licenceField = new TextField(licencLabel.getText());
                TextField qualificationField = new TextField(qualificationLabel.getText());

                VBox form = new VBox(8,
                                new Label("Name:"), nameField,
                                new Label("Phone:"), phoneField,
                                new Label("Email:"), emailField,
                                new Label("Address:"), addressField,
                                new Label("Gender:"), licenceField,
                                new Label("Age:"), qualificationField);

                HBox actions = new HBox(20);
                actions.setAlignment(Pos.CENTER);

                Button save = new Button("Save");
                Button cancel = new Button("Cancel");

                save.setOnAction(e -> {
                        nameLabel.setText(nameField.getText());
                        phoneLabel.setText(phoneField.getText());
                        emailLabel.setText(emailField.getText());
                        addressLabel.setText(addressField.getText());
                        licencLabel.setText(licenceField.getText());
                        qualificationLabel.setText(qualificationField.getText());

                        pharmacyProfileMap.put(pharmacyRegistrationKeys.name, nameField.getText());
                        pharmacyProfileMap.put(pharmacyRegistrationKeys.contact, phoneField.getText());
                        pharmacyProfileMap.put(pharmacyRegistrationKeys.email, emailField.getText());
                        pharmacyProfileMap.put(pharmacyRegistrationKeys.licence, licenceField.getText());
                        pharmacyProfileMap.put(pharmacyRegistrationKeys.qualification, qualificationField.getText());

                        // FirebasePharmacy f2 =new FirebasePharmacy();
                        fPharmacy.addPharmacyRegistrationDetails(pharmacyProfileMap, emailField.getText());
                        popup.setVisible(false);

                        popup.setVisible(false);

                });

                cancel.setOnAction(e -> popup.setVisible(false));
                actions.getChildren().addAll(save, cancel);

                popup.getChildren().addAll(form, actions);
                return popup;
        }
}