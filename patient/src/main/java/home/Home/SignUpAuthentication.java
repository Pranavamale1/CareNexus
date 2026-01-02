// package home.Home;

// import java.util.HashMap;
// import java.util.Map;

// import home.Admin.Admin;
// import home.Admin.AdminHomePage;
// import home.Ambulance_Login_Side.AmbulanceHomePage;
// import home.Doctors_Login_Side.DoctorHomePage;
// import home.Pharmacy_Login_Side.PharmacyHomePage;
// import home.controller.FirebaseAuthController;
// import home.dao.FirebaseDoctor;
// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.Cursor;
// import javafx.scene.Parent;
// import javafx.scene.Scene;
// import javafx.scene.control.*;
// import javafx.scene.effect.DropShadow;
// import javafx.scene.image.Image;
// import javafx.scene.image.ImageView;
// import javafx.scene.layout.*;
// import javafx.scene.paint.Color;
// import javafx.scene.text.Font;
// import javafx.stage.Stage;

// public class SignUpAuthentication {

//         String UserType, userEmail;
//         Stage myStage;
//         TextField passLField ;
//          TextField emailField;
//          PasswordField passwordField;
//          PasswordField passwordField1;

//         Scene SignupPageScene, ambulanceScene, doctorHomePageScene, patientHomePageScene, pharmacyHomePageScene,
//                         ambulanceHomePageScene, adminHomePageScene, LoginPageScene;

//         public void setSignUpPageScene(Scene myScene, Scene LoginPageScene) {
//                 this.SignupPageScene = myScene;
//                 this.LoginPageScene = LoginPageScene;
//         }

//         public void setSignUpPageStage(Stage myStage, String UserType) {
//                 this.myStage = myStage;
//                 this.UserType = UserType;

//         }

//         public Parent getView(Runnable back) {
//                 System.out.println(UserType);

//                 Image backgroundImage = new Image("/Assets/loginAuthenticationImages/img1.jpg");
//                 BackgroundImage bgImage = new BackgroundImage(
//                                 backgroundImage,
//                                 BackgroundRepeat.NO_REPEAT,
//                                 BackgroundRepeat.NO_REPEAT,
//                                 BackgroundPosition.CENTER,
//                                 new BackgroundSize(100, 100, true, true, false, true));

//                 Label title = new Label("Signup Page");
//                 title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

//                 Label passLabel = new Label("Your username *");
//                 passLabel.setStyle("-fx-font-size: 15px; -fx-font-weight: bold;");
//                  passLField = new TextField();
//                 passLField.setPromptText("Enter your username");
//                 passLField.setFont(Font.font(14));
//                 passLField.setPrefWidth(250);

//                 Label emailLabel = new Label("Your Email *");
//                 emailLabel.setStyle("-fx-font-size: 15px; -fx-font-weight: bold;");
//                  emailField = new TextField();
//                 emailField.setPromptText("Enter your email");
//                 emailField.setFont(Font.font(14));
//                 emailField.setPrefWidth(250);

//                 Label passwordLabel = new Label("Your Password *");
//                 passwordLabel.setStyle("-fx-font-size: 15px; -fx-font-weight: bold;");
//                  passwordField = new PasswordField();
//                 passwordField.setPromptText("Enter password");
//                 passwordField.setFont(Font.font(14));
//                 passwordField.setPrefWidth(250);

//                 Label passwordLabel1 = new Label("Confirm Password *");
//                 passwordLabel1.setStyle("-fx-font-size: 15px; -fx-font-weight: bold;");
//                  passwordField1 = new PasswordField();
//                 passwordField1.setPromptText("Enter password");
//                 passwordField1.setFont(Font.font(14));
//                 passwordField1.setPrefWidth(250);

//                 Label errorLabel = new Label();
//                 errorLabel.setTextFill(Color.RED);
//                 errorLabel.setStyle("-fx-text-fill: red; -fx-font-size: 15px;");

//                 Button registerButton = new Button("SignUp");
//                 registerButton.setPrefWidth(250);
//                 registerButton.setFont(Font.font(14));
//                 registerButton.setStyle("-fx-background-color: #5a67d8; -fx-text-fill: white;");
//                 registerButton.setOnMouseEntered(e -> {
//                         registerButton.setStyle("-fx-background-color: #434190; -fx-text-fill: white;");
//                         registerButton.setCursor(Cursor.HAND);
//                 });
//                 registerButton.setOnMouseExited(e -> {
//                         registerButton.setStyle("-fx-background-color: #5a67d8; -fx-text-fill: white;");
//                         registerButton.setCursor(Cursor.DEFAULT);
//                 });

//                 Button registerButton1 = new Button("Already have an account? Login");
//                 registerButton1.setPrefWidth(250);
//                 registerButton1.setFont(Font.font(14));
//                 registerButton1.setStyle("-fx-background-color: #5a67d8; -fx-text-fill: white;");
//                 registerButton1.setOnMouseEntered(e -> {
//                         registerButton1.setStyle("-fx-background-color: #434190; -fx-text-fill: white;");
//                         registerButton1.setCursor(Cursor.HAND);
//                 });
//                 registerButton1.setOnMouseExited(e -> {
//                         registerButton1.setStyle("-fx-background-color: #5a67d8; -fx-text-fill: white;");
//                         registerButton1.setCursor(Cursor.DEFAULT);
//                 });
//                 registerButton1.setOnAction(e -> {
//                         myStage.setScene(LoginPageScene);
//                         System.out.println("Going Back To Login");
//                 });

