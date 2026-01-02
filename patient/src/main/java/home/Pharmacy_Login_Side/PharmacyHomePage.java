
// package home.Pharmacy_Login_Side;

// import java.time.LocalDate;
// import java.util.Map;

// import home.dao.FirebaseAmbulance;
// import home.dao.FirebasePharmacy;
// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.Parent;
// import javafx.scene.Scene;
// import javafx.scene.control.*;
// import javafx.scene.effect.DropShadow;
// import javafx.scene.image.ImageView;
// import javafx.scene.layout.*;
// import javafx.scene.paint.Color;
// import javafx.scene.shape.Circle;
// import javafx.scene.text.Font;
// import javafx.scene.text.FontWeight;

// import javafx.stage.Stage;

// public class PharmacyHomePage {

//     Stage myStage;
//     Scene myScene, LoginPageScene;
//     String UserType, userEmail;

//     public void setpharmacyHomePageScene(Scene myScene, Scene LoginPageScene) {
//         this.myScene = myScene;
//         this.LoginPageScene = LoginPageScene;
//     }

//     public void setpharmacyHomePageStage(Stage myStage, String UserType, String userEmail) {
//         this.myStage = myStage;
//         this.UserType = UserType;
//         this.userEmail = userEmail;
//     }

//     private boolean isCollapsed = false;
//     private VBox sidebar;
//     private VBox sideBarButtons;
//     private Label appName;
//     private VBox userInfo;
//     private HBox sidebarTop;
//     private HBox profilePicBox;
//     private ImageView profilePic;

//     private Label currentPathLabel;
//     private PrescriptionPage prescriptionPage;

//     private BorderPane borderPane;

//     public Parent pharmacy_getView(Runnable back) {
//         borderPane = new BorderPane();
//         // === Sidebar Setup ===
//         sidebar = new VBox();
//         sidebar.setPrefWidth(260);
//         /*
//          * sidebar.setStyle(
//          * "-fx-background-color: white; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 8, 0.5, 0, 2);"
//          * );
//          */

//         sidebar.setStyle("-fx-background-color: white;");

//         // Apply a blue drop shadow to the right
//         DropShadow rightShadow = new DropShadow();
//         rightShadow.setColor(Color.web("#2F80ED")); // Blue color (adjust if needed)
//         rightShadow.setOffsetX(0.5); // Horizontal shadow to the right
//         rightShadow.setOffsetY(0); // No vertical offset
//         rightShadow.setRadius(3); // Blur radius
//         rightShadow.setSpread(0.1); // Optional spread to enhance intensity

//         sidebar.setEffect(rightShadow);

//         // === Top Bar in Sidebar ===
//         sidebarTop = new HBox(10);
//         sidebarTop.setAlignment(Pos.CENTER_LEFT);
//         sidebarTop.setPadding(new Insets(15, 20, 15, 20));

//         ImageView applogo = new ImageView("Assets/Images/CareNexus.png");
//         applogo.setFitWidth(40);
//         applogo.setFitHeight(40);
//         applogo.setPreserveRatio(true);
//         applogo.setClip(new Circle(20, 20, 20));

//         appName = new Label("CareNexus");
//         appName.setFont(Font.font("Arial", FontWeight.BOLD, 18));

//         Button menuButton = new Button("☰");
//         menuButton.setStyle("-fx-background-color: transparent; -fx-font-size: 18;");
//         menuButton.setOnAction(e -> toggleSidebar());

//         sidebarTop.getChildren().addAll(applogo, appName, menuButton);
//         sidebar.getChildren().add(sidebarTop);
//         sidebar.getChildren().add(createDivider());

//         // === Profile Section ===
//         profilePic = new ImageView("Assets/Images/patient2.png");
//         profilePic.setFitWidth(100);
//         profilePic.setFitHeight(100);
//         profilePic.setPreserveRatio(true);
//         profilePic.setClip(new Circle(50, 50, 50));

//         profilePicBox = new HBox(profilePic);
//         profilePicBox.setAlignment(Pos.CENTER);
//         profilePicBox.setPadding(new Insets(20, 0, 10, 0));

//         Label userName = new Label("Hello from Prince!");
//         userName.setFont(Font.font("Arial", FontWeight.BOLD, 14));
//         Label userLocation = new Label("Pune, Maharashtra");
//         userLocation.setFont(Font.font("Arial", FontWeight.NORMAL, 12));
//         userLocation.setStyle("-fx-text-fill: #777777;");

