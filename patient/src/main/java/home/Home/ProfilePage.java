// // // package home.Home;

// // // import javafx.geometry.*;
// // // import javafx.scene.Parent;
// // // //import javafx.scene.Scene;
// // // import javafx.scene.control.*;
// // // import javafx.scene.image.Image;
// // // import javafx.scene.image.ImageView;
// // // import javafx.scene.layout.*;

// // // public class ProfilePage {

// // //     private final String THEME_COLOR = "#556EE6";

// // //     private Label nameValue, genderValue, ageValue, bloodGroupValue, addressValue, emailValue, contactValue;

// // //     private String chronicDiseases = "Diabetes, Thyroid";
// // //     private String surgeries = "Appendix surgery";
// // //     private String allergies = "Pollen, Penicillin";
// // //     private String medications = "Insulin";
// // //     private String disabilities = "None";

// // //     private VBox dynamicSection = new VBox();

// // //     public Parent getView() {
// // //         BorderPane root = new BorderPane();
// // //         root.setStyle("-fx-background-color: #f4f4f4;");

// // //         nameValue = new Label("Dale Hamilton");
// // //         genderValue = new Label("Male");
// // //         ageValue = new Label("26");
// // //         bloodGroupValue = new Label("B+");
// // //         addressValue = new Label("123 Main Street, Pune");
// // //         emailValue = new Label("dale.hamilton@example.com");
// // //         contactValue = new Label("‪+91 9876543210‬");

// // //         GridPane dataGrid = new GridPane();
// // //         dataGrid.setHgap(100);
// // //         dataGrid.setVgap(20);
// // //         dataGrid.setAlignment(Pos.CENTER_LEFT);
// // //         dataGrid.add(labeledItem("Name", nameValue), 0, 0);
// // //         dataGrid.add(labeledItem("Address", addressValue), 1, 0);
// // //         dataGrid.add(labeledItem("Blood Type", bloodGroupValue), 0, 1);
// // //         dataGrid.add(labeledItem("Email", emailValue), 1, 1);

// // //         HBox row3 = new HBox();
// // //         row3.setSpacing(120);
// // //         row3.setAlignment(Pos.TOP_LEFT);
// // //         VBox leftBox = new VBox(10, labeledItem("Age", ageValue), labeledItem("Gender", genderValue));
// // //         VBox rightBox = new VBox(labeledItem("Contact", contactValue));
// // //         rightBox.setTranslateX(40);
// // //         row3.getChildren().addAll(leftBox, rightBox);
// // //         row3.setPrefWidth(600);

// // //         VBox dataSection = new VBox(20, dataGrid, row3);
// // //         dataSection.setAlignment(Pos.TOP_LEFT);

// // //         VBox imageSection = new VBox(20);
// // //         imageSection.setAlignment(Pos.CENTER);

// // //         ImageView imageView = new ImageView(
// // //                 // new
// // //                 // Image(getClass().getResource("/Assets/Images/patient2.png").toExternalForm()));
// // //                 new Image(getClass().getResource("/Assets/Images/patient2.png").toExternalForm()));

// // //         imageView.setFitWidth(160);
// // //         imageView.setFitHeight(160);
// // //         imageView.setClip(new javafx.scene.shape.Circle(80, 80, 80));

// // //         Button editBtn = new Button("Edit Profile");
// // //         Button vitalBtn = new Button("Vital Records");
// // //         styleButton(editBtn);
// // //         styleButton(vitalBtn);

// // //         editBtn.setOnAction(e -> {
// // //             dynamicSection.getChildren().clear();
// // //             ScrollPane scrollPane = new ScrollPane(buildEditProfileFormWithVitals());
// // //             scrollPane.setFitToWidth(true);
// // //             scrollPane.setPadding(new Insets(10));
// // //             scrollPane.setPrefViewportHeight(300);
// // //             dynamicSection.getChildren().add(scrollPane);
// // //         });

// // //         vitalBtn.setOnAction(e -> {
// // //             dynamicSection.getChildren().clear();
// // //             ScrollPane scrollPane = new ScrollPane(buildVitalRecordBoxStyle());
// // //             scrollPane.setFitToWidth(true);
// // //             scrollPane.setPadding(new Insets(10));
// // //             scrollPane.setPrefViewportHeight(300);
// // //             dynamicSection.getChildren().add(scrollPane);
// // //         });

// // //         HBox buttonBox = new HBox(10, editBtn, vitalBtn);
// // //         buttonBox.setAlignment(Pos.CENTER);
// // //         imageSection.getChildren().addAll(imageView, buttonBox);

// // //         HBox content = new HBox(80, dataSection, imageSection);
// // //         content.setAlignment(Pos.CENTER_LEFT);
// // //         content.setPadding(new Insets(0, 0, 0, 200));

// // //         dynamicSection.setPadding(new Insets(30, 0, 0, 0));
// // //         dynamicSection.setSpacing(20);
// // //         dynamicSection.setAlignment(Pos.TOP_CENTER);

// // //         VBox card = new VBox(30, content, dynamicSection);
// // //         card.setPadding(new Insets(40));
// // //         card.setAlignment(Pos.TOP_CENTER);
// // //         card.setStyle(
// // //                 "-fx-background-color: #E3F2FD;" +
// // //                         "-fx-border-color: #ccc transparent transparent transparent;" +
// // //                         "-fx-border-width: 2px 0 0 0;" +
// // //                         "-fx-border-radius: 10 10 0 0;" +
// // //                         "-fx-background-radius: 16;" +
// // //                         "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0.3, 0, 5);");

// // //         VBox topAlignedWrapper = new VBox(card);
// // //         topAlignedWrapper.setAlignment(Pos.TOP_CENTER);
// // //         topAlignedWrapper.setPadding(new Insets(20));
// // //         root.setTop(topAlignedWrapper);

// // //         return root;
// // //     }

// // //     private void styleButton(Button btn) {
// // //         btn.setStyle("-fx-background-color: " + THEME_COLOR
// // //                 + "; -fx-text-fill: white; -fx-background-radius: 8; -fx-padding: 8 16; -fx-font-size: 14px;");
// // //     }

// // //     private VBox buildEditProfileFormWithVitals() {
// // //         VBox layout = new VBox(20);
// // //         layout.setPadding(new Insets(20));

// // //         TextField nameField = new TextField(nameValue.getText());
// // //         TextField addressField = new TextField(addressValue.getText());
// // //         TextField emailField = new TextField(emailValue.getText());
// // //         TextField contactField = new TextField(contactValue.getText());
// // //         TextField ageField = new TextField(ageValue.getText());

// // //         ComboBox<String> genderBox = new ComboBox<>();
// // //         genderBox.getItems().addAll("Male", "Female", "Other");
// // //         genderBox.setValue(genderValue.getText());

// // //         TextField bloodGroupField = new TextField(bloodGroupValue.getText());

// // //         TextField chronicField = new TextField(chronicDiseases);
// // //         TextField surgeryField = new TextField(surgeries);
// // //         TextField allergyField = new TextField(allergies);
// // //         TextField medicationField = new TextField(medications);
// // //         TextField disabilityField = new TextField(disabilities);

// // //         VBox vitalBox = new VBox(15);
// // //         vitalBox.setPadding(new Insets(15));
// // //         vitalBox.setStyle(
// // //                 "-fx-background-color: #ffffff; -fx-background-radius: 12; -fx-border-color: #cccccc; -fx-border-radius: 12;");

// // //         vitalBox.getChildren().addAll(
// // //                 createInputRow("Chronic Diseases", chronicField),
// // //                 createInputRow("Surgeries", surgeryField),
// // //                 createInputRow("Allergies", allergyField),
// // //                 createInputRow("Medications", medicationField),
// // //                 createInputRow("Disabilities", disabilityField));

// // //         Button saveBtn = new Button("Save");
// // //         Button backBtn = new Button("Back");
// // //         styleButton(saveBtn);
// // //         styleButton(backBtn);

// // //         HBox btnBox = new HBox(15, saveBtn, backBtn);
// // //         btnBox.setAlignment(Pos.CENTER);

// // //         backBtn.setOnAction(e -> dynamicSection.getChildren().clear());

// // //         Label personalLabel = new Label("Edit Personal Information");
// // //         personalLabel
// // //                 .setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #2C3E50; -fx-underline: true;");

// // //         Label vitalLabel = new Label("Edit Vital Records");
// // //         vitalLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #2C3E50; -fx-underline: true;");

// // //         layout.getChildren().addAll(
// // //                 personalLabel,
// // //                 createInputRow("Name", nameField),
// // //                 createInputRow("Address", addressField),
// // //                 createInputRow("Email", emailField),
// // //                 createInputRow("Contact", contactField),
// // //                 createInputRow("Age", ageField),
// // //                 createInputRow("Gender", genderBox),
// // //                 createInputRow("Blood Group", bloodGroupField),
// // //                 new Separator(),
// // //                 vitalLabel,
// // //                 vitalBox,
// // //                 btnBox);

// // //         return layout;
// // //     }

// // //     private VBox buildVitalRecordBoxStyle() {
// // //         VBox box = new VBox(15);
// // //         box.setPadding(new Insets(20));
// // //         box.setStyle(
// // //                 "-fx-background-color: #ffffff; -fx-background-radius: 12; -fx-border-radius: 12; -fx-border-color: #cccccc;");
// // //         box.getChildren().addAll(
// // //                 createLabeledBox("Chronic Diseases", chronicDiseases),
// // //                 createLabeledBox("Surgeries", surgeries),
// // //                 createLabeledBox("Allergies", allergies),
// // //                 createLabeledBox("Medications", medications),
// // //                 createLabeledBox("Disabilities", disabilities));
// // //         return box;
// // //     }

// // //     private VBox createLabeledBox(String title, String value) {
// // //         VBox container = new VBox(5);
// // //         container.setPadding(new Insets(10));
// // //         container.setStyle(
// // //                 "-fx-background-color: #f4f8ff; -fx-border-color: #cccccc; -fx-background-radius: 8; -fx-border-radius: 8;");
// // //         Label titleLabel = new Label(title);
// // //         titleLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 14;");
// // //         Label valLabel = new Label(value);
// // //         valLabel.setStyle("-fx-font-size: 14;");
// // //         container.getChildren().addAll(titleLabel, valLabel);
// // //         return container;
// // //     }

// // //     private HBox createInputRow(String labelText, Control inputControl) {
// // //         Label label = new Label(labelText + ":");
// // //         label.setPrefWidth(180);
// // //         label.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");
// // //         HBox row = new HBox(10, label, inputControl);
// // //         row.setAlignment(Pos.CENTER_LEFT);
// // //         return row;
// // //     }

// // //     private HBox labeledItem(String title, Label valueLabel) {
// // //         String icon = switch (title) {
// // //             case "Name" -> "👤";
// // //             case "Gender" -> "🚻";
// // //             case "Age" -> "🎂";
// // //             case "Blood Type" -> "🩸";
// // //             case "Email" -> "📧";
// // //             case "Contact" -> "📞";
// // //             case "Address" -> "📍";
// // //             default -> "";
// // //         };
// // //         Label iconLabel = new Label(icon);
// // //         iconLabel.setStyle("-fx-font-size: 18px; -fx-text-fill: black;");
// // //         Label titleLabel = new Label(title);
// // //         titleLabel.setStyle("-fx-text-fill: #888; -fx-font-size: 13px;");
// // //         valueLabel.setStyle("-fx-text-fill: #111; -fx-font-size: 16px; -fx-font-weight: bold;");
// // //         VBox textBox = new VBox(2, titleLabel, valueLabel);
// // //         HBox box = new HBox(10, iconLabel, textBox);
// // //         box.setAlignment(Pos.CENTER_LEFT);
// // //         return box;

