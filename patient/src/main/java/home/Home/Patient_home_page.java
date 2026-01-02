
package home.Home;

import home.modal.Ambulance.ModalAmbulanceProfilePage;
import home.modal.Pharmacy.PharmacyRegistrationModal;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.util.Duration;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Tooltip;

public class Patient_home_page {

    // static BorderPane Staticborderpane = null;
    private VBox root;
    BorderPane borderPane; // for dynamic scene switching
    String userEmail;

    // public Parent Patient_home_page() {
    // return createScene(borderPane);
    // }

    public VBox createScene(BorderPane borderPane, String userEmail) {

        this.userEmail = userEmail;
        this.borderPane = borderPane;
        // Staticborderpane = borderPane;
        // ===== Hero Section =====
        Label slogan = new Label("Your Health, Our Priority!");
        slogan.setStyle(
                "-fx-font-size: 52px; -fx-text-fill: white; -fx-font-family: 'Poppins'; -fx-font-weight: bold;");

        Label subtitle1 = new Label(" \uD83D\uDC89 Comprehensive Health Checkups");
        subtitle1.setStyle(
                "-fx-font-size: 20px; -fx-text-fill: #2D2A32; -fx-font-family: 'Poppins'; -fx-font-weight: bold;");

        Label subtitle2 = new Label("\uD83C\uDFE5 Personalized Care for Every Patient");
        subtitle2.setStyle("-fx-font-size: 20px; -fx-font-family: 'Poppins';");
        subtitle2.setTextFill(new LinearGradient(0, 0, 1, 0, true, CycleMethod.NO_CYCLE,
                new Stop[] { new Stop(0, Color.web("#FF512F")), new Stop(1, Color.web("#DD2476")) }));

        HBox subtitleBox = new HBox(20, subtitle1, subtitle2);
        subtitleBox.setAlignment(Pos.CENTER_LEFT);

        Button bookBtn = new Button("Start Your Health Journey ➜");
        bookBtn.setStyle(
                "-fx-background-color: transparent;" +
                        "-fx-text-fill: #212121;" +
                        "-fx-font-size: 16px;" +
                        "-fx-font-weight: 600;" +
                        "-fx-font-family: 'Poppins';" +
                        "-fx-padding: 10 20 10 20;" +
                        "-fx-background-radius: 30;" +
                        "-fx-border-color: black;" +
                        "-fx-border-radius: 30;");

        bookBtn.setOnAction(e -> {

            RegisterPatient page = new RegisterPatient();
            ScrollPane sc = new ScrollPane(page.getView(borderPane, userEmail));
            sc.setFitToHeight(true);
            sc.setFitToWidth(true);
            sc.setStyle("-fx-background-color: transparent;");

            borderPane.setCenter(sc);

        });

        VBox heroText = new VBox(20, slogan, subtitleBox, bookBtn);
        heroText.setAlignment(Pos.CENTER_LEFT);
        heroText.setPadding(new Insets(30, 0, 30, 30));

        ImageView doctorImage = new ImageView(new Image("/Assets/Images/BannerImage.png"));
        doctorImage.setFitHeight(320);
        doctorImage.setPreserveRatio(true);
        doctorImage.setTranslateY(0);

        Pane imageContainer = new Pane(doctorImage);

        HBox heroContent = new HBox(40, heroText, imageContainer);
        heroContent.setAlignment(Pos.CENTER_LEFT);

        LinearGradient gradient = new LinearGradient(0, 0, 1, 0, true, CycleMethod.NO_CYCLE,
                new Stop[] { new Stop(0, Color.web("#FFB6C1")), new Stop(1, Color.web("#ADD8E6")) });

        StackPane heroSection = new StackPane();
        heroSection.setBackground(new Background(new BackgroundFill(gradient,
                new CornerRadii(40, 40, 40, 40, false), Insets.EMPTY)));
        heroSection.setPrefHeight(350);
        heroSection.getChildren().add(heroContent);
        heroSection.setPadding(new Insets(30, 80, 30, 80));

        // ===== Cards Section =====
        HBox cards = new HBox(30);
        cards.setAlignment(Pos.CENTER);
        cards.setPadding(new Insets(50, 60, 20, 60));
        cards.getChildren().addAll(
                createCard("\uD83D\uDC68‍⚕", "Doctor", "Consult verified doctors", "#FFE15A", "Visit Doctor"),
                createCard("\uD83C\uDFE5", "Hospital", "Book beds or OPD visit", "#B8E7DC", "Go to Hospital"),
                createCard("\uD83D\uDC8A", "Pharmacy", "Order medicines online", "#FAD3E7", "Order Now"),
                createCard("\uD83D\uDE91", "Ambulance", "Emergency pickup service", "#C9E6FF", "Request Ambulance"));

        root = new VBox(30, heroSection, cards);
        VBox.setMargin(heroSection, new Insets(30, 50, 0, 50));
        root.setBackground(new Background(new BackgroundFill(Color.web("#f0f0f0"), CornerRadii.EMPTY, Insets.EMPTY)));

        root.setPrefHeight(900);
        return root;

    }

