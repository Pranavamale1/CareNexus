// package home.Home;

// //import javafx.application.Application;
// import javafx.beans.binding.Bindings;
// import javafx.beans.binding.BooleanBinding;
// import javafx.geometry.*;
// import javafx.scene.Parent;
// //import javafx.scene.Scene;
// import javafx.scene.control.*;
// import javafx.scene.image.*;
// import javafx.scene.layout.*;
// import javafx.scene.shape.Circle;
// import javafx.scene.text.Font;
// import javafx.scene.text.FontWeight;
// import javafx.stage.FileChooser;
// //import javafx.stage.Stage;

// import java.io.File;
// import java.util.HashMap;
// import java.util.Map;

// import home.dao.FirebasePatient;
// import home.dao.FirebaseSDK;
// import home.keys.PatientRegistrationKeysPage;

// public class RegisterPatient {

//     String userEmail;
//     BorderPane borderPane;

//     FirebasePatient fp = new FirebasePatient();

//     Map<String, Object> getCurrentPatientData;

//     public Parent getView(BorderPane borderPane,String userEmail) {

//         this.userEmail = userEmail;

//         Map<String, String> PatientRegistrationDetails = new HashMap<>();

//         this.borderPane = borderPane;

//         VBox mainBox = new VBox(30);
//         mainBox.setPadding(new Insets(30));
//         mainBox.setAlignment(Pos.TOP_CENTER);
//         mainBox.setStyle("-fx-background-color: white;");

//         // ======= Circular Placeholder with Emoji =======
//         StackPane profilePicWrapper = new StackPane();
//         profilePicWrapper.setPrefSize(120, 120);
//         profilePicWrapper.setMaxSize(120, 120);
//         profilePicWrapper.setStyle(
//                 "-fx-background-color: #e0e0e0;" +
//                         "-fx-background-radius: 60;" +
//                         "-fx-border-radius: 60;" +
//                         "-fx-border-color: #2196F3;" +
//                         "-fx-border-width: 2;");

//         Label emoji = new Label("👤");
//         emoji.setStyle("-fx-font-size: 40px;");
//         profilePicWrapper.getChildren().add(emoji);

//         // Create clipped ImageView for uploaded photo
//         ImageView profileImageView = new ImageView();
//         profileImageView.setFitWidth(120);
//         profileImageView.setFitHeight(120);
//         profileImageView.setPreserveRatio(false);

//         Circle circleClip = new Circle(60, 60, 60);
//         profileImageView.setClip(circleClip); // Perfect circle

//         Button uploadBtn = new Button("Upload Image");
//         uploadBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;");
//         uploadBtn.setOnMouseEntered(e -> uploadBtn.setStyle("-fx-background-color: #45a049; -fx-text-fill: white;"));
//         uploadBtn.setOnMouseExited(e -> uploadBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;"));

//         uploadBtn.setOnAction(e -> {
//            FirebaseSDK.uploadImage(CareNexusWalkthrough.dummStage);
//                     url = FirebaseSDK.getImage();

//             System.out.println("Image URL: " + url); // for debug
//             ProfilePage.imageView = new ImageView(new Image(url));
//             PatientDashboard.imageView = new ImageView(new Image(url));
//             PatientDashboard.imagePath=url;

//             // Set actual image
//             Image image = new Image(url, true); // true = background loading
//             ImageView profileImageview = new ImageView(image);
//             profileImageview.setFitWidth(120);
//             profileImageview.setFitHeight(120);
//             profileImageview.setPreserveRatio(true);

//             // Optional: Make circular clip
//             Circle clip = new Circle(60, 60, 60);
//             profileImageview.setClip(clip);

//             // Add to wrapper
//             profilePicWrapper.getChildren().clear();
//             profilePicWrapper.getChildren().add(profileImageview);
//     });

//         VBox imageSection = new VBox(10, profilePicWrapper, uploadBtn);
//         imageSection.setAlignment(Pos.CENTER);

//         // ================= Form Fields =================
//         TextField nameField = new TextField();
//         TextField emailField = new TextField();
//         TextField contactField = new TextField();
//         TextField ageField = new TextField();

//         ComboBox<String> genderBox = new ComboBox<>();
//         genderBox.getItems().addAll("Male", "Female", "Other");

//         ComboBox<String> bloodBox = new ComboBox<>();
//         bloodBox.getItems().addAll("A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-");

//         TextArea addressField = new TextArea();
//         addressField.setPrefRowCount(2);

//         PasswordField passwordField = new PasswordField();