// // //     }
// // // }

// // package home.Home;

// // import java.util.HashMap;
// // import java.util.Map;

// // import home.dao.FirebasePatient;
// // //import javafx.application.Application;
// // import javafx.geometry.*;
// // import javafx.scene.Scene;
// // //import javafx.scene.canvas.Canvas;
// // //import javafx.scene.canvas.GraphicsContext;
// // import javafx.scene.chart.AreaChart;
// // import javafx.scene.chart.BarChart;
// // import javafx.scene.chart.CategoryAxis;
// // import javafx.scene.chart.NumberAxis;
// // import javafx.scene.chart.XYChart;
// // import javafx.scene.Parent;
// // import javafx.scene.control.*;
// // import javafx.scene.effect.DropShadow;
// // import javafx.scene.image.Image;
// // import javafx.scene.image.ImageView;
// // import javafx.scene.layout.*;
// // import javafx.scene.paint.Color;
// // import javafx.scene.paint.CycleMethod;
// // import javafx.scene.paint.LinearGradient;
// // import javafx.scene.paint.Stop;
// // import javafx.scene.shape.Circle;
// // import javafx.scene.text.Font;
// // import javafx.scene.text.FontWeight;
// // import javafx.stage.*;

// // public class ProfilePage {

// //     Map<String, String> patientOrganRequestList = new HashMap<>();

// //     private final String THEME_COLOR = "#28A745";

// //     private Label nameValue, genderValue, ageValue, bloodGroupValue, addressValue, emailValue, contactValue;

// //     private String chronicDiseases = "Hypertension, Asthma";
// //     private String surgeries = "Knee Surgery (2019)";
// //     private String allergies = "Pollen, Dust";
// //     private String medications = "Metformin, Inhaler";
// //     private String disabilities = "None";

// //     FirebasePatient f1 = new FirebasePatient();

// //     public Parent getView() {

// //         try {
// //             f1.patientRegistrationDataFetch();
// //         } catch (Exception e) {
// //             // TODO Auto-generated catch block
// //             e.printStackTrace();
// //         }

// //         BorderPane root = new BorderPane();
// //         root.setStyle("-fx-background-color: rgb(255, 255, 255);");
// //         root.setPadding(new Insets(25));

// //         nameValue = new Label("Rohan Deshmukh");
// //         genderValue = new Label("Male");
// //         ageValue = new Label("29");
// //         bloodGroupValue = new Label("B+");
// //         addressValue = new Label("Flat 304, Green Hills, Mumbai");
// //         emailValue = new Label("rohan.deshmukh@mail.com");
// //         contactValue = new Label("‪‪+91 9876543210‬‬");

// //         GridPane dataGrid = new GridPane();
// //         dataGrid.setHgap(100);
// //         dataGrid.setVgap(25);
// //         dataGrid.setAlignment(Pos.TOP_LEFT);

// //         dataGrid.add(labeledItem("Name", nameValue), 0, 0);
// //         dataGrid.add(labeledItem("Address", addressValue), 1, 0);
// //         dataGrid.add(labeledItem("Blood Type", bloodGroupValue), 0, 1);
// //         dataGrid.add(labeledItem("Email", emailValue), 1, 1);
// //         dataGrid.add(labeledItem("Age", ageValue), 0, 2);
// //         dataGrid.add(labeledItem("Gender", genderValue), 1, 2);
// //         dataGrid.add(labeledItem("Contact", contactValue), 0, 3);

// //         VBox dataSection = new VBox(dataGrid);
// //         dataSection.setAlignment(Pos.TOP_LEFT);

// //         VBox imageSection = new VBox(20);
// //         imageSection.setAlignment(Pos.CENTER);

// //         ImageView imageView;
// //         try {
// //             Image image = new Image(getClass().getResource("/Assets/Images/patient2.png").toExternalForm());
// //             imageView = new ImageView(image);
// //         } catch (Exception e) {
// //             imageView = new ImageView(new Image("‪https://i.imgur.com/Uw5bZPh.png‬"));
// //         }

// //         imageView.setFitWidth(160);
// //         imageView.setFitHeight(160);
// //         Circle clip = new Circle(80, 80, 80);
// //         imageView.setClip(clip);

// //         Button editBtn = new Button("Edit Profile");
// //         Button vitalBtn = new Button("Vital Records");
// //         editBtn.setPrefWidth(120);
// //         vitalBtn.setPrefWidth(150);
// //         editBtn.setPrefHeight(30);
// //         vitalBtn.setPrefHeight(30);

// //         styleButton(editBtn, "#3F51B5");
// //         styleButton(vitalBtn, "#009688");

// //         editBtn.setOnAction(e -> showPopup("\uD83D\uDCDD Edit Profile", buildEditProfileWithFields(), "#3F51B5"));
// //         vitalBtn.setOnAction(e -> showPopup("\uD83E\uDDEC Vital Records", buildVitalRecordBox(), "#009688"));

// //         HBox buttonBox = new HBox(10, editBtn, vitalBtn);
// //         buttonBox.setAlignment(Pos.CENTER);
// //         imageSection.getChildren().addAll(imageView, buttonBox);

// //         HBox content = new HBox(80, imageSection, dataSection);
// //         content.setAlignment(Pos.CENTER_LEFT);
// //         content.setPadding(new Insets(10));

// //         VBox profileCard = new VBox(content);
// //         profileCard.setPadding(new Insets(40));
// //         profileCard.setAlignment(Pos.TOP_CENTER);
// //         profileCard.setBackground(new Background(new BackgroundFill(
// //                 Color.rgb(233, 244, 249), new CornerRadii(16), Insets.EMPTY)));

// //         profileCard.setBorder(new Border(new BorderStroke(
// //                 Color.WHITE,
// //                 BorderStrokeStyle.SOLID,
// //                 new CornerRadii(10, 10, 0, 0, false),
// //                 new BorderWidths(2, 0, 0, 0))));
// //         HBox vitalsRow = getVitalsCardRow();
// //         VBox vitalsCard = new VBox(vitalsRow);
// //         HBox insightsRow = getInsightsRow();
// //         vitalsCard.setPadding(new Insets(40));
// //         vitalsCard.setAlignment(Pos.TOP_CENTER);
// //         vitalsCard.setBackground(new Background(new BackgroundFill(
// //                 Color.rgb(233, 244, 249), new CornerRadii(16), Insets.EMPTY)));

// //         vitalsCard.setBorder(new Border(new BorderStroke(
// //                 Color.WHITE,
// //                 BorderStrokeStyle.SOLID,
// //                 new CornerRadii(10, 10, 0, 0, false),
// //                 new BorderWidths(2, 0, 0, 0))));
// //         VBox wrapper = new VBox(20, profileCard, vitalsCard, insightsRow);
// //         wrapper.setAlignment(Pos.TOP_CENTER);
// //         wrapper.setPadding(new Insets(30, 70, 30, 70));
// //         wrapper.setStyle("-fx-background-color:rgb(255, 255, 255)");

// //         ScrollPane scrollPane = new ScrollPane(wrapper);

// //         scrollPane.setFitToWidth(true);
// //         scrollPane.setStyle("-fx-background-color:rgb(255,255,255);-fx-background-color:rgba(255, 255, 255)");

// //         // root.setCenter(scrollPane);
// //         // root.setStyle("STYLESHEET_CASPIAN");

// //         return scrollPane;
// //     }

// //     private void showPopup(String titleText, VBox content, String headerColor) {
// //         Stage popup = new Stage();
// //         popup.initStyle(StageStyle.UTILITY);
// //         popup.initModality(Modality.APPLICATION_MODAL);

// //         Label headerLabel = new Label(titleText);
// //         headerLabel.setStyle("-fx-font-size: 20px; -fx-text-fill: white; -fx-font-weight: bold;");

// //         HBox headerBox = new HBox(headerLabel);
// //         headerBox.setAlignment(Pos.CENTER_LEFT);
// //         headerBox.setPadding(new Insets(15));
// //         headerBox.setStyle("-fx-background-color: " + headerColor + "; -fx-background-radius: 12 12 0 0;");

// //         Button saveBtn = new Button("Save");
// //         Button backBtn = new Button("Back");
// //         styleButton(saveBtn, THEME_COLOR);
// //         styleButton(backBtn, "#d2eaf6ff");

// //         backBtn.setOnAction(ev -> popup.close());
// //         // saveBtn.setOnAction(ev -> popup.close());
// //         saveBtn.setOnAction(e -> {

// //             FirebasePatient fp = new FirebasePatient();

// //         });

// //         HBox buttonBox = new HBox(15, saveBtn, backBtn);
// //         buttonBox.setAlignment(Pos.CENTER);

// //         VBox cardContent = new VBox(25, content, buttonBox);
// //         cardContent.setPadding(new Insets(30));
// //         cardContent.setStyle("-fx-background-color: #fbfcfdff; -fx-background-radius: 0 0 12 12;");

// //         VBox box = new VBox(headerBox, cardContent);
// //         box.setStyle("-fx-background-radius: 12;");

// //         ScrollPane scrollPane = new ScrollPane(box);
// //         scrollPane.setFitToWidth(true);
// //         scrollPane.setStyle("-fx-background-color: transparent;");

// //         Scene scene = new Scene(scrollPane, 800, 600);
// //         popup.setScene(scene);
// //         popup.show();
// //     }

// //     private VBox buildEditProfileWithFields() {
// //         VBox layout = new VBox(20);
// //         layout.setPadding(new Insets(20));

// //         Label personalLabel = new Label("Edit Personal Information");
// //         personalLabel
// //                 .setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #2C3E50; -fx-underline: true;");

// //         Label vitalLabel = new Label("Edit Vital Records");
// //         vitalLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #2C3E50; -fx-underline: true;");

// //         layout.getChildren().addAll(
// //                 personalLabel,
// //                 createLabelInput("Name", nameValue.getText()),
// //                 createLabelInput("Address", addressValue.getText()),
// //                 createLabelInput("Email", emailValue.getText()),
// //                 createLabelInput("Contact", contactValue.getText()),
// //                 createLabelInput("Age", ageValue.getText()),
// //                 createLabelInput("Gender", genderValue.getText()),
// //                 createLabelInput("Blood Group", bloodGroupValue.getText()),
// //                 new Separator(),
// //                 vitalLabel,
// //                 createLabelInput("Chronic Diseases", chronicDiseases),
// //                 createLabelInput("Surgeries", surgeries),
// //                 createLabelInput("Allergies", allergies),
// //                 createLabelInput("Medications", medications),
// //                 createLabelInput("Disabilities", disabilities));

// //         return layout;
// //     }

// //     private VBox buildVitalRecordBox() {
// //         VBox box = new VBox(15);
// //         box.setPadding(new Insets(20));
// //         box.setStyle("-fx-background-color: #ffffff; -fx-border-color: #cccccc; -fx-background-radius: 12;");

// //         box.getChildren().addAll(
// //                 createLabeledBox("Chronic Diseases", chronicDiseases),
// //                 createLabeledBox("Surgeries", surgeries),
// //                 createLabeledBox("Allergies", allergies),
// //                 createLabeledBox("Medications", medications),
// //                 createLabeledBox("Disabilities", disabilities));

