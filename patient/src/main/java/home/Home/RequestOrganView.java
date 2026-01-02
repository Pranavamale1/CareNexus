// package home.Home;

// import javafx.geometry.*;
// import javafx.scene.Parent;
// import javafx.scene.control.*;
// import javafx.scene.image.*;
// import javafx.scene.layout.*;
// import javafx.scene.paint.Color;
// import javafx.scene.shape.Rectangle;
// import javafx.scene.text.*;

// public class RequestOrganView {

//     public Parent getView() {
//         VBox root = new VBox(30);
//         root.setPadding(new Insets(40));
//         root.setAlignment(Pos.TOP_CENTER);
//         root.setStyle("-fx-background-color: #eaf4fb; -fx-border-color: #87cefa; -fx-border-width: 2px;");

//         Label mainTitle = new Label("Organ Donation");
//         mainTitle.setFont(Font.font("Poppins", FontWeight.BOLD, 28));
//         mainTitle.setTextFill(Color.web("#3CCFCF"));

//         Label subTitle = new Label("The power within us all");
//         subTitle.setFont(Font.font("Arial", FontWeight.NORMAL, 20));
//         subTitle.setTextFill(Color.web("#222"));

//         VBox headerBox = new VBox(5, mainTitle, subTitle);
//         headerBox.setAlignment(Pos.CENTER);

//         HBox cardContainer = new HBox(30);
//         cardContainer.setAlignment(Pos.CENTER);
//         cardContainer.getChildren().addAll(
//                 createCard("/Assets/Images/heart.png", "1",
//                         "Organ donation after death is a selfless act; one donor can gift life to over 8 people. "
//                                 + "All organs can be donated posthumously, or a living donor can."),
//                 createCard("/Assets/Images/kidney.png", "2",
//                         "A person can donate all their organs after death – Heart, kidneys, lungs, liver, pancreas & small intestine. "
//                                 + "While alive, 1 donor can donate 1 kidney or part of their liver."),
//                 createCard("/Assets/Images/lungs.png", "3",
//                         "Pledge to be a donor now. Make the decision for yourself! If you wish to be an organ donor, "
//                                 + "inform your family. In India, organ donations require consent from the family."));

//         Button requestOrganButton = new Button("Request Organ");
//         requestOrganButton.setFont(Font.font("Arial", FontWeight.BOLD, 16));
//         requestOrganButton.setTextFill(Color.WHITE);
//         requestOrganButton.setStyle("""
//                     -fx-background-color: #3CCFCF;
//                     -fx-background-radius: 8;
//                     -fx-padding: 10 20;
//                 """);

//         requestOrganButton.setOnMouseEntered(e -> requestOrganButton.setStyle("""
//                     -fx-background-color: #2fb7b7;
//                     -fx-background-radius: 8;
//                     -fx-padding: 10 20;
//                 """));

//         requestOrganButton.setOnMouseExited(e -> requestOrganButton.setStyle("""
//                     -fx-background-color: #3CCFCF;
//                     -fx-background-radius: 8;
//                     -fx-padding: 10 20;
//                 """));

//         VBox contentBox = new VBox(30, headerBox, cardContainer, requestOrganButton);
//         contentBox.setAlignment(Pos.CENTER);
//         contentBox.setPadding(new Insets(10));

//         ScrollPane scrollPane = new ScrollPane(contentBox);
//         scrollPane.setFitToWidth(true);
//         scrollPane.setStyle("-fx-background: transparent; -fx-border-color: transparent;");
//         return scrollPane;
//     }

//     private VBox createCard(String imagePath, String number, String contentText) {
//         Image image;
//         try {
//             image = new Image(getClass().getResourceAsStream(imagePath));
//         } catch (Exception e) {
//             System.err.println("Image not found: " + imagePath);
//             image = new Image("https://via.placeholder.com/80");
//         }

//         ImageView imageView = new ImageView(image);
//         imageView.setFitWidth(80);
//         imageView.setFitHeight(80);
//         Rectangle clip = new Rectangle(80, 80);
//         clip.setArcWidth(30);
//         clip.setArcHeight(30);
//         imageView.setClip(clip);

//         Label numberLabel = new Label(number);
//         numberLabel.setFont(Font.font("Arial", FontWeight.BOLD, 30));
//         numberLabel.setTextFill(Color.web("#F66B7B"));

