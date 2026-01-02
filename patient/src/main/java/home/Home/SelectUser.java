// package home.Home;

// import javafx.animation.*;

// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.Parent;
// import javafx.scene.Scene;
// import javafx.scene.control.Label;
// import javafx.scene.image.Image;
// import javafx.scene.image.ImageView;
// import javafx.scene.layout.*;
// import javafx.scene.paint.Color;
// import javafx.scene.shape.Circle;
// import javafx.scene.text.Font;
// import javafx.stage.Stage;
// import javafx.util.Duration;

// public class SelectUser {

//     Stage myStage;
//     Scene walkthroughScene, myScene, loginScene;

//     public void setSelectUserScene(Scene myScene) {

//         this.myScene = myScene;
//     }

//     public void setSelectUserStage(Stage myStage) {

//         this.myStage = myStage;
//     }

//     public Parent getView(Runnable back) {
//         // Title label
//         Label title = new Label("Welcome to CareNexus");
//         title.setFont(Font.font("Segoe UI", 30));
//         title.setTextFill(Color.web("#2e7d32"));

//         // Login options
//         VBox doctorLogin = createLogin("Doctor",
//                 getClass().getResource("/Assets/FamilyDoctorImages/icon5.png").toExternalForm());
//         VBox patientLogin = createLogin("Patient", "/Assets/FamilyDoctorImages/patient.jpg");
//         VBox adminLogin = createLogin("Admin", "/Assets/FamilyDoctorImages/icon5.png");
//         VBox pharmacyLogin = createLogin("Pharmacy", "/Assets/FamilyDoctorImages/pharmacy.jpg");
//         VBox AmbulanceLogin = createLogin("Ambulance", "/Assets/FamilyDoctorImages/ambulance.png");

//         HBox loginOptions = new HBox(40, doctorLogin, patientLogin, pharmacyLogin, AmbulanceLogin, adminLogin);
//         loginOptions.setAlignment(Pos.CENTER);
//         loginOptions.setPadding(new Insets(100));

//         VBox root = new VBox(20, title, loginOptions);
//         root.setAlignment(Pos.CENTER);

//         // Background image
//         Image bgImage = new Image(getClass().getResourceAsStream("/Assets/FamilyDoctorImages/bg.jpg"));
//         ImageView bgImageView = new ImageView(bgImage);
//         bgImageView.setPreserveRatio(false);
//         bgImageView.setOpacity(0.8);

//         StackPane stackPane = new StackPane();
//         bgImageView.fitWidthProperty().bind(stackPane.widthProperty());
//         bgImageView.fitHeightProperty().bind(stackPane.heightProperty());

//         stackPane.getChildren().addAll(bgImageView, root);

//         // Scene scene = new Scene(stackPane, 900, 500);
//         // stage.setScene(scene);
//         // stage.setTitle("CareNexus Login");
//         // stage.show();
//         return stackPane;
//     }

//     private VBox createLogin(String userType, String iconUrl) {
//         ImageView icon = new ImageView(new Image(iconUrl));
//         icon.setFitWidth(100);
//         icon.setFitHeight(100);
//         icon.setPreserveRatio(false);
//         icon.setClip(new Circle(50, 50, 50)); // Circular clip

//         StackPane circle = new StackPane(icon);
//         circle.setPrefSize(100, 100);
//         circle.setStyle("-fx-background-color: white; -fx-background-radius: 50px; -fx-border-radius: 50px;" +
//                 "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 8, 0.3, 2, 2);");

//         // ✅ Pulse effect
//         ScaleTransition pulse = new ScaleTransition(Duration.seconds(0.6), circle);
//         pulse.setFromX(1.0);
//         pulse.setFromY(1.0);
//         pulse.setToX(1.1);
//         pulse.setToY(1.1);
//         pulse.setCycleCount(Animation.INDEFINITE);
//         pulse.setAutoReverse(true);

//         circle.setOnMouseEntered(e -> pulse.play());
//         circle.setOnMouseExited(e -> {
//             pulse.stop();
//             circle.setScaleX(1.0);
//             circle.setScaleY(1.0);
//         });

//         Label label = new Label(userType + " Login");
//         label.setFont(Font.font("Segoe UI", 14));
//         label.setTextFill(Color.web("#388e3c"));

//         VBox box = new VBox(circle, label);
//         box.setAlignment(Pos.CENTER);
//         box.setSpacing(10);