// //         return box;
// //     }

// //     private VBox createLabeledBox(String title, String value) {
// //         VBox container = new VBox(5);
// //         container.setPadding(new Insets(10));
// //         container.setStyle(
// //                 "-fx-background-color: #f8f9fbff; -fx-border-color: #cccccc; -fx-background-radius: 8; -fx-border-radius: 8;");
// //         Label titleLabel = new Label(title);
// //         titleLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 14;");
// //         Label valLabel = new Label(value);
// //         valLabel.setWrapText(true);
// //         valLabel.setStyle("-fx-font-size: 14;");
// //         container.getChildren().addAll(titleLabel, valLabel);
// //         return container;
// //     }

// //     private VBox createLabelInput(String label, String currentValue) {
// //         VBox box = new VBox(4);
// //         Label labelTitle = new Label(label + ": " + currentValue);
// //         labelTitle.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: #2C3E50;");
// //         TextField input = new TextField(currentValue);
// //         input.setPrefWidth(500);
// //         box.getChildren().addAll(labelTitle, input);
// //         return box;
// //     }

// //     private HBox labeledItem(String title, Label valueLabel) {
// //         String icon = switch (title) {
// //             case "Name" -> "👤";
// //             case "Gender" -> "🚻";
// //             case "Age" -> "🎂";
// //             case "Blood Type" -> "🩸";
// //             case "Email" -> "📧";
// //             case "Contact" -> "📞";
// //             case "Address" -> "📍";
// //             default -> "";
// //         };

// //         Label iconLabel = new Label(icon);
// //         iconLabel.setStyle("-fx-font-size: 18px;");
// //         Label titleLabel = new Label(title + ":");
// //         titleLabel.setStyle("-fx-text-fill: #888; -fx-font-size: 14px; -fx-font-weight: bold;");
// //         valueLabel.setStyle("-fx-text-fill: #111; -fx-font-size: 16px; -fx-font-weight: bold;");
// //         HBox row = new HBox(8, iconLabel, titleLabel, valueLabel);
// //         row.setAlignment(Pos.CENTER_LEFT);
// //         return row;
// //     }

// //     private void styleButton(Button btn, String color) {
// //         btn.setStyle("-fx-background-color: " + color
// //                 + "; -fx-text-fill: white; -fx-background-radius: 8; -fx-padding: 10 24; -fx-font-size: 15px;");
// //         btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color: derive(" + color
// //                 + ", 20%); -fx-text-fill: white; -fx-background-radius: 8; -fx-padding: 10 24; -fx-font-size: 15px;"));
// //         btn.setOnMouseExited(e -> btn.setStyle("-fx-background-color: " + color
// //                 + "; -fx-text-fill: white; -fx-background-radius: 8; -fx-padding: 10 24; -fx-font-size: 15px;"));
// //     }

// //     private HBox getVitalsCardRow() {
// //         HBox row = new HBox(20);
// //         row.setPadding(new Insets(10, 0, 0, 0));
// //         row.setAlignment(Pos.CENTER);

// //         row.getChildren().addAll(
// //                 createVitalCard("🔗", "BP Levels", new String[] { "24/04/2024", "16/04/2024", "10/04/2024" },
// //                         new String[] { "140", "190", "230" }),
// //                 createVitalCard("💧", "Sugar Levels", new String[] { "24/04/2024", "16/04/2024", "10/04/2024" },
// //                         new String[] { "140", "190", "230" }),
// //                 createVitalCard("❤", "Heart Rate", new String[] { "24/04/2024", "16/04/2024", "10/04/2024" },
// //                         new String[] { "110", "120", "100" }),
// //                 createVitalCard("⚗", "Cholesterol", new String[] { "24/04/2024", "16/04/2024", "10/04/2024" },
// //                         new String[] { "180", "220", "230" }));

// //         return row;
// //     }

// //     private VBox createVitalCard(String icon, String title, String[] dates, String[] values) {
// //         VBox card = new VBox(12);
// //         card.setPadding(new Insets(20));
// //         card.setAlignment(Pos.TOP_CENTER);
// //         card.setPrefWidth(300); // Increased width for proper layout
// //         card.setStyle(
// //                 "-fx-background-color: white; -fx-background-radius: 10; -fx-padding: 15; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 5, 0, 0, 2);");

// //         Label iconLabel = new Label(icon);
// //         iconLabel.setStyle("-fx-font-size: 32px; -fx-background-color:rgb(170, 186, 248); -fx-padding: 16px; "
// //                 + "-fx-background-radius: 50%;");

// //         Label titleLabel = new Label(title);
// //         titleLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

// //         Label subTitle = new Label("Recent Five Visits");
// //         subTitle.setStyle("-fx-font-size: 11px; -fx-text-fill: white; -fx-background-color:rgb(9, 36, 190); "
// //                 + "-fx-padding: 4px 8px; -fx-background-radius: 6px;");

// //         // 🔷 Fake graph (visible blue rectangle)
// //         Region fakeChart = new Region();
// //         fakeChart.setPrefSize(160, 30); // Width x Height
// //         fakeChart.setBackground(new Background(new BackgroundFill(
// //                 new LinearGradient(
// //                         0, 1, 0, 0, true, CycleMethod.NO_CYCLE,
// //                         new Stop(0, Color.rgb(255, 255, 255)),
// //                         new Stop(1, Color.rgb(62, 181, 250))),
// //                 new CornerRadii(6), Insets.EMPTY)));

// //         // 2. Set border
// //         fakeChart.setBorder(new Border(new BorderStroke(
// //                 Color.web("#64b5f6"),
// //                 BorderStrokeStyle.SOLID,
// //                 new CornerRadii(6),
// //                 new BorderWidths(1))));

// //         // 3. Set shadow effect
// //         DropShadow shadow = new DropShadow();
// //         shadow.setColor(Color.rgb(100, 100, 255, 0.2));
// //         shadow.setRadius(3);
// //         shadow.setOffsetY(2);
// //         shadow.setOffsetX(0);
// //         shadow.setSpread(0);

// //         fakeChart.setEffect(shadow);
// //         // 📅 Table for Dates and Values — Centered
// //         VBox table = new VBox(6);
// //         table.setAlignment(Pos.CENTER);
// //         for (int i = 0; i < dates.length; i++) {
// //             Label date = new Label(dates[i]);
// //             Label val = new Label(values[i]);
// //             val.setStyle("-fx-font-weight: bold;");
// //             HBox row = new HBox(10, date, val);
// //             row.setAlignment(Pos.CENTER);
// //             table.getChildren().add(row);
// //         }

// //         VBox graphAndTable = new VBox(12, fakeChart, table);
// //         graphAndTable.setAlignment(Pos.CENTER);
// //         // graphAndTable.setStyle("-fx-background-color(255, 255, 255)");

// //         card.getChildren().addAll(iconLabel, titleLabel, subTitle, graphAndTable);

// //         return card;
// //     }

// //     private HBox getInsightsRow() {
// //         HBox row = new HBox(140);
// //         row.setPadding(new Insets(10, 40, 40, 40));
// //         row.setAlignment(Pos.TOP_CENTER);

// //         row.setBackground(new Background(new BackgroundFill(
// //                 Color.rgb(233, 244, 249), new CornerRadii(16), Insets.EMPTY)));

// //         row.setBorder(new Border(new BorderStroke(
// //                 Color.web("#cccccc"), // Top border color
// //                 BorderStrokeStyle.SOLID, // Top border style
// //                 new CornerRadii(10, 10, 0, 0, false), // Rounded top corners
// //                 new BorderWidths(2, 0, 0, 0) // Top border only
// //         )));

// //         // === Insurance Claims (Bar Chart)
// //         CategoryAxis xAxis1 = new CategoryAxis();
// //         NumberAxis yAxis1 = new NumberAxis();
// //         xAxis1.setLabel("Month");
// //         BarChart<String, Number> barChart = new BarChart<>(xAxis1, yAxis1);
// //         barChart.setTitle("Insurance Claims");
// //         barChart.lookup(".chart-title").setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

// //         barChart.setLegendVisible(false);
// //         barChart.setAnimated(false);
// //         barChart.setCategoryGap(10);
// //         barChart.setBarGap(3);
// //         barChart.setPrefSize(450, 300);

// //         XYChart.Series<String, Number> claimsData = new XYChart.Series<>();
// //         claimsData.getData().add(new XYChart.Data<>("Jan", 4));
// //         claimsData.getData().add(new XYChart.Data<>("Feb", 6));
// //         claimsData.getData().add(new XYChart.Data<>("Mar", 5));
// //         claimsData.getData().add(new XYChart.Data<>("Apr", 3));
// //         claimsData.getData().add(new XYChart.Data<>("May", 2));
// //         claimsData.getData().add(new XYChart.Data<>("Jun", 1));
// //         claimsData.getData().add(new XYChart.Data<>("Jul", 3));
// //         claimsData.getData().add(new XYChart.Data<>("Aug", 2));
// //         claimsData.getData().add(new XYChart.Data<>("Sep", 5));
// //         claimsData.getData().add(new XYChart.Data<>("Oct", 4));
// //         claimsData.getData().add(new XYChart.Data<>("Nov", 2));
// //         claimsData.getData().add(new XYChart.Data<>("Dec", 4));
// //         barChart.getData().add(claimsData);

// //         // === Medical Expenses (Area Chart)
// //         CategoryAxis xAxis2 = new CategoryAxis();
// //         NumberAxis yAxis2 = new NumberAxis();
// //         xAxis2.setLabel("Month");
// //         AreaChart<String, Number> areaChart = new AreaChart<>(xAxis2, yAxis2);
// //         areaChart.setTitle("Medical Expenses");
// //         areaChart.lookup(".chart-title").setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
// //         areaChart.setLegendVisible(false);
// //         areaChart.setAnimated(false);
// //         areaChart.setPrefSize(450, 300);

// //         XYChart.Series<String, Number> expenseData = new XYChart.Series<>();
// //         expenseData.getData().add(new XYChart.Data<>("Jan", 0));
// //         expenseData.getData().add(new XYChart.Data<>("Feb", 2));
// //         expenseData.getData().add(new XYChart.Data<>("Mar", 6));
// //         expenseData.getData().add(new XYChart.Data<>("Apr", 4));
// //         expenseData.getData().add(new XYChart.Data<>("May", 8));
// //         expenseData.getData().add(new XYChart.Data<>("Jun", 2));
// //         areaChart.getData().add(expenseData);
// //         // Set bar fill color using Node style
// //         barChart.lookupAll(".default-color0.chart-bar").forEach(n -> {
// //             if (n instanceof javafx.scene.shape.Rectangle rect) {
// //                 rect.setFill(Color.rgb(123, 185, 247));
// //             }
// //         });

// //         // Area chart fill (requires lookup)
// //         areaChart.lookupAll(".default-color0.chart-series-area-fill").forEach(n -> {
// //             if (n instanceof javafx.scene.shape.Path path) {
// //                 path.setFill(new LinearGradient(
// //                         0, 1, 0, 0, true, CycleMethod.NO_CYCLE,
// //                         new Stop(0, Color.rgb(119, 181, 217, 1)),
// //                         new Stop(1, Color.web("#1b53ecff"))));
// //             }
// //         });

