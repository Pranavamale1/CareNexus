// package home.Pharmacy_Login_Side;

// import javafx.beans.binding.Bindings;
// import javafx.beans.binding.BooleanBinding;
// import javafx.geometry.*;
// import javafx.scene.Parent;
// import javafx.scene.control.*;
// import javafx.scene.image.*;
// import javafx.scene.layout.*;
// import javafx.scene.shape.Circle;
// import javafx.scene.text.Font;
// import javafx.scene.text.FontWeight;
// import javafx.stage.FileChooser;

// import java.io.File;
// import java.util.HashMap;
// import java.util.Map;

// import home.dao.FirebasePharmacy;
// import home.keys.pharmacyRegistrationKeys;

// public class PharmacyRegistrationPage {
//     Map<String, Object> pharmacyRegistrationDetails = new HashMap<>();

//     String userEmail;
//     BorderPane borderPane;

//     Map<String, String> myMap;

//     public Parent getView(BorderPane borderPane, Map<String, String> myMap, String userEmail) {
//         this.userEmail = userEmail;
//         this.myMap = myMap;

//         this.borderPane = borderPane;
//         VBox mainBox = new VBox(30);
//         mainBox.setPadding(new Insets(30));
//         mainBox.setAlignment(Pos.TOP_CENTER);
//         mainBox.setStyle("-fx-background-color: white;");

//         // ======= Circular Profile Image =======
//         StackPane profilePicWrapper = new StackPane();
//         profilePicWrapper.setPrefSize(120, 120);
//         profilePicWrapper.setMaxSize(120, 120);
//         profilePicWrapper.setStyle(
//                 "-fx-background-color: #e0e0e0;" +
//                         "-fx-background-radius: 60;" +
//                         "-fx-border-radius: 60;" +
//                         "-fx-border-color: #2196F3;" +
//                         "-fx-border-width: 2;");

//         Label emoji = new Label("💊");
//         emoji.setStyle("-fx-font-size: 40px;");
//         profilePicWrapper.getChildren().add(emoji);

//         ImageView profileImageView = new ImageView();
//         profileImageView.setFitWidth(120);
//         profileImageView.setFitHeight(120);
//         profileImageView.setPreserveRatio(false);
//         profileImageView.setClip(new Circle(60, 60, 60));

//         Button uploadBtn = new Button("Medical Image");
//         uploadBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;");
//         uploadBtn.setOnMouseEntered(e -> uploadBtn.setStyle("-fx-background-color: #45a049; -fx-text-fill: white;"));
//         uploadBtn.setOnMouseExited(e -> uploadBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;"));

//         uploadBtn.setOnAction(e -> {
//             FileChooser chooser = new FileChooser();
//             chooser.setTitle("Select Profile Image");
//             File file = chooser.showOpenDialog(null);
//             if (file != null) {
//                 Image uploaded = new Image(file.toURI().toString(), 120, 120, false, true);
//                 profileImageView.setImage(uploaded);
//                 profilePicWrapper.getChildren().clear();
//                 profilePicWrapper.getChildren().add(profileImageView);
//             }
//         });

//         VBox imageSection = new VBox(10, profilePicWrapper, uploadBtn);
//         imageSection.setAlignment(Pos.CENTER);

//         // ======= Pharmacist Fields =======
//         TextField nameField = new TextField();
//         TextField emailField = new TextField();
//         TextField contactField = new TextField();
//         TextField pharmacyNameField = new TextField();
//         TextField licenseField = new TextField();
//         TextField qualificationField = new TextField();
//         TextField experienceField = new TextField();
//         PasswordField passwordField = new PasswordField();

//         nameField.setPromptText("Enter Full Name");
//         emailField.setPromptText("Enter Email");
//         contactField.setPromptText("Enter Contact Number");
//         pharmacyNameField.setPromptText("Enter Pharmacy Name");
//         licenseField.setPromptText("Enter License Number");
//         qualificationField.setPromptText("Enter Qualification");
//         experienceField.setPromptText("Enter Experience (Years)");
//         passwordField.setPromptText("Enter Password");

//         String style = "-fx-border-color: #b3d2f8ff;";
//         double fieldWidth = 350;

//         for (TextField field : new TextField[] {
//                 nameField, emailField, contactField, pharmacyNameField,
//                 licenseField, qualificationField, experienceField
//         }) {
//             field.setStyle(style);
//             field.setPrefWidth(fieldWidth);
//         }

//         passwordField.setStyle(style);
//         passwordField.setPrefWidth(fieldWidth);

//         // ====== Form Grid ======
//         GridPane form = new GridPane();
//         form.setHgap(20);
//         form.setVgap(18);
//         form.setAlignment(Pos.CENTER);
//         form.setPadding(new Insets(20));

//         form.add(boldLabel("Full Name:"), 0, 0);
//         form.add(nameField, 1, 0);

