
package home.Doctors_Login_Side;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

import home.Home.CareNexusWalkthrough;
import home.dao.FirebaseSDK;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.SnapshotParameters;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.image.WritableImage;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.FileChooser;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class doctor_profile {

    String timestamp = java.time.LocalDateTime.now().toString().replace(":", "-");
    String uniqueName = "";
    String profileImageFilename = "";

    private Label nameLabel, qualificationLabel, languageLabel, hospitalLabel, feeLabel, specialityLabel, licenseLabel;
    private ImageView profileImageView;

    private VBox specs;
    private VBox licenses;
    public String url;

    // static String profilePic = "";

    Map<String, String> myMap;

    // Specialty to Emoji mapping
    private static final Map<String, String> specialtyIcons = new HashMap<>();
    static {
        specialtyIcons.put("Endocrinology", "💉");
        specialtyIcons.put("Dental Surgery", "💉");
        specialtyIcons.put("General Physician", "💉");
        specialtyIcons.put("Diabetes Management", "💉");
        // Add more as needed
    }

    public ScrollPane create_Doctor_DashboardScene(Map<String, String> myMap, String userEmail) {

        this.myMap = myMap;
        System.out.println("ALL Map : " + myMap);

        System.out.println(myMap.get("imageUrl"));

        System.out.println("Doctor url : " + myMap.get("imageUrl"));
        try {
            // DoctorHomePage.profilePicture = myMap.get("imageUrl");
        } catch (Exception e) {
            System.out.println(
                    "null image url");
        }
        System.out.println("In Doctor Profile");
        Border softThinBorder = new Border(new BorderStroke(
                Color.web("#4a5ae3"),
                BorderStrokeStyle.SOLID,
                new CornerRadii(12),
                new BorderWidths(0.7)));

        VBox root = new VBox(25);
        root.setPadding(new Insets(20));
        root.setStyle("-fx-background-color: #f9faff;");

        // === PROFILE CARD SECTION ===
        VBox profileCard = new VBox(20);
        profileCard.setPadding(new Insets(25));
        profileCard.setStyle(
                "-fx-background-color: white; -fx-background-radius: 12; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.05), 8, 0, 0, 4);");
        profileCard.setBorder(softThinBorder);

        HBox topRow = new HBox(30);
        topRow.setAlignment(Pos.CENTER_LEFT);
        String imageUrl = myMap.get("imageUrl");
        System.out.println("________________________IMAGEURL : " + imageUrl);
        profileImageView = new ImageView(
                (imageUrl == null || imageUrl.isEmpty())
                        ? getClass().getResource("/Assets/icons/default emoji.jpg").toExternalForm()
                        : imageUrl);

        System.out.println("map in profile page ");
        System.out.println(myMap);

        profileImageView.setFitWidth(160);
        profileImageView.setFitHeight(160);

        Circle clip = new Circle(80, 80, 80);
        profileImageView.setClip(clip);
        SnapshotParameters parameters = new SnapshotParameters();
        parameters.setFill(Color.TRANSPARENT);
        WritableImage wi = profileImageView.snapshot(parameters, null);
        profileImageView.setClip(null);
        profileImageView.setImage(wi);

        VBox info = new VBox(5);
        Label available = new Label("● Available");
        available.setStyle("-fx-text-fill: #4a5ae3; -fx-font-size: 12;");
        Label greet = new Label("Good Morning,");
        greet.setFont(Font.font("Arial", FontWeight.NORMAL, 14));
        /// ModalDoctorProfilePage modalDoctorProfilePage = new
        /// ModalDoctorProfilePage();

        nameLabel = new Label("Dr." + myMap.get("name"));
        nameLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        qualificationLabel = new Label(myMap.get("qualification"));
        languageLabel = new Label("Speaks: English, and Hindi");
        hospitalLabel = new Label("Apollo Medicals & Hospital");
        info.getChildren().addAll(available, greet, nameLabel, qualificationLabel, languageLabel);

        VBox rightInfo = new VBox(12);
        rightInfo.setAlignment(Pos.TOP_LEFT);
        rightInfo.setPrefWidth(500);
        rightInfo.getChildren().addAll(
                createCircleLabel("https://img.icons8.com/color/48/online-support.png",
                        "Online Consultation Available"),
                createCircleLabel("https://img.icons8.com/fluency/48/hospital.png", hospitalLabel.getText()));

        HBox stars = new HBox(3);
        for (int i = 0; i < 5; i++) {
            stars.getChildren().add(loadImage("https://img.icons8.com/fluency/16/star.png", 16, 16));
        }
        stars.getChildren().add(new Label("2 Reviews"));

        HBox actionButtons = new HBox(10);
        actionButtons.setAlignment(Pos.CENTER_LEFT);
        Button chat = new Button("💬 view Messages");
        Button audio = new Button("📞 " + myMap.get("contact"));
        chat.setStyle("-fx-background-color: #e8edff;");
        audio.setStyle("-fx-background-color: #e8edff;");
        actionButtons.getChildren().addAll(chat, audio);

        rightInfo.getChildren().addAll(stars, actionButtons);

        topRow.getChildren().addAll(profileImageView, info, new Region(), rightInfo);
        HBox.setHgrow(topRow.getChildren().get(2), Priority.ALWAYS);

        HBox statsRow = new HBox(30);
        statsRow.setPadding(new Insets(10, 0, 0, 10));
        statsRow.setAlignment(Pos.CENTER_LEFT);
        Label appts = new Label("📅 9 appointments today");
        Label exp = new Label("🎓 18 years in practice");
        feeLabel = new Label("₹600 consulting fee");
        feeLabel.setStyle("-fx-text-fill: #4a5ae3; -fx-font-weight: bold;");
        Button editProfile = new Button("Edit Profile");
        editProfile.setOnAction(e -> showEditProfilePopup());
        editProfile.setStyle("-fx-background-color: #4a5ae3; -fx-text-fill: white;");
        statsRow.getChildren().addAll(appts, exp, feeLabel, new Region(), editProfile);
        HBox.setHgrow(statsRow.getChildren().get(3), Priority.ALWAYS);

        profileCard.getChildren().addAll(topRow, statsRow);

        // === Speciality + License + Completion ===
        VBox specialtyBox = new VBox(10);
        specialtyBox.setPadding(new Insets(15));
        specialtyBox.setStyle("-fx-background-color: white; -fx-background-radius: 12;");
        specialtyBox.setPrefWidth(450);
        specialtyBox.setBorder(softThinBorder);
        Label specTitle = new Label("Speciality");
        specTitle.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        specialityLabel = new Label("Dental Surgery, General Physician");
        specs = new VBox(8); // 🆕 make specs global
        specs.getChildren().addAll(
                createEmojiRow(specialtyIcons.getOrDefault("Endocrinology", "💉"), "Endocrinology"),
                createEmojiRow(specialtyIcons.getOrDefault("Dental Surgery", "💉"), "Dental Surgery"),
                createEmojiRow(specialtyIcons.getOrDefault("General Physician", "💉"), "General Physician"),
                createEmojiRow(specialtyIcons.getOrDefault("Diabetes Management", "💉"), "Diabetes Management"));
        specialtyBox.getChildren().addAll(specTitle, specs);

        VBox licenseBox = new VBox(10);
        licenseBox.setPadding(new Insets(15));
        licenseBox.setStyle("-fx-background-color: white; -fx-background-radius: 12;");
        licenseBox.setPrefWidth(550);
        licenseBox.setBorder(softThinBorder);

        Label licenseTitle = new Label("Licenses & Certifications");
        licenseTitle.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        licenseLabel = new Label("🏥 State Medical Council Registration Certificate");

        licenses = new VBox(12); // reset licenses container

        licenses.getChildren().addAll(
                createLicenseRow("https://img.icons8.com/fluency/48/medical-doctor.png", licenseLabel.getText()),
                createLicenseRow("https://img.icons8.com/fluency/48/id-verified.png",
                        "National Medical Commission (NMC) Registration"),
                createLicenseRow("https://img.icons8.com/fluency/48/trophy.png", "🎓 MBBS Degree Certificate"));

        licenseBox.getChildren().addAll(licenseTitle, licenses);

        VBox profileBox = new VBox(10);
        profileBox.setPadding(new Insets(15));
        profileBox.setStyle("-fx-background-color: white; -fx-background-radius: 12;");
        profileBox.setPrefWidth(350);
        Label profileTitle = new Label("Profile Completion");
        profileTitle.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        ProgressBar progressBar = new ProgressBar(0.85);
        progressBar.setPrefWidth(250);
        Label percent = new Label("85% completed");
        percent.setFont(Font.font("Arial", 13));
        percent.setTextFill(Color.web("#4a5ae3"));
        VBox progressBox = new VBox(5, progressBar, percent);
        profileBox.getChildren().addAll(profileTitle, progressBox);
        profileBox.setBorder(softThinBorder);

        HBox topMiddleRow = new HBox(30, specialtyBox, licenseBox, profileBox);

        VBox reviewBox = new VBox(15);
        reviewBox.setPadding(new Insets(20));
        reviewBox.setStyle("-fx-background-color: white; -fx-background-radius: 12;");
        reviewBox.setPrefWidth(1430);
        reviewBox.setBorder(softThinBorder);
        Label reviewTitle = new Label("Reviews");
        reviewTitle.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        reviewBox.getChildren().addAll(
                reviewTitle,
                createPatientReview("https://randomuser.me/api/portraits/women/65.jpg", "Wendi Combs",
                        "I am consulting with him for last 10 years and he is really good in thyroid."),
                createPatientReview("https://randomuser.me/api/portraits/women/21.jpg", "Nick Morrow",
                        "Dr. Lorna is my physician from past four years. he is amazing."));

        root.getChildren().addAll(profileCard, topMiddleRow, reviewBox);

        ScrollPane scrollPane = new ScrollPane(root);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background: #f9faff;");
        return scrollPane;
    }

    private void showEditProfilePopup() {

        Stage popupStage = new Stage();
        popupStage.initModality(Modality.APPLICATION_MODAL);
        popupStage.setTitle("Edit Profile");

        VBox formLayout = new VBox(10);
        formLayout.setPadding(new Insets(20));

        TextField nameField = new TextField(nameLabel.getText());
        TextField qualificationField = new TextField(qualificationLabel.getText());
        TextField languageField = new TextField(languageLabel.getText());
        TextField hospitalField = new TextField(hospitalLabel.getText());
        TextField feeField = new TextField(feeLabel.getText());
        TextField specialityField = new TextField(specialityLabel.getText());
        TextField licenseField = new TextField(licenseLabel.getText());

        Button uploadButton = new Button("Upload Profile Image");
        uploadButton.setOnAction(e -> {
            // FileChooser fileChooser = new FileChooser();
            // fileChooser.getExtensionFilters().addAll(
            // new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg"));
            // File selectedFile = fileChooser.showOpenDialog(popupStage);
            // if (selectedFile != null) {
            // String newUniqueFile = "profile_" + timestamp + "_" + selectedFile.getName();
            // profileImageView.setImage(new Image(selectedFile.toURI().toString()));
            // FirebaseSDK.uploadImage(CareNexusWalkthrough.dummStage);
            // Alert alert = new Alert(Alert.AlertType.INFORMATION, "Image uploaded!");
            // alert.showAndWait();
            // profileImageFilename = newUniqueFile;
            // }
            FirebaseSDK.uploadImage(CareNexusWalkthrough.dummStage);
        });

        Button viewBtn = new Button("View Uploaded Image ");
        viewBtn.setPrefWidth(100);
        viewBtn.setStyle("-fx-background-color: #e8edff,-fx-border-color:blue;");
        viewBtn.setOnAction(e -> {

            url = FirebaseSDK.getImage();
            System.out.println("Image File name : " + profileImageFilename);
            System.out.println("Profile Image : " + url);
            // if (profileImageFilename == null || profileImageFilename.isEmpty()) {
            // Alert alert = new Alert(Alert.AlertType.ERROR, "No uploaded image filename
            // found.");
            // alert.showAndWait();
            // return;
            // }
            // ImageView profileImage = new ImageView();
            // profileImage.setFitHeight(120);
            // profileImage.setFitWidth(120);
            // profileImage.setPreserveRatio(true);
            // url=FirebaseSDK.getImage();
            // System.out.println("Image File name : " + profileImageFilename);
            // System.out.println("Profile Image : " + url);
            // VBox layout = new VBox(profileImage);
            // layout.setAlignment(Pos.CENTER);
            // layout.setPadding(new Insets(20));
            // Scene scene = new Scene(layout, 200, 200);
            // Stage popupStage2 = new Stage();
            // popupStage2.setTitle("Downloaded Image");
            // popupStage2.setScene(scene);
            // popupStage2.show();
        });

        Button deleteBtn = new Button("Delete Profile Image ");
        deleteBtn.setPrefWidth(100);
        deleteBtn.setOnAction(e -> {
            if (profileImageFilename == null || profileImageFilename.isEmpty()) {
                Alert alert = new Alert(Alert.AlertType.ERROR, "No uploaded image filename found.");
                alert.showAndWait();
                return;
            }
            FirebaseSDK.deleteImage();
            Alert alert = new Alert(Alert.AlertType.INFORMATION, "Profile image deleted from Firebase.");
            alert.showAndWait();
            profileImageFilename = "";
        });

        // uploadButton.setOnAction(e -> {
        // FileChooser fileChooser = new FileChooser();
        // fileChooser.getExtensionFilters().addAll(
        // new FileChooser.ExtensionFilter("Image Files", ".png", ".jpg", "*.jpeg"));
        // File selectedFile = fileChooser.showOpenDialog(popupStage);
        // if (selectedFile != null) {
        // String newUniqueFile = "profile_" + timestamp + "_" + selectedFile.getName();
        // profileImageView.setImage(new Image(selectedFile.toURI().toString()));
        // FirebaseSDK.uploadImage(selectedFile, newUniqueFile);
        // Alert alert = new Alert(Alert.AlertType.INFORMATION, "Image uploaded!");
        // alert.showAndWait();
        // profileImageFilename = newUniqueFile;

        // //Passing Profile Image Filename to UserSession
        // // UserSession.setProfileImageFilename(newUniqueFile);
        //    }
        //         });

        Button saveButton = new Button("Save");
        saveButton.setStyle("-fx-background-color: green; -fx-text-fill: white;");
        saveButton.setOnAction(e -> {
            nameLabel.setText(nameField.getText());
            qualificationLabel.setText(qualificationField.getText());
            languageLabel.setText(languageField.getText());
            hospitalLabel.setText(hospitalField.getText());
            feeLabel.setText(feeField.getText());
            specialityLabel.setText(specialityField.getText());
            licenseLabel.setText(licenseField.getText());

            // === Dynamically update Speciality section preserving emojis ===
            specs.getChildren().clear();
            for (String sp : specialityField.getText().split(",")) {
                String trimmed = sp.trim();
                String emoji = specialtyIcons.getOrDefault(trimmed, "💉");
                specs.getChildren().add(createEmojiRow(emoji, trimmed));
            }

            // === Dynamically update Licenses section with Upload controls preserved ===
            licenses.getChildren().clear();
            licenses.getChildren().addAll(
                    createLicenseRow("https://img.icons8.com/fluency/48/medical-doctor.png", licenseField.getText()),
                    createLicenseRow("https://img.icons8.com/fluency/48/id-verified.png", "Licensed Physician - NY"),
                    createLicenseRow("https://img.icons8.com/fluency/48/trophy.png", "Awarded Best Doctor 2022"));

            popupStage.close();
        });

        formLayout.getChildren().addAll(
                new Label("Name"), nameField,
                new Label("Qualification"), qualificationField,
                new Label("Language"), languageField,
                new Label("Hospital"), hospitalField,
                new Label("Consulting Fee"), feeField,
                new Label("Speciality (comma separated)"), specialityField,
                new Label("Licenses and Certificates"), licenseField,
                uploadButton, viewBtn, deleteBtn, saveButton);

        viewBtn.setPrefWidth(150);
        deleteBtn.setPrefWidth(150);

        Scene scene = new Scene(formLayout, 400, 600);
        popupStage.setScene(scene);
        popupStage.showAndWait();
    }

    // UI Helper Methods

    private HBox createCircleLabel(String iconUrl, String text) {
        ImageView icon = loadImage(iconUrl, 20, 20);
        Label labelText = new Label(text);
        labelText.setFont(Font.font("Arial", 14));
        return new HBox(10, icon, labelText);
    }

    private HBox createCircleIconRow(String iconUrl, String text) {
        StackPane circlePane = new StackPane();
        Circle bgCircle = new Circle(18, Color.web("#e8edff"));
        ImageView iconImage = loadImage(iconUrl, 24, 24);
        circlePane.getChildren().addAll(bgCircle, iconImage);

        Label label = new Label(text);
        label.setFont(Font.font("Arial", 14));
        label.setWrapText(true);
        label.setMaxWidth(300);

        HBox row = new HBox(12, circlePane, label);
        row.setAlignment(Pos.CENTER_LEFT);
        row.setMaxWidth(400);
        return row;
    }

    private VBox createPatientReview(String imageUrl, String name, String reviewText) {
        VBox card = new VBox(8);
        card.setStyle(
                "-fx-background-color: #f9faff; -fx-padding: 12; -fx-background-radius: 8; -fx-border-color: #e0e0e0; -fx-border-radius: 8;");
        HBox top = new HBox(10);
        ImageView img = loadImage(imageUrl, 50, 50);
        VBox nameBox = new VBox(3);
        Label badge = new Label("Excellent");
        badge.setStyle(
                "-fx-background-color: #e8edff; -fx-text-fill: #4a5ae3; -fx-padding: 2 6; -fx-background-radius: 4;");
        Label nameLabel = new Label(name);
        nameLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        nameBox.getChildren().addAll(badge, nameLabel);
        top.getChildren().addAll(img, nameBox);
        Label reviewLabel = new Label(reviewText);
        reviewLabel.setWrapText(true);
        Label thumbs = new Label("👍 I recommend the doctor.");
        HBox stars = new HBox(5);
        for (int i = 0; i < 5; i++) {
            stars.getChildren().add(loadImage("https://img.icons8.com/fluency/16/star.png", 16, 16));
        }
        card.getChildren().addAll(top, reviewLabel, thumbs, stars);
        return card;
    }

    private ImageView loadImage(String url, int width, int height) {
        try {
            Image image = new Image(url, width, height, true, true);
            ImageView iv = new ImageView(image);
            iv.setFitWidth(width);
            iv.setFitHeight(height);
            return iv;
        } catch (Exception e) {
            return new ImageView();
        }
    }

    private HBox createEmojiRow(String emoji, String text) {
        Label emojiLabel = new Label(emoji);
        emojiLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        Label textLabel = new Label(text);
        textLabel.setFont(Font.font("Arial", 14));
        HBox row = new HBox(10, emojiLabel, textLabel);
        row.setAlignment(Pos.CENTER_LEFT);
        return row;
    }

    private VBox createLicenseRow(String iconUrl, String title) {
        StackPane circlePane = new StackPane();
        Circle bgCircle = new Circle(18, Color.web("#e8edff"));
        ImageView iconImage = loadImage(iconUrl, 24, 24);
        circlePane.getChildren().addAll(bgCircle, iconImage);

        Label textLabel = new Label(title);
        textLabel.setFont(Font.font("Arial", 14));
        textLabel.setWrapText(true);
        textLabel.setMaxWidth(250);

        ImageView previewImage = new ImageView();
        previewImage.setFitWidth(40);
        previewImage.setFitHeight(40);
        previewImage.setPreserveRatio(true);
        previewImage.setSmooth(true);
        previewImage.setStyle("-fx-border-color: #ccc; -fx-border-radius: 4;");

        Button uploadBtn = new Button("Upload");
        uploadBtn.setStyle("-fx-background-color: #4a5ae3; -fx-text-fill: white;");

        Button deleteBtn = new Button("Delete");
        deleteBtn.setStyle("-fx-background-color: #e94e4e; -fx-text-fill: white;");
        deleteBtn.setVisible(false);

        uploadBtn.setOnAction(e -> {
            FileChooser chooser = new FileChooser();
            chooser.setTitle("Upload " + title);
            chooser.getExtensionFilters().addAll(
                    new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg"));
            File selectedFile = chooser.showOpenDialog(null);
            if (selectedFile != null) {
                System.out.println("Uploaded for \"" + title + "\": " + selectedFile.getAbsolutePath());
                if (selectedFile.getName().endsWith(".pdf")) {
                    previewImage.setImage(new Image("https://img.icons8.com/fluency/48/pdf.png", 40, 40, true, true));
                } else {
                    previewImage.setImage(new Image(selectedFile.toURI().toString()));
                }
                deleteBtn.setVisible(true);
            }
        });

        deleteBtn.setOnAction(e -> {
            previewImage.setImage(null);
            deleteBtn.setVisible(false);
            System.out.println("Deleted upload for \"" + title + "\"");
        });

        VBox buttonBox = new VBox(6, uploadBtn, deleteBtn);
        buttonBox.setAlignment(Pos.CENTER_LEFT);

        HBox topRow = new HBox(12, circlePane, textLabel, new Region(), previewImage, buttonBox);
        HBox.setHgrow(topRow.getChildren().get(2), Priority.ALWAYS);

        VBox wrapper = new VBox(topRow);
        wrapper.setAlignment(Pos.CENTER_LEFT);
        wrapper.setSpacing(8);
        return wrapper;
    }
}