//         // Click event
//         box.setOnMouseClicked(e -> {
//             System.out.println(userType + " Login Clicked");
//         });

//         box.setOnMouseClicked(e -> {

//             initializeLoginAuthentication();
//             myStage.setScene(loginScene);

//         });

//         return box;
//     }

//     public void initializeLoginAuthentication() {

//         LoginAuthentication login = new LoginAuthentication();
//         login.setLoginPageStage(myStage);
//         loginScene = new Scene(login.getView(this::handleBackButton), 1440, 830);
//         login.setLoginPageScene(loginScene);
//     }

//     public void handleBackButton() {

//         myStage.setScene(myScene);
//     }

// }

//ABOVE CODE IS WORKING.....................

// package home.Home;

// import javafx.animation.*;
// import javafx.event.EventHandler;
// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.Parent;
// import javafx.scene.Scene;
// import javafx.scene.control.Label;
// import javafx.scene.image.Image;
// import javafx.scene.image.ImageView;
// import javafx.scene.input.MouseEvent;
// import javafx.scene.layout.*;
// import javafx.scene.paint.Color;
// import javafx.scene.shape.Circle;
// import javafx.scene.text.Font;
// import javafx.stage.Stage;
// import javafx.util.Duration;

// public class SelectUser {

//     public String UserType;

//     Stage myStage;
//     Scene walkthroughScene, myScene, loginScene;

//     public void setSelectUserScene(Scene myScene) {
//         this.myScene = myScene;
//     }

//     public void setSelectUserStage(Stage myStage) {
//         this.myStage = myStage;
//     }

//     public Parent getView(Runnable back) {
//         // Title label
//         Label title = new Label("Welcome to CareNexus");
//         title.setFont(Font.font("Segoe UI", 30));
//         title.setTextFill(Color.web("#2e7d32"));

//         // Login options with separate handlers
//         VBox doctorLogin = createLogin("Doctor",
//                 getClass().getResource("/Assets/FamilyDoctorImages/doct.png").toExternalForm(), e -> {
//                     System.out.println("Doctor login clicked");
//                     UserType = "Doctor";
//                     initializeLoginAuthentication();
//                     myStage.setScene(loginScene);
//                 });

//         VBox patientLogin = createLogin("Patient",
//                 getClass().getResource("/Assets/FamilyDoctorImages/patie.png").toExternalForm(), e -> {
//                     System.out.println("Patient login clicked");
//                     // You can replace this with actual patient login logic
//                     UserType = "Patient";
//                     initializeLoginAuthentication();
//                     myStage.setScene(loginScene);
//                 });

//         VBox adminLogin = createLogin("Admin",
//                 getClass().getResource("/Assets/FamilyDoctorImages/user.png").toExternalForm(), e -> {
//                     System.out.println("Admin login clicked");
//                     // You can replace this with actual admin login logic
//                     UserType = "Admin";
//                     initializeLoginAuthentication();
//                     myStage.setScene(loginScene);
//                 });

//         VBox pharmacyLogin = createLogin("Pharmacy",
//                 getClass().getResource("/Assets/FamilyDoctorImages/pharmac.png").toExternalForm(), e -> {
//                     System.out.println("Pharmacy login clicked");
//                     // You can replace this with actual pharmacy login logic
//                     UserType = "Pharmacy";
//                     initializeLoginAuthentication();
//                     myStage.setScene(loginScene);
//                 });

//         VBox ambulanceLogin = createLogin("Ambulance",
//                 getClass().getResource("/Assets/FamilyDoctorImages/ambulance.png").toExternalForm(), e -> {
//                     System.out.println("Ambulance login clicked");
//                     // You can replace this with actual ambulance login logic
//                     UserType = "Ambulance";
//                     initializeLoginAuthentication();
//                     myStage.setScene(loginScene);
//                 });

//         HBox loginOptions = new HBox(40, doctorLogin, patientLogin, pharmacyLogin, ambulanceLogin, adminLogin);
//         loginOptions.setAlignment(Pos.CENTER);
//         loginOptions.setPadding(new Insets(100));

//         VBox root = new VBox(20, title, loginOptions);
//         root.setAlignment(Pos.CENTER);

//         // Background image
//         Image bgImage = new Image(getClass().getResourceAsStream("/Assets/FamilyDoctorImages/bg.jpg"));
//         ImageView bgImageView = new ImageView(bgImage);
//         bgImageView.setPreserveRatio(false);
//         bgImageView.setOpacity(0.8);