// //         // Area chart line stroke
// //         areaChart.lookupAll(".default-color0.chart-series-area-line").forEach(n -> {
// //             if (n instanceof javafx.scene.shape.Path path) {
// //                 path.setStroke(Color.web("#2196F3"));
// //                 path.setStrokeWidth(2.0);
// //             }
// //         });

// //         // X-Axis label styling
// //         ((Labeled) barChart.getXAxis().lookup(".axis-label")).setTextFill(Color.rgb(5, 46, 251));
// //         ((Labeled) barChart.getXAxis().lookup(".axis-label")).setFont(Font.font(null, FontWeight.BOLD, 12));

// //         barChart.getXAxis().lookupAll(".tick-label").forEach(label -> {
// //             if (label instanceof Labeled l) {
// //                 l.setTextFill(Color.rgb(80, 8, 222));
// //                 l.setFont(Font.font(null, FontWeight.BOLD, 12));
// //             }
// //         });

// //         // AreaChart X-Axis label
// //         ((Labeled) areaChart.getXAxis().lookup(".axis-label")).setTextFill(Color.rgb(3, 15, 252));
// //         ((Labeled) areaChart.getXAxis().lookup(".axis-label")).setFont(Font.font(null, FontWeight.BOLD, 12));

// //         areaChart.getXAxis().lookupAll(".tick-label").forEach(label -> {
// //             if (label instanceof Labeled l) {
// //                 l.setTextFill(Color.rgb(4, 25, 208));
// //                 l.setFont(Font.font(null, FontWeight.BOLD, 12));
// //             }
// //         });

// //         row.getChildren().addAll(barChart, areaChart);

// //         return row;
// //     }
// // }

// package home.Home;

// import java.util.Map;

// import home.dao.FirebasePatient;
// import home.modal.patient.ModalPatientProfilePage;
// //import javafx.application.Application;
// import javafx.geometry.*;
// import javafx.scene.Scene;
// //import javafx.scene.canvas.Canvas;
// //import javafx.scene.canvas.GraphicsContext;
// import javafx.scene.chart.AreaChart;
// import javafx.scene.chart.BarChart;
// import javafx.scene.chart.CategoryAxis;
// import javafx.scene.chart.NumberAxis;
// import javafx.scene.chart.XYChart;
// import javafx.scene.Parent;
// import javafx.scene.control.*;
// import javafx.scene.effect.DropShadow;
// import javafx.scene.image.Image;
// import javafx.scene.image.ImageView;
// import javafx.scene.layout.*;
// import javafx.scene.paint.Color;
// import javafx.scene.paint.CycleMethod;
// import javafx.scene.paint.LinearGradient;
// import javafx.scene.paint.Stop;
// import javafx.scene.shape.Circle;
// import javafx.scene.text.Font;
// import javafx.scene.text.FontWeight;
// import javafx.stage.*;

// public class ProfilePage {
//     ModalPatientProfilePage obj = new ModalPatientProfilePage();

//     private final String THEME_COLOR = "#28A745";
//     Map<String,String> myMap;

//     private Label nameValue = new Label(obj.getName());
//     private Label genderValue = new Label(obj.getGender());
//     private Label ageValue = new Label(obj.getAge());
//     private Label bloodGroupValue = new Label(obj.getBlood());
//     private Label addressValue = new Label(obj.getAddress());
//     private Label emailValue = new Label(obj.getEmail());
//     private Label contactValue = new Label("‪ " + obj.getContact() + " ‬");

//     // private String chronicDiseases = "Hypertension, Asthma";
//     // private String surgeries = "Knee Surgery (2019)";
//     // private String allergies = "Pollen, Dust";
//     // private String medications = "Metformin, Inhaler";
//     // private String disabilities = "None";

//     private String chronicDiseases;
//     private String surgeries;
//     private String allergies;
//     private String medications;
//     private String disabilities;

//     private TextField nameField, addressField, emailField, contactField, ageField, genderField, bloodGroupField;
//     private TextField chronicDiseasesField, surgeriesField, allergiesField, medicationsField, disabilitiesField;

//     public Parent getView(Map<String, String> myMap) {
//         this.myMap=myMap;
//         BorderPane root = new BorderPane();
//         root.setStyle("-fx-background-color: rgb(255, 255, 255);");
//         root.setPadding(new Insets(25));

//         GridPane dataGrid = new GridPane();
//         dataGrid.setHgap(100);
//         dataGrid.setVgap(25);
//         dataGrid.setAlignment(Pos.TOP_LEFT);

//         dataGrid.add(labeledItem("Name", myMap.get("name")), 0, 0);
//         dataGrid.add(labeledItem("Address", myMap.get("address ")), 1, 0);
//         dataGrid.add(labeledItem("Blood Type", myMap.get("blood")), 0, 1);
//         dataGrid.add(labeledItem("Email", myMap.get("email")), 1, 1);
//         dataGrid.add(labeledItem("Age", myMap.get("age")), 0, 2);
//         dataGrid.add(labeledItem("Gender", myMap.get("gender")), 1, 2);
//         dataGrid.add(labeledItem("Contact", myMap.get("contact")), 0, 3);

//         VBox dataSection = new VBox(dataGrid);
//         dataSection.setAlignment(Pos.TOP_LEFT);

//         VBox imageSection = new VBox(20);
//         imageSection.setAlignment(Pos.CENTER);

//         ImageView imageView;
//         try {
//             Image image = new Image(getClass().getResource("/Assets/Images/patient2.png").toExternalForm());
//             imageView = new ImageView(image);
//         } catch (Exception e) {
//             imageView = new ImageView(new Image("https://i.imgur.com/Uw5bZPh.png"));
//         }

//         imageView.setFitWidth(160);
//         imageView.setFitHeight(160);
//         Circle clip = new Circle(80, 80, 80);
//         imageView.setClip(clip);

//         Button editBtn = new Button("Edit Profile");
//         Button vitalBtn = new Button("Vital Records");

//         styleButton(editBtn, "#3F51B5");
//         styleButton(vitalBtn, "#009688");

//         editBtn.setOnAction(e -> showPopup("📝 Edit Profile", buildEditProfileWithFields(), "#3F51B5"));
//         vitalBtn.setOnAction(e -> showPopup("🩺 Vital Records", buildVitalRecordBox(), "#009688"));

//         HBox buttonBox = new HBox(10, editBtn, vitalBtn);
//         buttonBox.setAlignment(Pos.CENTER);
//         imageSection.getChildren().addAll(imageView, buttonBox);

//         HBox content = new HBox(80, imageSection, dataSection);
//         content.setAlignment(Pos.CENTER_LEFT);
//         content.setPadding(new Insets(10));

//         VBox profileCard = new VBox(content);
//         profileCard.setPadding(new Insets(40));
//         profileCard.setAlignment(Pos.TOP_CENTER);
//         profileCard.setBackground(new Background(new BackgroundFill(
//                 Color.rgb(233, 244, 249), new CornerRadii(16), Insets.EMPTY)));
//         // mainLayout.getChildren().addAll(profileCard, getVitalsCardRow());
//         VBox vb = new VBox(10, content, getVitalsCardRow(), getInsightsRow());

//         ScrollPane scrollPane = new ScrollPane(vb);
//         scrollPane.setFitToWidth(true);
//         scrollPane.setStyle("-fx-background-color:rgb(255,255,255);");

//         return scrollPane;
//     }

//     private void showPopup(String titleText, VBox content, String headerColor) {
//         Stage popup = new Stage();
//         popup.initStyle(StageStyle.UTILITY);
//         popup.initModality(Modality.APPLICATION_MODAL);

//         Label headerLabel = new Label(titleText);
//         headerLabel.setStyle("-fx-font-size: 20px; -fx-text-fill: white; -fx-font-weight: bold;");
//         HBox headerBox = new HBox(headerLabel);
//         headerBox.setAlignment(Pos.CENTER_LEFT);
//         headerBox.setPadding(new Insets(15));
//         headerBox.setStyle("-fx-background-color: " + headerColor + "; -fx-background-radius: 12 12 0 0;");

//         Button saveBtn = new Button("Save");
//         Button backBtn = new Button("Back");
//         styleButton(saveBtn, THEME_COLOR);
//         styleButton(backBtn, "#d2eaf6ff");

//         backBtn.setOnAction(ev -> popup.close());

//         saveBtn.setOnAction(ev -> {
//             // Update profile fields
//             nameValue.setText(nameField.getText());
//             addressValue.setText(addressField.getText());
//             emailValue.setText(emailField.getText());
//             contactValue.setText(contactField.getText());
//             ageValue.setText(ageField.getText());
//             genderValue.setText(genderField.getText());
//             bloodGroupValue.setText(bloodGroupField.getText());

//             // Update vitals
//             chronicDiseases = chronicDiseasesField.getText();
//             surgeries = surgeriesField.getText();
//             allergies = allergiesField.getText();
//             medications = medicationsField.getText();
//             disabilities = disabilitiesField.getText();

//             popup.close();
//         });

//         HBox buttonBox = new HBox(15, saveBtn, backBtn);
//         buttonBox.setAlignment(Pos.CENTER);

//         VBox cardContent = new VBox(25, content, buttonBox);
//         cardContent.setPadding(new Insets(30));
//         cardContent.setStyle("-fx-background-color: #fbfcfdff; -fx-background-radius: 0 0 12 12;");

//         VBox box = new VBox(headerBox, cardContent);
//         box.setStyle("-fx-background-radius: 12;");

//         ScrollPane scrollPane = new ScrollPane(box);
//         scrollPane.setFitToWidth(true);
//         scrollPane.setStyle("-fx-background-color: transparent;");

//         Scene scene = new Scene(scrollPane, 800, 600);
//         popup.setScene(scene);
//         popup.show();
//     }

//     private VBox buildEditProfileWithFields() {
//         VBox layout = new VBox(20);
//         layout.setPadding(new Insets(20));

//         Label personalLabel = new Label("Edit Personal Information");
//         personalLabel
//                 .setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #2C3E50; -fx-underline: true;");

//         Label vitalLabel = new Label("Edit Vital Records");
//         vitalLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #2C3E50; -fx-underline: true;");

//         nameField = new TextField(nameValue.getText());
//         addressField = new TextField(addressValue.getText());
//         emailField = new TextField(emailValue.getText());
//         contactField = new TextField(contactValue.getText());
//         ageField = new TextField(ageValue.getText());
//         genderField = new TextField(genderValue.getText());
//         bloodGroupField = new TextField(bloodGroupValue.getText());

//         chronicDiseasesField = new TextField(chronicDiseases);
//         surgeriesField = new TextField(surgeries);
//         allergiesField = new TextField(allergies);
//         medicationsField = new TextField(medications);
//         disabilitiesField = new TextField(disabilities);

//         layout.getChildren().addAll(
//                 personalLabel,
//                 createLabelInput("Name", nameField),
//                 createLabelInput("Address", addressField),
//                 createLabelInput("Email", emailField),
//                 createLabelInput("Contact", contactField),
//                 createLabelInput("Age", ageField),
//                 createLabelInput("Gender", genderField),
//                 createLabelInput("Blood Group", bloodGroupField),
//                 new Separator(),
//                 vitalLabel,
//                 createLabelInput("Chronic Diseases", chronicDiseasesField),
//                 createLabelInput("Surgeries", surgeriesField),
//                 createLabelInput("Allergies", allergiesField),
//                 createLabelInput("Medications", medicationsField),
//                 createLabelInput("Disabilities", disabilitiesField));