//                 Image image1 = new Image("/Assets/loginAuthenticationImages/Google.png");
//                 Image image2 = new Image("/Assets/loginAuthenticationImages/Facebook.png");
//                 Image image3 = new Image("/Assets/loginAuthenticationImages/Twitter.png");

//                 ImageView imageView1 = new ImageView(image1);
//                 ImageView imageView2 = new ImageView(image2);
//                 ImageView imageView3 = new ImageView(image3);

//                 double iconWidth = 40;
//                 double iconHeight = 40;

//                 imageView1.setFitHeight(iconHeight);
//                 imageView1.setFitWidth(iconWidth);
//                 imageView2.setFitHeight(iconHeight);
//                 imageView2.setFitWidth(iconWidth);
//                 imageView3.setFitHeight(iconHeight);
//                 imageView3.setFitWidth(iconWidth);

//                 imageView1.setPreserveRatio(true);
//                 imageView2.setPreserveRatio(true);
//                 imageView3.setPreserveRatio(true);

//                 HBox hbox = new HBox(20);
//                 hbox.getChildren().addAll(imageView1, imageView2, imageView3);
//                 hbox.setAlignment(Pos.CENTER);
//                 hbox.setPadding(new Insets(25, 0, 0, 0));

//                 VBox form = new VBox(10, title, passLabel, passLField, emailLabel, emailField,
//                                 passwordLabel, passwordField, passwordLabel1, passwordField1, registerButton,
//                                 registerButton1, hbox);
//                 form.setAlignment(Pos.TOP_LEFT);
//                 form.setPadding(new Insets(50));
//                 form.setMaxWidth(380);
//                 form.setMaxHeight(500);
//                 form.setStyle(
//                                 "-fx-background-color: rgba(255,255,255,0.95);" +
//                                                 "-fx-border-color:rgb(41, 143, 244);" +
//                                                 "-fx-border-width: 2;" +
//                                                 "-fx-border-radius: 8;" +
//                                                 "-fx-background-radius: 8;");

//                 DropShadow shadow = new DropShadow();
//                 shadow.setOffsetX(10);
//                 shadow.setOffsetY(10);
//                 shadow.setRadius(15);
//                 shadow.setColor(Color.rgb(0, 0, 0, 0.3));
//                 form.setEffect(shadow);

//                 StackPane formPane = new StackPane(form);
//                 formPane.setAlignment(Pos.CENTER);
//                 formPane.setPrefWidth(500);

//                 HBox root = new HBox(formPane);
//                 root.setPrefSize(1440, 830);
//                 root.setBackground(new Background(bgImage));
//                 root.setAlignment(Pos.CENTER_RIGHT);

//                 registerButton.setOnAction(e -> {
//                         String email = emailField.getText().trim();
//                         String username = passLField.getText().trim();
//                         String password = passwordField.getText().trim();
//                         String confirmPassword = passwordField1.getText().trim();
//                         String userEmail = emailField.getText().trim();

//                         // Email format validation
//                         if (email.isEmpty() || !email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
//                                 errorLabel.setText("⚠ Please enter a valid email address.");
//                                 if (!form.getChildren().contains(errorLabel)) {
//                                         form.getChildren().add(errorLabel);
//                                 }
//                                 return; // stop execution
//                         }

//                         // Password confirmation check (optional)
//                         if (!password.equals(confirmPassword)) {
//                                 errorLabel.setText("⚠ Passwords do not match.");
//                                 if (!form.getChildren().contains(errorLabel)) {
//                                         form.getChildren().add(errorLabel);
//                                 }
//                                 return;
//                         }

//                         FirebaseAuthController fb = new FirebaseAuthController();
//                         boolean success = fb.signUpWithEmailAndPassword(email, password);

//                         if (success) {
//                                 System.out.println("✅ Successful Signup Authentication");
//                                 Alert alert = new Alert(Alert.AlertType.INFORMATION, "Registered successfully!");
//                                 alert.showAndWait();

//                                 switch (UserType) {
//                                         case "Patient":
//                                                 initializePatient(userEmail);
//                                                 myStage.setScene(patientHomePageScene);
//                                                 break;
//                                         case "Doctor":
//                                                 Map<String,String> signUpData=new HashMap<>();
//                                                 signUpData.put("userName",passLField.getText() );
//                                                 signUpData.put("email",emailField.getText() );
//                                                 signUpData.put("password", passwordField.getText());
//                                                 signUpData.put("confirmPassword", passwordField1.getText());

//                                                 new FirebaseDoctor().addSignUpData(signUpData);

//                                                         System.out.println("Profile");

