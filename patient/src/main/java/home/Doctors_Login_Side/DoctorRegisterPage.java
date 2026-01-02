package home.Doctors_Login_Side;

// import javafx.application.Application;
// import javafx.beans.binding.Bindings;
// import javafx.beans.binding.BooleanBinding;
// import javafx.geometry.*;
// import javafx.scene.Parent;
// import javafx.scene.Scene;
// import javafx.scene.control.*;
// import javafx.scene.image.*;
// import javafx.scene.layout.*;
// import javafx.scene.shape.Circle;
// import javafx.scene.text.Font;
// import javafx.scene.text.FontWeight;
// import javafx.stage.FileChooser;
// import javafx.stage.Stage;

// import java.io.File;

// public class DoctorRegisterPage {

//     public Parent getView() {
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

//         Label emoji = new Label("👨‍⚕");
//         emoji.setStyle("-fx-font-size: 40px;");
//         profilePicWrapper.getChildren().add(emoji);

//         // Create clipped ImageView for uploaded photo
//         ImageView profileImageView = new ImageView();
//         profileImageView.setFitWidth(120);
//         profileImageView.setFitHeight(120);
//         profileImageView.setPreserveRatio(false);

//         Circle circleClip = new Circle(60, 60, 60);
//         profileImageView.setClip(circleClip);

//         Button uploadBtn = new Button("Upload Image");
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

//         // ========== Doctor Fields ==========
//         TextField nameField = new TextField();
//         TextField emailField = new TextField();
//         TextField contactField = new TextField();
//         TextField specializationField = new TextField();
//         TextField departmentField = new TextField();
//         TextField qualificationField = new TextField();
//         TextField experienceField = new TextField();
//         ComboBox<String> genderBox = new ComboBox<>();
//         PasswordField passwordField = new PasswordField();

//         genderBox.getItems().addAll("Male", "Female", "Other");

//         nameField.setPromptText("Enter Full Name");
//         emailField.setPromptText("Enter Email");
//         contactField.setPromptText("Enter Contact Number");
//         specializationField.setPromptText("Enter Specialization");
//         departmentField.setPromptText("Enter Department");
//         qualificationField.setPromptText("Enter Qualification");
//         experienceField.setPromptText("Enter Experience (Years)");
//         genderBox.setPromptText("Select Gender");
//         passwordField.setPromptText("Enter Password");

//         // Style fields
//         String style = "-fx-border-color: #b3d2f8ff;";
//         double fieldWidth = 350; // You can increase this as needed

//         nameField.setStyle(style);
//         nameField.setPrefWidth(fieldWidth);

//         emailField.setStyle(style);
//         emailField.setPrefWidth(fieldWidth);

//         contactField.setStyle(style);
//         contactField.setPrefWidth(fieldWidth);

//         specializationField.setStyle(style);
//         specializationField.setPrefWidth(fieldWidth);

//         departmentField.setStyle(style);
//         departmentField.setPrefWidth(fieldWidth);

//         qualificationField.setStyle(style);
//         qualificationField.setPrefWidth(fieldWidth);

//         experienceField.setStyle(style);
//         experienceField.setPrefWidth(fieldWidth);

//         genderBox.setStyle(style);
//         genderBox.setPrefWidth(fieldWidth);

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

//         form.add(boldLabel("Specialization:"), 0, 3);
//         form.add(specializationField, 1, 3);

//         form.add(boldLabel("Department:"), 0, 4);
//         form.add(departmentField, 1, 4);

//         form.add(boldLabel("Qualification:"), 0, 5);
//         form.add(qualificationField, 1, 5);

//         form.add(boldLabel("Experience:"), 0, 6);
//         form.add(experienceField, 1, 6);

//         form.add(boldLabel("Gender:"), 0, 7);
//         form.add(genderBox, 1, 7);

//         form.add(boldLabel("Password:"), 0, 8);
//         form.add(passwordField, 1, 8);

