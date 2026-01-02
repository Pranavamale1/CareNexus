package home.Home;
import javafx.animation.*;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import javafx.stage.Stage;
import javafx.util.Duration;

public class CareNexusWalkthrough extends Application {

    private int currentIndex = 0;

    Stage primaryStage;
    public static Stage dummStage;
    Scene mywalkthroughScene, SelectUserScene;

    private final String[] imagePaths = {
            "/Assets/DoctorCards/image5.jpg",
            "/Assets/DoctorCards/image2.jpg",
            "/Assets/DoctorCards/image1.jpg"
    };

    private ImageView splashLogo;
    private ImageView walkthroughImage;
    private Button nextBtn;
    private Text welcomeText;
    private StackPane root;

    @Override
    public void start(Stage myStage) {
        root = new StackPane();
        root.setStyle("-fx-background-color: white;");

        splashLogo = new ImageView(new Image("/Assets/DoctorCards/logo1.png", true));
        splashLogo.setFitWidth(700); // BIG for splash
        splashLogo.setPreserveRatio(true);
        splashLogo.setOpacity(0); // start invisible

        welcomeText = new Text("Welcome to CareNexus");
        welcomeText.setFont(Font.font("Arial", FontWeight.BOLD, 32));
        welcomeText.setFill(Color.DARKSLATEBLUE);
        welcomeText.setOpacity(0);

        StackPane.setAlignment(splashLogo, Pos.CENTER);
        StackPane.setAlignment(welcomeText, Pos.BOTTOM_CENTER);
        StackPane.setMargin(welcomeText, new Insets(0, 0, 100, 0));

        root.getChildren().addAll(splashLogo, welcomeText);

        Scene myScene = new Scene(root, 1440, 830, Color.WHITE);
        myStage.setScene(myScene);
        myStage.setWidth(1440);
        myStage.setHeight(730);
        myStage.setResizable(false);
        myStage.setTitle("CareNexus Walkthrough");
        myStage.setMaximized(true);
        primaryStage = myStage;
        dummStage=myStage;
        mywalkthroughScene = myScene;
        myStage.show();

        // Start fade-in after 1 second
        PauseTransition delay = new PauseTransition(Duration.seconds(0.3));
        delay.setOnFinished(e -> fadeInSplashLogo());
        delay.play();
    }

    private void fadeInSplashLogo() {
        splashLogo.setScaleX(0.1);
        splashLogo.setScaleY(0.1);
        splashLogo.setOpacity(0);

        // Zoom in
        ScaleTransition scale = new ScaleTransition(Duration.seconds(1.5), splashLogo);
        scale.setFromX(0.1);
        scale.setFromY(0.1);
        scale.setToX(1);
        scale.setToY(1);

        // Fade in
        FadeTransition fade = new FadeTransition(Duration.seconds(1.5), splashLogo);
        fade.setFromValue(0);
        fade.setToValue(1);

        // Run together
        ParallelTransition appear = new ParallelTransition(scale, fade);
        appear.setOnFinished(e -> {
            // ✅ Add bottom shadow when bounce begins
            DropShadow shadow = new DropShadow();
            shadow.setColor(Color.web("#00BCD4")); // Soft blue
            shadow.setRadius(10); // Blur size
            shadow.setOffsetY(5); // Downward only
            splashLogo.setEffect(shadow);

            animateSplashLogo(); // bounce starts after logo appears

            // Welcome text comes next
            PauseTransition pause = new PauseTransition(Duration.seconds(1.2));
            pause.setOnFinished(ev -> animateWelcomeText());
            pause.play();
        });

        appear.play();
    }

    private void animateSplashLogo() {
        // Floating animation
        TranslateTransition bounce = new TranslateTransition(Duration.seconds(1.5), splashLogo);
        bounce.setFromY(0);
        bounce.setByY(-30);
        bounce.setCycleCount(Animation.INDEFINITE);
        bounce.setAutoReverse(true);
        bounce.play();
    }