//         StackPane stackPane = new StackPane();
//         bgImageView.fitWidthProperty().bind(stackPane.widthProperty());
//         bgImageView.fitHeightProperty().bind(stackPane.heightProperty());

//         stackPane.getChildren().addAll(bgImageView, root);
//         return stackPane;
//     }

//     // ✅ Updated to include separate click handler
//     private VBox createLogin(String userType, String iconUrl, EventHandler<MouseEvent> clickHandler) {
//         ImageView icon = new ImageView(new Image(iconUrl));
//         icon.setFitWidth(100);
//         icon.setFitHeight(100);
//         icon.setPreserveRatio(false);
//         icon.setClip(new Circle(50, 50, 50)); // Circular clip

//         StackPane circle = new StackPane(icon);
//         circle.setPrefSize(100, 100);
//         circle.setStyle("-fx-background-color: white; -fx-background-radius: 50px; -fx-border-radius: 50px;" +
//                 "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 8, 0.3, 2, 2);");

//         // Pulse effect
//         ScaleTransition pulse = new ScaleTransition(Duration.seconds(0.6), circle);
//         pulse.setFromX(1.0);
//         pulse.setFromY(1.0);
//         pulse.setToX(1.1);
//         pulse.setToY(1.1);
//         pulse.setCycleCount(Animation.INDEFINITE);
//         pulse.setAutoReverse(true);

//         circle.setOnMouseEntered(e -> pulse.play());
//         circle.setOnMouseExited(e -> {
//             pulse.stop();
//             circle.setScaleX(1.0);
//             circle.setScaleY(1.0);
//         });

//         Label label = new Label(userType + " Login");
//         label.setFont(Font.font("Segoe UI", 14));
//         label.setTextFill(Color.web("#388e3c"));

//         VBox box = new VBox(circle, label);
//         box.setAlignment(Pos.CENTER);
//         box.setSpacing(10);

//         // ✅ Use the custom handler passed
//         box.setOnMouseClicked(clickHandler);

//         return box;
//     }

//     public void initializeLoginAuthentication() {
//         LoginAuthentication login = new LoginAuthentication();
//         login.setLoginPageStage(myStage, UserType);
//         try {
//             loginScene = new Scene(login.getView(this::handleBackButton), 1440, 830);
//         } catch (Exception e) {
//             e.printStackTrace();
//         }
//         login.setLoginPageScene(loginScene);
//     }

//     public void handleBackButton() {
//         myStage.setScene(myScene);
//     }
// }

package home.Home;

import javafx.animation.*;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.util.Duration;

public class SelectUser {

    public String UserType;

    Stage myStage;
    Scene walkthroughScene, myScene, loginScene;

    public void setSelectUserScene(Scene myScene) {
        this.myScene = myScene;
    }

    public void setSelectUserStage(Stage myStage) {
        this.myStage = myStage;
    }