//         Text content = new Text(contentText);
//         content.setFont(Font.font("Arial", FontWeight.NORMAL, 13));
//         content.setWrappingWidth(220);
//         content.setFill(Color.web("#333"));

//         VBox box = new VBox(15, imageView, numberLabel, content);
//         box.setAlignment(Pos.TOP_CENTER);
//         box.setPadding(new Insets(20));
//         box.setPrefWidth(250);
//         box.setStyle("""
//                     -fx-background-color: #ffffff;
//                     -fx-background-radius: 15;
//                     -fx-border-radius: 15;
//                     -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 6, 0, 0, 3);
//                 """);

//         box.setOnMouseEntered(e -> box.setStyle("""
//                     -fx-background-color: #ffffff;
//                     -fx-background-radius: 15;
//                     -fx-border-color: #3CCFCF;
//                     -fx-border-width: 1.5;
//                     -fx-border-radius: 15;
//                     -fx-effect: dropshadow(gaussian, #87cefa, 12, 0.3, 0, 6);
//                 """));

//         box.setOnMouseExited(e -> box.setStyle("""
//                     -fx-background-color: #ffffff;
//                     -fx-background-radius: 15;
//                     -fx-border-radius: 15;
//                     -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 6, 0, 0, 3);
//                 """));

//         return box;
//     }
// }

// import javafx.application.Application;
// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.Scene;
// import javafx.scene.control.*;
// import javafx.scene.layout.*;
// import javafx.stage.Stage;

// public class RequestOrganView extends Application {

//     @Override
//     public void start(Stage primaryStage) {
//         primaryStage.setTitle("Organ/Blood Request Form");

//         // Name fields
//         TextField firstNameField = new TextField();
//         firstNameField.setPromptText("First Name");
//         TextField middleNameField = new TextField();
//         middleNameField.setPromptText("Middle Name");
//         TextField lastNameField = new TextField();
//         lastNameField.setPromptText("Last Name");

//         HBox nameBox = new HBox(10, firstNameField, middleNameField, lastNameField);
//         nameBox.setAlignment(Pos.CENTER_LEFT);

//         // Mother's/Father's Name
//         TextField parentNameField = new TextField();
//         parentNameField.setPromptText("Mother's/Father's Name");

//         // Current Residential Address
//         TextField address1Field = new TextField();
//         address1Field.setPromptText("House Number/Flat Number, Society Name");

//         // Address Line 2
//         TextField address2Field = new TextField();
//         address2Field.setPromptText("Street Address, Landmark");

//         // City, District, State
//         TextField cityField = new TextField();
//         cityField.setPromptText("City");
//         TextField districtField = new TextField();
//         districtField.setPromptText("District");
//         TextField stateField = new TextField();
//         stateField.setPromptText("State");

//         HBox locationBox = new HBox(10, cityField, districtField, stateField);
//         locationBox.setAlignment(Pos.CENTER_LEFT);

//         // Gender and Blood Group
//         ComboBox<String> genderCombo = new ComboBox<>();
//         genderCombo.getItems().addAll("Male", "Female", "Other");
//         genderCombo.setPromptText("---Select---");

//         ComboBox<String> bloodGroupCombo = new ComboBox<>();
//         bloodGroupCombo.getItems().addAll(
//                 "A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-");
//         bloodGroupCombo.setPromptText("---Select---");

//         HBox genderBloodBox = new HBox(10, genderCombo, bloodGroupCombo);
//         genderBloodBox.setAlignment(Pos.CENTER_LEFT);

//         // Emergency Contact Name & Number
//         TextField emergencyNameField = new TextField();
//         emergencyNameField.setPromptText("Emergency Contact Name");
//         TextField emergencyNumberField = new TextField();
//         emergencyNumberField.setPromptText("Enter Emergency Contact Number");

//         HBox emergencyContactBox = new HBox(10, emergencyNameField, emergencyNumberField);
//         emergencyContactBox.setAlignment(Pos.CENTER_LEFT);

//         // Emergency Contact Address
//         TextField emergencyAddressField = new TextField();
//         emergencyAddressField.setPromptText("Emergency Contact Address");

//         // Checkbox for same address
//         CheckBox sameAddressCheck = new CheckBox("Person's Address and Emergency Contact's Address is same");