//         userInfo = new VBox(2, userName, userLocation);
//         userInfo.setAlignment(Pos.CENTER);
//         userInfo.setPadding(new Insets(0, 0, 20, 0));

//         sidebar.getChildren().addAll(profilePicBox, userInfo, createDivider());

//         // === Sidebar Buttons ===
//         sideBarButtons = new VBox(10);
//         sideBarButtons.setPadding(new Insets(20, 10, 20, 10));
//         addSidebarButtons();
//         sidebar.getChildren().add(sideBarButtons);

//         // === Main Content Area ===
//         VBox mainArea = new VBox();
//         mainArea.setStyle("-fx-background-color: #F9FAFD");

//         HBox lowerNav = whiteHeader();
//         HBox upperNav = blueHeader();

//         mainArea.getChildren().addAll(upperNav, lowerNav);
//         borderPane = new BorderPane();
//         VBox vb = new VBox(borderPane); // vb wraps the borderPane
//         VBox wrapBoth = new VBox(mainArea, vb);
//         wrapBoth.setMaxWidth(1300);
//         HBox root = new HBox(1, sidebar, wrapBoth);
//         HBox.setHgrow(wrapBoth, Priority.ALWAYS);

//         StackPane stackPane = new StackPane();
//         stackPane.getChildren().add(root);

//         // === Floating Button Group (Fixed with PickOnBounds) ===
//         VBox floatingButtonBox = new VBox(12);
//         floatingButtonBox.setPickOnBounds(false); // Let clicks pass through empty space
//         floatingButtonBox.setAlignment(Pos.BOTTOM_RIGHT);
//         floatingButtonBox.setPadding(new Insets(0, 25, 25, 0));

//         Button subButton2 = new Button("📤");
//         subButton2.setStyle(
//                 "-fx-background-radius: 50%; -fx-background-color: #FF9800; -fx-text-fill: white; -fx-font-size: 20px; -fx-min-width: 55px; -fx-min-height: 55px; -fx-max-width: 55px; -fx-max-height: 55px;");
//         subButton2.setVisible(false);
//         subButton2.setOnAction(e -> System.out.println("📤 Upload Clicked"));

//         Button subButton1 = new Button("📥");
//         subButton1.setStyle(
//                 "-fx-background-radius: 50%; -fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-size: 20px; -fx-min-width: 55px; -fx-min-height: 55px; -fx-max-width: 55px; -fx-max-height: 55px;");
//         subButton1.setVisible(false);
//         subButton1.setOnAction(e -> System.out.println("📥 Download Clicked"));

//         Button floatingButton = new Button();
//         Label plusIcon = new Label("+");
//         plusIcon.setStyle("-fx-font-size: 32px;-fx-text-fill: white;");
//         floatingButton.setGraphic(plusIcon);
//         floatingButton.setStyle(
//                 "-fx-background-radius: 50%; -fx-background-color: #2F80ED; -fx-min-width: 56px; -fx-min-height: 56px; -fx-max-width: 56px; -fx-max-height: 56px;");

//         floatingButton.setOnAction(e -> {
//             boolean show = !subButton1.isVisible();
//             subButton1.setVisible(show);
//             subButton2.setVisible(show);
//             System.out.println("Floating button clicked");
//         });

//         floatingButtonBox.getChildren().addAll(subButton2, subButton1, floatingButton);
//         StackPane.setAlignment(floatingButtonBox, Pos.BOTTOM_RIGHT);
//         stackPane.getChildren().add(floatingButtonBox);

//         // Scene scene = new Scene(stackPane, 1280, 768);
//         // myStage.setTitle("Healthcare Dashboard");
//         // myStage.setScene(scene);
//         // myStage.show();
//         return stackPane;
//     }

//     private void toggleSidebar() {
//         isCollapsed = !isCollapsed;
//         sidebar.setPrefWidth(isCollapsed ? 60 : 260);
//         appName.setVisible(!isCollapsed);
//         userInfo.setVisible(!isCollapsed);
//         profilePic.setFitWidth(isCollapsed ? 40 : 100);
//         profilePic.setFitHeight(isCollapsed ? 40 : 100);
//         profilePicBox.setAlignment(Pos.CENTER);
//         sidebarTop.setAlignment(isCollapsed ? Pos.CENTER : Pos.CENTER_LEFT);
//         addSidebarButtons(); // Refresh sidebar buttons
//     }