//         nameField.setPromptText("Enter Full Name");
//         emailField.setPromptText("Enter Email");
//         contactField.setPromptText("Enter Contact");
//         ageField.setPromptText("Enter Age");
//         genderBox.setPromptText("Select Gender");
//         bloodBox.setPromptText("Select Blood Group");
//         addressField.setPromptText("Enter Address");
//         passwordField.setPromptText("Enter Password");
//         nameField.setStyle("-fx-border-color: #b3d2f8ff; ");
//         emailField.setStyle("-fx-border-color: #b3d2f8ff;");
//         contactField.setStyle("-fx-border-color: #b3d2f8ff;");
//         ageField.setStyle("-fx-border-color: #b3d2f8ff;");
//         genderBox.setStyle("-fx-border-color: #b3d2f8ff;");
//         bloodBox.setStyle("-fx-border-color: #b3d2f8ff;");
//         addressField.setStyle("-fx-border-color: #b3d2f8ff;");
//         passwordField.setStyle("-fx-border-color: #b3d2f8ff;");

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

//         form.add(boldLabel("Age:"), 0, 3);
//         form.add(ageField, 1, 3);

//         form.add(boldLabel("Gender:"), 0, 4);
//         form.add(genderBox, 1, 4);

//         form.add(boldLabel("Blood Type:"), 0, 5);
//         form.add(bloodBox, 1, 5);

//         form.add(boldLabel("Address:"), 0, 6);
//         form.add(addressField, 1, 6);

//         form.add(boldLabel("Password:"), 0, 7);
//         form.add(passwordField, 1, 7);

//         // ========== Save Button ========== //
//         Button saveBtn = new Button("Save");
//         saveBtn.setDisable(true);
//         saveBtn.setPrefWidth(200);
//         saveBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-size: 14px;");
//         saveBtn.setOnMouseEntered(
//                 e -> saveBtn.setStyle("-fx-background-color: #45a049; -fx-text-fill: white; -fx-font-size: 14px;"));
//         saveBtn.setOnMouseExited(
//                 e -> saveBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-size: 14px;"));

//         BooleanBinding formValid = Bindings.createBooleanBinding(() -> !nameField.getText().trim().isEmpty() &&
//                 !emailField.getText().trim().isEmpty() &&
//                 !contactField.getText().trim().isEmpty() &&
//                 !ageField.getText().trim().isEmpty() &&
//                 genderBox.getValue() != null &&
//                 bloodBox.getValue() != null &&
//                 !addressField.getText().trim().isEmpty() &&
//                 !passwordField.getText().trim().isEmpty(),
//                 nameField.textProperty(), emailField.textProperty(), contactField.textProperty(),
//                 ageField.textProperty(), genderBox.valueProperty(), bloodBox.valueProperty(),
//                 addressField.textProperty(), passwordField.textProperty());

//         saveBtn.disableProperty().bind(formValid.not());

//         saveBtn.setOnAction(e -> {
//             Alert alert = new Alert(Alert.AlertType.INFORMATION);
//             alert.setTitle("Success");
//             alert.setHeaderText(null);
//             alert.setContentText("Registration saved successfully!");
//             alert.showAndWait();

//             FirebasePatient fp = new FirebasePatient();
//             PatientRegistrationDetails.put(PatientRegistrationKeysPage.name, nameField.getText().trim());
//             PatientRegistrationDetails.put(PatientRegistrationKeysPage.email, emailField.getText().trim());
//             PatientRegistrationDetails.put(PatientRegistrationKeysPage.contact, contactField.getText().trim());
//             PatientRegistrationDetails.put(PatientRegistrationKeysPage.age, ageField.getText().trim());
//             PatientRegistrationDetails.put(PatientRegistrationKeysPage.gender, genderBox.getValue().trim());
//             PatientRegistrationDetails.put(PatientRegistrationKeysPage.blood, bloodBox.getValue().trim());
//             PatientRegistrationDetails.put(PatientRegistrationKeysPage.address, addressField.getText().trim());
//             PatientRegistrationDetails.put(PatientRegistrationKeysPage.password, passwordField.getText().trim());
//             PatientRegistrationDetails.put(PatientRegistrationKeysPage.name, nameField.getText().trim());
//             // PatientRegistrationDetails.put(PatientRegistrationKeysPage.image,
//             // .getText().trim());

//             fp.addPatientRegistrationDetails(PatientRegistrationDetails, userEmail);

//             Patient_home_page page = new Patient_home_page();
//             ScrollPane sc = new ScrollPane(page.createScene(borderPane,userEmail));
//             sc.setFitToHeight(true);
//             sc.setFitToWidth(true);
//             sc.setStyle("-fx-background-color: transparent;");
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