//         // Choose Identity Card
//         ComboBox<String> idCardCombo = new ComboBox<>();
//         idCardCombo.getItems().addAll(
//                 "Aadhar Card", "PAN Card", "Passport", "Driving License", "Voter ID");
//         idCardCombo.setPromptText("-------Select One-------");

//         // Enter Identity Card Number
//         TextField idCardNumberField = new TextField();
//         idCardNumberField.setPromptText("Enter Identity Card Number");

//         HBox idCardBox = new HBox(10, idCardCombo, idCardNumberField);
//         idCardBox.setAlignment(Pos.CENTER_LEFT);

//         // Submit Button
//         Button submitButton = new Button("Submit Request");

//         // Layout
//         VBox root = new VBox(12);
//         root.setPadding(new Insets(20));
//         root.getChildren().addAll(
//                 new Label("Name* (To be mentioned as it appears on government issued ID card)"),
//                 nameBox,
//                 new Label("Mother's/Father's Name*"),
//                 parentNameField,
//                 new Label("Current Residential Address*"),
//                 address1Field,
//                 new Label("Address Line 2*"),
//                 address2Field,
//                 new Label("City*   District*   State*"),
//                 locationBox,
//                 new Label("Gender*    Blood Group*"),
//                 genderBloodBox,
//                 new Label("Emergency Contact Name*    Emergency Contact Number*"),
//                 emergencyContactBox,
//                 new Label("Emergency Contact Address*"),
//                 emergencyAddressField,
//                 sameAddressCheck,
//                 new Label("Choose Identity Card*    Enter Identity Card Number*"),
//                 idCardBox,
//                 submitButton);

//         // Simple submit action
//         submitButton.setOnAction(e -> {
//             Alert alert = new Alert(Alert.AlertType.INFORMATION);
//             alert.setTitle("Form Submitted");
//             alert.setHeaderText(null);
//             alert.setContentText("Your request has been submitted successfully!");
//             alert.showAndWait();
//         });

//         Scene scene = new Scene(root, 700, 800);
//         primaryStage.setScene(scene);
//         primaryStage.show();
//     }

