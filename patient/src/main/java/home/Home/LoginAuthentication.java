package home.Home;

import java.util.List;
import java.util.Map;

import home.Admin.AdminHomePage;
import home.Ambulance_Login_Side.AmbulanceHomePage;
import home.Doctors_Login_Side.DoctorHomePage;
import home.Pharmacy_Login_Side.PharmacyHomePage;
import home.controller.FirebaseAuthController;
import home.controller.LoginAuthController;
import home.dao.FirebaseDoctor;
import home.dao.FirebasePatient;
import javafx.geometry.*;
import javafx.scene.Cursor;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class LoginAuthentication {

    String UserType, userEmail, password, User_Email;
    Stage primaryStage;
    Scene LoginPageScene, SignupAPgeScene;

    Stage myStage;

    Scene doctorHomePageScene, patientHomePageScene, pharmacyHomePageScene,
            ambulanceHomePageScene, adminHomePageScene;

    public void setLoginPageScene(Scene myScene) {
        this.LoginPageScene = myScene;
    }

    public void setLoginPageStage(Stage myStage, String UserType) {
        this.primaryStage = myStage;
        this.myStage = myStage;
        this.UserType = UserType;
    }

    FirebaseAuthController authController = new FirebaseAuthController();

    public Parent getView(Runnable back) {
        Button backButton = new Button("back");
        backButton.setTranslateY(-370);
        backButton.setTranslateX(-420);

        backButton.setStyle("-fx-background-color: #5a67d8; -fx-text-fill: white;");
        backButton.setCursor(Cursor.DEFAULT);

        backButton.setOnAction(e -> back.run());

        Image backgroundImage = new Image("/Assets/loginAuthenticationImages/img1.jpg");
        BackgroundImage bgImage = new BackgroundImage(
                backgroundImage,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER,
                new BackgroundSize(100, 100, true, true, false, true));

        ImageView hospitalImage = new ImageView(new Image("file:Screenshot 2025-07-03 233150.png"));
        hospitalImage.setFitHeight(600);
        hospitalImage.setPreserveRatio(true);

        StackPane imagePane = new StackPane(backButton, hospitalImage);
        imagePane.setPrefWidth(950);
        imagePane.setAlignment(Pos.CENTER);

        Label logo = new Label("CareNexus");
        logo.setFont(Font.font("Arial", 35));
        logo.setTextFill(Color.BLACK);
        logo.setStyle("-fx-font-weight: bold;");

        Label loginLabel = new Label("Login");
        loginLabel.setFont(Font.font("Arial", 25));
        loginLabel.setTextFill(Color.BLACK);

        Label emailLabel = new Label("Your email *");
        emailLabel.setFont(Font.font("Arial", 14));
        emailLabel.setStyle("-fx-font-weight: bold;");
        TextField emailField = new TextField();

        User_Email = emailField.getText();

        emailField.setPromptText("Enter your email");
        emailField.setFont(Font.font(14));
        emailField.setPrefWidth(250);

        Label passwordLabel = new Label("Your password *");
        passwordLabel.setFont(Font.font("Arial", 14));
        passwordLabel.setStyle("-fx-font-weight: bold;");
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Enter password");
        passwordField.setFont(Font.font(14));
        passwordField.setPrefWidth(250);

        Hyperlink forgotPassword = new Hyperlink("Forgot password?");
        forgotPassword.setFont(Font.font(12));

        Label errorLabel = new Label(); // 🔴 Firebase error display label
        errorLabel.setTextFill(Color.RED);
        errorLabel.setFont(Font.font("Arial", 13));
        errorLabel.setVisible(false);

        Button loginButton = new Button("Login");
        loginButton.setPrefWidth(250);
        loginButton.setFont(Font.font(14));
        loginButton.setStyle("-fx-background-color: #5a67d8; -fx-text-fill: white;");
        loginButton.setOnMouseEntered(e -> {
            loginButton.setStyle("-fx-background-color: #434190; -fx-text-fill: white;");
            loginButton.setCursor(Cursor.HAND);
        });
        loginButton.setOnMouseExited(e -> {
            loginButton.setStyle("-fx-background-color: #5a67d8; -fx-text-fill: white;");
            loginButton.setCursor(Cursor.DEFAULT);
        });

        loginButton.setOnAction(e -> {
            String email = emailField.getText().trim();
            String password = passwordField.getText().trim();

            if (email.isEmpty() || password.isEmpty()) {
                errorLabel.setText("Please enter both email and password.");
                errorLabel.setVisible(true);
                return;
            }

            LoginAuthController lg = new LoginAuthController();
            boolean success = lg.loginWithEmailAndPassword(email, password);

            if (success) {
                userEmail = email;
                errorLabel.setVisible(false);

                switch (UserType) {
                    case "Patient":
                        initializePatient();
                        myStage.setScene(patientHomePageScene);
                        break;
                    case "Doctor":

                        // new FirebaseDoctor().addSignUpData(signUpData);

                        System.out.println("Profile");

                        Map<String, String> myMap = new FirebaseDoctor().fetchDoctorProfileData(userEmail);

                        System.out.println("--------------------------MYMAP : " + myMap);
                        initializeDoctor(myMap);
                        myStage.setScene(doctorHomePageScene);
                        break;
                    case "Pharmacy":
                        initializePharmacy();
                        myStage.setScene(pharmacyHomePageScene);
                        break;
                    case "Ambulance":
                        initializeAmbulance();
                        myStage.setScene(ambulanceHomePageScene);
                        break;
                    case "Admin":
                        initializeAdmin();
                        myStage.setScene(adminHomePageScene);
                        break;
                    default:
                        showAlert(Alert.AlertType.ERROR, "Login Error", "Unknown user type.");
                        break;
                }
                emailField.clear();
                passwordField.clear();
            } else {
                errorLabel.setText(lg.getLastErrorMessage());
                errorLabel.setVisible(true);
            }
        });

        // Enable ENTER key to trigger login
        passwordField.setOnAction(e -> loginButton.fire());
        emailField.setOnAction(e -> loginButton.fire());

        Button signupButton = new Button("Not registered? Signup");
        signupButton.setPrefWidth(250);
        signupButton.setFont(Font.font(14));
        signupButton.setStyle("-fx-background-color: #5a67d8; -fx-text-fill: white;");
        signupButton.setOnMouseEntered(e -> {
            signupButton.setStyle("-fx-background-color: #434190; -fx-text-fill: white;");
            signupButton.setCursor(Cursor.HAND);
        });
        signupButton.setOnMouseExited(e -> {
            signupButton.setStyle("-fx-background-color: #5a67d8; -fx-text-fill: white;");
            signupButton.setCursor(Cursor.DEFAULT);
        });

        signupButton.setOnAction(e -> {
            initializeSignupPage();
            primaryStage.setScene(SignupAPgeScene);
        });

        ImageView imageView1 = new ImageView(new Image("/Assets/loginAuthenticationImages/Google.png"));
        ImageView imageView2 = new ImageView(new Image("/Assets/loginAuthenticationImages/Facebook.png"));
        ImageView imageView3 = new ImageView(new Image("/Assets/loginAuthenticationImages/Twitter.png"));

        double iconWidth = 40, iconHeight = 40;
        for (ImageView iv : new ImageView[] { imageView1, imageView2, imageView3 }) {
            iv.setFitWidth(iconWidth);
            iv.setFitHeight(iconHeight);
            iv.setPreserveRatio(true);
        }

        HBox hbox = new HBox(20, imageView1, imageView2, imageView3);
        hbox.setAlignment(Pos.CENTER);
        hbox.setPadding(new Insets(25, 0, 0, 0));

        VBox form = new VBox(10,
                logo,
                loginLabel,
                emailLabel, emailField,
                passwordLabel, passwordField,
                forgotPassword,
                loginButton,
                signupButton,
                errorLabel,
                hbox);

        form.setAlignment(Pos.TOP_LEFT);
        form.setPadding(new Insets(50));
        form.setMaxWidth(380);
        form.setMaxHeight(500);
        form.setStyle(
                "-fx-background-color: rgba(255,255,255,0.95);" +
                        "-fx-border-color:rgb(41, 143, 244);" +
                        "-fx-border-width: 2;" +
                        "-fx-border-radius: 8;" +
                        "-fx-background-radius: 8;");
        form.setEffect(new DropShadow(15, Color.rgb(0, 0, 0, 0.3)));

        StackPane formPane = new StackPane(form);
        formPane.setAlignment(Pos.CENTER);
        formPane.setPrefWidth(500);

        HBox root = new HBox(imagePane, formPane);
        root.setPrefSize(1440, 830);
        root.setBackground(new Background(bgImage));
        root.setAlignment(Pos.CENTER_LEFT);

        return root;
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void initializeSignupPage() {
        SignUpAuthentication page = new SignUpAuthentication();
        page.setSignUpPageStage(primaryStage, UserType);
        SignupAPgeScene = new Scene(page.getView(this::LoginhandleBackButton), 1440, 830);
        page.setSignUpPageScene(SignupAPgeScene, LoginPageScene);
    }

    private void LoginhandleBackButton() {

        primaryStage.setScene(LoginPageScene);
    }

    private void initializePatient() {
        Home page = new Home();

        FirebasePatient firebasePatient = new FirebasePatient();
        String url = null;
        try {
            List<Map<String, Object>> fb = firebasePatient.patientRegistrationDataFetch();
            Map<String, Object> obj = fb.get(0);
            url = (String) obj.get("imageUrl");
            System.out.println("------------------------------->" + url);

        } catch (Exception e) {
            e.printStackTrace();
        }

        page.setpatientHomePageStage(myStage, UserType, userEmail);
        patientHomePageScene = new Scene(page.Patient_getView(this::LoginhandleBackButton), 1440, 730);
        page.setpatientHomePageScene(patientHomePageScene, LoginPageScene);
    }

    private void initializeDoctor(Map<String, String> myMap) {
        DoctorHomePage page = new DoctorHomePage();
        page.setDoctorHomePageStage(myStage, UserType, userEmail);
        doctorHomePageScene = new Scene(page.doctor_getView(this::LoginhandleBackButton, myMap, "Login"), 1440, 730);
        page.setDoctorHomePageScene(doctorHomePageScene, LoginPageScene);
    }

    private void initializePharmacy() {
        PharmacyHomePage page = new PharmacyHomePage();
        page.setpharmacyHomePageStage(myStage, UserType, userEmail);
        pharmacyHomePageScene = new Scene(page.pharmacy_getView(this::LoginhandleBackButton), 1440, 730);
        page.setpharmacyHomePageScene(pharmacyHomePageScene, LoginPageScene);
    }

    private void initializeAmbulance() {
        AmbulanceHomePage page = new AmbulanceHomePage();
        page.setAmbulanceHomePageStage(myStage, UserType, userEmail);
        ambulanceHomePageScene = new Scene(page.createAmbulanceHomePage(this::LoginhandleBackButton), 1440, 830);
        page.setAmbulanceHomePageScene(ambulanceHomePageScene, LoginPageScene);
    }

    private void initializeAdmin() {

        AdminHomePage admin = new AdminHomePage();
        admin.setAmbulanceHomePageStage(myStage, UserType, userEmail);
        adminHomePageScene = new Scene(admin.createAmbulanceHomePage(this::LoginhandleBackButton), 1440, 730);
        admin.setAmbulanceHomePageScene(adminHomePageScene, LoginPageScene);

    }
}