    private void animateWelcomeText() {
        FadeTransition fadeIn = new FadeTransition(Duration.seconds(2), welcomeText);
        fadeIn.setFromValue(0);
        fadeIn.setToValue(1);
        fadeIn.setOnFinished(e -> {
            PauseTransition pause = new PauseTransition(Duration.seconds(0.7));
            pause.setOnFinished(ev -> showWalkthroughUI());
            pause.play();
        });
        fadeIn.play();
    }

    private void showWalkthroughUI() {
        root.getChildren().clear();

        // Main Walkthrough Image (centered and slideable)
        walkthroughImage = new ImageView();
        walkthroughImage.setPreserveRatio(true);
        walkthroughImage.setFitWidth(1200);
        walkthroughImage.setFitHeight(800);
        walkthroughImage.setTranslateX(800);
        walkthroughImage.setOpacity(0);

        // Create layout to stack image and fixed button
        StackPane imageStack = new StackPane(walkthroughImage);
        imageStack.setAlignment(Pos.CENTER);

        // Next Button (fixed in bottom-right)
        nextBtn = new Button(" Next ");
        nextBtn.setStyle(
                "-fx-background-color: #00BCD4; -fx-text-fill: white; -fx-font-size: 16px; -fx-background-radius: 8;");
        nextBtn.setOnAction(e -> nextImage());

        AnchorPane fixedButtonLayout = new AnchorPane(nextBtn);
        AnchorPane.setBottomAnchor(nextBtn, 30.0);
        AnchorPane.setRightAnchor(nextBtn, 30.0);

        // Combine walkthrough image and fixed button
        StackPane walkthroughLayout = new StackPane(imageStack, fixedButtonLayout);
        walkthroughLayout.setPrefSize(1200, 900); // Or scene size

        root.getChildren().add(walkthroughLayout); // Add layout to root

        showImageWithSlide(0);
    }

    private void showImageWithSlide(int index) {
        try {
            walkthroughImage.setImage(new Image(imagePaths[index], true));
        } catch (Exception e) {
            System.out.println("Error loading image: " + imagePaths[index]);
            return;
        }

        // Animation for incoming image
        TranslateTransition slideIn = new TranslateTransition(Duration.millis(600), walkthroughImage);
        slideIn.setFromX(800);
        slideIn.setToX(0);

        FadeTransition fadeIn = new FadeTransition(Duration.millis(600), walkthroughImage);
        fadeIn.setFromValue(0);
        fadeIn.setToValue(1);

        new ParallelTransition(slideIn, fadeIn).play();

        // Update button text
        if (currentIndex == imagePaths.length - 1) {
            nextBtn.setText("Get Started ✅");
            nextBtn.setOnAction(e -> {
                System.out.println("hitted to select user ");
                initializeSelectUser();
                primaryStage.setScene(SelectUserScene);
            });
        } else {
            nextBtn.setText(" Next ");
        }
    }

    private void nextImage() {
        currentIndex++;
        if (currentIndex >= imagePaths.length) {
            System.out.println("All slides done. Redirect to login...");
            // Redirect to login or homepage
            return;
        }

        // Animation to remove current image
        TranslateTransition slideOut = new TranslateTransition(Duration.millis(500), walkthroughImage);
        slideOut.setFromX(0);
        slideOut.setToX(-800);

        FadeTransition fadeOut = new FadeTransition(Duration.millis(500), walkthroughImage);
        fadeOut.setFromValue(1);
        fadeOut.setToValue(0);

        ParallelTransition exit = new ParallelTransition(slideOut, fadeOut);
        exit.setOnFinished(e -> showImageWithSlide(currentIndex));
        exit.play();
    }

    private void initializeSelectUser() {

        SelectUser page = new SelectUser();
        page.setSelectUserStage(primaryStage);
        SelectUserScene = new Scene(page.getView(this::handleBackButton), 1440, 830);
        page.setSelectUserScene(SelectUserScene);
    }

    private void handleBackButton() {
        System.out.println(mywalkthroughScene);
        primaryStage.setScene(mywalkthroughScene);
    }
}