//         return layout;
//     }

//     private VBox buildVitalRecordBox() {
//         VBox box = new VBox(15);
//         box.setPadding(new Insets(20));
//         box.setStyle("-fx-background-color: #ffffff; -fx-border-color: #cccccc; -fx-background-radius: 12;");

//         chronicDiseasesField = new TextField(chronicDiseases);
//         surgeriesField = new TextField(surgeries);
//         allergiesField = new TextField(allergies);
//         medicationsField = new TextField(medications);
//         disabilitiesField = new TextField(disabilities);

//         box.getChildren().addAll(
//                 createEditableInput("Chronic Diseases", chronicDiseasesField),
//                 createEditableInput("Surgeries", surgeriesField),
//                 createEditableInput("Allergies", allergiesField),
//                 createEditableInput("Medications", medicationsField),
//                 createEditableInput("Disabilities", disabilitiesField));

//         return box;
//     }

//     private HBox createEditableInput(String labelText, TextField field) {
//         Label label = new Label(labelText + ":");
//         label.setPrefWidth(150);
//         label.setStyle("-fx-font-size: 14px; -fx-text-fill: #34495E;");
//         field.setPrefWidth(300);
//         field.setStyle("-fx-background-color: #ECF0F1; -fx-border-color: #BDC3C7;");
//         HBox box = new HBox(10, label, field);
//         box.setAlignment(Pos.CENTER_LEFT);
//         return box;
//     }

//     private HBox createLabelInput(String labelText, TextField textField) {
//         Label label = new Label(labelText + ":");
//         label.setPrefWidth(150);
//         label.setStyle("-fx-font-size: 14px; -fx-text-fill: #2C3E50;");
//         textField.setPrefWidth(300);
//         textField.setStyle("-fx-background-color: #ECF0F1; -fx-border-color: #BDC3C7;");
//         HBox box = new HBox(10, label, textField);
//         box.setAlignment(Pos.CENTER_LEFT);
//         return box;
//     }

//     private HBox labeledItem(String title, String valueText) {
//     String icon = switch (title) {
//         case "Name" -> "👤";
//         case "Gender" -> "🚻";
//         case "Age" -> "🎂";
//         case "Blood Type" -> "🩸";
//         case "Email" -> "📧";
//         case "Contact" -> "📞";
//         case "Address" -> "📍";
//         default -> "";
//     };

//     Label iconLabel = new Label(icon);
//     iconLabel.setStyle("-fx-font-size: 18px;");

//     Label titleLabel = new Label(title + ":");
//     titleLabel.setStyle("-fx-text-fill: #888; -fx-font-size: 14px; -fx-font-weight: bold;");

//     Label valueLabel = new Label(valueText); // Create label from string
//     valueLabel.setStyle("-fx-text-fill: #111; -fx-font-size: 16px; -fx-font-weight: bold;");

//     HBox row = new HBox(8, iconLabel, titleLabel, valueLabel);
//     row.setAlignment(Pos.CENTER_LEFT);
//     return row;
// }

//     private void styleButton(Button btn, String color) {
//         btn.setStyle("-fx-background-color: " + color
//                 + "; -fx-text-fill: white; -fx-background-radius: 8; -fx-padding: 10 24; -fx-font-size: 15px;");
//         btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color: derive(" + color
//                 + ", 20%); -fx-text-fill: white; -fx-background-radius: 8; -fx-padding: 10 24; -fx-font-size: 15px;"));
//         btn.setOnMouseExited(e -> btn.setStyle("-fx-background-color: " + color
//                 + "; -fx-text-fill: white; -fx-background-radius: 8; -fx-padding: 10 24; -fx-font-size: 15px;"));
//     }

//     private HBox getVitalsCardRow() {
//         HBox row = new HBox(20);
//         row.setPadding(new Insets(10, 0, 0, 0));
//         row.setAlignment(Pos.CENTER);

//         row.getChildren().addAll(
//                 createVitalCard("🔗", "BP Levels", new String[] { "24/04/2024", "16/04/2024", "10/04/2024" },
//                         new String[] { "140", "190", "230" }),
//                 createVitalCard("💧", "Sugar Levels", new String[] { "24/04/2024", "16/04/2024", "10/04/2024" },
//                         new String[] { "140", "190", "230" }),
//                 createVitalCard("❤", "Heart Rate", new String[] { "24/04/2024", "16/04/2024", "10/04/2024" },
//                         new String[] { "110", "120", "100" }),
//                 createVitalCard("⚗", "Cholesterol", new String[] { "24/04/2024", "16/04/2024", "10/04/2024" },
//                         new String[] { "180", "220", "230" }));

//         return row;
//     }

//     private VBox createVitalCard(String icon, String title, String[] dates, String[] values) {
//         VBox card = new VBox(12);
//         card.setPadding(new Insets(20));
//         card.setAlignment(Pos.TOP_CENTER);
//         card.setPrefWidth(300); // Increased width for proper layout
//         card.setStyle(
//                 "-fx-background-color: white; -fx-background-radius: 10; -fx-padding: 15; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 5, 0, 0, 2);");

//         Label iconLabel = new Label(icon);
//         iconLabel.setStyle("-fx-font-size: 32px; -fx-background-color:rgb(170, 186, 248); -fx-padding: 16px; "
//                 + "-fx-background-radius: 50%;");

//         Label titleLabel = new Label(title);
//         titleLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

//         Label subTitle = new Label("Recent Five Visits");
//         subTitle.setStyle("-fx-font-size: 11px; -fx-text-fill: white; -fx-background-color:rgb(9, 36, 190); "
//                 + "-fx-padding: 4px 8px; -fx-background-radius: 6px;");

//         // 🔷 Fake graph (visible blue rectangle)
//         Region fakeChart = new Region();
//         fakeChart.setPrefSize(160, 30); // Width x Height
//         fakeChart.setBackground(new Background(new BackgroundFill(
//                 new LinearGradient(
//                         0, 1, 0, 0, true, CycleMethod.NO_CYCLE,
//                         new Stop(0, Color.rgb(255, 255, 255)),
//                         new Stop(1, Color.rgb(62, 181, 250))),
//                 new CornerRadii(6), Insets.EMPTY)));

//         // 2. Set border
//         fakeChart.setBorder(new Border(new BorderStroke(
//                 Color.web("#64b5f6"),
//                 BorderStrokeStyle.SOLID,
//                 new CornerRadii(6),
//                 new BorderWidths(1))));

//         // 3. Set shadow effect
//         DropShadow shadow = new DropShadow();
//         shadow.setColor(Color.rgb(100, 100, 255, 0.2));
//         shadow.setRadius(3);
//         shadow.setOffsetY(2);
//         shadow.setOffsetX(0);
//         shadow.setSpread(0);

//         fakeChart.setEffect(shadow);
//         // 📅 Table for Dates and Values — Centered
//         VBox table = new VBox(6);
//         table.setAlignment(Pos.CENTER);
//         for (int i = 0; i < dates.length; i++) {
//             Label date = new Label(dates[i]);
//             Label val = new Label(values[i]);
//             val.setStyle("-fx-font-weight: bold;");
//             HBox row = new HBox(10, date, val);
//             row.setAlignment(Pos.CENTER);
//             table.getChildren().add(row);
//         }

//         VBox graphAndTable = new VBox(12, fakeChart, table);
//         graphAndTable.setAlignment(Pos.CENTER);
//         // graphAndTable.setStyle("-fx-background-color(255, 255, 255)");

//         card.getChildren().addAll(iconLabel, titleLabel, subTitle, graphAndTable);

//         return card;
//     }

//     private HBox getInsightsRow() {
//         HBox row = new HBox(140);
//         row.setPadding(new Insets(10, 40, 40, 40));
//         row.setAlignment(Pos.TOP_CENTER);

//         row.setBackground(new Background(new BackgroundFill(
//                 Color.rgb(233, 244, 249), new CornerRadii(16), Insets.EMPTY)));

//         row.setBorder(new Border(new BorderStroke(
//                 Color.web("#cccccc"), // Top border color
//                 BorderStrokeStyle.SOLID, // Top border style
//                 new CornerRadii(10, 10, 0, 0, false), // Rounded top corners
//                 new BorderWidths(2, 0, 0, 0) // Top border only
//         )));

//         // === Insurance Claims (Bar Chart)
//         CategoryAxis xAxis1 = new CategoryAxis();
//         NumberAxis yAxis1 = new NumberAxis();
//         xAxis1.setLabel("Month");
//         BarChart<String, Number> barChart = new BarChart<>(xAxis1, yAxis1);
//         barChart.setTitle("Insurance Claims");
//         barChart.lookup(".chart-title").setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

//         barChart.setLegendVisible(false);
//         barChart.setAnimated(false);
//         barChart.setCategoryGap(10);
//         barChart.setBarGap(3);
//         barChart.setPrefSize(450, 300);

//         XYChart.Series<String, Number> claimsData = new XYChart.Series<>();
//         claimsData.getData().add(new XYChart.Data<>("Jan", 4));
//         claimsData.getData().add(new XYChart.Data<>("Feb", 6));
//         claimsData.getData().add(new XYChart.Data<>("Mar", 5));
//         claimsData.getData().add(new XYChart.Data<>("Apr", 3));
//         claimsData.getData().add(new XYChart.Data<>("May", 2));
//         claimsData.getData().add(new XYChart.Data<>("Jun", 1));
//         claimsData.getData().add(new XYChart.Data<>("Jul", 3));
//         claimsData.getData().add(new XYChart.Data<>("Aug", 2));
//         claimsData.getData().add(new XYChart.Data<>("Sep", 5));
//         claimsData.getData().add(new XYChart.Data<>("Oct", 4));
//         claimsData.getData().add(new XYChart.Data<>("Nov", 2));
//         claimsData.getData().add(new XYChart.Data<>("Dec", 4));
//         barChart.getData().add(claimsData);

//         // === Medical Expenses (Area Chart)
//         CategoryAxis xAxis2 = new CategoryAxis();
//         NumberAxis yAxis2 = new NumberAxis();
//         xAxis2.setLabel("Month");
//         AreaChart<String, Number> areaChart = new AreaChart<>(xAxis2, yAxis2);
//         areaChart.setTitle("Medical Expenses");
//         areaChart.lookup(".chart-title").setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
//         areaChart.setLegendVisible(false);
//         areaChart.setAnimated(false);
//         areaChart.setPrefSize(450, 300);

//         XYChart.Series<String, Number> expenseData = new XYChart.Series<>();
//         expenseData.getData().add(new XYChart.Data<>("Jan", 0));
//         expenseData.getData().add(new XYChart.Data<>("Feb", 2));
//         expenseData.getData().add(new XYChart.Data<>("Mar", 6));
//         expenseData.getData().add(new XYChart.Data<>("Apr", 4));
//         expenseData.getData().add(new XYChart.Data<>("May", 8));
//         expenseData.getData().add(new XYChart.Data<>("Jun", 2));
//         areaChart.getData().add(expenseData);
//         // Set bar fill color using Node style
//         barChart.lookupAll(".default-color0.chart-bar").forEach(n -> {
//             if (n instanceof javafx.scene.shape.Rectangle rect) {
//                 rect.setFill(Color.rgb(123, 185, 247));
//             }
//         });