//         // ========== Save Button ==========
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
//                 !specializationField.getText().trim().isEmpty() &&
//                 !departmentField.getText().trim().isEmpty() &&
//                 !qualificationField.getText().trim().isEmpty() &&
//                 !experienceField.getText().trim().isEmpty() &&
//                 genderBox.getValue() != null &&
//                 !passwordField.getText().trim().isEmpty(),
//                 nameField.textProperty(), emailField.textProperty(), contactField.textProperty(),
//                 specializationField.textProperty(), departmentField.textProperty(),
//                 qualificationField.textProperty(), experienceField.textProperty(),
//                 genderBox.valueProperty(), passwordField.textProperty());

//         saveBtn.disableProperty().bind(formValid.not());

//         saveBtn.setOnAction(e -> {
//             Alert alert = new Alert(Alert.AlertType.INFORMATION);
//             alert.setTitle("Success");
//             alert.setHeaderText(null);
//             alert.setContentText("Doctor registration saved successfully!");
//             alert.showAndWait();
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
//         // primaryStage.setTitle("Doctor Registration");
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

import javafx.beans.binding.Bindings;
import javafx.beans.binding.BooleanBinding;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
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
import home.dao.FirebaseDoctor;
import home.dao.FirebaseSDK;
import home.keys.DoctorRegistrationKeys;

public class DoctorRegisterPage {

    String userEmail;
    BorderPane borderPane;
    String url;
    Map<String, Object> DoctorRegistrationDetails = new HashMap<>();
    Map<String, String> uploadMap=null;