//                                                 Map<String, String> myMap = new FirebaseDoctor().fetchDoctorProfileData(userEmail);
//                                                 initializeDoctor(userEmail,myMap);
//                                                 myStage.setScene(doctorHomePageScene);
//                                                 break;
//                                         case "Pharmacy":
//                                                 initializePharmacy(userEmail);
//                                                 myStage.setScene(pharmacyHomePageScene);
//                                                 break;
//                                         case "Ambulance":
//                                                 initializeAmbulance(userEmail);
//                                                 myStage.setScene(ambulanceScene);
//                                                 break;
//                                         case "Admin":
//                                                 initializeAdmin();
//                                                 myStage.setScene(adminHomePageScene);
//                                                 break;
//                                         default:
//                                                 System.out.println("Unknown user type");
//                                 }
//                         } else {
//                                 errorLabel.setText("⚠ Email already exists. Try another.");
//                                 if (!form.getChildren().contains(errorLabel)) {
//                                         form.getChildren().add(errorLabel);
//                                 }
//                         }
//                 });

//                 return root;
//         }

//         private void initializePatient(String userEmail) {
//                 Home page = new Home();
//                 page.setpatientHomePageStage(myStage, UserType, userEmail);
//                 patientHomePageScene = new Scene(page.Patient_getView(this::SignUpHandleBackButton), 1440, 730);
//                 page.setpatientHomePageScene(patientHomePageScene, LoginPageScene);
//         }

//         private void initializeDoctor(String userEmail,Map<String, String> myMap ) {
//                 DoctorHomePage page = new DoctorHomePage();
//                 page.setDoctorHomePageStage(myStage, UserType, userEmail);
//                 doctorHomePageScene = new Scene(page.doctor_getView(this::SignUpHandleBackButton,myMap,"Signup"), 1440, 730);
//                 page.setDoctorHomePageScene(doctorHomePageScene, LoginPageScene);
//         }

//         private void initializePharmacy(String userEmail) {
//                 PharmacyHomePage page = new PharmacyHomePage();
//                 page.setpharmacyHomePageStage(myStage, UserType, userEmail);
//                 pharmacyHomePageScene = new Scene(page.pharmacy_getView(this::SignUpHandleBackButton), 1440, 730);
//                 page.setpharmacyHomePageScene(pharmacyHomePageScene, LoginPageScene);
//         }

//         private void initializeAmbulance(String userEmail) {
//                 AmbulanceHomePage page = new AmbulanceHomePage();
//                 page.setAmbulanceHomePageStage(myStage, UserType, userEmail);
//                 ambulanceScene = new Scene(page.createAmbulanceHomePage(this::SignUpHandleBackButton), 1440, 830);
//                 page.setAmbulanceHomePageScene(ambulanceScene, LoginPageScene);
//         }

//         private void initializeAdmin() {

//                 AdminHomePage admin = new AdminHomePage();
//                 admin.setAmbulanceHomePageStage(myStage, UserType, userEmail);
//                 adminHomePageScene = new Scene(admin.createAmbulanceHomePage(this::SignUpHandleBackButton), 1440, 730);
//                 admin.setAmbulanceHomePageScene(adminHomePageScene, LoginPageScene);

//         }

//         private void SignUpHandleBackButton() {

//                 myStage.setScene(LoginPageScene);
//         }
// }

