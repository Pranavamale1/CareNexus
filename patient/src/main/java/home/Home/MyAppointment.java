package home.Home;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.control.ScrollPane.ScrollBarPolicy;
import javafx.animation.FadeTransition;
import javafx.animation.TranslateTransition;
import javafx.util.Duration;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;

//import java.lang.annotation.Retention;
import java.util.*;

import home.dao.DummChat;
import home.dao.FirebaseDoctor;
import home.modal.Doctors.DoctorModal;
import javafx.application.Platform;

public class MyAppointment {

    private VBox doctorCardsVBox;
    private VBox scrollContent;
    private VBox chatBox;
    DoctorModal doctors = new DoctorModal();

    public Parent getView() {
        BorderPane mainLayout = new BorderPane();

        VBox root = new VBox(20);
        root.setPadding(new Insets(20));
        root.setStyle("-fx-background-color: #f2f4f8;");
        root.setMaxWidth(1000);
        root.setMinWidth(1000);

        HBox buttonBar = new HBox(10);
        buttonBar.setAlignment(Pos.CENTER_LEFT);

        Button btnUpcoming = createStyledButton("Upcoming", "#4CAF50");
        Button btnCompleted = createStyledButton("Completed", "#2196F3");
        Button btnCancelled = createStyledButton("Cancelled", "#F44336");

        buttonBar.getChildren().addAll(btnUpcoming, btnCompleted, btnCancelled);
        root.getChildren().add(buttonBar);

        scrollContent = new VBox(20);
        scrollContent.setPadding(new Insets(10));

        StackPane scrollStack = new StackPane();

        doctorCardsVBox = new VBox(20);

        ScrollPane scrollPane = new ScrollPane(doctorCardsVBox);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color:transparent;");
        scrollPane.setPrefHeight(700);

        chatBox = createChatBox();
        chatBox.setVisible(false);
        StackPane.setAlignment(chatBox, Pos.TOP_RIGHT);
        StackPane.setMargin(chatBox, new Insets(10, 10, 0, 0));

        scrollStack.getChildren().addAll(scrollPane, chatBox);

        scrollContent.getChildren().add(scrollStack);
        root.getChildren().add(scrollContent);

        btnUpcoming.setOnAction(e -> showCards(getUpcomingDoctors()));
        btnCompleted.setOnAction(e -> showCards(getCompletedDoctors()));
        btnCancelled.setOnAction(e -> showCards(getCancelledDoctors()));

        showCards(getUpcomingDoctors());

        StackPane centerPane = new StackPane(root);
        centerPane.setAlignment(Pos.TOP_CENTER);

        mainLayout.setCenter(centerPane);

        return mainLayout;
    }

    private Button createStyledButton(String text, String color) {
        Button btn = new Button(text);
        btn.setStyle("-fx-background-color: " + color
                + "; -fx-text-fill: white; -fx-font-size: 14px; -fx-background-radius: 5;");
        btn.setPrefWidth(120);
        return btn;
    }

    private void showCards(List<DoctorModal> doctors) {
        doctorCardsVBox.getChildren().clear();
        for (DoctorModal doc : doctors) {
            doctorCardsVBox.getChildren().add(createDoctorCard(doc));
        }
    }

    private VBox createDoctorCard(DoctorModal doc) {
        VBox outerBox = new VBox(10);

        HBox card = new HBox(20);
        card.setPadding(new Insets(15));
        card.setStyle(
                "-fx-background-color: white; -fx-border-color: #ccc; -fx-border-radius: 10; -fx-background-radius: 10;");
        card.setAlignment(Pos.CENTER_LEFT);
        card.setMaxWidth(1000);
        card.setMinWidth(1000);

        VBox imageBox = new VBox();
        imageBox.setAlignment(Pos.CENTER);
        imageBox.setPrefWidth(160);
        imageBox.setPrefHeight(160);

        ImageView imageView = new ImageView();
        imageView.setFitHeight(160);
        imageView.setFitWidth(140);
        imageView.setPreserveRatio(true);

        try {
            Image image = new Image(doc.imageUrl);
            imageView.setImage(image);
        } catch (Exception e) {
            System.out.println("❌ Could not load image: " + doc.imageUrl);
        }

        imageBox.getChildren().add(imageView);

        // VBox contentBox = new VBox(8);
        // contentBox.setAlignment(Pos.TOP_LEFT);
        // contentBox.setPrefHeight(160);

        VBox contentBox = new VBox(8);
        contentBox.setAlignment(Pos.TOP_LEFT);
        contentBox.setPrefHeight(160);
        contentBox.setPadding(new Insets(0, 0, 0, 30)); // 🔹 Push text to the right

        Label badge = new Label("● " + "Available");
        badge.setStyle(
                "-fx-background-color: #e0e7ff; -fx-text-fill: #5b5ee1; -fx-font-size: 12px; -fx-background-radius: 6;");

        Label greeting = new Label("Good Morning,");
        greeting.setStyle("-fx-font-size: 14px; -fx-text-fill: #333;");

        Label name = new Label("Dr. " + doc.name);
        name.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        Label degree = new Label(doc.qualification);
        degree.setStyle("-fx-font-size: 14px;");

        Label lang = new Label("Speaks: " + "English,Hindi");
        lang.setStyle("-fx-font-size: 14px;");

        Label address = new Label("Specification: " + doc.specilization);
        address.setStyle("-fx-font-size: 14px;");

        Button messageBtn = new Button("Chat");
        messageBtn.setStyle(
                "-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-size: 13px; -fx-background-radius: 6;");
        // messageBtn.setOnAction(e -> showChatBox(doc));
        messageBtn.setOnAction(event -> {
            DummChat dc = new DummChat();
            try {
                dc.getChatViewInDialog(doc.email);
            } catch (Exception e) {

                e.printStackTrace();
            }
        });
        contentBox.getChildren().addAll(badge, greeting, name, degree, lang, address, messageBtn);
        card.getChildren().addAll(imageBox, contentBox);

        outerBox.getChildren().addAll(card);
        return outerBox;
    }