    private VBox createCard(String emoji, String title, String subtitle, String bgColorHex, String buttonText) {
        Label icon = new Label(emoji);
        icon.setStyle("-fx-font-size: 40px;");

        Label titleLbl = new Label(title);
        titleLbl.setStyle(
                "-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #333333; -fx-font-family: 'Poppins';");

        Label subtitleLbl = new Label(subtitle);
        subtitleLbl.setStyle("-fx-font-size: 14px; -fx-text-fill: #444444; -fx-font-family: 'Poppins';");

        Button actionBtn = new Button(buttonText);
        actionBtn.setStyle(
                "-fx-background-color: transparent;" +
                        "-fx-border-color: black;" +
                        "-fx-text-fill: #212121;" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-family: 'Poppins';" +
                        "-fx-border-radius: 20;" +
                        "-fx-background-radius: 20;" +
                        "-fx-padding: 6 16 6 16;");

        DropShadow whiteGlow = new DropShadow();
        whiteGlow.setColor(Color.BLANCHEDALMOND);
        whiteGlow.setRadius(15);

        actionBtn.setOnMouseEntered(e -> {
            actionBtn.setEffect(whiteGlow);
            actionBtn.setStyle(
                    "-fx-background-color: transparent;" +
                            "-fx-border-color: white;" +
                            "-fx-text-fill: white;" +
                            "-fx-font-weight: bold;" +
                            "-fx-font-family: 'Poppins';" +
                            "-fx-border-radius: 20;" +
                            "-fx-background-radius: 20;" +
                            "-fx-padding: 6 16 6 16;");
        });

        actionBtn.setOnMouseExited(e -> {
            actionBtn.setEffect(null);
            actionBtn.setStyle(
                    "-fx-background-color: transparent;" +
                            "-fx-border-color: black;" +
                            "-fx-text-fill: #212121;" +
                            "-fx-font-weight: bold;" +
                            "-fx-font-family: 'Poppins';" +
                            "-fx-border-radius: 20;" +
                            "-fx-background-radius: 20;" +
                            "-fx-padding: 6 16 6 16;");
        });

        // 🚑 ACTIONS for each button
        switch (title) {
            case "Doctor":
                actionBtn.setOnAction(e -> {
                    System.out.println("Navigating to Doctor Page...");

                    DoctorCategoriesView categories = new DoctorCategoriesView();
                    ScrollPane scrollPane = new ScrollPane(categories.getView(borderPane,userEmail));
                    scrollPane.setFitToHeight(true);
                    scrollPane.setFitToWidth(true);
                    scrollPane.setStyle("-fx-background-color: transparent;");

                    borderPane.setCenter(scrollPane);
                });
                break;
            case "Hospital":
                actionBtn.setOnAction(e -> {
                    System.out.println("Navigating to Hospital Page...");
                    HospitalCategoriesView categories = new HospitalCategoriesView();
                    ScrollPane scrollPane = new ScrollPane(categories.getView(borderPane));
                    scrollPane.setFitToHeight(true);
                    scrollPane.setFitToWidth(true);
                    scrollPane.setStyle("-fx-background-color: transparent;");

                    borderPane.setCenter(scrollPane);
                });

                break;
            case "Pharmacy":
                actionBtn.setOnAction(e -> {
                    Stage popupStage = new Stage();
                    popupStage.initModality(Modality.APPLICATION_MODAL);
                    popupStage.setTitle("Nearby Pharmacies");
                    ScrollPane pharmacyScrollpane = (ScrollPane) getView(borderPane);
                    borderPane.setCenter(pharmacyScrollpane);
                    Scene scene = new Scene(borderPane, 1100, 650); // adjust width/height as needed
                    popupStage.setScene(scene);
                    popupStage.show();

                });
                break;

            case "Ambulance":
                actionBtn.setOnAction(e -> {
                    VBox ambulanceView = (VBox) createAmbulanceView(() -> {
                        // Replace with home content on back
                        borderPane.setCenter(new Patient_home_page().getView(borderPane));
                    }, borderPane);
                    borderPane.setCenter(ambulanceView);
                });
                break;

        }

        VBox vbox = new VBox(10, icon, titleLbl, subtitleLbl, actionBtn);
        vbox.setAlignment(Pos.TOP_LEFT);
        vbox.setPadding(new Insets(20));
        vbox.setPrefSize(220, 200);
        vbox.setBackground(
                new Background(new BackgroundFill(Color.web(bgColorHex), new CornerRadii(20), Insets.EMPTY)));
        vbox.setEffect(new DropShadow(8, Color.gray(0.4)));

        return vbox;
    }