/*
package home.Home;

import javafx.util.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;

import home.Admin.Admin;
import home.Admin.AdminHomePage;
import home.Ambulance_Login_Side.AmbulanceHomePage;
import home.Doctors_Login_Side.DoctorHomePage;
import home.Pharmacy_Login_Side.PharmacyHomePage;
import home.controller.FirebaseAuthController;
import home.dao.FirebaseDoctor;
import javafx.animation.PauseTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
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

public class SignUpAuthentication {
        public static final String ACCOUNT_SID = "TWILIO_ACCOUNT_SID_REDACTED";
        public static final String AUTH_TOKEN = "432d005f9e537682af77759480cf0243";
        String UserType, userEmail;
        Stage myStage;
        TextField passLField;
        TextField emailField;
        TextField contactField;
        PasswordField passwordField;
        PasswordField passwordField1;

        Scene SignupPageScene, ambulanceScene, doctorHomePageScene, patientHomePageScene, pharmacyHomePageScene,
                        ambulanceHomePageScene, adminHomePageScene, LoginPageScene;

        public static String authenticate(String phoneNumber) {
                Twilio.init(ACCOUNT_SID, AUTH_TOKEN);
                int otp = new Random().nextInt(100000, 999999);
                Message message = Message.creator(
                                new com.twilio.type.PhoneNumber(phoneNumber),
                                new com.twilio.type.PhoneNumber("‪+18565021659‬"),
                                "Your OTP is " + otp)
                                .create();
                System.out.println(message.getSid());
                return Integer.toString(otp);
        }

        public void setSignUpPageScene(Scene myScene, Scene LoginPageScene) {
                this.SignupPageScene = myScene;
                this.LoginPageScene = LoginPageScene;
        }

        public void setSignUpPageStage(Stage myStage, String UserType) {
                this.myStage = myStage;
                this.UserType = UserType;

        }

        public Parent getView(Runnable back) {
                System.out.println(UserType);

                Image backgroundImage = new Image("/Assets/loginAuthenticationImages/img1.jpg");
                BackgroundImage bgImage = new BackgroundImage(
                                backgroundImage,
                                BackgroundRepeat.NO_REPEAT,
                                BackgroundRepeat.NO_REPEAT,
                                BackgroundPosition.CENTER,
                                new BackgroundSize(100, 100, true, true, false, true));

                Label title = new Label("Signup Page");
                title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

                Label passLabel = new Label("Your username *");
                passLabel.setStyle("-fx-font-size: 15px; -fx-font-weight: bold;");
                passLField = new TextField();
                passLField.setPromptText("Enter your username");
                passLField.setFont(Font.font(14));
                passLField.setPrefWidth(250);

                Label emailLabel = new Label("Your Email *");
                emailLabel.setStyle("-fx-font-size: 15px; -fx-font-weight: bold;");
                emailField = new TextField();
                emailField.setPromptText("Enter your email");
                emailField.setFont(Font.font(14));
                emailField.setPrefWidth(250);

                Label passwordLabel = new Label("Your Password *");
                passwordLabel.setStyle("-fx-font-size: 15px; -fx-font-weight: bold;");
                passwordField = new PasswordField();
                passwordField.setPromptText("Enter password");
                passwordField.setFont(Font.font(14));
                passwordField.setPrefWidth(250);

                Label passwordLabel1 = new Label("Confirm Password *");
                passwordLabel1.setStyle("-fx-font-size: 15px; -fx-font-weight: bold;");
                passwordField1 = new PasswordField();
                passwordField1.setPromptText("Enter password");
                passwordField1.setFont(Font.font(14));
                passwordField1.setPrefWidth(250);

                Label ContactLabel = new Label("Your Contact *");
                ContactLabel.setStyle("-fx-font-size: 15px; -fx-font-weight: bold;");

                contactField = new TextField();
                contactField.setPromptText("Enter your contact number");
                contactField.setFont(Font.font(14));
                contactField.setPrefWidth(250);

                TextField enterOtp = new TextField();
                enterOtp.setPromptText("Enter OTP");

                Button sendOTPButton = new Button("Send OTP");
                sendOTPButton.setStyle("-fx-background-color: #5a67d8; -fx-text-fill: white;");

                Button verifyButton = new Button("Verify OTP");
                verifyButton.setStyle("-fx-background-color: green; -fx-text-fill: white;");
                sendOTPButton.setOnAction(e -> {
                        String otp = authenticate(contactField.getText().trim());
                        verifyButton.setOnAction(event -> {
                                String input = enterOtp.getText().trim();
                                if (otp.equals(input)) {
                                        System.out.println("OTP Verified Successfully");
                                        enterOtp.setStyle("-fx-border-color: green; -fx-border-width: 2px;");
                                } else {
                                        enterOtp.setStyle("-fx-border-color: red; -fx-border-width: 2px;");

                                        // Use PauseTransition to delay style reset without blocking UI
                                        PauseTransition pause = new PauseTransition(Duration.seconds(1));
                                        pause.setOnFinished(f -> {
                                                enterOtp.setStyle("-fx-border-color: transparent;");
                                                System.out.println("Invalid OTP");
                                        });
                                        pause.play();
                                }

                        });
                });

                Label errorLabel = new Label();
                errorLabel.setTextFill(Color.RED);
                errorLabel.setStyle("-fx-text-fill: red; -fx-font-size: 15px;");

                Button registerButton = new Button("SignUp");
                registerButton.setPrefWidth(250);
                registerButton.setFont(Font.font(14));
                registerButton.setStyle("-fx-background-color: #5a67d8; -fx-text-fill: white;");
                registerButton.setOnMouseEntered(e -> {
                        registerButton.setStyle("-fx-background-color: #434190; -fx-text-fill: white;");
                        registerButton.setCursor(Cursor.HAND);
                });
                registerButton.setOnMouseExited(e -> {
                        registerButton.setStyle("-fx-background-color: #5a67d8; -fx-text-fill: white;");
                        registerButton.setCursor(Cursor.DEFAULT);
                });

                Button registerButton1 = new Button("Already have an account? Login");
                registerButton1.setPrefWidth(250);
                registerButton1.setFont(Font.font(14));
                registerButton1.setStyle("-fx-background-color: #5a67d8; -fx-text-fill: white;");
                registerButton1.setOnMouseEntered(e -> {
                        registerButton1.setStyle("-fx-background-color: #434190; -fx-text-fill: white;");
                        registerButton1.setCursor(Cursor.HAND);
                });
                registerButton1.setOnMouseExited(e -> {
                        registerButton1.setStyle("-fx-background-color: #5a67d8; -fx-text-fill: white;");
                        registerButton1.setCursor(Cursor.DEFAULT);
                });
                registerButton1.setOnAction(e -> {
                        myStage.setScene(LoginPageScene);
                        System.out.println("Going Back To Login");
                });

                Image image1 = new Image("/Assets/loginAuthenticationImages/Google.png");
                Image image2 = new Image("/Assets/loginAuthenticationImages/Facebook.png");
                Image image3 = new Image("/Assets/loginAuthenticationImages/Twitter.png");

                ImageView imageView1 = new ImageView(image1);
                ImageView imageView2 = new ImageView(image2);
                ImageView imageView3 = new ImageView(image3);

                double iconWidth = 40;
                double iconHeight = 40;

                imageView1.setFitHeight(iconHeight);
                imageView1.setFitWidth(iconWidth);
                imageView2.setFitHeight(iconHeight);
                imageView2.setFitWidth(iconWidth);
                imageView3.setFitHeight(iconHeight);
                imageView3.setFitWidth(iconWidth);

                imageView1.setPreserveRatio(true);
                imageView2.setPreserveRatio(true);
                imageView3.setPreserveRatio(true);

                HBox hbox = new HBox(20);
                hbox.getChildren().addAll(imageView1, imageView2, imageView3);
                hbox.setAlignment(Pos.CENTER);
                hbox.setPadding(new Insets(25, 0, 0, 0));

                VBox form = new VBox(10, title, passLabel, passLField, emailLabel, emailField,
                                passwordLabel, passwordField, passwordLabel1, passwordField1, ContactLabel,
                                contactField, sendOTPButton, enterOtp, verifyButton, registerButton,
                                registerButton1, hbox);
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

                DropShadow shadow = new DropShadow();
                shadow.setOffsetX(10);
                shadow.setOffsetY(10);
                shadow.setRadius(15);
                shadow.setColor(Color.rgb(0, 0, 0, 0.3));
                form.setEffect(shadow);

                StackPane formPane = new StackPane(form);
                formPane.setAlignment(Pos.CENTER);
                formPane.setPrefWidth(500);

                HBox root = new HBox(formPane);
                root.setPrefSize(1440, 930);
                root.setBackground(new Background(bgImage));
                root.setAlignment(Pos.CENTER_RIGHT);

                registerButton.setOnAction(e -> {
                        String email = emailField.getText().trim();
                        String username = passLField.getText().trim();
                        String password = passwordField.getText().trim();
                        String confirmPassword = passwordField1.getText().trim();
                        String userEmail = emailField.getText().trim();

                        // Email format validation
                        if (email.isEmpty() || !email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
                                errorLabel.setText("⚠ Please enter a valid email address.");
                                if (!form.getChildren().contains(errorLabel)) {
                                        form.getChildren().add(errorLabel);
                                }
                                return; // stop execution
                        }

                        // Password confirmation check (optional)
                        if (!password.equals(confirmPassword)) {
                                errorLabel.setText("⚠ Passwords do not match.");
                                if (!form.getChildren().contains(errorLabel)) {
                                        form.getChildren().add(errorLabel);
                                }
                                return;
                        }

                        FirebaseAuthController fb = new FirebaseAuthController();
                        boolean success = fb.signUpWithEmailAndPassword(email, password);

                        if (success) {
                                System.out.println("✅ Successful Signup Authentication");
                                Alert alert = new Alert(Alert.AlertType.INFORMATION, "Registered successfully!");
                                alert.showAndWait();

                                switch (UserType) {
                                        case "Patient":
                                                initializePatient(userEmail);
                                                myStage.setScene(patientHomePageScene);
                                                break;
                                        case "Doctor":
                                                Map<String, String> signUpData = new HashMap<>();
                                                signUpData.put("userName", passLField.getText());
                                                signUpData.put("email", emailField.getText());
                                                signUpData.put("password", passwordField.getText());
                                                signUpData.put("confirmPassword", passwordField1.getText());

                                                new FirebaseDoctor().addSignUpData(signUpData);

                                                System.out.println("Profile");

                                                Map<String, String> myMap = new FirebaseDoctor()
                                                                .fetchDoctorProfileData(userEmail);
                                                initializeDoctor(userEmail, myMap);
                                                myStage.setScene(doctorHomePageScene);
                                                break;
                                        case "Pharmacy":
                                                initializePharmacy(userEmail);
                                                myStage.setScene(pharmacyHomePageScene);
                                                break;
                                        case "Ambulance":
                                                initializeAmbulance(userEmail);
                                                myStage.setScene(ambulanceScene);
                                                break;
                                        case "Admin":
                                                initializeAdmin();
                                                myStage.setScene(adminHomePageScene);
                                                break;
                                        default:
                                                System.out.println("Unknown user type");
                                }
                        } else {
                                errorLabel.setText("⚠ Email already exists. Try another.");
                                if (!form.getChildren().contains(errorLabel)) {
                                        form.getChildren().add(errorLabel);
                                }
                        }
                });

                return root;
        }

        private void initializePatient(String userEmail) {
                Home page = new Home();
                page.setpatientHomePageStage(myStage, UserType, userEmail);
                patientHomePageScene = new Scene(page.Patient_getView(this::SignUpHandleBackButton), 1440, 730);
                page.setpatientHomePageScene(patientHomePageScene, LoginPageScene);
        }

        private void initializeDoctor(String userEmail, Map<String, String> myMap) {
                DoctorHomePage page = new DoctorHomePage();
                page.setDoctorHomePageStage(myStage, UserType, userEmail);
                doctorHomePageScene = new Scene(page.doctor_getView(this::SignUpHandleBackButton, myMap, "Signup"),
                                1440, 730);
                page.setDoctorHomePageScene(doctorHomePageScene, LoginPageScene);
        }

        private void initializePharmacy(String userEmail) {
                PharmacyHomePage page = new PharmacyHomePage();
                page.setpharmacyHomePageStage(myStage, UserType, userEmail);
                pharmacyHomePageScene = new Scene(page.pharmacy_getView(this::SignUpHandleBackButton), 1440, 730);
                page.setpharmacyHomePageScene(pharmacyHomePageScene, LoginPageScene);
        }

        private void initializeAmbulance(String userEmail) {
                AmbulanceHomePage page = new AmbulanceHomePage();
                page.setAmbulanceHomePageStage(myStage, UserType, userEmail);
                ambulanceScene = new Scene(page.createAmbulanceHomePage(this::SignUpHandleBackButton), 1440, 830);
                page.setAmbulanceHomePageScene(ambulanceScene, LoginPageScene);
        }

        private void initializeAdmin() {

                AdminHomePage admin = new AdminHomePage();
                admin.setAmbulanceHomePageStage(myStage, UserType, userEmail);
                adminHomePageScene = new Scene(admin.createAmbulanceHomePage(this::SignUpHandleBackButton), 1440, 730);
                admin.setAmbulanceHomePageScene(adminHomePageScene, LoginPageScene);

        }

        private void SignUpHandleBackButton() {

                myStage.setScene(LoginPageScene);
        }
}*/