//     public static void main(String[] args) {
//         launch(args);
//     }
package home.Home;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import home.dao.FirebasePatient;
import home.keys.patientKeys;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class RequestOrganView {
    Map<String, String> patientOrganRequestList = new HashMap<>();

    FirebasePatient f1 = new FirebasePatient();
    String userEmail;

    public Parent getView(String userEmail) {

        this.userEmail = userEmail;
        // try {
        // f1.patientDonateOrganDataFetch();
        // } catch (Exception e) {
        // // TODO Auto-generated catch block
        // e.printStackTrace();
        // }

        try {
            // f1.patientRequestOrganDataFetch();
        } catch (Exception e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

        // Name fields
        TextField firstNameField = new TextField();
        firstNameField.setPromptText("First Name");
        TextField middleNameField = new TextField();
        middleNameField.setPromptText("Middle Name");
        TextField lastNameField = new TextField();
        lastNameField.setPromptText("Last Name");
        HBox nameBox = new HBox(16, firstNameField, middleNameField, lastNameField);
        nameBox.setAlignment(Pos.CENTER_LEFT);
        patientOrganRequestList.put(patientKeys.name, firstNameField.getText());

        TextField parentNameField = new TextField();
        parentNameField.setPromptText("Mother's/Father's Name");
        String pname = parentNameField.getText();

        TextArea address1Field = new TextArea();
        address1Field.setPromptText("House Number/Flat Number, Society Name");
        address1Field.setPrefRowCount(1);
        address1Field.setMinHeight(38);
        address1Field.setMaxHeight(38);
        address1Field.setStyle(
                "-fx-border-color: #bdbdbd; -fx-border-radius: 2; -fx-background-radius: 2; -fx-font-size: 15px;");

        ComboBox<String> requestOrganCombo = new ComboBox<>();
        requestOrganCombo.getItems().addAll("Kidney", "Liver", "heart", "eyes", "lungs", "skin");
        requestOrganCombo.setPromptText("---Select---");

        // ----------- City, District, State (screenshot style) -----------
        // Labels
        Label cityLabel = new Label("City");
        cityLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: #222; -fx-font-size: 17px;");
        Label cityStar = new Label("*");
        cityStar.setStyle("-fx-text-fill: #d32f2f; -fx-font-size: 17px; -fx-font-weight: bold;");
        HBox cityLabelBox = new HBox(cityLabel, cityStar);
        cityLabelBox.setSpacing(2);

        /*
         * Label districtLabel = new Label("       District");
         * districtLabel.
         * setStyle("-fx-font-weight: bold; -fx-text-fill: #222; -fx-font-size: 17px;");
         * Label districtStar = new Label("*");
         * districtStar.
         * setStyle("-fx-text-fill: #d32f2f; -fx-font-size: 17px; -fx-font-weight: bold;"
         * );
         * HBox districtLabelBox = new HBox(districtLabel, districtStar);
         * districtLabelBox.setSpacing(2);
         */

        Label stateLabel = new Label("\t\t\tState");
        stateLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: #222; -fx-font-size: 17px;");
        Label stateStar = new Label("*");
        stateStar.setStyle("-fx-text-fill: #d32f2f; -fx-font-size: 17px; -fx-font-weight: bold;");
        HBox stateLabelBox = new HBox(stateLabel, stateStar);
        stateLabelBox.setSpacing(2);

        HBox labelRow = new HBox(44, cityLabelBox, stateLabelBox);
        labelRow.setAlignment(Pos.BASELINE_LEFT);

        // Fields
        TextField cityField = new TextField("pune");
        cityField.setPromptText("City");
        cityField.setStyle(
                "-fx-border-color: black; -fx-border-radius: 4; -fx-background-radius: 4; -fx-font-size: 15px;");
        cityField.setPrefWidth(180);
        patientOrganRequestList.put(patientKeys.city, cityField.getText());

        // TextField districtField = new TextField();
        // districtField.setPromptText("District");
        // districtField.setStyle(
        // "-fx-border-color: black; -fx-border-radius: 4; -fx-background-radius: 4;
        // -fx-font-size: 15px;");
        // districtField.setPrefWidth(180);

        TextField stateField = new TextField();
        stateField.setPromptText("State");
        stateField.setStyle(
                "-fx-border-color: black; -fx-border-radius: 4; -fx-background-radius: 4; -fx-font-size: 15px;");
        stateField.setPrefWidth(180);

        HBox fieldRow = new HBox(16, cityField, stateField);
        fieldRow.setAlignment(Pos.CENTER_LEFT);
        fieldRow.setPadding(new Insets(4, 0, 0, 0));
        // ----------- End City, District, State -----------

        // Gender and Blood Group
        ComboBox<String> genderCombo = new ComboBox<>();
        genderCombo.getItems().addAll("Male", "Female", "Other");
        genderCombo.setPromptText("---Select---");
        ComboBox<String> bloodGroupCombo = new ComboBox<>();
        bloodGroupCombo.getItems().addAll("A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-");
        bloodGroupCombo.setPromptText("---Select---");

        // Checkbox for same address
        List<String> l5 = new ArrayList<>();
        CheckBox blood = new CheckBox(" (Request for Blood)");
        blood.setStyle("-fx-text-fill: #1976d2;");
        l5.add(blood.toString());
        HBox genderBloodBox = new HBox(16, genderCombo, bloodGroupCombo, blood);
        genderBloodBox.setAlignment(Pos.CENTER_LEFT);

        // Emergency Contact Name & Number
        TextField emergencyNameField = new TextField();
        emergencyNameField.setPromptText("Emergency Contact Name");
        TextField emergencyNumberField = new TextField();
        emergencyNumberField.setPromptText("Enter Emergency Contact Number");
        HBox emergencyContactBox = new HBox(16, emergencyNameField, emergencyNumberField);
        emergencyContactBox.setAlignment(Pos.CENTER_LEFT);

        // Emergency Contact Address (styled TextArea for single-line look)
        TextArea emergencyAddressField = new TextArea();
        emergencyAddressField.setPromptText("Emergency Contact Address");
        emergencyAddressField.setPrefRowCount(1);
        emergencyAddressField.setMinHeight(38);
        emergencyAddressField.setMaxHeight(38);
        emergencyAddressField.setStyle(
                "-fx-border-color: #bdbdbd; -fx-border-radius: 2; -fx-background-radius: 2; -fx-font-size: 15px;");

        // Checkbox for same address
        List<String> l1 = new ArrayList<>();
        CheckBox sameAddressCheck = new CheckBox(" (Person's Address and Emergency Contact's Address is same)");
        sameAddressCheck.setStyle("-fx-text-fill: #1976d2;");
        l1.add(sameAddressCheck.toString());

        // Choose Identity Card
        ComboBox<String> idCardCombo = new ComboBox<>();
        idCardCombo.getItems().addAll("Aadhar Card", "PAN Card", "Passport", "Driving License", "Voter ID");
        idCardCombo.setPromptText("-------Select One -------");

        // Enter Identity Card Number
        TextField idCardNumberField = new TextField();
        idCardNumberField.setPromptText("Enter Identity Card Number");
        HBox idCardBox = new HBox(16, idCardCombo, idCardNumberField);
        idCardBox.setAlignment(Pos.CENTER_LEFT);

        // Submit Button
        Button submitButton = new Button("Submit Request");
        submitButton.setStyle(
                "-fx-background-color: #1976d2; -fx-text-fill: white; -fx-font-size: 16px; " +
                        "-fx-background-radius: 8px; -fx-padding: 8 24 8 24;");
        submitButton.setDisable(true);

        // Layout: VBox with all labels and fields
        VBox form = new VBox(18);
        form.setPadding(new Insets(30));
        form.setStyle("-fx-background-color: white;");

        form.getChildren().addAll(
                labelWithAsterisk("Name", "*", "(To be mentioned as it appears on government issued ID card)"),
                nameBox,
                labelWithAsterisk("Mother's/Father's Name", "*", ""),
                parentNameField,
                labelWithAsterisk("Current Residential Address", "*", ""),
                address1Field,
                labelWithAsterisk("Select Organ You Want to request", "*", ""),
                requestOrganCombo,
                // City, District, State row (labels and fields)
                labelRow,
                fieldRow,
                rowLabelsWithAsterisk("Gender", "*", "Blood Group", "*", null, null),
                genderBloodBox,
                rowLabelsWithAsterisk("Emergency Contact Name", "*", "Emergency Contact Number.", "*", null, null),
                emergencyContactBox,
                labelWithAsterisk("Emergency Contact Address", "*", ""),
                emergencyAddressField,
                sameAddressCheck,
                rowLabelsWithAsterisk("Choose Identity Card", "*", "Enter Identity Card Number", "*", null, null),
                idCardBox,
                submitButton);

        // ScrollPane
        ScrollPane scrollPane = new ScrollPane(form);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent;");

        // Validation logic
        Runnable validate = () -> {
            boolean allFilled = !firstNameField.getText().trim().isEmpty() &&
                    !lastNameField.getText().trim().isEmpty() &&
                    !parentNameField.getText().trim().isEmpty() &&
                    !address1Field.getText().trim().isEmpty() &&
                    requestOrganCombo.getValue() != null &&
                    !cityField.getText().trim().isEmpty() &&
            // !districtField.getText().trim().isEmpty() &&
                    !stateField.getText().trim().isEmpty() &&
                    genderCombo.getValue() != null &&
                    bloodGroupCombo.getValue() != null &&
                    !emergencyNameField.getText().trim().isEmpty() &&
                    !emergencyNumberField.getText().trim().isEmpty() &&
                    !emergencyAddressField.getText().trim().isEmpty() &&
                    idCardCombo.getValue() != null &&
                    !idCardNumberField.getText().trim().isEmpty();
            submitButton.setDisable(!allFilled);

            // System.out.println("firstName: "+firstNameField);
        };

        // Add listeners to all required fields
        firstNameField.textProperty().addListener((obs, o, n) -> validate.run());
        lastNameField.textProperty().addListener((obs, o, n) -> validate.run());
        parentNameField.textProperty().addListener((obs, o, n) -> validate.run());
        address1Field.textProperty().addListener((obs, o, n) -> validate.run());
        requestOrganCombo.valueProperty().addListener((obs, o, n) -> validate.run());
        cityField.textProperty().addListener((obs, o, n) -> validate.run());
        // districtField.textProperty().addListener((obs, o, n) -> validate.run());
        stateField.textProperty().addListener((obs, o, n) -> validate.run());
        genderCombo.valueProperty().addListener((obs, o, n) -> validate.run());
        bloodGroupCombo.valueProperty().addListener((obs, o, n) -> validate.run());
        emergencyNameField.textProperty().addListener((obs, o, n) -> validate.run());
        emergencyNumberField.textProperty().addListener((obs, o, n) -> validate.run());
        emergencyAddressField.textProperty().addListener((obs, o, n) -> validate.run());
        idCardCombo.valueProperty().addListener((obs, o, n) -> validate.run());
        idCardNumberField.textProperty().addListener((obs, o, n) -> validate.run());

        // Green tick popup on submit
        submitButton.setOnAction(e -> {
            System.out.println("Button Clicked");
            FirebasePatient fp = new FirebasePatient();

            String name = firstNameField.getText().trim() + " " + middleNameField.getText().trim() + " "
                    + lastNameField.getText().trim();
            patientOrganRequestList.put(patientKeys.name, name);
            // System.out.println(name);

            patientOrganRequestList.put(patientKeys.address, address1Field.getText().trim());
            patientOrganRequestList.put(patientKeys.organ, requestOrganCombo.getValue());
            patientOrganRequestList.put(patientKeys.city, cityField.getText().trim());
            patientOrganRequestList.put(patientKeys.state, stateField.getText().trim());
            patientOrganRequestList.put(patientKeys.gender, genderCombo.getValue());
            patientOrganRequestList.put(patientKeys.bloodGroup, bloodGroupCombo.getValue());
            patientOrganRequestList.put(patientKeys.emergencyName, emergencyNameField.getText().trim());
            patientOrganRequestList.put(patientKeys.emergencyNumber, emergencyNumberField.getText().trim());
            patientOrganRequestList.put(patientKeys.emergencyAddress, emergencyAddressField.getText().trim());
            patientOrganRequestList.put(patientKeys.idCard, idCardCombo.getValue());
            patientOrganRequestList.put(patientKeys.idCardNumber, idCardNumberField.getText().trim());

            fp.addRequestOrganData(patientOrganRequestList, userEmail);
            showSuccessDialog(form.getScene().getWindow());
            submitButton.setDisable(true); // Prevent multiple submissions until edited
        });

        return scrollPane;
    }

    // Helper: Label with dark black and red asterisk
    private HBox labelWithAsterisk(String text, String asterisk, String suffix) {
        Label label = new Label(text);
        label.setStyle("-fx-text-fill: #222; -fx-font-size: 17px; -fx-font-weight: bold;");
        Label star = new Label(asterisk);
        star.setStyle("-fx-text-fill: #d32f2f; -fx-font-size: 17px; -fx-font-weight: bold;");
        Label suff = new Label(" " + suffix);
        suff.setStyle("-fx-text-fill: #222; -fx-font-size: 17px; -fx-font-weight: normal;");
        HBox hBox = new HBox(2, label, star, suff);
        hBox.setAlignment(Pos.BASELINE_LEFT);
        return hBox;
    }

    // Helper: Row labels for side-by-side fields
    private HBox rowLabelsWithAsterisk(String l1, String a1, String l2, String a2, String l3, String a3) {
        HBox hBox = new HBox(32);
        if (l1 != null)
            hBox.getChildren().add(labelWithAsterisk(l1, a1, ""));
        if (l2 != null)
            hBox.getChildren().add(labelWithAsterisk(l2, a2, ""));
        if (l3 != null)
            hBox.getChildren().add(labelWithAsterisk(l3, a3, ""));
        hBox.setAlignment(Pos.BASELINE_LEFT);
        return hBox;
    }

    // Success dialog with green tick
    private void showSuccessDialog(javafx.stage.Window owner) {
        Stage dialog = new Stage();
        dialog.initModality(Modality.APPLICATION_MODAL);
        dialog.initOwner(owner);
        VBox box = new VBox(15);
        box.setAlignment(Pos.CENTER);
        box.setPadding(new Insets(30));

        // Green tick icon (online image, or use your own resource)
        ImageView tick = new ImageView(new Image("https://img.icons8.com/color/96/000000/ok--v2.png"));
        tick.setFitWidth(64);
        tick.setFitHeight(64);

        Label msg = new Label("Request sent successfully!");
        msg.setStyle("-fx-font-size: 18px; -fx-text-fill: #388e3c; -fx-font-weight: bold;");

        box.getChildren().addAll(tick, msg);

        Scene scene = new Scene(box);
        dialog.setScene(scene);
        dialog.setWidth(300);
        dialog.setHeight(220);
        dialog.show();

        // Auto-close after 2 seconds
        new Thread(() -> {
            try {
                Thread.sleep(2000);
            } catch (InterruptedException ignored) {
            }
            javafx.application.Platform.runLater(dialog::close);
        }).start();
    }
}
