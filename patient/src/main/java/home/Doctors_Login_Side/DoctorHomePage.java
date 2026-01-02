// package home.Doctors_Login_Side;

// import java.time.LocalDate;

// //import javax.print.Doc;

// import home.Home.DonateOrganView;

// //import javax.swing.plaf.basic.BasicScrollPaneUI.VSBChangeListener;

// import javafx.application.Application;
// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// //import javafx.scene.Parent;
// import javafx.scene.Scene;
// import javafx.scene.control.*;
// import javafx.scene.control.skin.ScrollPaneSkin;
// import javafx.scene.effect.DropShadow;
// import javafx.scene.image.ImageView;
// import javafx.scene.layout.*;
// import javafx.scene.paint.Color;
// import javafx.scene.shape.Circle;
// import javafx.scene.text.Font;
// import javafx.scene.text.FontWeight;
// //import javafx.scene.text.Text;
// import javafx.stage.Stage;

// public class DoctorHomePage extends Application {

//     private boolean isCollapsed = false;
//     private VBox sidebar;
//     private VBox sideBarButtons;
//     private Label appName;
//     private VBox userInfo;
//     private HBox sidebarTop;
//     private HBox profilePicBox;
//     private ImageView profilePic;
//     // private VBox mainProfileContent;

//     private Label currentPathLabel;

//     private BorderPane borderPane;

//     @Override
//     public void start(Stage myStage) {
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

//         VBox FloatingButtonBox = new VBox(12);
//         FloatingButtonBox.setPickOnBounds(false);
//         FloatingButtonBox.setAlignment(Pos.BOTTOM_RIGHT);
//         FloatingButtonBox.setPadding(new Insets(0, 25, 25, 0));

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

//         FloatingButtonBox.getChildren().addAll(subButton2, subButton1, floatingButton);
//         StackPane.setAlignment(FloatingButtonBox, Pos.BOTTOM_RIGHT);
//         stackPane.getChildren().add(FloatingButtonBox);

//         Scene scene = new Scene(stackPane, 1280, 768);
//         myStage.setTitle("Healthcare Dashboard");
//         myStage.setScene(scene);
//         myStage.show();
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
//                     System.out.println("Profile");
//                     doctor_profile dash = new doctor_profile();
//                     ScrollPane sc = new ScrollPane(dash.create_Doctor_DashboardScene());
//                     sc.setFitToHeight(true);
//                     sc.setFitToWidth(true);
//                     sc.setStyle("-fx-background-color: transparent;");

//                     borderPane.setCenter(sc);

//                 }),
//                 createSidebarButton("📊", "Dashboard", () -> {
//                     System.out.println("Dashboard");
//                     DoctorDashboard dashboard = new DoctorDashboard();
//                     // ScrollPane sc = new ScrollPane(dashboard.getView());
//                     // sc.setStyle("-fx-backgroud-color: transparent");

//                     borderPane.setCenter(dashboard.getView());

//                 }),
//                 createSidebarButton("📅", "Appointments", () -> {
//                     System.out.println("Appointments");
//                     AppointmentsView appointmentView = new AppointmentsView();
//                     ScrollPane scrollPane = new ScrollPane(appointmentView.getView());
//                     scrollPane.setFitToHeight(true);
//                     scrollPane.setFitToWidth(true);
//                     scrollPane.setStyle("-fx-background-color: transparent;");
//                     borderPane.setCenter(scrollPane);
//                 }),
//                 createSidebarButton("🏥", "Hospitals", () -> {
//                     System.out.println("Hospitals");
//                 }),
//                 createSidebarButton("👨‍⚕", "Doctors", () -> {
//                     System.out.println("Doctors");
//                     DonateOrganView dorg = new DonateOrganView();
//                     borderPane.setCenter(dorg.getView());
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
//                     HealthStatsDashboard dashboard = new HealthStatsDashboard();
//                     borderPane.setCenter(dashboard.getView());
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