package home.Home;

// import javafx.util.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;

// import home.Admin.Admin;
import home.Admin.AdminHomePage;
import home.Ambulance_Login_Side.AmbulanceHomePage;
import home.Doctors_Login_Side.DoctorHomePage;
import home.Pharmacy_Login_Side.PharmacyHomePage;
import home.controller.FirebaseAuthController;
import home.dao.FirebaseDoctor;
// import javafx.animation.PauseTransition;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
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

public class SignUpAuthentication {
        public static final String ACCOUNT_SID =System.getenv("TWILIO_ACCOUNT_SID");
        public static final String AUTH_TOKEN = System.getenv("TWILIO_AUTH_TOKEN");
        String UserType, userEmail;
        Stage myStage;
        TextField passLField;
        TextField emailField;
        TextField contactField;
        PasswordField passwordField;
        PasswordField passwordField1;
        boolean isvarified = false;

        Scene SignupPageScene, ambulanceScene, doctorHomePageScene, patientHomePageScene, pharmacyHomePageScene,
                        ambulanceHomePageScene, adminHomePageScene, LoginPageScene;

        public static String authenticate(String phoneNumber) {
                Twilio.init(ACCOUNT_SID, AUTH_TOKEN);
                int otp = new Random().nextInt(100000, 999999);
                Message message = Message.creator(
                                new com.twilio.type.PhoneNumber(phoneNumber),
                                new com.twilio.type.PhoneNumber("‪‪+18565021659‬‬"),
                                "Your OTP is " + otp)
                                .create();
                System.out.println(message.getSid());
                return Integer.toString(otp);
        }