    public Parent getView(BorderPane borderPane,String userEmail) {

        this.borderPane = borderPane;
        this.userEmail = userEmail;

        //Map<String, String> myMap = new FirebaseDoctor().fetchDoctorProfileData(userEmail);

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

        Label emoji = new Label("👨‍⚕");
        emoji.setStyle("-fx-font-size: 40px;");
        profilePicWrapper.getChildren().add(emoji);

        // Create clipped ImageView for uploaded photo
        // ImageView profileImageView = new ImageView();
        // profileImageView.setFitWidth(120);
        // profileImageView.setFitHeight(120);
        // profileImageView.setPreserveRatio(false);

        // Circle circleClip = new Circle(60, 60, 60);
        // profileImageView.setClip(circleClip);

        Button uploadBtn = new Button("Upload Image");
        uploadBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;");
        uploadBtn.setOnMouseEntered(e -> uploadBtn.setStyle("-fx-background-color: #45a049; -fx-text-fill: white;"));
        uploadBtn.setOnMouseExited(e -> uploadBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;"));

        uploadBtn.setOnAction(e -> {
            
            FirebaseSDK.uploadImage(CareNexusWalkthrough.dummStage);
            url=FirebaseSDK.getImage();
            Image image = new Image(url, true); // true = background loading
            ImageView profileImageview = new ImageView(image);
            profileImageview.setFitWidth(120);
            profileImageview.setFitHeight(120);
            profileImageview.setPreserveRatio(true);

            // circular clip
            Circle clip = new Circle(60, 60, 60);
            profileImageview.setClip(clip);

            profilePicWrapper.getChildren().clear();
            profilePicWrapper.getChildren().add(profileImageview);
        });

        VBox imageSection = new VBox(10, profilePicWrapper, uploadBtn);
        imageSection.setAlignment(Pos.CENTER);

        //  Doctor Fields 
        TextField nameField = new TextField();
        TextField emailField = new TextField();
        TextField contactField = new TextField();
        TextField specializationField = new TextField();
        TextField departmentField = new TextField();
        TextField qualificationField = new TextField();
        TextField experienceField = new TextField();
        ComboBox<String> genderBox = new ComboBox<>();
        PasswordField passwordField = new PasswordField();

        genderBox.getItems().addAll("Male", "Female", "Other");

        nameField.setPromptText("Enter Full Name");
        emailField.setPromptText("Enter Email");
        contactField.setPromptText("Enter Contact Number");
        specializationField.setPromptText("Enter Specialization");
        departmentField.setPromptText("Enter Department");
        qualificationField.setPromptText("Enter Qualification");
        experienceField.setPromptText("Enter Experience (Years)");
        genderBox.setPromptText("Select Gender");
        passwordField.setPromptText("Enter Password");

        // Style fields
        String style = "-fx-border-color: #b3d2f8ff;";
        double fieldWidth = 350; 

        nameField.setStyle(style);
        nameField.setPrefWidth(fieldWidth);

        emailField.setStyle(style);
        emailField.setPrefWidth(fieldWidth);

        contactField.setStyle(style);
        contactField.setPrefWidth(fieldWidth);

        specializationField.setStyle(style);
        specializationField.setPrefWidth(fieldWidth);

        departmentField.setStyle(style);
        departmentField.setPrefWidth(fieldWidth);

        qualificationField.setStyle(style);
        qualificationField.setPrefWidth(fieldWidth);

        experienceField.setStyle(style);
        experienceField.setPrefWidth(fieldWidth);

        genderBox.setStyle(style);
        genderBox.setPrefWidth(fieldWidth);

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

        form.add(boldLabel("Specialization:"), 0, 3);
        form.add(specializationField, 1, 3);

        form.add(boldLabel("Department:"), 0, 4);
        form.add(departmentField, 1, 4);

        form.add(boldLabel("Qualification:"), 0, 5);
        form.add(qualificationField, 1, 5);

        form.add(boldLabel("Experience:"), 0, 6);
        form.add(experienceField, 1, 6);

        form.add(boldLabel("Gender:"), 0, 7);
        form.add(genderBox, 1, 7);

        form.add(boldLabel("Password:"), 0, 8);
        form.add(passwordField, 1, 8);

        // ========== Save Button ==========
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
                !specializationField.getText().trim().isEmpty() &&
                !departmentField.getText().trim().isEmpty() &&
                !qualificationField.getText().trim().isEmpty() &&
                !experienceField.getText().trim().isEmpty() &&
                genderBox.getValue() != null &&
                !passwordField.getText().trim().isEmpty(),
                nameField.textProperty(), emailField.textProperty(), contactField.textProperty(),
                specializationField.textProperty(), departmentField.textProperty(),
                qualificationField.textProperty(), experienceField.textProperty(),
                genderBox.valueProperty(), passwordField.textProperty());

        saveBtn.disableProperty().bind(formValid.not());

        saveBtn.setOnAction(new EventHandler<ActionEvent>() {

            @Override
            public void handle(ActionEvent arg0) {
                System.out.println("in save button start");
            DoctorRegistrationDetails.put(DoctorRegistrationKeys.name, nameField.getText().trim());
            DoctorRegistrationDetails.put(DoctorRegistrationKeys.email, emailField.getText().trim());
            DoctorRegistrationDetails.put(DoctorRegistrationKeys.contact, contactField.getText().trim());
            DoctorRegistrationDetails.put(DoctorRegistrationKeys.specialization, specializationField.getText().trim());
            DoctorRegistrationDetails.put(DoctorRegistrationKeys.department, departmentField.getText().trim());
            DoctorRegistrationDetails.put(DoctorRegistrationKeys.qualification, qualificationField.getText().trim());
            DoctorRegistrationDetails.put(DoctorRegistrationKeys.experience, experienceField.getText().trim());
            DoctorRegistrationDetails.put(DoctorRegistrationKeys.genderBox, genderBox.getValue());
            DoctorRegistrationDetails.put(DoctorRegistrationKeys.password, passwordField.getText().trim());
            DoctorRegistrationDetails.put(DoctorRegistrationKeys.imageUrl, url);

            FirebaseDoctor fd = new FirebaseDoctor();
            fd.DoctorRegisterPage(DoctorRegistrationDetails, userEmail);

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Success");
            alert.setHeaderText(null);
            alert.setContentText("Doctor registration saved successfully!");
            alert.showAndWait();
            System.out.println("In Save button");

            uploadMap = new FirebaseDoctor().fetchDoctorProfileData(userEmail);

            System.out.println("In doctor--Registeration--Page : "+uploadMap.get("imageUrl"));

            new DoctorHomePage().getProfileImage();

            doctor_profile profile = new doctor_profile();
            ScrollPane sc = new ScrollPane(profile.create_Doctor_DashboardScene(uploadMap,userEmail));
            sc.setFitToHeight(true);
            sc.setFitToWidth(true);
            sc.setStyle("-fx-background-color: transparent;");
            borderPane.setCenter(sc);
            }
            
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



        return mainBox;
    }

    private Label boldLabel(String text) {
        Label lbl = new Label(text);
        lbl.setFont(Font.font("System", FontWeight.BOLD, 14));
        return lbl;
    }
}