    public Parent getView(Runnable back) {
        // Title label with glow and letter-by-letter animation
        // Title label with glow and letter-by-letter animation
        Label title = new Label();
        title.setFont(Font.font("Century Gothic", 55)); // Updated to better font and size
        title.setTextFill(Color.web("#2e7d32")); // Green text
        title.setStyle("-fx-effect: dropshadow(gaussian, white, 12, 0.8, 0, 0);");

        // Animate title letter by letter
        String fullText = "Welcome to CareNexus";
        Timeline textAnimation = new Timeline();
        for (int i = 0; i <= fullText.length(); i++) {
            final int index = i;
            KeyFrame keyFrame = new KeyFrame(Duration.millis(100 * i), e -> {
                title.setText(fullText.substring(0, index));
            });
            textAnimation.getKeyFrames().add(keyFrame);
        }
        textAnimation.play();

        // Login options with separate handlers
        VBox doctorLogin = createLogin("Doctor",
                getClass().getResource("/Assets/selectUserImage/doctor.jpg").toExternalForm(), e -> {
                    System.out.println("Doctor login clicked");
                    UserType = "Doctor";
                    initializeLoginAuthentication();
                    myStage.setScene(loginScene);
                });

        VBox patientLogin = createLogin("Patient",
                getClass().getResource("/Assets/selectUserImage/patient.jpg").toExternalForm(), e -> {
                    System.out.println("Patient login clicked");
                    UserType = "Patient";
                    initializeLoginAuthentication();
                    myStage.setScene(loginScene);
                });

        VBox adminLogin = createLogin("Admin",
                getClass().getResource("/Assets/selectUserImage/admin.jpg").toExternalForm(), e -> {
                    System.out.println("Admin login clicked");
                    UserType = "Admin";
                    initializeLoginAuthentication();
                    myStage.setScene(loginScene);
                });

        VBox pharmacyLogin = createLogin("Pharmacy",
                getClass().getResource("/Assets/selectUserImage/pharmacy.jpg").toExternalForm(), e -> {
                    System.out.println("Pharmacy login clicked");
                    UserType = "Pharmacy";
                    initializeLoginAuthentication();
                    myStage.setScene(loginScene);
                });

        VBox ambulanceLogin = createLogin("Ambulance",
                getClass().getResource("/Assets/FamilyDoctorImages/ambulance.png").toExternalForm(), e -> {
                    System.out.println("Ambulance login clicked");
                    UserType = "Ambulance";
                    initializeLoginAuthentication();
                    myStage.setScene(loginScene);
                });

        HBox loginOptions = new HBox(40, doctorLogin, patientLogin, pharmacyLogin, ambulanceLogin, adminLogin);
        loginOptions.setAlignment(Pos.CENTER);
        loginOptions.setPadding(new Insets(100));

        VBox root = new VBox(20, title, loginOptions);
        root.setAlignment(Pos.CENTER);

        // Background image
        Image bgImage = new Image(getClass().getResourceAsStream("/Assets/FamilyDoctorImages/bg.jpg"));
        ImageView bgImageView = new ImageView(bgImage);
        bgImageView.setPreserveRatio(false);
        bgImageView.setOpacity(0.8);

        StackPane stackPane = new StackPane();
        bgImageView.fitWidthProperty().bind(stackPane.widthProperty());
        bgImageView.fitHeightProperty().bind(stackPane.heightProperty());

        stackPane.getChildren().addAll(bgImageView, root);
        return stackPane;
    }

    private VBox createLogin(String userType, String iconUrl, EventHandler<MouseEvent> clickHandler) {
        // Load icon image
        Image image = new Image(iconUrl);
        ImageView icon = new ImageView(image);
        icon.setFitWidth(90);
        icon.setFitHeight(90);
        icon.setPreserveRatio(true);
        icon.setSmooth(true);

        // Centered circle clip
        Circle clip = new Circle(45, 45, 45);
        icon.setClip(clip);

        StackPane iconWrapper = new StackPane(icon);
        iconWrapper.setPrefSize(120, 120);
        iconWrapper.setAlignment(Pos.CENTER);

        StackPane circle = new StackPane(iconWrapper);
        circle.setPrefSize(120, 120);
        circle.setAlignment(Pos.CENTER);
        circle.setStyle(
                "-fx-background-color: white; " +
                        "-fx-background-radius: 60px; " +
                        "-fx-border-radius: 60px; " +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 8, 0.3, 2, 2);");

        // Hover animation
        ScaleTransition pulse = new ScaleTransition(Duration.seconds(0.6), circle);
        pulse.setFromX(1.0);
        pulse.setFromY(1.0);
        pulse.setToX(1.1);
        pulse.setToY(1.1);
        pulse.setCycleCount(Animation.INDEFINITE);
        pulse.setAutoReverse(true);

        circle.setOnMouseEntered(e -> pulse.play());
        circle.setOnMouseExited(e -> {
            pulse.stop();
            circle.setScaleX(1.0);
            circle.setScaleY(1.0);
        });

        Label label = new Label(userType + " Login");
        label.setFont(Font.font("Segoe UI", 14));
        label.setTextFill(Color.web("#388e3c"));

        VBox box = new VBox(circle, label);
        box.setAlignment(Pos.CENTER);
        box.setSpacing(10);
        box.setOnMouseClicked(clickHandler);

        return box;
    }

    public void initializeLoginAuthentication() {
        LoginAuthentication login = new LoginAuthentication();
        login.setLoginPageStage(myStage, UserType);
        try {
            loginScene = new Scene(login.getView(this::handleBackButton), 1440, 830);
        } catch (Exception e) {
            e.printStackTrace();
        }
        login.setLoginPageScene(loginScene);
    }

    public void handleBackButton() {
        myStage.setScene(myScene);
    }
}