    private VBox createChatBox() {
        VBox chat = new VBox(5);
        chat.setPadding(new Insets(10));
        chat.setStyle(
                "-fx-background-color: #ffffff; -fx-border-color: #d0d0d0; -fx-border-radius: 10; -fx-background-radius: 10; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 8, 0.5, 0, 2);");
        chat.setPrefWidth(200);
        chat.setPrefHeight(200);
        return chat;
    }

    private void showChatBox(DoctorModal doc) {
        chatBox.getChildren().clear();
        chatBox.setVisible(true);

        Label title = new Label("Chat Dr. " + doc.name);
        title.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        TextField inputField = new TextField();
        inputField.setPromptText("Message");
        inputField.setPrefHeight(28);
        inputField.setStyle(
                "-fx-background-radius: 8; -fx-border-radius: 8; -fx-border-color: #bbb; -fx-padding: 6 10; -fx-font-size: 13px;");

        Button sendBtn = new Button("Send");
        sendBtn.setStyle(
                "-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-size: 13px; -fx-background-radius: 8; -fx-padding: 6 14;");
        Button closeBtn = new Button("X");
        closeBtn.setStyle(
                "-fx-background-color: transparent; -fx-text-fill: #c0392b; -fx-font-size: 16px; -fx-font-weight: bold;");
        closeBtn.setOnAction(e -> chatBox.setVisible(false));

        HBox titleBar = new HBox(title, new Region(), closeBtn);
        HBox.setHgrow(titleBar.getChildren().get(1), Priority.ALWAYS);
        titleBar.setAlignment(Pos.CENTER_LEFT);

        TextArea historyArea = new TextArea();
        historyArea.setEditable(false);
        historyArea.setPrefHeight(100);
        historyArea.setStyle(
                "-fx-background-color: #f9f9f9; -fx-background-radius: 8; -fx-border-radius: 8; -fx-border-color: #ddd; -fx-padding: 6; -fx-font-weight: bold;");
        historyArea.setWrapText(true);

        sendBtn.setOnAction(ev -> {
            String msg = inputField.getText();
            if (!msg.isEmpty()) {
                historyArea.appendText("You: " + msg + "\n");
                inputField.clear();
                new Timer().schedule(new TimerTask() {
                    @Override
                    public void run() {
                        Platform.runLater(
                                () -> historyArea.appendText("Dr. " + doc.name + ": Thank you for your message.\n"));
                    }
                }, 1000);
            }
        });

        chatBox.setOnMousePressed(event -> chatBox.setUserData(
                new double[] { event.getSceneX(), event.getSceneY(), chatBox.getLayoutX(), chatBox.getLayoutY() }));
        chatBox.setOnMouseDragged(event -> {
            double[] data = (double[]) chatBox.getUserData();
            chatBox.setLayoutX(data[2] + (event.getSceneX() - data[0]));
            chatBox.setLayoutY(data[3] + (event.getSceneY() - data[1]));
        });

        chatBox.setOpacity(0);
        chatBox.setTranslateY(-20);

        FadeTransition fadeIn = new FadeTransition(Duration.millis(300), chatBox);
        fadeIn.setFromValue(0);
        fadeIn.setToValue(1);
        fadeIn.play();

        TranslateTransition slide = new TranslateTransition(Duration.millis(300), chatBox);
        slide.setFromY(-20);
        slide.setToY(0);
        slide.play();

        chatBox.getChildren().addAll(titleBar, historyArea, inputField, sendBtn);
    }