//         form.add(boldLabel("Email:"), 0, 1);
//         form.add(emailField, 1, 1);

//         form.add(boldLabel("Contact:"), 0, 2);
//         form.add(contactField, 1, 2);

//         form.add(boldLabel("Pharmacy Name:"), 0, 3);
//         form.add(pharmacyNameField, 1, 3);

//         form.add(boldLabel("License Number:"), 0, 4);
//         form.add(licenseField, 1, 4);

//         form.add(boldLabel("Qualification:"), 0, 5);
//         form.add(qualificationField, 1, 5);

//         form.add(boldLabel("Experience:"), 0, 6);
//         form.add(experienceField, 1, 6);

//         form.add(boldLabel("Password:"), 0, 7);
//         form.add(passwordField, 1, 7);

//         // ======= Save Button =======
//         Button saveBtn = new Button("Save");
//         saveBtn.setDisable(true);
//         saveBtn.setPrefWidth(200);
//         // FirebasePharmacy fp=new FirebaseAmbulance();

//         saveBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-size: 14px;");
//         saveBtn.setOnMouseEntered(
//                 e -> saveBtn.setStyle("-fx-background-color: #45a049; -fx-text-fill: white; -fx-font-size: 14px;"));
//         saveBtn.setOnMouseExited(
//                 e -> saveBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-size: 14px;"));

//         BooleanBinding formValid = Bindings.createBooleanBinding(() -> !nameField.getText().trim().isEmpty() &&
//                 !emailField.getText().trim().isEmpty() &&
//                 !contactField.getText().trim().isEmpty() &&
//                 !pharmacyNameField.getText().trim().isEmpty() &&
//                 !licenseField.getText().trim().isEmpty() &&
//                 !qualificationField.getText().trim().isEmpty() &&
//                 !experienceField.getText().trim().isEmpty() &&
//                 !passwordField.getText().trim().isEmpty(),
//                 nameField.textProperty(), emailField.textProperty(), contactField.textProperty(),
//                 pharmacyNameField.textProperty(), licenseField.textProperty(),
//                 qualificationField.textProperty(), experienceField.textProperty(),
//                 passwordField.textProperty());

//         saveBtn.disableProperty().bind(formValid.not());

//         saveBtn.setOnAction(e -> {
//             Alert alert = new Alert(Alert.AlertType.INFORMATION);
//             alert.setTitle("Success");
//             alert.setHeaderText(null);
//             alert.setContentText("Pharmacist registration saved successfully!");
//             alert.showAndWait();
//             pharmacyRegistrationDetails.put(pharmacyRegistrationKeys.name, nameField.getText().trim());
//             pharmacyRegistrationDetails.put(pharmacyRegistrationKeys.email, emailField.getText().trim());
//             pharmacyRegistrationDetails.put(pharmacyRegistrationKeys.contact, contactField.getText().trim());
//             pharmacyRegistrationDetails.put(pharmacyRegistrationKeys.pharmacyName, pharmacyNameField.getText().trim());
//             pharmacyRegistrationDetails.put(pharmacyRegistrationKeys.licence, licenseField.getText().trim());
//             pharmacyRegistrationDetails.put(pharmacyRegistrationKeys.qualification,
//                     qualificationField.getText().trim());
//             pharmacyRegistrationDetails.put(pharmacyRegistrationKeys.experience, experienceField.getText().trim());
//             pharmacyRegistrationDetails.put(pharmacyRegistrationKeys.password, passwordField.getText().trim());

//             FirebasePharmacy firebasePharmacy = new FirebasePharmacy();
//             firebasePharmacy.addPharmacyRegistrationDetails(pharmacyRegistrationDetails, emailField.getText());

//             Medical_profile profile = new Medical_profile();
//             ScrollPane sc = new ScrollPane(profile.getModernProfileLayout(myMap, userEmail));
//             sc.setStyle("-fx-background-color: transparent;");
//             sc.setFitToHeight(true);
//             sc.setFitToWidth(true);

//             borderPane.setCenter(sc);
//         });

//         VBox borderedForm = new VBox(30, imageSection, form, saveBtn);
//         borderedForm.setPadding(new Insets(30));
//         borderedForm.setAlignment(Pos.CENTER);
//         borderedForm.setStyle(
//                 "-fx-background-color: #f3faffff;" +
//                         "-fx-border-color: #4d0bf4ff;" +
//                         "-fx-border-width: 2px;" +
//                         "-fx-border-radius: 15;" +
//                         "-fx-background-radius: 15;");

//         mainBox.getChildren().add(borderedForm);

//         // Scene scene = new Scene(mainBox, 700, 880);
//         // primaryStage.setTitle("Pharmacist Registration");
//         // primaryStage.setScene(scene);
//         // primaryStage.show();
//         return mainBox;
//     }