//     private Region createDivider() {
//         Region divider = new Region();
//         divider.setPrefHeight(1);
//         divider.setMaxWidth(Double.MAX_VALUE);
//         divider.setBackground(new Background(new BackgroundFill(Color.web("#E0E0E0"), null, null)));
//         return divider;
//     }

//     private void addSidebarButtons() {
//         sideBarButtons.getChildren().clear();
//         sideBarButtons.getChildren().addAll(
//                 createSidebarButton("👤", "Profile", () -> {
//                     Map<String, String> myMap = new FirebasePharmacy().fetchPharmacyProfileMap(userEmail);

//                     System.out.println(myMap);

//                     System.out.println("Profile");
//                     Medical_profile profile = new Medical_profile();
//                     ScrollPane sc = new ScrollPane(profile.getModernProfileLayout(myMap, userEmail));
//                     sc.setStyle("-fx-background-color: transparent;");
//                     sc.setFitToHeight(true);
//                     sc.setFitToWidth(true);

//                     borderPane.setCenter(sc);

//                 }),
//                 createSidebarButton("📊", "Dashboard", () -> {
//                     System.out.println("Dashboard");
//                     // PharmacyDashboardView dashboardView = new PharmacyDashboardView();

//                     // ScrollPane sc = new ScrollPane(dashboardView.getView());
//                     // sc.setFitToWidth(true);
//                     // sc.setFitToHeight(true);
//                     // sc.setStyle("-fx-background-color:transparent;");

//                     // borderPane.setCenter(sc);
//                     DashboardView dashboard = new DashboardView();
//                     ScrollPane sc = new ScrollPane(dashboard.getView());
//                     sc.setFitToHeight(true);
//                     sc.setFitToHeight(true);
//                     sc.setStyle("-fx-background-color: transparent;");
//                     borderPane.setCenter(sc);
//                 }),
//                 createSidebarButton("📅", "Prescriptions", () -> {
//                     System.out.println("Prescriptions");
//                     prescriptionPage = new PrescriptionPage(); // assign globally
//                     borderPane.setCenter(prescriptionPage.getView());
//                 }),

//                 createSidebarButton("🏥", "Hospitals", () -> {
//                     System.out.println("Hospitals");
//                     health h = new health();
//                     ScrollPane sc = new ScrollPane(h.createNearbyMedicalStoresPane());
//                     sc.setFitToHeight(true);
//                     sc.setFitToWidth(true);
//                     sc.setStyle("-fx-background-color: transparent;");
//                     borderPane.setCenter(sc);
//                 }),
//                 createSidebarButton("👨‍⚕", "Doctors", () -> {
//                     System.out.println("Doctors");

//                 }),
//                 createSidebarButton("⚙", "Settings", () -> {
//                     System.out.println("Settings");
//                     SettingView setting = new SettingView();
//                     ScrollPane sc = new ScrollPane(setting.getView());
//                     sc.setFitToHeight(true);
//                     sc.setFitToWidth(true);
//                     sc.setStyle("-fx-background-color: transparent;");
//                     borderPane.setCenter(sc);
//                 }),
//                 createSidebarButton("📜", "History", () -> {
//                     System.out.println("History");

//                 }));
//     }

//     private Button createSidebarButton(String iconText, String labelText, Runnable onClick) {
//         Label icon = new Label(iconText);
//         icon.setStyle("-fx-font-size: 16px;");
//         Label label = new Label(labelText);
//         label.setStyle("-fx-font-size: 14px;");

//         HBox content = isCollapsed ? new HBox(icon) : new HBox(10, icon, label);
//         content.setAlignment(isCollapsed ? Pos.CENTER : Pos.CENTER_LEFT);

//         Button button = new Button();
//         button.setGraphic(content);
//         button.setMaxWidth(Double.MAX_VALUE);
//         button.setStyle("-fx-background-color: transparent; -fx-padding: 8 12 8 18;");
//         button.setOnMouseEntered(e -> button.setStyle("-fx-background-color: #E6F0FF; -fx-padding: 8 12 8 18;"));
//         button.setOnMouseExited(e -> button.setStyle("-fx-background-color: transparent; -fx-padding: 8 12 8 18;"));

//         if (isCollapsed) {
//             Tooltip.install(button, new Tooltip(labelText));
//         }