//         Region spacer = new Region();
//         HBox.setHgrow(spacer, Priority.ALWAYS);

//         Label bellIcon = new Label("🔔");
//         bellIcon.setStyle("-fx-font-size: 18px; -fx-text-fill: white;");

//         Button logoutButton = new Button("Logout");
//         logoutButton.setStyle(
//                 "-fx-background-color: white; -fx-text-fill: #2F80ED; -fx-background-radius: 18; -fx-font-weight: bold; -fx-padding: 6 18;");
//         logoutButton.setOnAction(e -> System.out.println("Logout clicked"));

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

//             DoctorHomeUi home = new DoctorHomeUi();
//             ScrollPane sc = new ScrollPane(home.getView());
//             sc.setStyle("-fx-background-color: transparent;");
//             sc.setFitToHeight(true);
//             sc.setFitToWidth(true);

//             borderPane.setCenter(sc);
//         });

//         Region spacer = new Region();
//         HBox.setHgrow(spacer, Priority.ALWAYS);
//         Button register = new Button("register ..?");
//         register.setStyle(
//                 "-fx-background-color: white; -fx-text-fill: #2F80ED; -fx-background-radius: 18; -fx-font-weight: bold; -fx-padding: 6 18;");
//         register.setOnAction(e -> {
//             System.out.println("Logout clicked");
//             DoctorRegisterPage registerPage = new DoctorRegisterPage();
//             ScrollPane sc = new ScrollPane(registerPage.getView());
//             sc.setStyle("-fx-background-color: transparent;");
//             sc.setFitToHeight(true);
//             sc.setFitToWidth(true);

//             borderPane.setCenter(sc);

//         });

//         Region spacer1 = new Region();
//         HBox.setHgrow(spacer1, Priority.ALWAYS);

//         Label calendarIcon = new Label("📅");
//         calendarIcon.setStyle("-fx-font-size: 14px;");
//         DatePicker calender = new DatePicker();
//         calender.setStyle("-fx-background-radius: 8; -fx-border-radius: 8");
//         calender.setValue(LocalDate.now());

//         lowerNav.getChildren().addAll(homeIcon, currentPathLabel, spacer, register, spacer1, calender);
//         return lowerNav;
//     }
// }

package home.Doctors_Login_Side;

import java.time.LocalDate;
import java.util.Map;

import home.Home.DoctorListView;
import home.dao.FirebaseDoctor;
import home.dao.FirebasePatient;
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

public class DoctorHomePage {

    String UserType, userEmail;
    Stage myStage;
    Scene myScene, LoginPageScene;
    String imageUrl;

    private boolean isCollapsed = false;
    private VBox sidebar;
    private VBox sideBarButtons;
    private Label appName;
    private VBox userInfo;
    private HBox sidebarTop;
    private HBox profilePicBox;
    private ImageView profilePic;
    // private VBox mainProfileContent;

    private Label currentPathLabel;

    private BorderPane borderPane;

    // static String profilePicture="";
    Map<String, String> myMap;

    public void setDoctorHomePageScene(Scene myScene, Scene LoginPageScene) {

        this.myScene = myScene;
        this.LoginPageScene = LoginPageScene;
    }

    public void setImageUrl(String imageUrl) {
        System.out.println("doctor--home--page : " + imageUrl);
        this.imageUrl = imageUrl;
    }

    public void setDoctorHomePageStage(Stage myStage, String UserType, String userEmail) {
        this.myStage = myStage;
        this.UserType = UserType;
        this.userEmail = userEmail;
    }

