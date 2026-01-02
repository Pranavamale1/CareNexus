package home.Ambulance_Login_Side;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.animation.TranslateTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;
import javafx.util.Duration;

public class AboutUs {

    public Parent getView() {
        BorderPane root = new BorderPane();
        root.setPadding(new Insets(10));

        Label title = new Label("About Us");
        title.setFont(Font.font("Tahoma", FontWeight.BOLD, 40));
        title.setTextFill(Color.DARKSLATEBLUE);
        BorderPane.setAlignment(title, Pos.TOP_LEFT);
        BorderPane.setMargin(title, new Insets(20, 0, 10, 40));
        root.setTop(title);

        VBox allSections = new VBox(60);
        allSections.setPadding(new Insets(40));
        allSections.setAlignment(Pos.TOP_CENTER);

        allSections.getChildren().add(createFeatureBox(
                new String[] { "/Assets/AboutUs/img8.jpg", "/Assets/AboutUs/img9.jpg" },
                "Lifetime Health Record",
                "Tracks your entire medical journey from birth. Helps doctors understand patient background, avoiding repeated tests, and delivering better diagnosis.A comprehensive, lifelong digital profile that records every medical detail from the user's birth. This includes past diagnoses, surgeries, vaccinations, allergies, medications, family history, and test results. By offering doctors full context, it eliminates redundant procedures and speeds up diagnosis. The system is especially beneficial in emergencies and for patients who frequently switch doctors or move between cities. Accessible anytime, anywhere — ensuring no critical information is ever lost.\r\n"
                        + //
                        "",
                true));

        allSections.getChildren().add(createFeatureBox(
                new String[] { "/Assets/AboutUs/img4.jpg", "/Assets/AboutUs/img7.jpg" },
                "Smart Appointment Scheduler",
                "Book appointments with doctors transparently. Eliminates confusion around time slots, especially useful for rural and remote users.An intelligent scheduling system that enables patients to view doctors' real-time availability, choose convenient time slots, and book appointments without calling or visiting the clinic. This system reduces waiting time drastically and supports rescheduling or cancellation with ease. It’s built to bridge the digital gap, ensuring rural users or first-time smartphone users can book with clarity and minimal confusion. Notifications, reminders, and auto-syncing with the user's calendar minimize no-shows and enhance doctor-patient engagement.\r\n"
                        + //
                        "",
                false));

        allSections.getChildren().add(createFeatureBox(
                new String[] { "/Assets/AboutUs/img1.jpg", "/Assets/AboutUs/img8.jpg" },
                "Digital Prescription with QR",
                "E-prescriptions are digitally generated and carry a QR code, ensuring pharmacy safety, authenticity, and no tampering with medication.Prescriptions are automatically generated and digitally signed with an embedded QR code for secure sharing and pharmacy authentication. This approach prevents tampering, handwriting misinterpretations, and ensures accurate dosage. Users can maintain an archive of all prescriptions in their profile, allowing doctors to view historical treatments and preventing medical overlaps or conflicts. Pharmacies can simply scan the QR to access valid and unaltered prescriptions, significantly reducing errors in medication dispensing.\r\n"
                        + //
                        "",
                true));

        allSections.getChildren().add(createFeatureBox(
                new String[] { "/Assets/AboutUs/img2.jpg", "/Assets/AboutUs/img3.jpg" },
                "Emergency SOS Access",
                "Instant emergency feature that alerts emergency contact, displays health history, allergies, and current conditions for quick action.A one-tap emergency system designed for critical situations like accidents, heart attacks, or falls. When triggered, it sends an alert to the emergency contact and nearby hospital with the patient’s GPS location. Simultaneously, it shares vital health data such as blood group, allergies, chronic conditions (e.g., epilepsy, diabetes), and any medications taken. This ensures emergency teams can respond faster and more effectively. The feature is highly valuable for elderly individuals, people living alone, or those with known medical risks.\r\n"
                        + //
                        "",
                false));

        allSections.getChildren().add(createFeatureBox(
                new String[] { "/Assets/AboutUs/img5.jpg", "/Assets/AboutUs/img4.jpg" },
                "AI Symptom Checker",
                "Enter your symptoms and get intelligent suggestions. The AI provides early indication about possible health issues before seeing a doctor.An intelligent AI-driven interface where users enter symptoms in natural language (e.g., \"chest pain and breathlessness\"). The system uses trained medical models to analyze inputs and suggest potential causes. It categorizes urgency (minor, moderate, critical) and advises the next steps — whether it's self-care, teleconsultation, or hospital visit. The tool is not a replacement for doctors but acts as a reliable first layer of assistance, saving time and easing the healthcare burden. It is especially useful in rural or remote areas with limited access to physicians.\r\n"
                        + //
                        "",
                true));

        allSections.getChildren().add(createSirAndCore2WebBox());
        allSections.getChildren().add(createFooter());

        Label reference = new Label(
                "Reference: Features inspired by India’s rural health needs and Core2Web mentorship.");
        reference.setFont(Font.font("Arial", 14));
        reference.setTextFill(Color.DARKGRAY);
        reference.setPadding(new Insets(20, 0, 20, 0));
        allSections.getChildren().add(reference);

        ScrollPane scrollPane = new ScrollPane(allSections);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: transparent;");
        scrollPane.setPadding(new Insets(10));
        root.setCenter(scrollPane);

        // Scene scene = new Scene(root, 1300, 800);
        // primaryStage.setTitle("About Us - Final");
        // primaryStage.setScene(scene);
        // primaryStage.show();

        return root;
    }