//         // Area chart fill (requires lookup)
//         areaChart.lookupAll(".default-color0.chart-series-area-fill").forEach(n -> {
//             if (n instanceof javafx.scene.shape.Path path) {
//                 path.setFill(new LinearGradient(
//                         0, 1, 0, 0, true, CycleMethod.NO_CYCLE,
//                         new Stop(0, Color.rgb(119, 181, 217, 1)),
//                         new Stop(1, Color.web("#1b53ecff"))));
//             }
//         });

//         // Area chart line stroke
//         areaChart.lookupAll(".default-color0.chart-series-area-line").forEach(n -> {
//             if (n instanceof javafx.scene.shape.Path path) {
//                 path.setStroke(Color.web("#2196F3"));
//                 path.setStrokeWidth(2.0);
//             }
//         });

//         // X-Axis label styling
//         ((Labeled) barChart.getXAxis().lookup(".axis-label")).setTextFill(Color.rgb(5, 46, 251));
//         ((Labeled) barChart.getXAxis().lookup(".axis-label")).setFont(Font.font(null, FontWeight.BOLD, 12));

//         barChart.getXAxis().lookupAll(".tick-label").forEach(label -> {
//             if (label instanceof Labeled l) {
//                 l.setTextFill(Color.rgb(80, 8, 222));
//                 l.setFont(Font.font(null, FontWeight.BOLD, 12));
//             }
//         });

//         // AreaChart X-Axis label
//         ((Labeled) areaChart.getXAxis().lookup(".axis-label")).setTextFill(Color.rgb(3, 15, 252));
//         ((Labeled) areaChart.getXAxis().lookup(".axis-label")).setFont(Font.font(null, FontWeight.BOLD, 12));

//         areaChart.getXAxis().lookupAll(".tick-label").forEach(label -> {
//             if (label instanceof Labeled l) {
//                 l.setTextFill(Color.rgb(4, 25, 208));
//                 l.setFont(Font.font(null, FontWeight.BOLD, 12));
//             }
//         });

//         row.getChildren().addAll(barChart, areaChart);

//         return row;
//     }
// }

// // package home.Home;

// // import javafx.geometry.*;
// // import javafx.scene.Parent;
// // //import javafx.scene.Scene;
// // import javafx.scene.control.*;
// // import javafx.scene.image.Image;
// // import javafx.scene.image.ImageView;
// // import javafx.scene.layout.*;

// // public class ProfilePage {

// //     private final String THEME_COLOR = "#556EE6";

// //     private Label nameValue, genderValue, ageValue, bloodGroupValue, addressValue, emailValue, contactValue;

// //     private String chronicDiseases = "Diabetes, Thyroid";
// //     private String surgeries = "Appendix surgery";
// //     private String allergies = "Pollen, Penicillin";
// //     private String medications = "Insulin";
// //     private String disabilities = "None";

// //     private VBox dynamicSection = new VBox();

// //     public Parent getView() {
// //         BorderPane root = new BorderPane();
// //         root.setStyle("-fx-background-color: #f4f4f4;");

// //         nameValue = new Label("Dale Hamilton");
// //         genderValue = new Label("Male");
// //         ageValue = new Label("26");
// //         bloodGroupValue = new Label("B+");
// //         addressValue = new Label("123 Main Street, Pune");
// //         emailValue = new Label("dale.hamilton@example.com");
// //         contactValue = new Label("‪‪+91 9876543210‬‬");

// //         GridPane dataGrid = new GridPane();
// //         dataGrid.setHgap(100);
// //         dataGrid.setVgap(20);
// //         dataGrid.setAlignment(Pos.CENTER_LEFT);
// //         dataGrid.add(labeledItem("Name", nameValue), 0, 0);
// //         dataGrid.add(labeledItem("Address", addressValue), 1, 0);
// //         dataGrid.add(labeledItem("Blood Type", bloodGroupValue), 0, 1);
// //         dataGrid.add(labeledItem("Email", emailValue), 1, 1);

// //         HBox row3 = new HBox();
// //         row3.setSpacing(120);
// //         row3.setAlignment(Pos.TOP_LEFT);
// //         VBox leftBox = new VBox(10, labeledItem("Age", ageValue), labeledItem("Gender", genderValue));
// //         VBox rightBox = new VBox(labeledItem("Contact", contactValue));
// //         rightBox.setTranslateX(40);
// //         row3.getChildren().addAll(leftBox, rightBox);
// //         row3.setPrefWidth(600);

// //         VBox dataSection = new VBox(20, dataGrid, row3);
// //         dataSection.setAlignment(Pos.TOP_LEFT);

// //         VBox imageSection = new VBox(20);
// //         imageSection.setAlignment(Pos.CENTER);

// //         ImageView imageView = new ImageView(
// //                 // new
// //                 // Image(getClass().getResource("/Assets/Images/patient2.png").toExternalForm()));
// //                 new Image(getClass().getResource("/Assets/Images/patient2.png").toExternalForm()));

// //         imageView.setFitWidth(160);
// //         imageView.setFitHeight(160);
// //         imageView.setClip(new javafx.scene.shape.Circle(80, 80, 80));

// //         Button editBtn = new Button("Edit Profile");
// //         Button vitalBtn = new Button("Vital Records");
// //         styleButton(editBtn);
// //         styleButton(vitalBtn);

// //         editBtn.setOnAction(e -> {
// //             dynamicSection.getChildren().clear();
// //             ScrollPane scrollPane = new ScrollPane(buildEditProfileFormWithVitals());
// //             scrollPane.setFitToWidth(true);
// //             scrollPane.setPadding(new Insets(10));
// //             scrollPane.setPrefViewportHeight(300);
// //             dynamicSection.getChildren().add(scrollPane);
// //         });

// //         vitalBtn.setOnAction(e -> {
// //             dynamicSection.getChildren().clear();
// //             ScrollPane scrollPane = new ScrollPane(buildVitalRecordBoxStyle());
// //             scrollPane.setFitToWidth(true);
// //             scrollPane.setPadding(new Insets(10));
// //             scrollPane.setPrefViewportHeight(300);
// //             dynamicSection.getChildren().add(scrollPane);
// //         });

// //         HBox buttonBox = new HBox(10, editBtn, vitalBtn);
// //         buttonBox.setAlignment(Pos.CENTER);
// //         imageSection.getChildren().addAll(imageView, buttonBox);

// //         HBox content = new HBox(80, dataSection, imageSection);
// //         content.setAlignment(Pos.CENTER_LEFT);
// //         content.setPadding(new Insets(0, 0, 0, 200));

// //         dynamicSection.setPadding(new Insets(30, 0, 0, 0));
// //         dynamicSection.setSpacing(20);
// //         dynamicSection.setAlignment(Pos.TOP_CENTER);

// //         VBox card = new VBox(30, content, dynamicSection);
// //         card.setPadding(new Insets(40));
// //         card.setAlignment(Pos.TOP_CENTER);
// //         card.setStyle(
// //                 "-fx-background-color: #E3F2FD;" +
// //                         "-fx-border-color: #ccc transparent transparent transparent;" +
// //                         "-fx-border-width: 2px 0 0 0;" +
// //                         "-fx-border-radius: 10 10 0 0;" +
// //                         "-fx-background-radius: 16;" +
// //                         "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0.3, 0, 5);");

// //         VBox topAlignedWrapper = new VBox(card);
// //         topAlignedWrapper.setAlignment(Pos.TOP_CENTER);
// //         topAlignedWrapper.setPadding(new Insets(20));
// //         root.setTop(topAlignedWrapper);

// //         return root;
// //     }

// //     private void styleButton(Button btn) {
// //         btn.setStyle("-fx-background-color: " + THEME_COLOR
// //                 + "; -fx-text-fill: white; -fx-background-radius: 8; -fx-padding: 8 16; -fx-font-size: 14px;");
// //     }

// //     private VBox buildEditProfileFormWithVitals() {
// //         VBox layout = new VBox(20);
// //         layout.setPadding(new Insets(20));

// //         TextField nameField = new TextField(nameValue.getText());
// //         TextField addressField = new TextField(addressValue.getText());
// //         TextField emailField = new TextField(emailValue.getText());
// //         TextField contactField = new TextField(contactValue.getText());
// //         TextField ageField = new TextField(ageValue.getText());

// //         ComboBox<String> genderBox = new ComboBox<>();
// //         genderBox.getItems().addAll("Male", "Female", "Other");
// //         genderBox.setValue(genderValue.getText());

// //         TextField bloodGroupField = new TextField(bloodGroupValue.getText());

// //         TextField chronicField = new TextField(chronicDiseases);
// //         TextField surgeryField = new TextField(surgeries);
// //         TextField allergyField = new TextField(allergies);
// //         TextField medicationField = new TextField(medications);
// //         TextField disabilityField = new TextField(disabilities);

// //         VBox vitalBox = new VBox(15);
// //         vitalBox.setPadding(new Insets(15));
// //         vitalBox.setStyle(
// //                 "-fx-background-color: #ffffff; -fx-background-radius: 12; -fx-border-color: #cccccc; -fx-border-radius: 12;");

// //         vitalBox.getChildren().addAll(
// //                 createInputRow("Chronic Diseases", chronicField),
// //                 createInputRow("Surgeries", surgeryField),
// //                 createInputRow("Allergies", allergyField),
// //                 createInputRow("Medications", medicationField),
// //                 createInputRow("Disabilities", disabilityField));

// //         Button saveBtn = new Button("Save");
// //         Button backBtn = new Button("Back");
// //         styleButton(saveBtn);
// //         styleButton(backBtn);

// //         HBox btnBox = new HBox(15, saveBtn, backBtn);
// //         btnBox.setAlignment(Pos.CENTER);

// //         backBtn.setOnAction(e -> dynamicSection.getChildren().clear());

// //         Label personalLabel = new Label("Edit Personal Information");
// //         personalLabel
// //                 .setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #2C3E50; -fx-underline: true;");

// //         Label vitalLabel = new Label("Edit Vital Records");
// //         vitalLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #2C3E50; -fx-underline: true;");

// //         layout.getChildren().addAll(
// //                 personalLabel,
// //                 createInputRow("Name", nameField),
// //                 createInputRow("Address", addressField),
// //                 createInputRow("Email", emailField),
// //                 createInputRow("Contact", contactField),
// //                 createInputRow("Age", ageField),
// //                 createInputRow("Gender", genderBox),
// //                 createInputRow("Blood Group", bloodGroupField),
// //                 new Separator(),
// //                 vitalLabel,
// //                 vitalBox,
// //                 btnBox);

// //         return layout;
// //     }

// //     private VBox buildVitalRecordBoxStyle() {
// //         VBox box = new VBox(15);
// //         box.setPadding(new Insets(20));
// //         box.setStyle(
// //                 "-fx-background-color: #ffffff; -fx-background-radius: 12; -fx-border-radius: 12; -fx-border-color: #cccccc;");
// //         box.getChildren().addAll(
// //                 createLabeledBox("Chronic Diseases", chronicDiseases),
// //                 createLabeledBox("Surgeries", surgeries),
// //                 createLabeledBox("Allergies", allergies),
// //                 createLabeledBox("Medications", medications),
// //                 createLabeledBox("Disabilities", disabilities));
// //         return box;
// //     }

// //     private VBox createLabeledBox(String title, String value) {
// //         VBox container = new VBox(5);
// //         container.setPadding(new Insets(10));
// //         container.setStyle(
// //                 "-fx-background-color: #f4f8ff; -fx-border-color: #cccccc; -fx-background-radius: 8; -fx-border-radius: 8;");
// //         Label titleLabel = new Label(title);
// //         titleLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 14;");
// //         Label valLabel = new Label(value);
// //         valLabel.setStyle("-fx-font-size: 14;");
// //         container.getChildren().addAll(titleLabel, valLabel);
// //         return container;
// //     }