//     private Label boldLabel(String text) {
//         Label lbl = new Label(text);
//         lbl.setFont(Font.font("System", FontWeight.BOLD, 14));
//         return lbl;
//     }
// }



package home.Pharmacy_Login_Side;

import javafx.beans.binding.Bindings;
import javafx.beans.binding.BooleanBinding;
import javafx.geometry.*;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.image.*;
import javafx.scene.layout.*;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.FileChooser;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

import home.Home.CareNexusWalkthrough;
import home.dao.FirebasePharmacy;
import home.dao.FirebaseSDK;
import home.keys.DoctorRegistrationKeys;
import home.keys.pharmacyRegistrationKeys;

public class PharmacyRegistrationPage {
    Map<String, Object> pharmacyRegistrationDetails = new HashMap<>();

    String userEmail;

    String url;
    
    BorderPane borderPane;

    Map<String, String> myMap;

    public Parent getView(BorderPane borderPane, Map<String, String> myMap, String userEmail) {
        this.userEmail = userEmail;
        this.myMap = myMap;

        this.borderPane = borderPane;
        VBox mainBox = new VBox(30);
        mainBox.setPadding(new Insets(30));
        mainBox.setAlignment(Pos.TOP_CENTER);
        mainBox.setStyle("-fx-background-color: white;");

        // ======= Circular Profile Image =======
        StackPane profilePicWrapper = new StackPane();
        profilePicWrapper.setPrefSize(120, 120);
        profilePicWrapper.setMaxSize(120, 120);
        profilePicWrapper.setStyle(
                "-fx-background-color: #e0e0e0;" +
                        "-fx-background-radius: 60;" +
                        "-fx-border-radius: 60;" +
                        "-fx-border-color: #2196F3;" +
                        "-fx-border-width: 2;");

        Label emoji = new Label("💊");
        emoji.setStyle("-fx-font-size: 40px;");
        profilePicWrapper.getChildren().add(emoji);

        ImageView profileImageView = new ImageView();
        profileImageView.setFitWidth(120);
        profileImageView.setFitHeight(120);
        profileImageView.setPreserveRatio(false);
        profileImageView.setClip(new Circle(60, 60, 60));

        Button uploadBtn = new Button("Medical Image");
        uploadBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;");
        uploadBtn.setOnMouseEntered(e -> uploadBtn.setStyle("-fx-background-color: #45a049; -fx-text-fill: white;"));
        uploadBtn.setOnMouseExited(e -> uploadBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;"));

        uploadBtn.setOnAction(e -> {
            // FileChooser chooser = new FileChooser();
            // chooser.setTitle("Select Profile Image");
            // File file = chooser.showOpenDialog(null);
            // if (file != null) {
            //     Image uploaded = new Image(file.toURI().toString(), 120, 120, false, true);
            //     profileImageView.setImage(uploaded);
            //     profilePicWrapper.getChildren().clear();
            //     profilePicWrapper.getChildren().add(profileImageView);
            // }
             FirebaseSDK.uploadImage(CareNexusWalkthrough.dummStage);
            url=FirebaseSDK.getImage();
            System.out.println("Image URL from Pharmacy: " + url);

            

        });

    
        VBox imageSection = new VBox(10, profilePicWrapper, uploadBtn);
        imageSection.setAlignment(Pos.CENTER);

        // ======= Pharmacist Fields =======
        TextField nameField = new TextField();
        TextField emailField = new TextField();
        TextField contactField = new TextField();
        TextField pharmacyNameField = new TextField();
        TextField licenseField = new TextField();
        TextField qualificationField = new TextField();
        TextField experienceField = new TextField();
        PasswordField passwordField = new PasswordField();

        nameField.setPromptText("Enter Full Name");
        emailField.setPromptText("Enter Email");
        contactField.setPromptText("Enter Contact Number");
        pharmacyNameField.setPromptText("Enter Pharmacy Name");
        licenseField.setPromptText("Enter License Number");
        qualificationField.setPromptText("Enter Qualification");
        experienceField.setPromptText("Enter Experience (Years)");
        passwordField.setPromptText("Enter Password");

        String style = "-fx-border-color: #b3d2f8ff;";
        double fieldWidth = 350;

        for (TextField field : new TextField[] {
                nameField, emailField, contactField, pharmacyNameField,
                licenseField, qualificationField, experienceField
        }) {
            field.setStyle(style);
            field.setPrefWidth(fieldWidth);
        }

        passwordField.setStyle(style);
        passwordField.setPrefWidth(fieldWidth);

        // ====== Form Grid ======
        GridPane form = new GridPane();
        form.setHgap(20);
        form.setVgap(18);
        form.setAlignment(Pos.CENTER);
        form.setPadding(new Insets(20));

        form.add(boldLabel("Full Name:"), 0, 0);
        form.add(nameField, 1, 0);

        form.add(boldLabel("Email:"), 0, 1);
        form.add(emailField, 1, 1);

        form.add(boldLabel("Contact:"), 0, 2);
        form.add(contactField, 1, 2);

        form.add(boldLabel("Pharmacy Name:"), 0, 3);
        form.add(pharmacyNameField, 1, 3);

        form.add(boldLabel("License Number:"), 0, 4);
        form.add(licenseField, 1, 4);

        form.add(boldLabel("Qualification:"), 0, 5);
        form.add(qualificationField, 1, 5);

        form.add(boldLabel("Experience:"), 0, 6);
        form.add(experienceField, 1, 6);

        form.add(boldLabel("Password:"), 0, 7);
        form.add(passwordField, 1, 7);

        // ======= Save Button =======
        Button saveBtn = new Button("Save");
        saveBtn.setDisable(true);
        saveBtn.setPrefWidth(200);
        // FirebasePharmacy fp=new FirebaseAmbulance();

        saveBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-size: 14px;");
        saveBtn.setOnMouseEntered(
                e -> saveBtn.setStyle("-fx-background-color: #45a049; -fx-text-fill: white; -fx-font-size: 14px;"));
        saveBtn.setOnMouseExited(
                e -> saveBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-size: 14px;"));

        BooleanBinding formValid = Bindings.createBooleanBinding(() -> !nameField.getText().trim().isEmpty() &&
                !emailField.getText().trim().isEmpty() &&
                !contactField.getText().trim().isEmpty() &&
                !pharmacyNameField.getText().trim().isEmpty() &&
                !licenseField.getText().trim().isEmpty() &&
                !qualificationField.getText().trim().isEmpty() &&
                !experienceField.getText().trim().isEmpty() &&
                !passwordField.getText().trim().isEmpty(),
                nameField.textProperty(), emailField.textProperty(), contactField.textProperty(),
                pharmacyNameField.textProperty(), licenseField.textProperty(),
                qualificationField.textProperty(), experienceField.textProperty(),
                passwordField.textProperty());

        saveBtn.disableProperty().bind(formValid.not());

        saveBtn.setOnAction(e -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Success");
            alert.setHeaderText(null);
            alert.setContentText("Pharmacist registration saved successfully!");
            alert.showAndWait();
            pharmacyRegistrationDetails.put(pharmacyRegistrationKeys.name, nameField.getText().trim());
            pharmacyRegistrationDetails.put(pharmacyRegistrationKeys.email, emailField.getText().trim());
            pharmacyRegistrationDetails.put(pharmacyRegistrationKeys.contact, contactField.getText().trim());
            pharmacyRegistrationDetails.put(pharmacyRegistrationKeys.pharmacyName, pharmacyNameField.getText().trim());
            pharmacyRegistrationDetails.put(pharmacyRegistrationKeys.licence, licenseField.getText().trim());
            pharmacyRegistrationDetails.put(pharmacyRegistrationKeys.qualification,
                    qualificationField.getText().trim());
            pharmacyRegistrationDetails.put(pharmacyRegistrationKeys.experience, experienceField.getText().trim());
            pharmacyRegistrationDetails.put(pharmacyRegistrationKeys.password, passwordField.getText().trim());
             pharmacyRegistrationDetails.put(pharmacyRegistrationKeys.imageUrl, url);

            FirebasePharmacy firebasePharmacy = new FirebasePharmacy();
            firebasePharmacy.addPharmacyRegistrationDetails(pharmacyRegistrationDetails, emailField.getText());

            Medical_profile profile = new Medical_profile();
            ScrollPane sc = new ScrollPane(profile.getModernProfileLayout(myMap, userEmail));
            sc.setStyle("-fx-background-color: transparent;");
            sc.setFitToHeight(true);
            sc.setFitToWidth(true);

            borderPane.setCenter(sc);
        });

        VBox borderedForm = new VBox(30, imageSection, form, saveBtn);
        borderedForm.setPadding(new Insets(30));
        borderedForm.setAlignment(Pos.CENTER);
        borderedForm.setStyle(
                "-fx-background-color: #f3faffff;" +
                        "-fx-border-color: #4d0bf4ff;" +
                        "-fx-border-width: 2px;" +
                        "-fx-border-radius: 15;" +
                        "-fx-background-radius: 15;");

        mainBox.getChildren().add(borderedForm);

        // Scene scene = new Scene(mainBox, 700, 880);
        // primaryStage.setTitle("Pharmacist Registration");
        // primaryStage.setScene(scene);
        // primaryStage.show();
        return mainBox;
    }

    private Label boldLabel(String text) {
        Label lbl = new Label(text);
        lbl.setFont(Font.font("System", FontWeight.BOLD, 14));
        return lbl;
    }

    public String getUrl() {
        
        return url;
    }
}