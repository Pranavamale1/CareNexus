
package home.Ambulance_Login_Side;

import java.time.LocalDate;
import java.util.Map;

import home.dao.FirebaseAmbulance;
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

public class AmbulanceHomePage {

    FirebaseAmbulance fb = new FirebaseAmbulance();

    String UserType, userEmail;
    Stage myStage;
    Scene myScene, LoginPageScene;

    public void setAmbulanceHomePageScene(Scene myScene, Scene LoginPageScene) {
        this.myScene = myScene;
        this.LoginPageScene = LoginPageScene;
    }

    public void setAmbulanceHomePageStage(Stage myStage, String UserType, String userEmail) {
        this.UserType = UserType;
        this.userEmail = userEmail;
        this.myStage = myStage;
    }

    private boolean isCollapsed = false;
    private VBox sidebar;
    private VBox sideBarButtons;
    private Label appName;
    private VBox userInfo;
    private HBox sidebarTop;
    private HBox profilePicBox;
    public static ImageView profilePic;
    // private VBox mainProfileContent;

    private Label currentPathLabel;

    private BorderPane borderPane;

    public Parent createAmbulanceHomePage(Runnable back) {
        borderPane = new BorderPane();
        sidebar = new VBox();
        sidebar.setPrefWidth(260);
        sidebar.setStyle("-fx-background-color: white;");

        DropShadow rightShadow = new DropShadow();
        rightShadow.setColor(Color.web("#2F80ED"));
        rightShadow.setOffsetX(0.5);
        rightShadow.setOffsetY(0);
        rightShadow.setRadius(3);
        rightShadow.setSpread(0.1);

        sidebar.setEffect(rightShadow);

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

        Map<String, String> myMap = fb.fetchAmbulanceProfileMap(userEmail);

        profilePic = new ImageView("Assets/icons/default emoji.jpg");
        String url = myMap.get("imageUrl");
        if (url != null)
            profilePic.setImage(new Image(url));

        // profilePic = new ImageView("Assets/Images/patient2.png");
        profilePic.setFitWidth(100);
        profilePic.setFitHeight(100);
        profilePic.setPreserveRatio(true);
        profilePic.setClip(new Circle(50, 50, 50));

        profilePicBox = new HBox(profilePic);
        profilePicBox.setAlignment(Pos.CENTER);
        profilePicBox.setPadding(new Insets(20, 0, 10, 0));

        Label userName = new Label("Hello Vihan..!");
        userName.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        Label userLocation = new Label("Pune, Maharashtra");
        userLocation.setFont(Font.font("Arial", FontWeight.NORMAL, 12));
        userLocation.setStyle("-fx-text-fill: #777777;");

        userInfo = new VBox(2, userName, userLocation);
        userInfo.setAlignment(Pos.CENTER);
        userInfo.setPadding(new Insets(0, 0, 20, 0));

        sidebar.getChildren().addAll(profilePicBox, userInfo, createDivider());

        sideBarButtons = new VBox(10);
        sideBarButtons.setPadding(new Insets(20, 10, 20, 10));
        addSidebarButtons();
        sidebar.getChildren().add(sideBarButtons);

        VBox mainArea = new VBox();
        mainArea.setStyle("-fx-background-color: #F9FAFD");

        HBox lowerNav = whiteHeader();
        HBox upperNav = blueHeader();

        mainArea.getChildren().addAll(upperNav, lowerNav);
        borderPane = new BorderPane();
        VBox vb = new VBox(borderPane);

        vb.setPrefSize(1000, 800);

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

            AmbulanceSymptomChecker checker = new AmbulanceSymptomChecker();
            ScrollPane sc = new ScrollPane(checker.createChatUIVBox(borderPane, userEmail));
            sc.setStyle("-fx-background-color: transparent;");
            sc.setFitToHeight(true);
            sc.setFitToWidth(true);

            borderPane.setCenter(sc);

        });

        FloatingButtonBox.getChildren().addAll(floatingButton);

        StackPane.setAlignment(FloatingButtonBox, Pos.BOTTOM_RIGHT);
        stackPane.getChildren().add(FloatingButtonBox);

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
        addSidebarButtons();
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

                    Map<String, String> myMap = new FirebaseAmbulance().fetchAmbulanceProfileMap(userEmail);

                    System.out.println(myMap);

                    System.out.println("Profile");
                    AmbulanceProfilePage profile = new AmbulanceProfilePage();
                    borderPane.setCenter(profile.getView(myMap, userEmail));

                }),
                createSidebarButton("📊", "Dashboard", () -> {
                    System.out.println("Dashboard");
                    AmbulanceDashboard dashboard = new AmbulanceDashboard();
                    borderPane.setCenter(dashboard.getView());

                }),
                createSidebarButton("📅", "Patient Requests", () -> {

                    System.out.println("Appointments");
                    PatientRequestUI appointments = new PatientRequestUI();
                    ScrollPane sc = new ScrollPane(appointments.getView());
                    sc.setFitToHeight(true);
                    sc.setFitToWidth(true);
                    sc.setStyle("-fx-background-color: transparent;");

                    borderPane.setCenter(sc);
                }),
                createSidebarButton("🏥", "Hospitals", () -> {
                    System.out.println("Hospitals");
                    NearByHospitals h = new NearByHospitals();
                    borderPane.setCenter(h.getView());
                }),
                createSidebarButton("👨‍⚕", "Emergency Form", () -> {
                    System.out.println("Emergency Form");
                    EmergencyForm form = new EmergencyForm();
                    ScrollPane sc = new ScrollPane(form.getEmergencyForm(userEmail));
                    sc.setFitToHeight(true);
                    sc.setFitToWidth(true);
                    sc.setStyle("-fx-background-color: transparent;");

                    borderPane.setCenter(sc);
                }),
                createSidebarButton("⚙", "Settings", () -> {
                    System.out.println("Settings");
                    SettingView setting = new SettingView();
                    ScrollPane sc = new ScrollPane(setting.getView());
                    sc.setFitToHeight(true);
                    sc.setFitToWidth(true);
                    sc.setStyle("-fx-background-color: transparent;");

                    borderPane.setCenter(sc);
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

        Label homeIcon = new Label("🏠");
        homeIcon.setStyle("-fx-font-size: 20px; -fx-text-fill: #2F80ED");

        currentPathLabel = new Label(" /  Home");
        currentPathLabel.setStyle("-fx-font-size: 18px; -fx-text-fill: #333333; -fx-font-weight: bold");

        // Click behavior
        homeIcon.setOnMouseClicked(e -> {
            currentPathLabel.setText(" / Home");
            System.out.println("Navigated to HomePage");

            HomePageUI home = new HomePageUI();
            ScrollPane sc = new ScrollPane(home.getUI(borderPane, userEmail));
            sc.setFitToHeight(true);
            sc.setFitToWidth(true);
            sc.setStyle("-fx-background-color: transparent;");

            borderPane.setCenter(sc);
        });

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

        Label calendarIcon = new Label("📅");
        calendarIcon.setStyle("-fx-font-size: 14px;");
        DatePicker calender = new DatePicker();
        calender.setStyle("-fx-background-radius: 8; -fx-border-radius: 8");
        calender.setValue(LocalDate.now());

        lowerNav.getChildren().addAll(homeIcon, currentPathLabel, spacer, calender);
        return lowerNav;
    }
}