// //     private HBox createInputRow(String labelText, Control inputControl) {
// //         Label label = new Label(labelText + ":");
// //         label.setPrefWidth(180);
// //         label.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");
// //         HBox row = new HBox(10, label, inputControl);
// //         row.setAlignment(Pos.CENTER_LEFT);
// //         return row;
// //     }

// //     private HBox labeledItem(String title, Label valueLabel) {
// //         String icon = switch (title) {
// //             case "Name" -> "👤";
// //             case "Gender" -> "🚻";
// //             case "Age" -> "🎂";
// //             case "Blood Type" -> "🩸";
// //             case "Email" -> "📧";
// //             case "Contact" -> "📞";
// //             case "Address" -> "📍";
// //             default -> "";
// //         };
// //         Label iconLabel = new Label(icon);
// //         iconLabel.setStyle("-fx-font-size: 18px; -fx-text-fill: black;");
// //         Label titleLabel = new Label(title);
// //         titleLabel.setStyle("-fx-text-fill: #888; -fx-font-size: 13px;");
// //         valueLabel.setStyle("-fx-text-fill: #111; -fx-font-size: 16px; -fx-font-weight: bold;");
// //         VBox textBox = new VBox(2, titleLabel, valueLabel);
// //         HBox box = new HBox(10, iconLabel, textBox);
// //         box.setAlignment(Pos.CENTER_LEFT);
// //         return box;

// //     }
// // }

package home.Home;

import java.util.Map;

import home.dao.FirebasePatient;
import home.modal.patient.ModalPatientProfilePage;
//import javafx.application.Application;
import javafx.geometry.*;
import javafx.scene.Scene;
//import javafx.scene.canvas.Canvas;
//import javafx.scene.canvas.GraphicsContext;
import javafx.scene.chart.AreaChart;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.*;

public class ProfilePage {
    ModalPatientProfilePage obj = new ModalPatientProfilePage();

    public static ImageView imageView = null;

    private final String THEME_COLOR = "#28A745";

    private Label nameValue = new Label(obj.getName());
    private Label genderValue = new Label(obj.getGender());
    private Label ageValue = new Label(obj.getAge());
    private Label bloodGroupValue = new Label(obj.getBlood());
    private Label addressValue = new Label(obj.getAddress());
    private Label emailValue = new Label(obj.getEmail());
    private Label contactValue = new Label("‪ " + obj.getContact() + " ‬");

    // private String chronicDiseases = "Hypertension, Asthma";
    // private String surgeries = "Knee Surgery (2019)";
    // private String allergies = "Pollen, Dust";
    // private String medications = "Metformin, Inhaler";
    // private String disabilities = "None";

    private String chronicDiseases;
    private String height;
    private String weight;
    private String allergies;
    private String blood;

    private TextField nameField, addressField, emailField, contactField, ageField, genderField, bloodGroupField;
    private TextField chronicDiseasesField, surgeriesField, allergiesField, medicationsField, disabilitiesField;
    Map<String, String> myMap;

    public Parent getView(Map<String, String> myMap) {

        this.myMap = myMap;
        System.out.println("Printing Map" + myMap);
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: rgb(255, 255, 255);");
        root.setPadding(new Insets(25));

        GridPane dataGrid = new GridPane();
        dataGrid.setHgap(100);
        dataGrid.setVgap(25);
        dataGrid.setAlignment(Pos.TOP_LEFT);

        dataGrid.add(labeledItem("Name", myMap.get("name")), 0, 0);
        dataGrid.add(labeledItem("Address", myMap.get("address ")), 1, 0);
        dataGrid.add(labeledItem("Blood Type", myMap.get("blood")), 0, 1);
        dataGrid.add(labeledItem("Email", myMap.get("email")), 1, 1);
        dataGrid.add(labeledItem("Age", myMap.get("age")), 0, 2);
        dataGrid.add(labeledItem("Gender", myMap.get("gender")), 1, 2);
        dataGrid.add(labeledItem("Contact", myMap.get("contact")), 0, 3);

        VBox dataSection = new VBox(dataGrid);
        dataSection.setAlignment(Pos.TOP_LEFT);

        VBox imageSection = new VBox(20);
        imageSection.setAlignment(Pos.CENTER);
        // Assets/icons/default emoji.jpg
        ImageView imageView;

        imageView = new ImageView("Assets/icons/default emoji.jpg");
        String profilepic = myMap.get("imageUrl");
        if (profilepic != null && !profilepic.isEmpty()) {
            imageView = new ImageView(new Image(profilepic));
            Home.profilePic.setImage(new Image(profilepic));
            PatientDashboard.imageView = new ImageView(new Image(profilepic));
        }
        imageView.setFitWidth(160);
        imageView.setFitHeight(160);
        Circle clip = new Circle(80, 80, 80);
        imageView.setClip(clip);

        Button editBtn = new Button("Edit Profile");
        Button vitalBtn = new Button("Vital Records");

        styleButton(editBtn, "#3F51B5");
        styleButton(vitalBtn, "#009688");

        editBtn.setOnAction(e -> showPopup("📝 Edit Profile", buildEditProfileWithFields(), "#3F51B5"));
        vitalBtn.setOnAction(e -> showPopup("🩺 Vital Records", buildVitalRecordBox(), "#009688"));

        HBox buttonBox = new HBox(10, editBtn, vitalBtn);
        buttonBox.setAlignment(Pos.CENTER);
        imageSection.getChildren().addAll(imageView, buttonBox);

        HBox content = new HBox(80, imageSection, dataSection);
        content.setAlignment(Pos.CENTER_LEFT);
        content.setPadding(new Insets(10));

        VBox profileCard = new VBox(content);
        profileCard.setPadding(new Insets(40));
        profileCard.setAlignment(Pos.TOP_CENTER);
        profileCard.setBackground(new Background(new BackgroundFill(
                Color.rgb(233, 244, 249), new CornerRadii(16), Insets.EMPTY)));
        // mainLayout.getChildren().addAll(profileCard, getVitalsCardRow());
        VBox vb = new VBox(10, content, getVitalsCardRow(), getInsightsRow());

        ScrollPane scrollPane = new ScrollPane(vb);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color:rgb(255,255,255);");

        return scrollPane;
    }

    private void showPopup(String titleText, VBox content, String headerColor) {
        Stage popup = new Stage();
        popup.initStyle(StageStyle.UTILITY);
        popup.initModality(Modality.APPLICATION_MODAL);

        Label headerLabel = new Label(titleText);
        headerLabel.setStyle("-fx-font-size: 20px; -fx-text-fill: white; -fx-font-weight: bold;");
        HBox headerBox = new HBox(headerLabel);
        headerBox.setAlignment(Pos.CENTER_LEFT);
        headerBox.setPadding(new Insets(15));
        headerBox.setStyle("-fx-background-color: " + headerColor + "; -fx-background-radius: 12 12 0 0;");

        Button saveBtn = new Button("Save");
        Button backBtn = new Button("Back");
        styleButton(saveBtn, THEME_COLOR);
        styleButton(backBtn, "#576eedff");

        backBtn.setOnAction(ev -> popup.close());

        saveBtn.setOnAction(ev -> {

            
            // Update profile fields
            nameValue.setText(nameField.getText());
            addressValue.setText(addressField.getText());
            emailValue.setText(emailField.getText());
            contactValue.setText(contactField.getText());
            ageValue.setText(ageField.getText());
            genderValue.setText(genderField.getText());
            bloodGroupValue.setText(bloodGroupField.getText());

            // Update vitals
            chronicDiseases = chronicDiseasesField.getText();
            height = surgeriesField.getText();
            weight = allergiesField.getText();
            allergies = medicationsField.getText();
            blood = disabilitiesField.getText();

            popup.close();
        });

        HBox buttonBox = new HBox(15, saveBtn, backBtn);
        buttonBox.setAlignment(Pos.CENTER);

        VBox cardContent = new VBox(25, content, buttonBox);
        cardContent.setPadding(new Insets(30));
        cardContent.setStyle("-fx-background-color: #fbfcfdff; -fx-background-radius: 0 0 12 12;");

        VBox box = new VBox(headerBox, cardContent);
        box.setStyle("-fx-background-radius: 12;");

        ScrollPane scrollPane = new ScrollPane(box);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: transparent;");

        Scene scene = new Scene(scrollPane, 800, 600);
        popup.setScene(scene);
        popup.show();
    }

    private VBox buildEditProfileWithFields() {
        VBox layout = new VBox(20);
        layout.setPadding(new Insets(20));

        Label personalLabel = new Label("Edit Personal Information");
        personalLabel
                .setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #2C3E50; -fx-underline: true;");

        Label vitalLabel = new Label("Edit Vital Records");
        vitalLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #2C3E50; -fx-underline: true;");

        nameField = new TextField(nameValue.getText());
        addressField = new TextField(addressValue.getText());
        emailField = new TextField(emailValue.getText());
        contactField = new TextField(contactValue.getText());
        ageField = new TextField(ageValue.getText());
        genderField = new TextField(genderValue.getText());
        bloodGroupField = new TextField(bloodGroupValue.getText());

        chronicDiseasesField = new TextField(chronicDiseases);
        surgeriesField = new TextField(height);
        allergiesField = new TextField(weight);
        medicationsField = new TextField(allergies);
        disabilitiesField = new TextField(blood);

        layout.getChildren().addAll(
                personalLabel,
                createLabelInput("Name", nameField),
                createLabelInput("Address", addressField),
                createLabelInput("Email", emailField),
                createLabelInput("Contact", contactField),
                createLabelInput("Age", ageField),
                createLabelInput("Gender", genderField),
                createLabelInput("Blood Group", bloodGroupField),
                new Separator(),
                vitalLabel,
                createLabelInput("Chronic Diseases", chronicDiseasesField),
                createLabelInput("Height", surgeriesField),
                createLabelInput("Weight", allergiesField),
                createLabelInput("Allergies", medicationsField),
                createLabelInput("Blood", disabilitiesField));

        return layout;
    }

    private VBox buildVitalRecordBox() {
        VBox box = new VBox(15);
        box.setPadding(new Insets(20));
        box.setStyle("-fx-background-color: #ffffff; -fx-border-color: #cccccc; -fx-background-radius: 12;");

        chronicDiseasesField = new TextField(chronicDiseases);
        surgeriesField = new TextField(height);
        allergiesField = new TextField(weight);
        medicationsField = new TextField(allergies);
        disabilitiesField = new TextField(blood);

        box.getChildren().addAll(
                createEditableInput("Chronic Diseases", chronicDiseasesField),
                createEditableInput("Height", surgeriesField),
                createEditableInput("Weight", allergiesField),
                createEditableInput("Allergies", medicationsField),
                createEditableInput("Blood", disabilitiesField));

        return box;
    }

    private HBox createEditableInput(String labelText, TextField field) {
        Label label = new Label(labelText + ":");
        label.setPrefWidth(150);
        label.setStyle("-fx-font-size: 14px; -fx-text-fill: #34495E;");
        field.setPrefWidth(300);
        field.setStyle("-fx-background-color: #ECF0F1; -fx-border-color: #BDC3C7;");
        HBox box = new HBox(10, label, field);
        box.setAlignment(Pos.CENTER_LEFT);
        return box;
    }