    public Parent doctor_getView(Runnable back, Map<String, String> myMap, String userSignup) {
        this.myMap = myMap;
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

        // === Profile Section ===
        System.out.println("STATIC URL : " + myMap.get("imageUrl"));
        // imageUrl = myMap.get("imageUrl");
        profilePic = getProfileImage();

        profilePic.setFitWidth(100);
        profilePic.setFitHeight(100);
        profilePic.setPreserveRatio(true);
        profilePic.setClip(new Circle(50, 50, 50));

        profilePicBox = new HBox(profilePic);
        profilePicBox.setAlignment(Pos.CENTER);
        profilePicBox.setPadding(new Insets(20, 0, 10, 0));

        Label userName = new Label("Hello Dr.Anjali..!");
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

        VBox FloatingButtonBox = new VBox(12);
        FloatingButtonBox.setPickOnBounds(false);
        FloatingButtonBox.setAlignment(Pos.BOTTOM_RIGHT);
        FloatingButtonBox.setPadding(new Insets(0, 25, 25, 0));
        Button floatingButton = new Button("✨");
        floatingButton.setStyle(
                "-fx-font-size: 26px;" + // Large star
                        "-fx-text-fill: white;" +
                        "-fx-background-color: linear-gradient(to bottom right, #FFD3A5, #FD6585);" +
                        "-fx-background-radius: 50px;" +
                        "-fx-min-width: 50px;" +
                        "-fx-min-height: 50px;" +
                        "-fx-max-width: 50px;" +
                        "-fx-max-height: 50px;" +
                        "-fx-cursor: hand;" +
                        "-fx-effect: dropshadow(gaussian, rgba(255,105,180,0.5), 12, 0.3, 0, 4);" +
                        "-fx-border-color: white;" +
                        "-fx-border-width: 2px;" +
                        "-fx-border-radius: 50px;");

        floatingButton.setStyle(
                "-fx-background-radius: 50%; -fx-background-color: #FF9800; -fx-text-fill: white; -fx-font-size: 20px; -fx-min-width: 55px; -fx-min-height: 55px; -fx-max-width: 55px; -fx-max-height: 55px;");

        floatingButton.setOnAction(e -> {

            System.out.println("Floating button clicked");

            SymptomChecker checker = new SymptomChecker();
            ScrollPane sc = new ScrollPane(checker.createChatUIVBox(borderPane, userEmail));
            sc.setStyle("-fx-background-color: transparent;");
            sc.setFitToHeight(true);
            sc.setFitToWidth(true);

            borderPane.setCenter(sc);

        });

        FloatingButtonBox.getChildren().addAll(floatingButton);
        StackPane.setAlignment(FloatingButtonBox, Pos.BOTTOM_RIGHT);
        stackPane.getChildren().add(FloatingButtonBox);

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
                    System.out.println("Profile");

                    Map<String, String> myMap = new FirebaseDoctor().fetchDoctorProfileData(userEmail);

                    System.out.println("--------------------------MYMAP : " + myMap);

                    doctor_profile dash = new doctor_profile();
                    ScrollPane sc = new ScrollPane(dash.create_Doctor_DashboardScene(myMap, userEmail));
                    sc.setFitToHeight(true);
                    sc.setFitToWidth(true);
                    sc.setStyle("-fx-background-color: transparent;");

                    borderPane.setCenter(sc);

                }),
                createSidebarButton("📊", "Dashboard", () -> {
                    System.out.println("Dashboard");

                    Map<String, String> myMap = new FirebaseDoctor().fetchDoctorProfileData(userEmail);

                    DoctorDashboard dashboard = new DoctorDashboard();
                    // ScrollPane sc = new ScrollPane(dashboard.getView());
                    // sc.setStyle("-fx-backgroud-color: transparent");

                    borderPane.setCenter(dashboard.getView(myMap));

                }),

                createSidebarButton("📅", "MyAppointments", () -> {
                    System.out.println("MyAppointments");
                    DoctorMyAppointments myappointmentView = new DoctorMyAppointments();
                    borderPane.setCenter(myappointmentView.getView(new StackPane(), borderPane));
                }),
                createSidebarButton("📅", "Appointments", () -> {
                    System.out.println("Appointments");
                    AppointmentsView appointmentView = new AppointmentsView();
                    ScrollPane scrollPane = new ScrollPane(appointmentView.getView());
                    scrollPane.setFitToHeight(true);
                    scrollPane.setFitToWidth(true);
                    scrollPane.setStyle("-fx-background-color: transparent;");
                    borderPane.setCenter(scrollPane);
                }),
                createSidebarButton("🏥", "NearBy BloodBanks", () -> {
                    System.out.println("nearBy Bloodbanks");

                    NearByBloodBank bank = new NearByBloodBank();
                    borderPane.setCenter(bank.getView());
                }),
                createSidebarButton("👨‍⚕", "Doctors", () -> {
                    System.out.println("Doctors");
                    // DonateOrganView dorg = new DonateOrganView();
                    // borderPane.setCenter(dorg.getView());
                    DoctorListView dr = new DoctorListView();
                    ScrollPane sp = new ScrollPane(dr.getView());
                    sp.setFitToHeight(true);
                    sp.setFitToWidth(true);
                    sp.setStyle("-fx-background-color: transparent;");
                    borderPane.setCenter(sp);
                }),
                createSidebarButton("⚙", "Settings", () -> {
                    System.out.println("Settings");
                    SettingView setting = new SettingView();
                    ScrollPane sc = new ScrollPane(setting.getView());
                    sc.setFitToHeight(true);
                    sc.setFitToWidth(true);
                    sc.setStyle("-fx-background-color: transparent;");

                    borderPane.setCenter(sc);
                }),

                createSidebarButton("🫀", "Organ Requests", () -> {
                    System.out.println("Organ Requests");
                    OrganDonatRequestUI dashboard = new OrganDonatRequestUI();
                    ScrollPane sc = new ScrollPane(dashboard.getView());
                    sc.setFitToHeight(true);
                    sc.setFitToWidth(true);
                    sc.setStyle("-fx-background-color: transparent;");
                    borderPane.setCenter(sc);
                }),

                createSidebarButton("🚨", "Emergency Alerts", () -> {
                    System.out.println("Emergency Alerts");

                    EmergencyFormRequestUi form = new EmergencyFormRequestUi();

                    ScrollPane sc = new ScrollPane(form.getView(userEmail));
                    sc.setFitToHeight(true);
                    sc.setFitToWidth(true);
                    sc.setStyle("-fx-background-color: transparent;");
                    borderPane.setCenter(sc);
                }),

                createSidebarButton("📜", "History", () -> {
                    System.out.println("History");
                    HealthStatsDashboard dashboard = new HealthStatsDashboard();
                    borderPane.setCenter(dashboard.getView());
                })
        // createSidebarButton("💓", "e-Yantra", () -> {
        // System.out.println("e-Yantra");
        // // try {
        // // java.awt.Desktop.getDesktop().browse(new
        // // java.net.URI("http://10.97.51.154/"));
        // // } catch (Exception ex) {
        // // ex.printStackTrace();
        // // }
        // EYantraHealthUI page = new EYantraHealthUI();
        // ScrollPane sc = new ScrollPane(page.getView(borderPane));
        // sc.setFitToHeight(true);
        // sc.setFitToWidth(true);
        // sc.setStyle("-fx-background-color: transparent; ");
        // borderPane.setCenter(sc);

        // })
        );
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

        // DoctorHomePageUI home = new DoctorHomePageUI();
        // ScrollPane sc = new ScrollPane(home.getView(borderPane, userEmail));
        // sc.setStyle("-fx-background-color: transparent;");
        // sc.setFitToHeight(true);
        // sc.setFitToWidth(true);

        // borderPane.setCenter(sc);
        // });
        Label homeIcon = new Label("🏠");
        homeIcon.setStyle("-fx-font-size:  20px; -fx-text-fill: #2F80ED");

        currentPathLabel = new Label(" /  Home");
        currentPathLabel.setStyle("-fx-font-size: 18px; -fx-text-fill: #333333; -fx-font-weight: bold");

        // 🟢 Click action
        homeIcon.setOnMouseClicked(e -> {
            currentPathLabel.setText(" / Home");
            System.out.println("Navigated to HomePage");

            DoctorHomePageUI home = new DoctorHomePageUI();
            ScrollPane sc = new ScrollPane(home.getView(borderPane, userEmail));
            sc.setStyle("-fx-background-color: transparent;");
            sc.setFitToHeight(true);
            sc.setFitToWidth(true);

            borderPane.setCenter(sc);
        });

        // ✅ Auto-click: trigger once after scene is loaded
        Platform.runLater(() -> {
            homeIcon.fireEvent(new javafx.scene.input.MouseEvent(
                    javafx.scene.input.MouseEvent.MOUSE_CLICKED,
                    0, 0, 0, 0,
                    javafx.scene.input.MouseButton.PRIMARY,
                    1, true, true, true, true,
                    true, true, true, true, true, true, null));
        });

        // Region spacer = new Region();
        // HBox.setHgrow(spacer, Priority.ALWAYS);
        // Button register = new Button("register ..?");
        // // register.setStyle(
        // // "-fx-background-color: white; -fx-text-fill: #2F80ED;
        // -fx-background-radius:
        // // 18; -fx-font-weight: bold; -fx-padding: 6 18;");
        // register.setOnAction(e -> {
        // System.out.println("register clicked");
        // DoctorRegisterPage registerPage = new DoctorRegisterPage();
        // ScrollPane sc = new ScrollPane(registerPage.getView(borderPane, userEmail));
        // sc.setStyle("-fx-background-color: transparent;");
        // sc.setFitToHeight(true);
        // sc.setFitToWidth(true);
        // sc.setStyle(
        // "-fx-background-color: white; -fx-text-fill: #2F80ED; -fx-background-radius:
        // 18; -fx-font-weight: bold; -fx-padding: 6 18;");

        // borderPane.setCenter(sc);

        // });

        Region spacer1 = new Region();
        HBox.setHgrow(spacer1, Priority.ALWAYS);

        Button eyantraButton = new Button("💓 E-Yantra");
        eyantraButton.setStyle("""
                    -fx-background-color: white;
                    -fx-border-color: #00BFFF;
                    -fx-border-radius: 8;
                    -fx-background-radius: 8;
                    -fx-padding: 6 12;
                    -fx-font-size: 14px;
                    -fx-font-weight: bold;
                    -fx-text-fill: #000000;
                """);

        eyantraButton.setOnAction(e -> {

            System.out.println("e-Yantra");
            // try {
            // java.awt.Desktop.getDesktop().browse(new
            // java.net.URI("http://10.97.51.154/"));
            // } catch (Exception ex) {
            // ex.printStackTrace();
            // }
            EYantraHealthUI page = new EYantraHealthUI();
            ScrollPane sc = new ScrollPane(page.getView(borderPane));
            sc.setFitToHeight(true);
            sc.setFitToWidth(true);
            sc.setStyle("-fx-background-color: transparent; ");
            borderPane.setCenter(sc);
        });

        Label calendarIcon = new Label("📅");
        calendarIcon.setStyle("-fx-font-size: 14px;");
        DatePicker calender = new DatePicker();
        calender.setStyle("-fx-background-radius: 8; -fx-border-radius: 8");
        calender.setValue(LocalDate.now());

        lowerNav.getChildren().addAll(homeIcon, currentPathLabel, spacer1, eyantraButton, calender);
        return lowerNav;
    }

    public ImageView getProfileImage() {
        try {
            String fetchedUrl = myMap.get("imageUrl");
            profilePic = new ImageView(
                    (fetchedUrl == null || fetchedUrl.isEmpty())
                            ? getClass().getResource("/Assets/icons/default emoji.jpg").toExternalForm()
                            : fetchedUrl);
            return profilePic;
        } catch (Exception e) {
            System.out.println("❌ Error loading profile image. Using default.");
            profilePic = new ImageView(getClass().getResource("/Assets/icons/default emoji.jpg").toExternalForm());
            return profilePic;
        }

    }
}