//         button.setOnAction(e -> {
//             if (currentPathLabel != null) {
//                 currentPathLabel.setText(" / " + labelText);
//             }
//             if (onClick != null) {
//                 onClick.run();
//             }
//         });

//         return button;
//     }

//     public HBox blueHeader() {
//         HBox upperNav = new HBox();
//         upperNav.setPadding(new Insets(20));
//         upperNav.setSpacing(15);
//         upperNav.setAlignment(Pos.CENTER_LEFT);
//         upperNav.setBackground(
//                 new Background(new BackgroundFill(Color.web("#566fe2"), CornerRadii.EMPTY, Insets.EMPTY)));

//         TextField searchField = new TextField();
//         searchField.setPromptText("Search...");
//         searchField.setPrefWidth(250);
//         searchField.setStyle(
//                 "-fx-background-radius: 4; -fx-background-color: white; -fx-padding: 6 12; -fx-border-color: transparent;");

//         searchField.textProperty().addListener((obs, oldVal, newVal) -> {
//             if (prescriptionPage != null) {
//                 prescriptionPage.searchPatients(newVal); // call search method
//             }
//         });
//         Region spacer = new Region();
//         HBox.setHgrow(spacer, Priority.ALWAYS);

//         Label bellIcon = new Label("🔔");
//         bellIcon.setStyle("-fx-font-size: 18px; -fx-text-fill: white;");

//         Button logoutButton = new Button("Logout");
//         logoutButton.setStyle(
//                 "-fx-background-color: white; -fx-text-fill: #2F80ED; -fx-background-radius: 18; -fx-font-weight: bold; -fx-padding: 6 18;");
//         logoutButton.setOnAction(e -> {
//             System.out.println("Logout clicked");
//             myStage.setScene(LoginPageScene);
//         });

//         upperNav.getChildren().addAll(searchField, spacer, bellIcon, logoutButton);
//         return upperNav;
//     }

//     public HBox whiteHeader() {
//         HBox lowerNav = new HBox();
//         lowerNav.setPadding(new Insets(18));
//         lowerNav.setAlignment(Pos.CENTER_LEFT);
//         lowerNav.setSpacing(10);
//         lowerNav.setBackground(new Background(new BackgroundFill(Color.WHITE, CornerRadii.EMPTY, Insets.EMPTY)));

//         Label homeIcon = new Label("🏠");
//         homeIcon.setStyle("-fx-font-size:  20px; -fx-text-fill: #2F80ED");

//         currentPathLabel = new Label(" /  Home");
//         currentPathLabel.setStyle("-fx-font-size: 18px; -fx-text-fill: #333333; -fx-font-weight: bold");

//         homeIcon.setOnMouseClicked(e -> {
//             currentPathLabel.setText(" / Home");
//             System.out.println("Navigated to HomePage");
//             PharmacyDashboardView view = new PharmacyDashboardView();
//             ScrollPane sc = new ScrollPane(view.getView());
//             sc.setFitToHeight(true);
//             borderPane.setCenter(sc);
//         });

//         Region spacer = new Region();
//         HBox.setHgrow(spacer, Priority.ALWAYS);

//         Button register = new Button("register..??");
//         register.setOnAction(e -> {
//             PharmacyRegistrationPage registerPage = new PharmacyRegistrationPage();
//             Map<String, String> myMap = new FirebasePharmacy().fetchPharmacyProfileMap(userEmail);
//             ScrollPane sc = new ScrollPane(registerPage.getView(borderPane, myMap, userEmail));
//             sc.setFitToHeight(true);
//             sc.setFitToWidth(true);
//             sc.setStyle(
//                     "-fx-background-color: white; -fx-text-fill: #2F80ED; -fx-background-radius: 18; -fx-font-weight: bold; -fx-padding: 6 18;");

//             borderPane.setCenter(sc);
//         });
//         register.setPadding(new Insets(0, 20, 0, 20));
//         Label calendarIcon = new Label("📅");
//         calendarIcon.setStyle("-fx-font-size: 14px;");
//         DatePicker calender = new DatePicker();
//         calender.setStyle("-fx-background-radius: 8; -fx-border-radius: 8");
//         calender.setValue(LocalDate.now());

//         lowerNav.getChildren().addAll(homeIcon, currentPathLabel, spacer, register, calender);
//         return lowerNav;
//     }
// }

package home.Pharmacy_Login_Side;