    // 🔙 When "Back" is pressed from Ambulance screen
    public void handleBackAmbulance() {
        root.getChildren().clear();
        VBox freshHome = createScene(borderPane, userEmail); // recreate homepage layout
        root.getChildren().addAll(freshHome.getChildren()); // re-add content
    }

    public Parent createAmbulanceView(Runnable back, BorderPane borderPane) {
        VBox mainLayout = new VBox(20);
        mainLayout.setPadding(new Insets(20));
        mainLayout.setStyle("-fx-background-color: #f8f8f8;");

        Button backBtn = new Button("← Back");
        backBtn.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        backBtn.setStyle(
                "-fx-background-color: #2196F3; -fx-text-fill: white; -fx-background-radius: 3; -fx-border-radius: 3;");
        backBtn.setOnAction(e -> {

            Patient_home_page page = new Patient_home_page();
            ScrollPane sc = new ScrollPane(page.createScene(borderPane, userEmail));
            sc.setFitToHeight(true);
            sc.setFitToWidth(true);
            sc.setStyle("-fx-background-color: transparent;");
            borderPane.setCenter(sc);
        });

        GridPane grid = new GridPane();
        grid.setHgap(80);
        grid.setVgap(40);
        grid.setPadding(new Insets(20));
        grid.setAlignment(Pos.TOP_CENTER);
        grid.setMaxWidth(Double.MAX_VALUE);
        ModalAmbulanceProfilePage ma = new ModalAmbulanceProfilePage();
        // Unique dummy data for 12 ambulances
        String[][] ambulanceDetails = {
                // { ma.getName(), ma.getContact(), ma.getHospitalName(), ma.getLocation(),
                // ma.getVahicalNumber() },
                { " Poojan Shah", "9823456789", "Lifeline Hospital", "Baner, Pune - 411045", "MH42 012" },
                { " Rakesh Mehta", "9765432109", "Ruby Hall Clinic", "Sassoon Road, Pune - 411001", "MH42 013" },
                { " Anuj Deshmukh", "9922334455", "Medico Hospital", "Kothrud, Pune - 411038", "MH42 014" },
                { "Dr. Manish Kulkarni", "9845098765", "Pulse Multispeciality", "Viman Nagar - 411014", "MH42 015" },
                { "Dr. Priya Naik", "9998887776", "Aditya Birla Hospital", "Chinchwad, Pune - 411033", "MH42 016" },
                { "Dr. Rohit Salunke", "9812345678", "Deenanath Mangeshkar", "Erandwane, Pune - 411004", "MH42 017" },
                { "Dr. Meenal Joshi", "9760001234", "Jehangir Hospital", "Station Road, Pune - 411001", "MH42 018" },
                { "Dr. Swapnil Patil", "9833445566", "Sahyadri Hospital", "Karve Road, Pune - 411052", "MH42 019" },
                { "Dr. Neha Bhise", "9876012345", "Noble Hospital", "Hadapsar, Pune - 411028", "MH42 020" },
                { "Dr. Vishal Jadhav", "9822110099", "AIMS Hospital", "Aundh, Pune - 411007", "MH42 021" },
                { "Dr. Snehal More", "9988776655", "Columbia Asia", "Kharadi, Pune - 411014", "MH42 022" }
        };

        int cols = 3;
        for (int i = 0; i < ambulanceDetails.length; i++) {
            boolean isAvailable = (i % 2 == 0);
            String[] detail = ambulanceDetails[i];

            VBox card = new VBox();
            card.setPrefWidth(360);
            card.setStyle(
                    "-fx-background-color: white; -fx-background-radius: 20; -fx-border-radius: 20; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 10, 0.2, 0, 4);");

            Circle glowDot = new Circle(8);
            DropShadow glowEffect = new DropShadow();
            glowEffect.setRadius(12);
            Tooltip tooltip;

            if (isAvailable) {
                glowDot.setFill(Color.LIMEGREEN);
                glowEffect.setColor(Color.LIMEGREEN);
                tooltip = new Tooltip("Available");
            } else {
                glowDot.setFill(Color.RED);
                glowEffect.setColor(Color.RED);
                tooltip = new Tooltip("Busy");
            }

            tooltip.setShowDelay(Duration.millis(100));
            tooltip.setHideDelay(Duration.millis(200));
            tooltip.setShowDuration(Duration.seconds(5));
            glowDot.setEffect(glowEffect);
            Tooltip.install(glowDot, tooltip);

            StackPane glowWrapper = new StackPane(glowDot);
            glowWrapper.setAlignment(Pos.TOP_RIGHT);
            glowWrapper.setPadding(new Insets(8));

            StackPane topSection = new StackPane();
            topSection.setPrefHeight(100);
            topSection.setBackground(new Background(new BackgroundFill(
                    new LinearGradient(0, 0, 1, 1, true, CycleMethod.NO_CYCLE,
                            new Stop(0, Color.web("#B3E5FC")),
                            new Stop(1, Color.web("#2196F3"))),
                    new CornerRadii(20, 20, 0, 0, false), Insets.EMPTY)));

            Circle circle = new Circle(45, Color.WHITE);
            circle.setStroke(Color.LIGHTGRAY);
            circle.setStrokeWidth(1);
            Text emoji = new Text("🚑");
            emoji.setFont(Font.font(55));
            StackPane emojiCircle = new StackPane(circle, emoji);
            emojiCircle.setAlignment(Pos.CENTER);
            StackPane emojiStack = new StackPane(emojiCircle);
            emojiStack.setTranslateY(35);
            StackPane imageStack = new StackPane(topSection, emojiStack);
            imageStack.setAlignment(Pos.BOTTOM_CENTER);

            VBox descBox = new VBox(10);
            descBox.setPadding(new Insets(50, 20, 0, 25));
            descBox.setAlignment(Pos.TOP_LEFT);

            // Helper function for label-value
            java.util.function.BiFunction<String, String, HBox> createDetail = (labelText, valueText) -> {
                Text label = new Text(labelText);
                label.setFont(Font.font("Arial", FontWeight.BOLD, 13));
                Text value = new Text(valueText);
                value.setFont(Font.font("Arial", 13));
                HBox row = new HBox(5, label, value);
                row.setAlignment(Pos.CENTER_LEFT);
                return row;
            };

            descBox.getChildren().addAll(
                    createDetail.apply("Owner Name:", detail[0]),
                    createDetail.apply("Contact No:", "+91 " + detail[1]),
                    createDetail.apply("Hospital:", detail[2]),
                    createDetail.apply("Address:", "\uD83D\uDCCD " + detail[3]),
                    createDetail.apply("Ambulance_no:", detail[4]));

            Button btn = new Button("Book");
            btn.setPrefWidth(120);
            btn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-weight: bold;");
            VBox bookBox = new VBox(btn);
            bookBox.setAlignment(Pos.CENTER);
            VBox.setMargin(bookBox, new Insets(20, 0, 0, 0));

            VBox emergencyBox = new VBox();
            emergencyBox.setAlignment(Pos.CENTER);
            emergencyBox.setPadding(new Insets(12));
            emergencyBox.setMaxWidth(Double.MAX_VALUE);
            emergencyBox.setBackground(new Background(new BackgroundFill(
                    new LinearGradient(0, 0, 1, 1, true,
                            CycleMethod.NO_CYCLE,
                            new Stop(0, Color.web("#FF8A80")),
                            new Stop(1, Color.web("#D32F2F"))),
                    new CornerRadii(10), Insets.EMPTY)));

            Text emergencyTitle = new Text("📞 Emergency Contact");
            emergencyTitle.setFill(Color.WHITE);
            emergencyTitle.setFont(Font.font("Arial", FontWeight.BOLD, 12));
            Text contactNumber = new Text(detail[1]);
            contactNumber.setFill(Color.WHITE);
            contactNumber.setFont(Font.font("Arial", FontWeight.BOLD, 20));
            emergencyBox.getChildren().addAll(emergencyTitle, contactNumber);
            VBox.setMargin(emergencyBox, new Insets(20, 20, 20, 20));

            card.getChildren().addAll(imageStack, descBox, bookBox, emergencyBox);
            card.setAlignment(Pos.TOP_CENTER);
            StackPane cardWrapper = new StackPane(card, glowWrapper);
            StackPane.setAlignment(glowWrapper, Pos.TOP_RIGHT);

            grid.add(cardWrapper, i % cols, i / cols);
        }

        ScrollPane scrollPane = new ScrollPane(grid);
        scrollPane.setFitToWidth(true);
        scrollPane.setFitToHeight(true);
        scrollPane.setPadding(new Insets(10));
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.ALWAYS);
        scrollPane.setStyle("-fx-background-color: transparent;");