    private HBox createFeatureBox(String[] imagePaths, String featureTitle, String description, boolean imageOnLeft) {
        HBox hbox = new HBox(40);
        hbox.setAlignment(Pos.CENTER);
        hbox.setPadding(new Insets(20));

        ImageView imageView = new ImageView();
        imageView.setFitWidth(500);
        imageView.setFitHeight(400);
        imageView.setPreserveRatio(false);

        if (imagePaths.length > 0) {
            imageView.setImage(new Image(getClass().getResourceAsStream(imagePaths[0])));
        }

        // Image timeline animation
        Timeline timeline = new Timeline();
        for (int i = 0; i < imagePaths.length; i++) {
            final int index = i;
            KeyFrame kf = new KeyFrame(Duration.seconds(3 * (i + 1)), e -> {
                imageView.setImage(new Image(getClass().getResourceAsStream(imagePaths[index])));
            });
            timeline.getKeyFrames().add(kf);
        }
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();

        // Bold heading + normal description using TextFlow
        Text titleText = new Text(featureTitle.toUpperCase() + ":\n\n");
        titleText.setFont(Font.font("Poppins", FontWeight.BOLD, 20));
        titleText.setFill(Color.BLACK);

        Text descText = new Text(description);
        descText.setFont(Font.font("Arial", 18));
        descText.setFill(Color.BLACK);

        TextFlow textFlow = new TextFlow(titleText, descText);
        textFlow.setMaxWidth(600);

        if (imageOnLeft) {
            hbox.getChildren().addAll(imageView, textFlow);
        } else {
            hbox.getChildren().addAll(textFlow, imageView);
        }

        TranslateTransition tt = new TranslateTransition(Duration.seconds(1.2), hbox);
        tt.setFromX(imageOnLeft ? -1400 : 1400);
        tt.setToX(0);
        tt.play();

        return hbox;
    }