import java.time.LocalDate;
import java.util.Map;

import home.dao.FirebaseAmbulance;
import home.dao.FirebasePharmacy;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

import javafx.stage.Stage;

public class PharmacyHomePage {

    Stage myStage;
    Scene myScene, LoginPageScene;
    String UserType, userEmail;

    public void setpharmacyHomePageScene(Scene myScene, Scene LoginPageScene) {
        this.myScene = myScene;
        this.LoginPageScene = LoginPageScene;
    }

    public void setpharmacyHomePageStage(Stage myStage, String UserType, String userEmail) {
        this.myStage = myStage;
        this.UserType = UserType;
        this.userEmail = userEmail;
    }

    private boolean isCollapsed = false;
    private VBox sidebar;
    private VBox sideBarButtons;
    private Label appName;
    private VBox userInfo;
    private HBox sidebarTop;
    private HBox profilePicBox;
    private ImageView profilePic;

    private Label currentPathLabel;
    private PrescriptionPage prescriptionPage;

    private BorderPane borderPane;

    public Parent pharmacy_getView(Runnable back) {
        borderPane = new BorderPane();
        // === Sidebar Setup ===
        sidebar = new VBox();
        sidebar.setPrefWidth(260);
        /*
         * sidebar.setStyle(
         * "-fx-background-color: white; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 8, 0.5, 0, 2);"
         * );
         */

        sidebar.setStyle("-fx-background-color: white;");

        // Apply a blue drop shadow to the right
        DropShadow rightShadow = new DropShadow();
        rightShadow.setColor(Color.web("#2F80ED")); // Blue color (adjust if needed)
        rightShadow.setOffsetX(0.5); // Horizontal shadow to the right
        rightShadow.setOffsetY(0); // No vertical offset
        rightShadow.setRadius(3); // Blur radius
        rightShadow.setSpread(0.1); // Optional spread to enhance intensity

        sidebar.setEffect(rightShadow);

        Map<String, String> myMap = new FirebasePharmacy().fetchPharmacyProfileMap(userEmail);

        System.out.println(myMap);

        // === Top Bar in Sidebar ===
        sidebarTop = new HBox(10);
        sidebarTop.setAlignment(Pos.CENTER_LEFT);
        sidebarTop.setPadding(new Insets(15, 20, 15, 20));

        ImageView applogo = new ImageView("Assets/Images/CareNexus.png");
        applogo.setFitWidth(40);
        applogo.setFitHeight(40);
        applogo.setPreserveRatio(true);
        applogo.setClip(new Circle(20, 20, 20));

        appName = new Label("CareNexus");
        appName.setFont(Font.font("Arial", FontWeight.BOLD, 18));

        Button menuButton = new Button("☰");
        menuButton.setStyle("-fx-background-color: transparent; -fx-font-size: 18;");
        menuButton.setOnAction(e -> toggleSidebar());

        sidebarTop.getChildren().addAll(applogo, appName, menuButton);
        sidebar.getChildren().add(sidebarTop);
        sidebar.getChildren().add(createDivider());

        // === Profile Section ===`

        // profilePic = new ImageView(
        String imageUrl = myMap.get("imageUrl");
        if (imageUrl == null || imageUrl.isEmpty()) {
            profilePic = new ImageView("Assets/icons/default emoji.jpg");
        } else {
            profilePic = new ImageView(imageUrl);
        }

        profilePic.setFitWidth(100);
        profilePic.setFitHeight(100);
        profilePic.setPreserveRatio(true);
        profilePic.setClip(new Circle(50, 50, 50));

        profilePicBox = new HBox(profilePic);
        profilePicBox.setAlignment(Pos.CENTER);
        profilePicBox.setPadding(new Insets(20, 0, 10, 0));

        Label userName = new Label("Hello Soham...!");
        userName.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        Label userLocation = new Label("Pune, Maharashtra");
        userLocation.setFont(Font.font("Arial", FontWeight.NORMAL, 12));
        userLocation.setStyle("-fx-text-fill: #777777;");

        userInfo = new VBox(2, userName, userLocation);
        userInfo.setAlignment(Pos.CENTER);
        userInfo.setPadding(new Insets(0, 0, 20, 0));

        sidebar.getChildren().addAll(profilePicBox, userInfo, createDivider());

        // === Sidebar Buttons ===
        sideBarButtons = new VBox(10);
        sideBarButtons.setPadding(new Insets(20, 10, 20, 10));
        addSidebarButtons();
        sidebar.getChildren().add(sideBarButtons);

        // === Main Content Area ===
        VBox mainArea = new VBox();
        mainArea.setStyle("-fx-background-color: #F9FAFD");

        HBox lowerNav = whiteHeader();
        HBox upperNav = blueHeader();

        mainArea.getChildren().addAll(upperNav, lowerNav);
        borderPane = new BorderPane();
        VBox vb = new VBox(borderPane); // vb wraps the borderPane
        vb.setPrefSize(1000, 800);

        // Load the image (Make sure this path is valid and in resources folder)
        // Image backgroundImage = new
        // Image(getClass().getResourceAsStream("/Assets/AboutUs/img5.jpg"));

        // Create a BackgroundImage object
        Image backgroundImage = new Image(getClass().getResourceAsStream("/Assets/AboutUs/white.png"));

        BackgroundImage bgImage = new BackgroundImage(
                backgroundImage,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER,
                new BackgroundSize(
                        100, // width percentage
                        100, // height percentage
                        true, // width is percentage
                        true, // height is percentage
                        true, // contain (preserve ratio)
                        false // cover (stretch to fit) → set to false if you want actual image aspect ratio
                ));

        vb.setBackground(new Background(bgImage));
        vb.setPrefSize(1300, 900); // Set preferred size as needed

        // Apply background to VBox
        vb.setBackground(new Background(bgImage));

        VBox wrapBoth = new VBox(mainArea, vb);
        wrapBoth.setMaxWidth(1300);
        HBox root = new HBox(1, sidebar, wrapBoth);
        HBox.setHgrow(wrapBoth, Priority.ALWAYS);

        StackPane stackPane = new StackPane();
        stackPane.getChildren().add(root);

        // === Floating Button Group (Fixed with PickOnBounds) ===
        VBox floatingButtonBox = new VBox(12);
        floatingButtonBox.setPickOnBounds(false); // Let clicks pass through empty space
        floatingButtonBox.setAlignment(Pos.BOTTOM_RIGHT);
        floatingButtonBox.setPadding(new Insets(0, 25, 25, 0));

        Button floatingButton = new Button();
        Label plusIcon = new Label("+");
        plusIcon.setStyle("-fx-font-size: 32px;-fx-text-fill: white;");
        floatingButton.setGraphic(plusIcon);
        floatingButton.setStyle(
                "-fx-background-radius: 50%; -fx-background-color: #2F80ED; -fx-min-width: 56px; -fx-min-height: 56px; -fx-max-width: 56px; -fx-max-height: 56px;");

        floatingButton.setOnAction(e -> {

            SymptomChecker checker = new SymptomChecker();
            ScrollPane sc = new ScrollPane(checker.createChatUIVBox(borderPane, userEmail));
            System.out.println("Floating button clicked");
        });

        floatingButtonBox.getChildren().addAll(floatingButton);
        StackPane.setAlignment(floatingButtonBox, Pos.BOTTOM_RIGHT);
        stackPane.getChildren().add(floatingButtonBox);

        // Scene scene = new Scene(stackPane, 1280, 768);
        // myStage.setTitle("Healthcare Dashboard");
        // myStage.setScene(scene);
        // myStage.show();
        return stackPane;
    }