        public void setSignUpPageScene(Scene myScene, Scene LoginPageScene) {
                this.SignupPageScene = myScene;
                this.LoginPageScene = LoginPageScene;
        }

        public void setSignUpPageStage(Stage myStage, String UserType) {
                this.myStage = myStage;
                this.UserType = UserType;

        }

        public Parent getView(Runnable back) {
                System.out.println(UserType);

                Image backgroundImage = new Image("/Assets/loginAuthenticationImages/img1.jpg");
                BackgroundImage bgImage = new BackgroundImage(
                                backgroundImage,
                                BackgroundRepeat.NO_REPEAT,
                                BackgroundRepeat.NO_REPEAT,
                                BackgroundPosition.CENTER,
                                new BackgroundSize(100, 100, true, true, false, true));

                Label title = new Label("Signup Page");
                title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

                Label passLabel = new Label("Your username *");
                passLabel.setStyle("-fx-font-size: 15px; -fx-font-weight: bold;");
                passLField = new TextField();
                passLField.setPromptText("Enter your username");
                passLField.setFont(Font.font(14));
                passLField.setPrefWidth(250);

                Label emailLabel = new Label("Your Email *");
                emailLabel.setStyle("-fx-font-size: 15px; -fx-font-weight: bold;");
                emailField = new TextField();
                emailField.setPromptText("Enter your email");
                emailField.setFont(Font.font(14));
                emailField.setPrefWidth(250);

                Label passwordLabel = new Label("Your Password *");
                passwordLabel.setStyle("-fx-font-size: 15px; -fx-font-weight: bold;");
                passwordField = new PasswordField();
                passwordField.setPromptText("Enter password");
                passwordField.setFont(Font.font(14));
                passwordField.setPrefWidth(250);

                Label passwordLabel1 = new Label("Confirm Password *");
                passwordLabel1.setStyle("-fx-font-size: 15px; -fx-font-weight: bold;");
                passwordField1 = new PasswordField();
                passwordField1.setPromptText("Enter password");
                passwordField1.setFont(Font.font(14));
                passwordField1.setPrefWidth(250);

                Label ContactLabel = new Label("Your Contact *");
                ContactLabel.setStyle("-fx-font-size: 15px; -fx-font-weight: bold;");

                contactField = new TextField();
                contactField.setPromptText("Enter your contact number");
                contactField.setFont(Font.font(14));
                contactField.setPrefWidth(250);

                TextField enterOtp = new TextField();
                enterOtp.setPromptText("Enter OTP");

                Button sendOTPButton = new Button("Send OTP");
                sendOTPButton.setStyle("-fx-background-color: #5a67d8; -fx-text-fill: white;");

                Button verifyButton = new Button("Verify OTP");
                verifyButton.setStyle("-fx-background-color: green; -fx-text-fill: white;");

                Label toast = new Label();
                toast.setStyle("-fx-text-fill: red; -fx-font-size: 14px; -fx-font-weight: bold;");
                toast.setVisible(false);

                // public boolean isvarified=false;

                sendOTPButton.setOnAction(e -> {
                        String otp = authenticate(contactField.getText().trim());
                        // Label toast = new Label();
                        // toast.setStyle("-fx-text-fill: red; -fx-font-size: 14px; -fx-font-weight:
                        // bold;");
                        // toast.setVisible(false);

                        verifyButton.setOnAction(event -> {
                                String input = enterOtp.getText().trim();
                                if (otp.equals(input)) {
                                        isvarified = true;
                                        enterOtp.setStyle("-fx-border-color: green; -fx-border-width: 2px;");

                                } else {

                                        toast.setText("please enter valid OTP....!");
                                        toast.setVisible(true);

                                        new Thread(() -> {
                                                try {
                                                        Thread.sleep(2000);
                                                } catch (InterruptedException ignored) {
                                                }
                                                Platform.runLater(() -> toast.setVisible(false));
                                        }).start();

                                }

                        });
                });

                Label errorLabel = new Label();
                errorLabel.setTextFill(Color.RED);
                errorLabel.setStyle("-fx-text-fill: red; -fx-font-size: 15px;");

                Button registerButton = new Button("SignUp");
                registerButton.setPrefWidth(250);
                registerButton.setFont(Font.font(14));
                registerButton.setStyle("-fx-background-color: #5a67d8; -fx-text-fill: white;");
                registerButton.setOnMouseEntered(e -> {
                        registerButton.setStyle("-fx-background-color: #434190; -fx-text-fill: white;");
                        registerButton.setCursor(Cursor.HAND);
                });
                registerButton.setOnMouseExited(e -> {
                        registerButton.setStyle("-fx-background-color: #5a67d8; -fx-text-fill: white;");
                        registerButton.setCursor(Cursor.DEFAULT);
                });

                Button registerButton1 = new Button("Already have an account? Login");
                registerButton1.setPrefWidth(250);
                registerButton1.setFont(Font.font(14));
                registerButton1.setStyle("-fx-background-color: #5a67d8; -fx-text-fill: white;");
                registerButton1.setOnMouseEntered(e -> {
                        registerButton1.setStyle("-fx-background-color: #434190; -fx-text-fill: white;");
                        registerButton1.setCursor(Cursor.HAND);
                });
                registerButton1.setOnMouseExited(e -> {
                        registerButton1.setStyle("-fx-background-color: #5a67d8; -fx-text-fill: white;");
                        registerButton1.setCursor(Cursor.DEFAULT);
                });
                registerButton1.setOnAction(e -> {
                        myStage.setScene(LoginPageScene);
                        System.out.println("Going Back To Login");
                });

                Image image1 = new Image("/Assets/loginAuthenticationImages/Google.png");
                Image image2 = new Image("/Assets/loginAuthenticationImages/Facebook.png");
                Image image3 = new Image("/Assets/loginAuthenticationImages/Twitter.png");

                ImageView imageView1 = new ImageView(image1);
                ImageView imageView2 = new ImageView(image2);
                ImageView imageView3 = new ImageView(image3);

                double iconWidth = 40;
                double iconHeight = 40;

                imageView1.setFitHeight(iconHeight);
                imageView1.setFitWidth(iconWidth);
                imageView2.setFitHeight(iconHeight);
                imageView2.setFitWidth(iconWidth);
                imageView3.setFitHeight(iconHeight);
                imageView3.setFitWidth(iconWidth);

                imageView1.setPreserveRatio(true);
                imageView2.setPreserveRatio(true);
                imageView3.setPreserveRatio(true);

                HBox hbox = new HBox(20);
                hbox.getChildren().addAll(imageView1, imageView2, imageView3);
                hbox.setAlignment(Pos.CENTER);
                hbox.setPadding(new Insets(25, 0, 0, 0));

                VBox form = new VBox(10, title, passLabel, passLField, emailLabel, emailField,
                                passwordLabel, passwordField, passwordLabel1, passwordField1, ContactLabel,
                                contactField, sendOTPButton, enterOtp, verifyButton, toast, registerButton,
                                registerButton1, hbox);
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

                DropShadow shadow = new DropShadow();
                shadow.setOffsetX(10);
                shadow.setOffsetY(10);
                shadow.setRadius(15);
                shadow.setColor(Color.rgb(0, 0, 0, 0.3));
                form.setEffect(shadow);

                StackPane formPane = new StackPane(form);
                formPane.setAlignment(Pos.CENTER);
                formPane.setPrefWidth(500);

                HBox root = new HBox(formPane);
                root.setPrefSize(1440, 930);
                root.setBackground(new Background(bgImage));
                root.setAlignment(Pos.CENTER_RIGHT);

                registerButton.setOnAction(e -> {
                        String email = emailField.getText().trim();
                        String username = passLField.getText().trim();
                        String password = passwordField.getText().trim();
                        String confirmPassword = passwordField1.getText().trim();
                        String userEmail = emailField.getText().trim();

                        // Email format validation
                        if (email.isEmpty() || !email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
                                errorLabel.setText("⚠ Please enter a valid email address.");
                                if (!form.getChildren().contains(errorLabel)) {
                                        form.getChildren().add(errorLabel);
                                }
                                return; // stop execution
                        }

                        // Password confirmation check (optional)
                        if (!password.equals(confirmPassword)) {
                                errorLabel.setText("⚠ Passwords do not match.");
                                if (!form.getChildren().contains(errorLabel)) {
                                        form.getChildren().add(errorLabel);
                                }
                                return;
                        }

                        FirebaseAuthController fb = new FirebaseAuthController();
                        if (isvarified) {
                                boolean success = fb.signUpWithEmailAndPassword(email, password);

                                if (success) {
                                        System.out.println("✅ Successful Signup Authentication");
                                        Alert alert = new Alert(Alert.AlertType.INFORMATION,
                                                        "Registered successfully!");
                                        alert.showAndWait();

                                        switch (UserType) {
                                                case "Patient":
                                                        initializePatient(userEmail);
                                                        myStage.setScene(patientHomePageScene);
                                                        break;
                                                case "Doctor":
                                                        Map<String, String> signUpData = new HashMap<>();
                                                        signUpData.put("userName", passLField.getText());
                                                        signUpData.put("email", emailField.getText());
                                                        signUpData.put("password", passwordField.getText());
                                                        signUpData.put("confirmPassword", passwordField1.getText());

                                                        new FirebaseDoctor().addSignUpData(signUpData);

                                                        System.out.println("Profile");

                                                        Map<String, String> myMap = new FirebaseDoctor()
                                                                        .fetchDoctorProfileData(userEmail);
                                                        initializeDoctor(userEmail, myMap);
                                                        myStage.setScene(doctorHomePageScene);
                                                        break;
                                                case "Pharmacy":
                                                        initializePharmacy(userEmail);
                                                        myStage.setScene(pharmacyHomePageScene);
                                                        break;
                                                case "Ambulance":
                                                        initializeAmbulance(userEmail);
                                                        myStage.setScene(ambulanceScene);
                                                        break;
                                                case "Admin":
                                                        initializeAdmin();
                                                        myStage.setScene(adminHomePageScene);
                                                        break;
                                                default:
                                                        System.out.println("Unknown user type");
                                        }
                                } else {
                                        errorLabel.setText("⚠ Email already exists. Try another.");
                                        if (!form.getChildren().contains(errorLabel)) {
                                                form.getChildren().add(errorLabel);
                                        }
                                }
                        } else {
                                errorLabel.setText("⚠ please enter valid OTP.");
                                if (!form.getChildren().contains(errorLabel)) {
                                        form.getChildren().add(errorLabel);
                                }
                        }
                });

                return root;
        }