//         // Scene scene = new Scene(mainBox, 700, 850);
//         // primaryStage.setTitle("User Registration");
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

package home.Home;

//import javafx.application.Application;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.BooleanBinding;
import javafx.geometry.*;
import javafx.scene.Parent;
//import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.*;
import javafx.scene.layout.*;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.FileChooser;
//import javafx.stage.Stage;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

import home.Ambulance_Login_Side.AmbulanceProfilePage;
import home.Doctors_Login_Side.doctor_profile;
import home.dao.FirebasePatient;
import home.dao.FirebaseSDK;
import home.keys.PatientRegistrationKeysPage;

public class RegisterPatient {

    String userEmail;
    BorderPane borderPane;
    String url;
    public static String imgRegisterPatient = null;

    FirebasePatient fp = new FirebasePatient();

    Map<String, Object> getCurrentPatientData;

    public Parent getView(BorderPane borderPane, String userEmail) {

        this.userEmail = userEmail;

        Map<String, String> PatientRegistrationDetails = new HashMap<>();

        this.borderPane = borderPane;

        VBox mainBox = new VBox(30);
        mainBox.setPadding(new Insets(30));
        mainBox.setAlignment(Pos.TOP_CENTER);
        mainBox.setStyle("-fx-background-color: white;");

        // ======= Circular Placeholder with Emoji =======
        StackPane profilePicWrapper = new StackPane();
        profilePicWrapper.setPrefSize(120, 120);
        profilePicWrapper.setMaxSize(120, 120);
        profilePicWrapper.setStyle(
                "-fx-background-color: #e0e0e0;" +
                        "-fx-background-radius: 60;" +
                        "-fx-border-radius: 60;" +
                        "-fx-border-color: #2196F3;" +
                        "-fx-border-width: 2;");

        Label emoji = new Label("👤");
        emoji.setStyle("-fx-font-size: 40px;");
        profilePicWrapper.getChildren().add(emoji);

        // Create clipped ImageView for uploaded photo
        // ImageView profileImageView = new ImageView();
        // profileImageView.setFitWidth(120);
        // profileImageView.setFitHeight(120);
        // profileImageView.setPreserveRatio(false);

        // Circle circleClip = new Circle(60, 60, 60);
        // profileImageView.setClip(circleClip); // Perfect circle

        Button uploadBtn = new Button("Upload Image");
        uploadBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;");
        uploadBtn.setOnMouseEntered(e -> uploadBtn.setStyle("-fx-background-color: #45a049; -fx-text-fill: white;"));
        uploadBtn.setOnMouseExited(e -> uploadBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;"));

        uploadBtn.setOnAction(e -> {
            FirebaseSDK.uploadImage(CareNexusWalkthrough.dummStage);
            url = FirebaseSDK.getImage();

            System.out.println("Image URL: " + url); // for debug
            ProfilePage.imageView = new ImageView(new Image(url));
            PatientDashboard.imageView = new ImageView(new Image(url));
            PatientDashboard.imagePath = url;

            // Set actual image
            Image image = new Image(url, true); // true = background loading
            ImageView profileImageview = new ImageView(image);
            profileImageview.setFitWidth(120);
            profileImageview.setFitHeight(120);
            profileImageview.setPreserveRatio(true);

            // Optional: Make circular clip
            Circle clip = new Circle(60, 60, 60);
            profileImageview.setClip(clip);

            // Add to wrapper
            profilePicWrapper.getChildren().clear();
            profilePicWrapper.getChildren().add(profileImageview);
        });

        VBox imageSection = new VBox(10, profilePicWrapper, uploadBtn);
        imageSection.setAlignment(Pos.CENTER);

        // ================= Form Fields =================
        TextField nameField = new TextField();
        TextField emailField = new TextField();
        TextField contactField = new TextField();
        TextField ageField = new TextField();

        ComboBox<String> genderBox = new ComboBox<>();
        genderBox.getItems().addAll("Male", "Female", "Other");

        ComboBox<String> bloodBox = new ComboBox<>();
        bloodBox.getItems().addAll("A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-");

        TextArea addressField = new TextArea();
        addressField.setPrefRowCount(2);

        PasswordField passwordField = new PasswordField();

        nameField.setPromptText("Enter Full Name");
        emailField.setPromptText("Enter Email");
        contactField.setPromptText("Enter Contact");
        ageField.setPromptText("Enter Age");
        genderBox.setPromptText("Select Gender");
        bloodBox.setPromptText("Select Blood Group");
        addressField.setPromptText("Enter Address");
        passwordField.setPromptText("Enter Password");
        nameField.setStyle("-fx-border-color: #b3d2f8ff; ");
        emailField.setStyle("-fx-border-color: #b3d2f8ff;");
        contactField.setStyle("-fx-border-color: #b3d2f8ff;");
        ageField.setStyle("-fx-border-color: #b3d2f8ff;");
        genderBox.setStyle("-fx-border-color: #b3d2f8ff;");
        bloodBox.setStyle("-fx-border-color: #b3d2f8ff;");
        addressField.setStyle("-fx-border-color: #b3d2f8ff;");
        passwordField.setStyle("-fx-border-color: #b3d2f8ff;");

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

        form.add(boldLabel("Age:"), 0, 3);
        form.add(ageField, 1, 3);

        form.add(boldLabel("Gender:"), 0, 4);
        form.add(genderBox, 1, 4);

        form.add(boldLabel("Blood Type:"), 0, 5);
        form.add(bloodBox, 1, 5);

        form.add(boldLabel("Address:"), 0, 6);
        form.add(addressField, 1, 6);

        form.add(boldLabel("Password:"), 0, 7);
        form.add(passwordField, 1, 7);

        // ========== Save Button ========== //
        Button saveBtn = new Button("Save");
        saveBtn.setDisable(true);
        saveBtn.setPrefWidth(200);
        saveBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-size: 14px;");
        saveBtn.setOnMouseEntered(
                e -> saveBtn.setStyle("-fx-background-color: #45a049; -fx-text-fill: white; -fx-font-size: 14px;"));
        saveBtn.setOnMouseExited(
                e -> saveBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-size: 14px;"));

        BooleanBinding formValid = Bindings.createBooleanBinding(() -> !nameField.getText().trim().isEmpty() &&
                !emailField.getText().trim().isEmpty() &&
                !contactField.getText().trim().isEmpty() &&
                !ageField.getText().trim().isEmpty() &&
                genderBox.getValue() != null &&
                bloodBox.getValue() != null &&
                !addressField.getText().trim().isEmpty() &&
                !passwordField.getText().trim().isEmpty(),
                nameField.textProperty(), emailField.textProperty(), contactField.textProperty(),
                ageField.textProperty(), genderBox.valueProperty(), bloodBox.valueProperty(),
                addressField.textProperty(), passwordField.textProperty());

        saveBtn.disableProperty().bind(formValid.not());

        saveBtn.setOnAction(e -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Success");
            alert.setHeaderText(null);
            alert.setContentText("Registration saved successfully!");
            alert.showAndWait();

            FirebasePatient fp = new FirebasePatient();
            PatientRegistrationDetails.put(PatientRegistrationKeysPage.name, nameField.getText().trim());
            PatientRegistrationDetails.put(PatientRegistrationKeysPage.email, emailField.getText().trim());
            PatientRegistrationDetails.put(PatientRegistrationKeysPage.contact, contactField.getText().trim());
            PatientRegistrationDetails.put(PatientRegistrationKeysPage.age, ageField.getText().trim());
            PatientRegistrationDetails.put(PatientRegistrationKeysPage.gender, genderBox.getValue().trim());
            PatientRegistrationDetails.put(PatientRegistrationKeysPage.blood, bloodBox.getValue().trim());
            PatientRegistrationDetails.put(PatientRegistrationKeysPage.address, addressField.getText().trim());
            PatientRegistrationDetails.put(PatientRegistrationKeysPage.password, passwordField.getText().trim());
            PatientRegistrationDetails.put(PatientRegistrationKeysPage.name, nameField.getText().trim());
            PatientRegistrationDetails.put(PatientRegistrationKeysPage.imageUrl, url);
            // PatientRegistrationDetails.put(PatientRegistrationKeysPage.imageUrl,
            // Home.profilePic.getImage().getUrl());
            // PatientRegistrationDetails.put(PatientRegistrationKeysPage.image,
            // .getText().trim());

            fp.addPatientRegistrationDetails(PatientRegistrationDetails, userEmail);

            Patient_home_page page = new Patient_home_page();
            ScrollPane sc = new ScrollPane(page.createScene(borderPane, userEmail));
            sc.setFitToHeight(true);
            sc.setFitToWidth(true);
            sc.setStyle("-fx-background-color: transparent;");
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

        // Scene scene = new Scene(mainBox, 700, 850);
        // primaryStage.setTitle("User Registration");
        // primaryStage.setScene(scene);
        // primaryStage.show();

        return mainBox;
    }

    private Label boldLabel(String text) {
        Label lbl = new Label(text);
        lbl.setFont(Font.font("System", FontWeight.BOLD, 14));
        return lbl;
    }

    public String getImageUrl() {
        return imgRegisterPatient;
    }
}