    private void toggleSidebar() {
        isCollapsed = !isCollapsed;
        sidebar.setPrefWidth(isCollapsed ? 60 : 260);
        appName.setVisible(!isCollapsed);
        userInfo.setVisible(!isCollapsed);
        profilePic.setFitWidth(isCollapsed ? 40 : 100);
        profilePic.setFitHeight(isCollapsed ? 40 : 100);
        profilePicBox.setAlignment(Pos.CENTER);
        sidebarTop.setAlignment(isCollapsed ? Pos.CENTER : Pos.CENTER_LEFT);
        addSidebarButtons(); // Refresh sidebar buttons
    }

    private Region createDivider() {
        Region divider = new Region();
        divider.setPrefHeight(1);
        divider.setMaxWidth(Double.MAX_VALUE);
        divider.setBackground(new Background(new BackgroundFill(Color.web("#E0E0E0"), null, null)));
        return divider;
    }

    private void addSidebarButtons() {
        sideBarButtons.getChildren().clear();
        sideBarButtons.getChildren().addAll(
                createSidebarButton("👤", "Profile", () -> {
                    Map<String, String> myMap = new FirebasePharmacy().fetchPharmacyProfileMap(userEmail);

                    System.out.println(myMap);

                    System.out.println("Profile");
                    Medical_profile profile = new Medical_profile();
                    ScrollPane sc = new ScrollPane(profile.getModernProfileLayout(myMap, userEmail));
                    sc.setStyle("-fx-background-color: transparent;");
                    sc.setFitToHeight(true);
                    sc.setFitToWidth(true);

                    borderPane.setCenter(sc);

                }),
                createSidebarButton("📊", "Dashboard", () -> {
                    System.out.println("Dashboard");
                    // PharmacyDashboardView dashboardView = new PharmacyDashboardView();

                    // ScrollPane sc = new ScrollPane(dashboardView.getView());
                    // sc.setFitToWidth(true);
                    // sc.setFitToHeight(true);
                    // sc.setStyle("-fx-background-color:transparent;");

                    // borderPane.setCenter(sc);
                    DashboardView dashboard = new DashboardView();
                    ScrollPane sc = new ScrollPane(dashboard.getView());
                    sc.setFitToHeight(true);
                    sc.setFitToHeight(true);
                    sc.setStyle("-fx-background-color: transparent;");
                    borderPane.setCenter(sc);
                }),
                createSidebarButton("📅", "Prescriptions", () -> {
                    System.out.println("Prescriptions");
                    prescriptionPage = new PrescriptionPage(); // assign globally
                    borderPane.setCenter(prescriptionPage.getView());
                }),

                createSidebarButton("🏥", "Nearby Stores", () -> {
                    System.out.println("Hospitals");
                    health h = new health();
                    ScrollPane sc = new ScrollPane(h.createNearbyMedicalStoresPane());
                    sc.setFitToHeight(true);
                    sc.setFitToWidth(true);
                    sc.setStyle("-fx-background-color: transparent;");
                    borderPane.setCenter(sc);
                }),
                // createSidebarButton("👨‍⚕", "Doctors", () -> {
                // System.out.println("Doctors");

                // }),
                createSidebarButton("⚙", "Settings", () -> {
                    System.out.println("Settings");
                    SettingView setting = new SettingView();
                    ScrollPane sc = new ScrollPane(setting.getView());
                    sc.setFitToHeight(true);
                    sc.setFitToWidth(true);
                    sc.setStyle("-fx-background-color: transparent;");
                    borderPane.setCenter(sc);
                }),
                createSidebarButton("📜", "History", () -> {
                    System.out.println("History");

                }));
    }