        private void initializePatient(String userEmail) {
                Home page = new Home();
                page.setpatientHomePageStage(myStage, UserType, userEmail);
                patientHomePageScene = new Scene(page.Patient_getView(this::SignUpHandleBackButton), 1440, 730);
                page.setpatientHomePageScene(patientHomePageScene, LoginPageScene);
        }

        private void initializeDoctor(String userEmail, Map<String, String> myMap) {
                DoctorHomePage page = new DoctorHomePage();
                page.setDoctorHomePageStage(myStage, UserType, userEmail);
                doctorHomePageScene = new Scene(page.doctor_getView(this::SignUpHandleBackButton, myMap, "Signup"),
                                1440, 730);
                page.setDoctorHomePageScene(doctorHomePageScene, LoginPageScene);
        }

        private void initializePharmacy(String userEmail) {
                PharmacyHomePage page = new PharmacyHomePage();
                page.setpharmacyHomePageStage(myStage, UserType, userEmail);
                pharmacyHomePageScene = new Scene(page.pharmacy_getView(this::SignUpHandleBackButton), 1440, 730);
                page.setpharmacyHomePageScene(pharmacyHomePageScene, LoginPageScene);
        }

        private void initializeAmbulance(String userEmail) {
                AmbulanceHomePage page = new AmbulanceHomePage();
                page.setAmbulanceHomePageStage(myStage, UserType, userEmail);
                ambulanceScene = new Scene(page.createAmbulanceHomePage(this::SignUpHandleBackButton), 1440, 830);
                page.setAmbulanceHomePageScene(ambulanceScene, LoginPageScene);
        }

        private void initializeAdmin() {

                AdminHomePage admin = new AdminHomePage();
                admin.setAmbulanceHomePageStage(myStage, UserType, userEmail);
                adminHomePageScene = new Scene(admin.createAmbulanceHomePage(this::SignUpHandleBackButton), 1440, 730);
                admin.setAmbulanceHomePageScene(adminHomePageScene, LoginPageScene);

        }

        private void SignUpHandleBackButton() {

                myStage.setScene(LoginPageScene);
        }
}