    static class Doctor {
        String name, degree, languages, location, imagePath, status;

        Doctor(String name, String degree, String languages, String location, String imagePath, String status) {
            this.name = name;
            this.degree = degree;
            this.languages = languages;
            this.location = location;
            this.imagePath = imagePath;
            this.status = status;
        }
    }

    private List<DoctorModal> getUpcomingDoctors() {

        return new FirebaseDoctor().getUpcomingDoctors();
        // return Arrays.asList(
        // new Doctor("Aarav Deshmukh", "MBBS - Physician", "English, Hindi", "Pune,
        // MH", "doc1.jpg", "Available"),
        // new Doctor("Priya Sharma", "MD - Dermatologist", "English, Marathi", "Mumbai,
        // MH", "doc2.jpg", "Available"),
        // new Doctor("Karan Mehta", "MBBS, MS - Cardiologist", "English, Gujarati",
        // "Ahmedabad, GJ", "doc3.jpg", "Available")
        // );
    }

    private List<DoctorModal> getCompletedDoctors() {
        return Arrays.asList(
                new DoctorModal("9089765432", "k@gmail.com", "k@1234", "Mrunal Patil", "Medicine", "2", "Male",
                        "MBBS, MD (Cardiology)", "Heart & Vascular Specialist",
                        "Assets\\FamilyDoctorImages\\Doctor1.png", "", ""),
                new DoctorModal("9867896579",
                        "nehapatil@gmail.com",
                        "Neha@123",
                        "Dr.Neha Patil",
                        "Cardiology",
                        "8 years",
                        "Female",
                        "MBBS,MD (Cardiology)", "heart & vascular Diseases", "/Assets/DoctorDashboard/patient3.png", "",
                        ""),
                new DoctorModal("9658965892",
                        "meeranair12@gmail.com",
                        "meera@123",
                        "Dr. Meera Nair",
                        "Gynecology",
                        "5 years",
                        "Female",
                        "MBBs MS(Gynecology)", "womens health and pregnancy",
                        "/Assets/FamilyDoctorImages/Doctor14.png", "", ""),
                new DoctorModal("8986547123",
                        "rohandesai@gmail.com",
                        "Rohan@123",
                        "Dr.Rohan Desai ",
                        "Pediatrics",
                        "2 years",
                        "Male",
                        "MBBS MD (Pediatrics)", "Child Health", "/Assets/FamilyDoctorImages/Doctor12.png", "", ""),
                new DoctorModal("7289698748",
                        "amanverma@gmail.com",
                        "aman@123",
                        "Dr.Aman Verma",
                        "Dermatology",
                        "4 years",
                        "Male",
                        "MBBS MD (Dermatology)", "Skin and hair treatment", "/Assets/FamilyDoctorImages/Doctor4.png",
                        "", "")

        );
    }

    private List<DoctorModal> getCancelledDoctors() {
        return Arrays.asList(
                new DoctorModal("9867897777",
                        "priyajoshi123@gmail.com",
                        "Priya@123",
                        "Dr.Priya Joshi",
                        "Neurology",
                        "3 years",
                        "Female",
                        "MBBS MD (Neurology)", "brain and Nerve Disorders", "/Assets/FamilyDoctorImages/Doctor11.png",
                        "", ""),
                new DoctorModal("7812965892",
                        "saurabhkulkarni12@gmail.com",
                        "Saurabh@123",
                        "Dr. Saurabh Kulkarni",
                        "Pulmonology",
                        "1 years",
                        "Male",
                        "MBBS MD (Pulmonology)", "Respiratory & Lung Diseases",
                        "/Assets/FamilyDoctorImages/Doctor4.png", "", ""),
                new DoctorModal("8965471111",
                        "ananyarathore@gmail.com",
                        "Ananya@123",
                        "Dr.Ananya Rathore ",
                        "Gynecology",
                        "8 years",
                        "Female",
                        "MBBS,MS (Gynecology)", "Womens Health and Pregnancy",
                        "/Assets/FamilyDoctorImages/Doctor10.png", "", "")
        // new Doctor("Aditya Rao", "MBBS - ENT Specialist", "English, Telugu",
        // "Hyderabad, TG", "doc7.jpg",
        // "Available"),
        // new Doctor("Sneha Kulkarni", "MD - Psychiatrist", "English, Kannada",
        // "Bangalore, KA", "doc8.jpg",
        // "Available"),
        // new Doctor("Ramesh Thakur", "MBBS - General Physician", "English, Hindi",
        // "Lucknow, UP", "doc9.jpg",
        // "Available")
        );
    }
}