    private Button createSidebarButton(String iconText, String labelText, Runnable onClick) {
        Label icon = new Label(iconText);
        icon.setStyle("-fx-font-size: 16px;");
        Label label = new Label(labelText);
        label.setStyle("-fx-font-size: 14px;");

        HBox content = isCollapsed ? new HBox(icon) : new HBox(10, icon, label);
        content.setAlignment(isCollapsed ? Pos.CENTER : Pos.CENTER_LEFT);

        Button button = new Button();
        button.setGraphic(content);
        button.setMaxWidth(Double.MAX_VALUE);
        button.setStyle("-fx-background-color: transparent; -fx-padding: 8 12 8 18;");
        button.setOnMouseEntered(e -> button.setStyle("-fx-background-color: #E6F0FF; -fx-padding: 8 12 8 18;"));
        button.setOnMouseExited(e -> button.setStyle("-fx-background-color: transparent; -fx-padding: 8 12 8 18;"));

        if (isCollapsed) {
            Tooltip.install(button, new Tooltip(labelText));
        }

        button.setOnAction(e -> {
            if (currentPathLabel != null) {
                currentPathLabel.setText(" / " + labelText);
            }
            if (onClick != null) {
                onClick.run();
            }
        });

        return button;
    }

    public HBox blueHeader() {
        HBox upperNav = new HBox();
        upperNav.setPadding(new Insets(20));
        upperNav.setSpacing(15);
        upperNav.setAlignment(Pos.CENTER_LEFT);
        upperNav.setBackground(
                new Background(new BackgroundFill(Color.web("#566fe2"), CornerRadii.EMPTY, Insets.EMPTY)));

        TextField searchField = new TextField();
        searchField.setPromptText("Search...");
        searchField.setPrefWidth(250);
        searchField.setStyle(
                "-fx-background-radius: 4; -fx-background-color: white; -fx-padding: 6 12; -fx-border-color: transparent;");

        searchField.textProperty().addListener((obs, oldVal, newVal) -> {
            if (prescriptionPage != null) {
                prescriptionPage.searchPatients(newVal); // call search method
            }
        });
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label bellIcon = new Label("🔔");
        bellIcon.setStyle("-fx-font-size: 18px; -fx-text-fill: white;");

        Button logoutButton = new Button("Logout");
        logoutButton.setStyle(
                "-fx-background-color: white; -fx-text-fill: #2F80ED; -fx-background-radius: 18; -fx-font-weight: bold; -fx-padding: 6 18;");
        logoutButton.setOnAction(e -> {
            System.out.println("Logout clicked");
            myStage.setScene(LoginPageScene);
        });

        upperNav.getChildren().addAll(searchField, spacer, bellIcon, logoutButton);
        return upperNav;
    }