        mainLayout.getChildren().addAll(backBtn, scrollPane);
        return mainLayout;
    }

    // Pharmacy method
    public Parent getView(BorderPane borderPane) {

        this.borderPane = borderPane;

        Button button = new Button("Back");
        button.setOnAction(e -> {
            System.out.println(borderPane);
            borderPane.setCenter(createScene(borderPane, userEmail));
        });
        HBox h1 = new HBox(button);
        PharmacyRegistrationModal md = new PharmacyRegistrationModal();

        String[][] PHARMACY_DATA = new String[][] {
                // { md.getPharmacyName(), md.getName(), "9 AM - 9 PM", md.getContact(), "Baner"
                // },
                { "GreenPharma", "Neha More", "9 AM - 9 PM", "9876543210", "Aundh" },
                { "Apollo", "Reema Shah", "10 AM - 8 PM", "9823458899", "ShivajiNagar" },
                { "CareWell", "Dhiraj Jagtap", "8 AM - 9 PM", "9998887776", "FC Road" },
                { "LifeAid", "Kiran Patil", "9 AM - 10 PM", "9876543211", "Wakad" },
                { "HealthPlus", "Pooja Shah", "10 AM - 8 PM", "9823458877", "Karve Nagar" },
                { "CityMed", "Sanjay Mehta", "8 AM - 8 PM", "9866554321", "Kothrud" },
                { "SmartPharm", "Deepak Rawat", "10 AM - 9 PM", "9922113344", "Deccan" },
                { "QuickMeds", "Rani Joshi", "9 AM - 9 PM", "9812345678", "Pimpri" },
                { "PharmaCare", "Anil Rane", "8 AM - 8 PM", "9844556677", "Nigdi" },
                { "SunLife", "Meena Kale", "9 AM - 9 PM", "9898989898", "Hinjewadi" },
                { "MediPoint", "Ajay K", "10 AM - 10 PM", "9765432100", "Pashan" },
                { "Wellness", "Sneha", "8 AM - 9 PM", "9845678910", "Koregaon Park" },
                { "EasyMeds", "Vinay Pawar", "9 AM - 8 PM", "9823423456", "Viman Nagar" },
                { "GoMeds", "Shweta R", "10 AM - 9 PM", "9765656565", "Magarpatta" },
                { "TrustMed", "Raj J", "9 AM - 9 PM", "9887766554", "Hadapsar" },
                { "GoodHealth", "Manoj P", "8 AM - 10 PM", "9834567890", "Camp" },
                { "PharmaGo", "Rupa K", "9 AM - 9 PM", "9900112233", "Warje" },
                { "MediQuick", "Ravi Shah", "10 AM - 9 PM", "9800980098", "Bavdhan" },
                { "CurePlus", "Aarti", "9 AM - 10 PM", "9123456789", "Sinhagad Rd" }
        };

        VBox mainVBox = new VBox(30, h1);
        mainVBox.setPadding(new Insets(30));
        mainVBox.setStyle("-fx-background-color: #F8FAFB;");

        for (int i = 0; i < PHARMACY_DATA.length; i += 2) {
            HBox row = new HBox(45);
            row.setAlignment(Pos.CENTER);
            row.getChildren().add(createCard(PHARMACY_DATA[i]));
            if (i + 1 < PHARMACY_DATA.length) {
                row.getChildren().add(createCard(PHARMACY_DATA[i + 1]));
            }
            mainVBox.getChildren().add(row);
        }

        ScrollPane scrollPane = new ScrollPane(mainVBox);
        scrollPane.setFitToWidth(true);
        scrollPane.setPannable(true);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setStyle("-fx-background: white;");

        return scrollPane;
    }

    private static HBox createCard(String[] data) {
        HBox card = new HBox(50);
        card.setAlignment(Pos.TOP_LEFT);
        card.setPadding(new Insets(25));
        card.setPrefWidth(540);
        card.setStyle("-fx-background-color: white;" +
                "-fx-background-radius: 16;" +
                "-fx-border-radius: 16;" +
                "-fx-border-color: #DCE3FA;" +
                "-fx-border-width: 1.2;");

        DropShadow normalShadow = new DropShadow(12, 0, 4, Color.rgb(0, 0, 0, 0.1));
        DropShadow hoverShadow = new DropShadow(20, 0, 8, Color.rgb(90, 124, 245, 0.3));
        card.setEffect(normalShadow);

        card.setOnMouseEntered(e -> {
            card.setScaleX(1.02);
            card.setScaleY(1.02);
            card.setEffect(hoverShadow);
        });

        card.setOnMouseExited(e -> {
            card.setScaleX(1.0);
            card.setScaleY(1.0);
            card.setEffect(normalShadow);
        });

        // Template for adding an image using a URL string
        String imageUrl = "/Assets/Images/pharmacy.png";
        ImageView icon = new ImageView(new Image(imageUrl));
        icon.setFitWidth(110);
        icon.setFitHeight(110);
        Rectangle clip = new Rectangle(130, 130);
        clip.setArcWidth(16);
        clip.setArcHeight(16);
        icon.setClip(clip);

        Rectangle border = new Rectangle(130, 130);
        border.setFill(Color.TRANSPARENT);
        border.setStroke(Color.web("#5A7CF5"));
        border.setStrokeWidth(2);
        border.setArcWidth(16);
        border.setArcHeight(16);

        StackPane imageStack = new StackPane(border, icon);
        imageStack.setPrefSize(130, 130);

        VBox info = new VBox(8);
        info.setPadding(new Insets(10, 0, 0, 10));
        info.setAlignment(Pos.TOP_LEFT);

        ImageView nameIcon = new ImageView(new Image("/Assets/Images/ambulanceViewimage.jpg"));
        nameIcon.setFitWidth(30);
        nameIcon.setFitHeight(30);

        Label nameLbl = new Label(data[0]);
        nameLbl.setFont(Font.font("Segoe UI Semibold", FontWeight.BOLD, 30));
        nameLbl.setStyle("-fx-text-fill: #5A7CF5;");
        nameLbl.setPrefWidth(350);

        HBox nameBox = new HBox(10, nameIcon, nameLbl);
        nameBox.setAlignment(Pos.CENTER_LEFT);

        Label pharmacistLbl = new Label("👨‍⚕ Pharmacist: " + data[1]);
        Label timeLbl = new Label("⏰ Open Hours: " + data[2]);
        Label contactLbl = new Label("📞 Contact: " + data[3]);
        Label addressLbl = new Label("📍 Address: " + data[4]);

        for (Label lbl : new Label[] { pharmacistLbl, timeLbl, contactLbl, addressLbl }) {
            lbl.setStyle("-fx-font-size: 14px; -fx-text-fill: #333; -fx-font-weight: bold;");
        }

        HBox buttons = new HBox(10);
        buttons.setAlignment(Pos.CENTER_LEFT);

        Label chatBtn = new Label("💬 Chat");
        chatBtn.setPadding(new Insets(6, 16, 6, 16));
        chatBtn.setStyle(
                "-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-background-radius: 8; -fx-font-weight: bold;");

        Label dirBtn = new Label("🧭 Direction");
        dirBtn.setPadding(new Insets(6, 16, 6, 16));
        dirBtn.setStyle(
                "-fx-background-color: #2196F3; -fx-text-fill: white; -fx-background-radius: 8; -fx-font-weight: bold;");

        buttons.getChildren().addAll(chatBtn, dirBtn);

        info.getChildren().addAll(nameBox, pharmacistLbl, timeLbl, contactLbl, addressLbl, buttons);
        card.getChildren().addAll(imageStack, info);
        card.setOnMouseClicked(e -> {
            // showPharmacyDetailsScene(data);
        });

        return card;
    }
}