    private StackPane createSirAndCore2WebBox() {
        StackPane box = new StackPane();
        box.setPadding(new Insets(20));

        Region background = new Region();
        background.setStyle(
                "-fx-background-color: #c6d7faff; -fx-border-color: #044d89ff; -fx-background-radius: 20; -fx-border-radius: 20;");
        background.setPrefSize(1100, 650);

        VBox content = new VBox(40);
        content.setAlignment(Pos.CENTER);
        content.setPadding(new Insets(30));

        // ----- SIR BOX -----
        HBox sirBox = new HBox(40);
        sirBox.setAlignment(Pos.CENTER);

        ImageView sirImage = new ImageView(new Image(getClass().getResourceAsStream("/Assets/AboutUs/shashi sir.jpg")));
        sirImage.setFitWidth(480);
        sirImage.setFitHeight(600);
        sirImage.setPreserveRatio(true);

        TranslateTransition sirAnim = new TranslateTransition(Duration.seconds(1.5), sirImage);
        sirAnim.setFromX(1400);
        sirAnim.setToX(0);
        sirAnim.play();

        VBox sirTextBox = new VBox(10);
        sirTextBox.setMaxWidth(550);

        Label sirTitle = new Label("Shashikant Bagal");
        sirTitle.setFont(Font.font("Tahoma", FontWeight.BOLD, 26));

        Label sirPara1 = new Label(
                "A passionate educator, technologist, and the visionary founder of Core2Web — one of India's fastest-growing tech education platforms.");
        sirPara1.setFont(Font.font("Verdana", 16));
        sirPara1.setWrapText(true);

        Label sirBold1 = new Label("Professional Background:");
        sirBold1.setFont(Font.font("Poppins", FontWeight.BOLD, 16));
        Label sirPoints1 = new Label(
                "• Founder & Chief Mentor at Core2Web, Pune\n• Expert in Java, Python, C++, Full Stack Development\n• Former corporate trainer and developer\n• Mentored over 30,000+ students");
        sirPoints1.setFont(Font.font("Verdana", 15));
        sirPoints1.setWrapText(true);

        Label sirBold2 = new Label("Teaching Philosophy:");
        sirBold2.setFont(Font.font("Poppins", FontWeight.BOLD, 16));
        Label sirPoints2 = new Label(
                "• Industry-aligned project-based learning\n• Uses real-world analogies for concept clarity\n• Strong focus on logic building, DSA, and design");
        sirPoints2.setFont(Font.font("Verdana", 15));
        sirPoints2.setWrapText(true);

        Label sirBold3 = new Label("Mission:");
        sirBold3.setFont(Font.font("Poppins", FontWeight.BOLD, 16));
        Label sirMission = new Label(
                "“To empower every aspiring developer in India with quality tech education that leads to real jobs and innovation.”");
        sirMission.setFont(Font.font("Verdana", 15));
        sirMission.setWrapText(true);

        sirTextBox.getChildren().addAll(sirTitle, sirPara1, sirBold1, sirPoints1, sirBold2, sirPoints2, sirBold3,
                sirMission);
        sirBox.getChildren().addAll(sirTextBox, sirImage);

        // ----- CORE2WEB BOX -----
        HBox coreBox = new HBox(40);
        coreBox.setAlignment(Pos.CENTER);

        ImageView coreImage = new ImageView(new Image(getClass().getResourceAsStream("/Assets/AboutUs/core2web.jpg")));
        coreImage.setFitWidth(400);
        coreImage.setPreserveRatio(true);

        VBox coreTextBox = new VBox(10);
        coreTextBox.setMaxWidth(550);

        Label coreTitle = new Label("About Core2Web");
        coreTitle.setFont(Font.font("Tahoma", FontWeight.BOLD, 20));

        Label corePara1 = new Label(
                "Core2Web is India's leading IT training academy based in Pune, founded by Shashikant Bagal. It provides practical, job-ready tech education with industrial exposure.");
        corePara1.setFont(Font.font("Verdana", 16));
        corePara1.setWrapText(true);

        Label coreBold1 = new Label("What Core2Web Offers:");
        coreBold1.setFont(Font.font("Poppins", FontWeight.BOLD, 16));
        Label corePoints1 = new Label(
                "• Java, Python, C++, Web Dev, Spring Boot, MySQL\n• Real-time project training\n• Strong DSA focus\n• Resume, mock interviews, job prep");
        corePoints1.setFont(Font.font("Verdana", 15));
        corePoints1.setWrapText(true);

        Label coreBold2 = new Label("Why Core2Web is Unique:");
        coreBold2.setFont(Font.font("Poppins", FontWeight.BOLD, 16));
        Label corePoints2 = new Label(
                "• Builds real projects (e.g., health apps, e-commerce)\n• Practical over theory\n• Personal mentorship and small batches");
        corePoints2.setFont(Font.font("Verdana", 15));
        corePoints2.setWrapText(true);

        Label coreBold3 = new Label("Mission:");
        coreBold3.setFont(Font.font("Poppins", FontWeight.BOLD, 16));
        Label coreMission = new Label(
                "To empower learners across India, especially from rural backgrounds, with the skills needed to become confident software developers.");
        coreMission.setFont(Font.font("Verdana", 15));
        coreMission.setWrapText(true);

        coreTextBox.getChildren().addAll(coreTitle, corePara1, coreBold1, corePoints1, coreBold2, corePoints2,
                coreBold3, coreMission);
        coreBox.getChildren().addAll(coreImage, coreTextBox);

        content.getChildren().addAll(sirBox, coreBox);
        box.getChildren().addAll(background, content);

        return box;
    }

    private VBox createFooter() {
        VBox footer = new VBox(20);
        footer.setAlignment(Pos.CENTER);
        footer.setPadding(new Insets(40));
        footer.setStyle("-fx-background-color:skyblue;");

        Label heading = new Label("Your health is our #1 priority\nand it never changes");
        heading.setFont(Font.font("Poppins", 24));
        heading.setTextFill(Color.WHITE);

        HBox buttons = new HBox(20);
        buttons.setAlignment(Pos.CENTER);

        Label askDoctor = new Label("Ask a doctor online");
        askDoctor.setStyle("-fx-background-color: #fcd800; -fx-padding: 10 20 10 20; -fx-background-radius: 20;");
        askDoctor.setFont(Font.font("Arial", 16));

        Label explore = new Label("Explore all specialties");
        explore.setStyle("-fx-border-color: white; -fx-border-radius: 20; -fx-padding: 10 20 10 20;");
        explore.setTextFill(Color.WHITE);
        explore.setFont(Font.font("Arial", 16));

        buttons.getChildren().addAll(askDoctor, explore);

        HBox infoBoxes = new HBox(100);
        infoBoxes.setAlignment(Pos.CENTER);

        VBox company = new VBox(10);
        company.getChildren().addAll(labelBold("Company"), label("About us"), label("Our Medical Review Team"),
                label("Blogs"), label("Careers"), label("Press"), label("Success Stories"));

        VBox care = new VBox(10);
        care.getChildren().addAll(labelBold("Customer Care"), label("Contact"), label("FAQ"),
                label("Support"), label("Get iCliniq"));

        footer.getChildren().addAll(heading, buttons, infoBoxes);
        infoBoxes.getChildren().addAll(company, care);

        return footer;
    }

    private Label label(String text) {
        Label lbl = new Label(text);
        lbl.setTextFill(Color.BLACK);
        lbl.setFont(Font.font("Arial", 14));
        return lbl;
    }

    private Label labelBold(String text) {
        Label lbl = new Label(text);
        lbl.setTextFill(Color.BLACK);
        lbl.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        return lbl;
    }
}