    public HBox whiteHeader() {
        HBox lowerNav = new HBox();
        lowerNav.setPadding(new Insets(18));
        lowerNav.setAlignment(Pos.CENTER_LEFT);
        lowerNav.setSpacing(10);
        lowerNav.setBackground(new Background(new BackgroundFill(Color.WHITE, CornerRadii.EMPTY, Insets.EMPTY)));

        // Label homeIcon = new Label("🏠");
        // homeIcon.setStyle("-fx-font-size: 20px; -fx-text-fill: #2F80ED");

        // currentPathLabel = new Label(" / Home");
        // currentPathLabel.setStyle("-fx-font-size: 18px; -fx-text-fill: #333333;
        // -fx-font-weight: bold");

        // homeIcon.setOnMouseClicked(e -> {
        // currentPathLabel.setText(" / Home");
        // System.out.println("Navigated to HomePage");
        // PharmacyDashboardView view = new PharmacyDashboardView();
        // ScrollPane sc = new ScrollPane(view.getView(borderPane));
        // sc.setFitToHeight(true);
        // borderPane.setCenter(sc);
        // });

        Label homeIcon = new Label("🏠");
        homeIcon.setStyle("-fx-font-size:  20px; -fx-text-fill: #2F80ED");

        currentPathLabel = new Label(" /  Home");
        currentPathLabel.setStyle("-fx-font-size: 18px; -fx-text-fill: #333333; -fx-font-weight: bold");

        // Click behavior
        homeIcon.setOnMouseClicked(e -> {
            currentPathLabel.setText(" / Home");
            System.out.println("Navigated to HomePage");

            PharmacyDashboardView view = new PharmacyDashboardView();
            ScrollPane sc = new ScrollPane(view.getView(borderPane));
            sc.setFitToHeight(true);
            borderPane.setCenter(sc);
        });

        // 🟢 Auto-select on page load (simulate button click)
        Platform.runLater(() -> {
            homeIcon.fireEvent(new javafx.scene.input.MouseEvent(
                    javafx.scene.input.MouseEvent.MOUSE_CLICKED,
                    0, 0, 0, 0,
                    javafx.scene.input.MouseButton.PRIMARY,
                    1, true, true, true, true,
                    true, true, true, true, true, true, null));
        });

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button register = new Button("register..??");
        register.setOnAction(e -> {
            PharmacyRegistrationPage registerPage = new PharmacyRegistrationPage();
            Map<String, String> myMap = new FirebasePharmacy().fetchPharmacyProfileMap(userEmail);
            ScrollPane sc = new ScrollPane(registerPage.getView(borderPane, myMap, userEmail));
            sc.setFitToHeight(true);
            sc.setFitToWidth(true);
            sc.setStyle(
                    "-fx-background-color: white; -fx-text-fill: #2F80ED; -fx-background-radius: 18; -fx-font-weight: bold; -fx-padding: 6 18;");

            borderPane.setCenter(sc);
        });
        register.setPadding(new Insets(0, 20, 0, 20));
        Label calendarIcon = new Label("📅");
        calendarIcon.setStyle("-fx-font-size: 14px;");
        DatePicker calender = new DatePicker();
        calender.setStyle("-fx-background-radius: 8; -fx-border-radius: 8");
        calender.setValue(LocalDate.now());

        lowerNav.getChildren().addAll(homeIcon, currentPathLabel, spacer, register, calender);
        return lowerNav;
    }
}