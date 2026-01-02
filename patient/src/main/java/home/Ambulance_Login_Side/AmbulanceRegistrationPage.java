
package home.Ambulance_Login_Side;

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

import java.util.HashMap;
import java.util.Map;

import home.Home.CareNexusWalkthrough;
import home.dao.FirebaseAmbulance;
import home.dao.FirebaseSDK;
import home.keys.AmbulanceRegistrationKeys;

public class AmbulanceRegistrationPage {

    Map<String, Object> AmbulanceRegistrationDetail = new HashMap<>();
    BorderPane borderPane;
    String userEmail;
    String url;

    public Parent getView(BorderPane borderPane, String userEmail) {

        this.userEmail = userEmail;
        this.borderPane = borderPane;

        VBox mainBox = new VBox(30);
        mainBox.setPadding(new Insets(30));
        mainBox.setAlignment(Pos.TOP_CENTER);
        mainBox.setStyle("-fx-background-color: white;");

        // ======= Circular Vehicle Image =======
        StackPane profilePicWrapper = new StackPane();
        profilePicWrapper.setPrefSize(120, 120);
        profilePicWrapper.setMaxSize(120, 120);
        profilePicWrapper.setStyle(
                "-fx-background-color: #e0e0e0;" +
                        "-fx-background-radius: 60;" +
                        "-fx-border-radius: 60;" +
                        "-fx-border-color: #2196F3;" +
                        "-fx-border-width: 2;");

        Label emoji = new Label("🚑");
        emoji.setStyle("-fx-font-size: 40px;");
        profilePicWrapper.getChildren().add(emoji);

        ImageView profileImageView = new ImageView();
        profileImageView.setFitWidth(120);
        profileImageView.setFitHeight(120);
        profileImageView.setPreserveRatio(false);
        profileImageView.setClip(new Circle(60, 60, 60));

        Button uploadBtn = new Button("Vehicle Image");
        uploadBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;");
        uploadBtn.setOnMouseEntered(e -> uploadBtn.setStyle("-fx-background-color: #45a049; -fx-text-fill: white;"));
        uploadBtn.setOnMouseExited(e -> uploadBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;"));

        uploadBtn.setOnAction(e -> {
            // FileChooser chooser = new FileChooser();
            // chooser.setTitle("Select Vehicle Image");
            // File file = chooser.showOpenDialog(null);
            // if (file != null) {
            // Image uploaded = new Image(file.toURI().toString(), 120, 120, false, true);
            // profileImageView.setImage(uploaded);
            // profilePicWrapper.getChildren().clear();
            // profilePicWrapper.getChildren().add(profileImageView);
            // }
            FirebaseSDK.uploadImage(CareNexusWalkthrough.dummStage);
            url = FirebaseSDK.getImage();
            // AmbulanceHomePage.profilePic.setImage(new Image(url));
            System.out.println("Url After Clicking U?pload::" + url);
            System.out.println("url :- " + url);
            System.out.println("APP :- " + AmbulanceProfilePage.driverPhoto);
            AmbulanceProfilePage.driverPhoto.setImage(new Image(url)); // Update ambulance driver's profile image
            System.out.println("Hello");

        });

        VBox imageSection = new VBox(10, profilePicWrapper, uploadBtn);
        imageSection.setAlignment(Pos.CENTER);

        // ======= Ambulance Fields =======
        TextField ambulanceIdField = new TextField();
        TextField driverNameField = new TextField();
        TextField contactField = new TextField();
        TextField ambulanceTypeField = new TextField();
        TextField vehicleNumberField = new TextField();
        TextField hospitalNameField = new TextField();
        TextField locationField = new TextField();
        TextField availabilityField = new TextField();
        PasswordField passwordField = new PasswordField();

        ambulanceIdField.setPromptText("Enter Ambulance ID");
        driverNameField.setPromptText("Enter Driver Name");
        contactField.setPromptText("Enter Contact Number");
        ambulanceTypeField.setPromptText("Enter Ambulance Type");
        vehicleNumberField.setPromptText("Enter Vehicle Number");
        hospitalNameField.setPromptText("Enter Hospital/Service Name");
        locationField.setPromptText("Enter Operating Location");
        availabilityField.setPromptText("Enter Availability Hours");
        passwordField.setPromptText("Enter Password");

        String style = "-fx-border-color: #b3d2f8ff;";
        double fieldWidth = 350;

        for (TextField field : new TextField[] {
                ambulanceIdField, driverNameField, contactField, ambulanceTypeField,
                vehicleNumberField, hospitalNameField, locationField, availabilityField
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

        form.add(boldLabel("Ambulance ID:"), 0, 0);
        form.add(ambulanceIdField, 1, 0);

        form.add(boldLabel("Driver Name:"), 0, 1);
        form.add(driverNameField, 1, 1);

        form.add(boldLabel("Contact:"), 0, 2);
        form.add(contactField, 1, 2);

        form.add(boldLabel("Ambulance Type:"), 0, 3);
        form.add(ambulanceTypeField, 1, 3);

        form.add(boldLabel("Vehicle Number:"), 0, 4);
        form.add(vehicleNumberField, 1, 4);

        form.add(boldLabel("Hospital Name:"), 0, 5);
        form.add(hospitalNameField, 1, 5);

        form.add(boldLabel("Location:"), 0, 6);
        form.add(locationField, 1, 6);

        form.add(boldLabel("Availability:"), 0, 7);
        form.add(availabilityField, 1, 7);

        form.add(boldLabel("Password:"), 0, 8);
        form.add(passwordField, 1, 8);

        // ======= Save Button =======
        Button saveBtn = new Button("Save");
        saveBtn.setDisable(true);
        saveBtn.setPrefWidth(200);

        saveBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-size: 14px;");
        saveBtn.setOnMouseEntered(
                e -> saveBtn.setStyle("-fx-background-color: #45a049; -fx-text-fill: white; -fx-font-size: 14px;"));
        saveBtn.setOnMouseExited(
                e -> saveBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-size: 14px;"));

        BooleanBinding formValid = Bindings.createBooleanBinding(() -> !ambulanceIdField.getText().trim().isEmpty() &&
                !driverNameField.getText().trim().isEmpty() &&
                !contactField.getText().trim().isEmpty() &&
                !ambulanceTypeField.getText().trim().isEmpty() &&
                !vehicleNumberField.getText().trim().isEmpty() &&
                !hospitalNameField.getText().trim().isEmpty() &&
                !locationField.getText().trim().isEmpty() &&
                !availabilityField.getText().trim().isEmpty() &&
                !passwordField.getText().trim().isEmpty(),
                ambulanceIdField.textProperty(), driverNameField.textProperty(), contactField.textProperty(),
                ambulanceTypeField.textProperty(), vehicleNumberField.textProperty(),
                hospitalNameField.textProperty(), locationField.textProperty(),
                availabilityField.textProperty(), passwordField.textProperty());

        saveBtn.disableProperty().bind(formValid.not());

        saveBtn.setOnAction(e -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Success");
            alert.setHeaderText(null);
            alert.setContentText("Ambulance registration saved successfully!");
            alert.showAndWait();

            AmbulanceRegistrationDetail.put(AmbulanceRegistrationKeys.ID, ambulanceIdField.getText().trim());
            AmbulanceRegistrationDetail.put(AmbulanceRegistrationKeys.Name, driverNameField.getText().trim());
            AmbulanceRegistrationDetail.put(AmbulanceRegistrationKeys.Contact, contactField.getText().trim());
            AmbulanceRegistrationDetail.put(AmbulanceRegistrationKeys.Type, ambulanceTypeField.getText().trim());
            AmbulanceRegistrationDetail.put(AmbulanceRegistrationKeys.vehicalNumber,
                    vehicleNumberField.getText().trim());
            AmbulanceRegistrationDetail.put(AmbulanceRegistrationKeys.HospitalName, hospitalNameField.getText().trim());
            AmbulanceRegistrationDetail.put(AmbulanceRegistrationKeys.Location, locationField.getText().trim());
            AmbulanceRegistrationDetail.put(AmbulanceRegistrationKeys.Availability, availabilityField.getText().trim());
            AmbulanceRegistrationDetail.put(AmbulanceRegistrationKeys.Password, passwordField.getText().trim());
            AmbulanceRegistrationDetail.put(AmbulanceRegistrationKeys.imageUrl, url);

            FirebaseAmbulance fb = new FirebaseAmbulance();
            System.out.println("Url After Clicking U?pload::" + url);

            fb.AmbulanceRegistration(AmbulanceRegistrationDetail, userEmail);

            AmbulanceProfilePage profile = new AmbulanceProfilePage();

            Map<String, String> myMap = fb.fetchAmbulanceProfileMap(userEmail);

            borderPane.setCenter(profile.getView(myMap, userEmail));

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