    private HBox createLabelInput(String labelText, TextField textField) {
        Label label = new Label(labelText + ":");
        label.setPrefWidth(150);
        label.setStyle("-fx-font-size: 14px; -fx-text-fill: #2C3E50;");
        textField.setPrefWidth(300);
        textField.setStyle("-fx-background-color: #ECF0F1; -fx-border-color: #BDC3C7;");
        HBox box = new HBox(10, label, textField);
        box.setAlignment(Pos.CENTER_LEFT);
        return box;
    }

    private HBox labeledItem(String title, String valueText) {
        String icon = switch (title) {
            case "Name" -> "👤";
            case "Gender" -> "🚻";
            case "Age" -> "🎂";
            case "Blood Type" -> "🩸";
            case "Email" -> "📧";
            case "Contact" -> "📞";
            case "Address" -> "📍";
            default -> "";
        };

        Label iconLabel = new Label(icon);
        iconLabel.setStyle("-fx-font-size: 18px;");

        Label titleLabel = new Label(title + ":");
        titleLabel.setStyle("-fx-text-fill: #888; -fx-font-size: 14px; -fx-font-weight: bold;");

        Label valueLabel = new Label(valueText); // Create label from string
        valueLabel.setStyle("-fx-text-fill: #111; -fx-font-size: 16px; -fx-font-weight: bold;");

        HBox row = new HBox(8, iconLabel, titleLabel, valueLabel);
        row.setAlignment(Pos.CENTER_LEFT);
        return row;
    }

    private void styleButton(Button btn, String color) {
        btn.setStyle("-fx-background-color: " + color
                + "; -fx-text-fill: white; -fx-background-radius: 8; -fx-padding: 10 24; -fx-font-size: 15px;");
        btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color: derive(" + color
                + ", 20%); -fx-text-fill: white; -fx-background-radius: 8; -fx-padding: 10 24; -fx-font-size: 15px;"));
        btn.setOnMouseExited(e -> btn.setStyle("-fx-background-color: " + color
                + "; -fx-text-fill: white; -fx-background-radius: 8; -fx-padding: 10 24; -fx-font-size: 15px;"));
    }

    private HBox getVitalsCardRow() {
        HBox row = new HBox(20);
        row.setPadding(new Insets(10, 0, 0, 0));
        row.setAlignment(Pos.CENTER);

        row.getChildren().addAll(
                createVitalCard("🔗", "BP Levels", new String[] { "24/04/2024", "16/04/2024", "10/04/2024" },
                        new String[] { "140", "190", "230" }),
                createVitalCard("💧", "Sugar Levels", new String[] { "24/04/2024", "16/04/2024", "10/04/2024" },
                        new String[] { "140", "190", "230" }),
                createVitalCard("❤", "Heart Rate", new String[] { "24/04/2024", "16/04/2024", "10/04/2024" },
                        new String[] { "110", "120", "100" }),
                createVitalCard("⚗", "Cholesterol", new String[] { "24/04/2024", "16/04/2024", "10/04/2024" },
                        new String[] { "180", "220", "230" }));

        return row;
    }

    private VBox createVitalCard(String icon, String title, String[] dates, String[] values) {
        VBox card = new VBox(12);
        card.setPadding(new Insets(20));
        card.setAlignment(Pos.TOP_CENTER);
        card.setPrefWidth(300); // Increased width for proper layout
        card.setStyle(
                "-fx-background-color: white; -fx-background-radius: 10; -fx-padding: 15; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 5, 0, 0, 2);");

        Label iconLabel = new Label(icon);
        iconLabel.setStyle("-fx-font-size: 32px; -fx-background-color:rgb(170, 186, 248); -fx-padding: 16px; "
                + "-fx-background-radius: 50%;");

        Label titleLabel = new Label(title);
        titleLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        Label subTitle = new Label("Recent Five Visits");
        subTitle.setStyle("-fx-font-size: 11px; -fx-text-fill: white; -fx-background-color:rgb(9, 36, 190); "
                + "-fx-padding: 4px 8px; -fx-background-radius: 6px;");

        // 🔷 Fake graph (visible blue rectangle)
        Region fakeChart = new Region();
        fakeChart.setPrefSize(160, 30); // Width x Height
        fakeChart.setBackground(new Background(new BackgroundFill(
                new LinearGradient(
                        0, 1, 0, 0, true, CycleMethod.NO_CYCLE,
                        new Stop(0, Color.rgb(255, 255, 255)),
                        new Stop(1, Color.rgb(62, 181, 250))),
                new CornerRadii(6), Insets.EMPTY)));

        // 2. Set border
        fakeChart.setBorder(new Border(new BorderStroke(
                Color.web("#64b5f6"),
                BorderStrokeStyle.SOLID,
                new CornerRadii(6),
                new BorderWidths(1))));

        // 3. Set shadow effect
        DropShadow shadow = new DropShadow();
        shadow.setColor(Color.rgb(100, 100, 255, 0.2));
        shadow.setRadius(3);
        shadow.setOffsetY(2);
        shadow.setOffsetX(0);
        shadow.setSpread(0);

        fakeChart.setEffect(shadow);
        // 📅 Table for Dates and Values — Centered
        VBox table = new VBox(6);
        table.setAlignment(Pos.CENTER);
        for (int i = 0; i < dates.length; i++) {
            Label date = new Label(dates[i]);
            Label val = new Label(values[i]);
            val.setStyle("-fx-font-weight: bold;");
            HBox row = new HBox(10, date, val);
            row.setAlignment(Pos.CENTER);
            table.getChildren().add(row);
        }

        VBox graphAndTable = new VBox(12, fakeChart, table);
        graphAndTable.setAlignment(Pos.CENTER);
        // graphAndTable.setStyle("-fx-background-color(255, 255, 255)");

        card.getChildren().addAll(iconLabel, titleLabel, subTitle, graphAndTable);

        return card;
    }

    private HBox getInsightsRow() {
        HBox row = new HBox(140);
        row.setPadding(new Insets(10, 40, 40, 40));
        row.setAlignment(Pos.TOP_CENTER);

        row.setBackground(new Background(new BackgroundFill(
                Color.rgb(233, 244, 249), new CornerRadii(16), Insets.EMPTY)));

        row.setBorder(new Border(new BorderStroke(
                Color.web("#cccccc"), // Top border color
                BorderStrokeStyle.SOLID, // Top border style
                new CornerRadii(10, 10, 0, 0, false), // Rounded top corners
                new BorderWidths(2, 0, 0, 0) // Top border only
        )));

        // === Insurance Claims (Bar Chart)
        CategoryAxis xAxis1 = new CategoryAxis();
        NumberAxis yAxis1 = new NumberAxis();
        xAxis1.setLabel("Month");
        BarChart<String, Number> barChart = new BarChart<>(xAxis1, yAxis1);
        barChart.setTitle("Insurance Claims");
        barChart.lookup(".chart-title").setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        barChart.setLegendVisible(false);
        barChart.setAnimated(false);
        barChart.setCategoryGap(10);
        barChart.setBarGap(3);
        barChart.setPrefSize(450, 300);

        XYChart.Series<String, Number> claimsData = new XYChart.Series<>();
        claimsData.getData().add(new XYChart.Data<>("Jan", 4));
        claimsData.getData().add(new XYChart.Data<>("Feb", 6));
        claimsData.getData().add(new XYChart.Data<>("Mar", 5));
        claimsData.getData().add(new XYChart.Data<>("Apr", 3));
        claimsData.getData().add(new XYChart.Data<>("May", 2));
        claimsData.getData().add(new XYChart.Data<>("Jun", 1));
        claimsData.getData().add(new XYChart.Data<>("Jul", 3));
        claimsData.getData().add(new XYChart.Data<>("Aug", 2));
        claimsData.getData().add(new XYChart.Data<>("Sep", 5));
        claimsData.getData().add(new XYChart.Data<>("Oct", 4));
        claimsData.getData().add(new XYChart.Data<>("Nov", 2));
        claimsData.getData().add(new XYChart.Data<>("Dec", 4));
        barChart.getData().add(claimsData);

        // === Medical Expenses (Area Chart)
        CategoryAxis xAxis2 = new CategoryAxis();
        NumberAxis yAxis2 = new NumberAxis();
        xAxis2.setLabel("Month");
        AreaChart<String, Number> areaChart = new AreaChart<>(xAxis2, yAxis2);
        areaChart.setTitle("Medical Expenses");
        areaChart.lookup(".chart-title").setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        areaChart.setLegendVisible(false);
        areaChart.setAnimated(false);
        areaChart.setPrefSize(450, 300);

        XYChart.Series<String, Number> expenseData = new XYChart.Series<>();
        expenseData.getData().add(new XYChart.Data<>("Jan", 0));
        expenseData.getData().add(new XYChart.Data<>("Feb", 2));
        expenseData.getData().add(new XYChart.Data<>("Mar", 6));
        expenseData.getData().add(new XYChart.Data<>("Apr", 4));
        expenseData.getData().add(new XYChart.Data<>("May", 8));
        expenseData.getData().add(new XYChart.Data<>("Jun", 2));
        areaChart.getData().add(expenseData);
        // Set bar fill color using Node style
        barChart.lookupAll(".default-color0.chart-bar").forEach(n -> {
            if (n instanceof javafx.scene.shape.Rectangle rect) {
                rect.setFill(Color.rgb(123, 185, 247));
            }
        });

        // Area chart fill (requires lookup)
        areaChart.lookupAll(".default-color0.chart-series-area-fill").forEach(n -> {
            if (n instanceof javafx.scene.shape.Path path) {
                path.setFill(new LinearGradient(
                        0, 1, 0, 0, true, CycleMethod.NO_CYCLE,
                        new Stop(0, Color.rgb(119, 181, 217, 1)),
                        new Stop(1, Color.web("#1b53ecff"))));
            }
        });

        // Area chart line stroke
        areaChart.lookupAll(".default-color0.chart-series-area-line").forEach(n -> {
            if (n instanceof javafx.scene.shape.Path path) {
                path.setStroke(Color.web("#2196F3"));
                path.setStrokeWidth(2.0);
            }
        });

        // X-Axis label styling
        ((Labeled) barChart.getXAxis().lookup(".axis-label")).setTextFill(Color.rgb(5, 46, 251));
        ((Labeled) barChart.getXAxis().lookup(".axis-label")).setFont(Font.font(null, FontWeight.BOLD, 12));

        barChart.getXAxis().lookupAll(".tick-label").forEach(label -> {
            if (label instanceof Labeled l) {
                l.setTextFill(Color.rgb(80, 8, 222));
                l.setFont(Font.font(null, FontWeight.BOLD, 12));
            }
        });

        // AreaChart X-Axis label
        ((Labeled) areaChart.getXAxis().lookup(".axis-label")).setTextFill(Color.rgb(3, 15, 252));
        ((Labeled) areaChart.getXAxis().lookup(".axis-label")).setFont(Font.font(null, FontWeight.BOLD, 12));

        areaChart.getXAxis().lookupAll(".tick-label").forEach(label -> {
            if (label instanceof Labeled l) {
                l.setTextFill(Color.rgb(4, 25, 208));
                l.setFont(Font.font(null, FontWeight.BOLD, 12));
            }
        });

        row.getChildren().addAll(barChart, areaChart);

        return row;
    }
}