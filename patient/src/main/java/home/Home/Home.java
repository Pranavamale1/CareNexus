package home.Home;

import java.time.LocalDate;
import java.util.Map;

import home.dao.FirebasePatient;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Home {

    Scene myScene, LoginPageScene;
    Stage myStage;
    String UserType, userEmail;
    Runnable back;

    public void setpatientHomePageScene(Scene myScene, Scene LoginPageScene) {
        this.myScene = myScene;
        this.LoginPageScene = LoginPageScene;
    }

    public void setpatientHomePageStage(Stage myStage, String UserType, String userEmail) {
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
    public static ImageView profilePic;

    private Label currentPathLabel;

    private BorderPane borderPane;

    public Parent Patient_getView(Runnable back) {
        borderPane = new BorderPane();
        // Sidebar Setup
        sidebar = new VBox();
        sidebar.setPrefWidth(260);
        sidebar.setStyle(
                "-fx-background-color: white; " +
                        "-fx-effect: dropshadow(gaussian, rgba(135,206,250, 0.6), 10, 0.3, 0, 4);");

        // Top Bar in Sidebar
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

        // Profile Section
        FirebasePatient firebasePatient = new FirebasePatient();
        String url = null;
        try {
            Map<String, String> fb = firebasePatient.getPatientProfileData(userEmail);
            url = fb.get("imageUrl");

        } catch (Exception e) {
            e.printStackTrace();
        }

        profilePic = new ImageView("Assets/icons/default emoji.jpg");

        if (url != null)
            profilePic.setImage(new Image(url));
        profilePic.setFitWidth(100);
        profilePic.setFitHeight(100);
        profilePic.setPreserveRatio(true);
        profilePic.setClip(new Circle(50, 50, 50));

        profilePicBox = new HBox(profilePic);
        profilePicBox.setAlignment(Pos.CENTER);
        profilePicBox.setPadding(new Insets(20, 0, 10, 0));

        Label userName = new Label("Hello Shruti...!");
        userName.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        Label userLocation = new Label("Pune, Maharashtra");
        userLocation.setFont(Font.font("Arial", FontWeight.NORMAL, 12));
        userLocation.setStyle("-fx-text-fill: #777777;");

        userInfo = new VBox(2, userName, userLocation);
        userInfo.setAlignment(Pos.CENTER);
        userInfo.setPadding(new Insets(0, 0, 20, 0));

        sidebar.getChildren().addAll(profilePicBox, userInfo, createDivider());

        // Sidebar Buttons
        sideBarButtons = new VBox(10);
        sideBarButtons.setPadding(new Insets(20, 10, 20, 10));
        addSidebarButtons();
        sidebar.getChildren().add(sideBarButtons);

        // Main Content Area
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
        vb.setPrefSize(1300, 900); // Set preferred

        // Apply background to VBox
        vb.setBackground(new Background(bgImage));

        VBox wrapBoth = new VBox(mainArea, vb);
        wrapBoth.setMaxWidth(1300);
        HBox root = new HBox(1, sidebar, wrapBoth);
        HBox.setHgrow(wrapBoth, Priority.ALWAYS);

        StackPane stackPane = new StackPane();
        stackPane.getChildren().add(root);

        // Floating Button zala re ekdacha
        VBox floatingButtonBox = new VBox(12);
        floatingButtonBox.setPickOnBounds(false);
        floatingButtonBox.setAlignment(Pos.BOTTOM_RIGHT);
        floatingButtonBox.setPadding(new Insets(0, 25, 25, 0));
        Image sparkleImage = new Image(getClass().getResourceAsStream("/Assets/AISymptomCheckerBtnImage/sparkle.png"));
        ImageView sparkleView = new ImageView(sparkleImage);
        sparkleView.setFitWidth(40);
        sparkleView.setFitHeight(40);

        Button subButton2 = new Button();
        subButton2.setGraphic(sparkleView);
        subButton2.setStyle(
                "-fx-background-radius: 50%;" +
                        "-fx-background-color: white;" +
                        "-fx-min-width: 60px;" +
                        "-fx-min-height: 60px;" +
                        "-fx-max-width: 60px;" +
                        "-fx-max-height: 60px;" +
                        "-fx-border-color: transparent;" +
                        "-fx-border-radius: 50%;" +
                        "-fx-effect: dropshadow(gaussian, rgba(160, 32, 240, 0.7), 12, 0.4, 0, 2);");
        subButton2.setVisible(false);
        subButton2.setOnAction(e -> {
            System.out.println("📤 Upload Clicked");
            SymptomChecker check = new SymptomChecker();
            borderPane.setCenter(check.createChatUIVBox(borderPane, userEmail));
        });

        Button subButton1 = new Button("SOS");

        subButton1.setVisible(false);
        subButton1.setStyle(
                "-fx-background-radius: 50%; " +
                        "-fx-background-color: linear-gradient(#D32F2F, #B71C1C); " +
                        "-fx-text-fill: white; " +
                        "-fx-font-size: 16px; " +
                        "-fx-font-weight: bold; " +
                        "-fx-border-color: white; " +
                        "-fx-border-width: 2px; " +
                        "-fx-border-radius: 50%; " +
                        "-fx-min-width: 60px; " +
                        "-fx-min-height: 60px; " +
                        "-fx-max-width: 60px; " +
                        "-fx-max-height: 60px; ");

        // Hover
        subButton1.setOnMouseEntered(e -> subButton1.setStyle(
                "-fx-background-radius: 50%; " +
                        "-fx-background-color: linear-gradient(#B71C1C, #D32F2F); " +
                        "-fx-text-fill: white; " +
                        "-fx-font-size: 16px; " +
                        "-fx-font-weight: bold; " +
                        "-fx-border-color: white; " +
                        "-fx-border-width: 2px; " +
                        "-fx-border-radius: 50%; " +
                        "-fx-min-width: 60px; " +
                        "-fx-min-height: 60px; " +
                        "-fx-max-width: 60px; " +
                        "-fx-max-height: 60px; " +
                        "-fx-effect: dropshadow(gaussian, rgba(251, 19, 19, 0.99), 10, 0.5, 0, 2);"));

        // Hover-out style
        subButton1.setOnMouseExited(e -> subButton1.setStyle(
                "-fx-background-radius: 50%; " +
                        "-fx-background-color: linear-gradient(#D32F2F, #B71C1C); " +
                        "-fx-text-fill: white; " +
                        "-fx-font-size: 16px; " +
                        "-fx-font-weight: bold; " +
                        "-fx-border-color: white; " +
                        "-fx-border-width: 2px; " +
                        "-fx-border-radius: 50%; " +
                        "-fx-min-width: 60px; " +
                        "-fx-min-height: 60px; " +
                        "-fx-max-width: 60px; " +
                        "-fx-max-height: 60px; " +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 8, 0.4, 0, 2);"));
        subButton1.setOnAction(e -> {
            System.out.println("📥 SOS Clicked");
            SOS sos = new SOS();
            borderPane.setCenter(sos.getView());
        });

        Button floatingButton = new Button();
        Label plusIcon = new Label("+");
        plusIcon.setStyle("-fx-font-size: 32px;-fx-text-fill: white;");
        floatingButton.setGraphic(plusIcon);
        floatingButton.setStyle(
                "-fx-background-radius: 50%; -fx-background-color: #2F80ED; -fx-min-width: 56px; -fx-min-height: 56px; -fx-max-width: 56px; -fx-max-height: 56px;");

        floatingButton.setOnAction(e -> {
            boolean show = !subButton1.isVisible();
            subButton1.setVisible(show);
            subButton2.setVisible(show);
            System.out.println("Floating button clicked");
        });

        floatingButtonBox.getChildren().addAll(subButton2, subButton1, floatingButton);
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
                    System.out.println("chechmail" + userEmail);
                    System.out.println("Profile");
                    Map<String, String> myMap = new FirebasePatient().getPatientProfileData(userEmail);

                    System.out.println("--------------------------MYMAP : " + myMap);

                    // mainProfileContent = createDashBoardContent(myMap);
                    ProfilePage profilePage = new ProfilePage();

                    ScrollPane scrollPane = new ScrollPane(profilePage.getView(myMap));
                    scrollPane.setFitToWidth(true);
                    scrollPane.setFitToHeight(true);
                    scrollPane.setStyle("-fx-background-color: transparent;");

                    borderPane.setCenter(scrollPane);
                }),
                createSidebarButton("📊", "Dashboard", () -> {
                    System.out.println("Dashboard");
                    // DoctorListView dr = new DoctorListView();
                    // ScrollPane sp = new ScrollPane(dr.getView());
                    // sp.setFitToHeight(true);
                    // sp.setFitToWidth(true);
                    // sp.setStyle("-fx-background-color: transparent;");
                    // borderPane.setCenter(sp);
                    Map<String, String> myMap = new FirebasePatient().getPatientProfileData(userEmail);
                    System.out.println(myMap);
                    PatientDashboard dashboard = new PatientDashboard();
                    ScrollPane sc = new ScrollPane(dashboard.getView(myMap, userEmail, borderPane));
                    sc.setFitToHeight(true);
                    sc.setFitToWidth(true);
                    sc.setStyle("-fx-background-color: transparent;");

                    borderPane.setCenter(sc);
                }),
                createSidebarButton("📅", "Appointments", () -> {
                    System.out.println("Appointments");
                    // mainProfileContent = createAppointMentContent();
                    MyAppointment myAppointment = new MyAppointment();
                    borderPane.setCenter(myAppointment.getView());
                    // borderPane.setCenter(mainProfileContent);
                }),
                createSidebarButton("🏥", "Hospitals", () -> {
                    System.out.println("Hospitals");
                    // HospitalCategoriesView categories = new HospitalCategoriesView();
                    // ScrollPane scrollPane = new ScrollPane(categories.getView(borderPane));
                    // scrollPane.setFitToHeight(true);
                    // scrollPane.setFitToWidth(true);
                    // scrollPane.setStyle("-fx-background-color: transparent;");

                    NearByHospitals hospitals = new NearByHospitals();

                    ScrollPane scrollPane = new ScrollPane(hospitals.getView());
                    scrollPane.setFitToHeight(true);
                    scrollPane.setFitToWidth(true);

                    borderPane.setCenter(scrollPane);
                    // borderPane.setCenter(categories.getView(borderPane));
                }),
                createSidebarButton("👨‍⚕", "Family Doctor", () -> {
                    System.out.println("Family Doctors");
                    // DoctorCategoriesView categories = new DoctorCategoriesView();
                    // ScrollPane scrollPane = new ScrollPane(categories.getView());
                    // scrollPane.setFitToHeight(true);
                    // scrollPane.setFitToWidth(true);
                    // scrollPane.setStyle("-fx-background-color: transparent;");

                    // borderPane.setCenter(scrollPane);

                    FamilyDoctorDashboard famdr = new FamilyDoctorDashboard();
                    ScrollPane scrollPane = new ScrollPane(famdr.getView());
                    scrollPane.setFitToHeight(true);
                    scrollPane.setFitToWidth(true);
                    scrollPane.setStyle("-fx-background-color: transparent");

                    borderPane.setCenter(scrollPane);
                }),
                createSidebarButton("📜", "History", () -> {
                    Patient_History patient_History = new Patient_History();
                    ScrollPane scrollPane = new ScrollPane(patient_History.getView());
                    scrollPane.setFitToWidth(true);
                    scrollPane.setFitToHeight(true);
                    scrollPane.setStyle("-fx-background-color:transparent;");
                    borderPane.setCenter(scrollPane);

                    System.out.println("History");
                }),

                createSidebarButton("🫁", "Donate Organs", () -> {

                    System.out.println("Organ Donation");
                    DonateOrganView organView = new DonateOrganView();
                    ScrollPane scrollPane = new ScrollPane(organView.getView(userEmail));
                    scrollPane.setFitToWidth(true);
                    scrollPane.setFitToHeight(true);
                    scrollPane.setStyle("-fx-background-color:transparent;");
                    borderPane.setCenter(scrollPane);

                }),

                createSidebarButton("➕", "Request Organ", () -> {
                    System.out.println("Request organs");
                    RequestOrganView requestOrganView = new RequestOrganView();

                    borderPane.setCenter(requestOrganView.getView(userEmail));
                }),

                createSidebarButton("🏥", "Hospital Schemes", () -> {
                    System.out.println("hospital Schemes");
                    HospitalSchemesView view = new HospitalSchemesView();

                    ScrollPane sc = new ScrollPane(view.getView());
                    sc.setFitToHeight(true);
                    sc.setFitToWidth(true);
                    sc.setStyle("-fx-background-color: transparent");
                    borderPane.setCenter(sc);
                }),
                createSidebarButton("⚙", "Settings", () -> {
                    System.out.println("Settings");
                    SettingView sView = new SettingView();
                    ScrollPane sc = new ScrollPane(sView.getView(LoginPageScene, myStage, userEmail));

                    sc.setFitToHeight(true);
                    sc.setFitToWidth(true);
                    sc.setStyle("-fx-background-color: transparent");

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
        // logoutButton.setOnAction(e -> System.out.println("Logout clicked"));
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
        homeIcon.setStyle("-fx-font-size:  20px; -fx-text-fill: #2F80ED");

        currentPathLabel = new Label(" /  Home");
        currentPathLabel.setStyle("-fx-font-size: 18px; -fx-text-fill: #333333; -fx-font-weight: bold");

        homeIcon.setOnMouseClicked(e -> {
            currentPathLabel.setText(" / Home");
            System.out.println("Navigated to HomePage");
            Patient_home_page phome = new Patient_home_page();
            borderPane.setCenter(phome.createScene(borderPane, userEmail));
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

    public VBox createDashBoardContent(Map<String, Object> myMap) {
        Text t1 = new Text("Hii from kuldeep");
        VBox vb = new VBox(t1);
        vb.setStyle("-fx-background-color:blue");
        vb.setPrefHeight(700);
        return vb;
    }

    public VBox createAppointMentContent() {
        Text t1 = new Text("Hii from Harshal");
        VBox vb = new VBox(t1);
        vb.setStyle("-fx-background-color:red");
        vb.setPrefHeight(700);
        return vb;
    }
}
