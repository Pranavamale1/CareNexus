package home.Home;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
// import javafx.scene.paint.Color;
// import javafx.scene.text.Font;

public class DoctorListView {

    public Parent getView() {
        VBox root = new VBox(30);
        System.out.println("in dr list");
        // root.setPadding(new Insets(10));
        root.setPadding(new Insets(20, 20, 20, 20)); // Top, Right, Bottom, Left padding

        root.setStyle("-fx-background-color: #F4F8FF;");

        String[] names = {
                "Dr. Lorna Simmons", "Dr. Rahul Devkar", "Dr. Priya Mehta", "Dr. Arjun Rao", "Dr. Sneha Iyer",
                "Dr. pranjali Sharma", "Dr. Ananya Das", "Dr. Karan Verma", "Dr. Neha Joshi", "Dr. sneha Kulkarni"
        };

        String[] degrees = {
                "BDS, MDS - Surgery", "MBBS, MD - Cardiology", "MBBS, MS - ENT", "MBBS, MS - Ortho",
                "MBBS, MD - Pediatrics",
                "MBBS, MD - Dermatology", "MBBS, DGO - Gynecology", "MBBS, MS - Neuro", "MBBS, MD - General",
                "MBBS, MD - Psych"
        };

        String[] languages = {
                "English, Spanish", "English, Hindi", "Hindi, Marathi", "English, Tamil", "English, Kannada",
                "English, Hindi", "English, Bengali", "English, Punjabi", "English, Gujarati", "English, Hindi"
        };

        String[] hospitals = {
                "Apollo Medicals", "Fortis Hospital", "Ruby Hall", "Care Clinic", "Healing Touch",
                "Sunshine Hospital", "MaxCare Center", "Global Hospital", "Prime Health", "NeuroPlus Center"
        };

        String[] locations = {
                "NY, USA", "Pune, India", "Delhi, India", "Mumbai, India", "Bangalore, India",
                "Chennai, India", "Kolkata, India", "Amritsar, India", "Ahmedabad, India", "Nashik, India"
        };

        int[] reviews = { 3690, 2880, 1450, 1900, 2150, 2300, 1750, 2600, 1680, 1200 };
        int[] recommend = { 96, 92, 88, 95, 90, 93, 91, 89, 94, 87 };
        String[] fees = { "$150", "$200", "$100", "$250", "$180", "$170", "$160", "$190", "$140", "$210" };

        String[] images = {
                "Assets/Images/patient2.png", "Assets/FamilyDoctorImages/Doctor2.png", "Assets/FamilyDoctorImages/Doctor1.png",
                "Assets/FamilyDoctorImages/Doctor4.png", "Assets/FamilyDoctorImages/doctor5.png", "Assets/FamilyDoctorImages/Doctor7.png",
                "Assets/FamilyDoctorImages/Doctor13.png", "Assets/FamilyDoctorImages/Doctor8.png", "Assets/FamilyDoctorImages/Doctor11.png",
                "Assets/FamilyDoctorImages/Doctor14.png"
        };

        for (int i = 0; i < 10; i++) {
            root.getChildren().add(createDoctorCard(
                    names[i],
                    degrees[i],
                    "Speaks " + languages[i],
                    hospitals[i],
                    locations[i],
                    reviews[i],
                    recommend[i],
                    fees[i],
                    images[i]));
        }

        return root;
    }

    private VBox createDoctorCard(String name, String degree, String languages, String hospital, String location,
            int reviews, int recommend, String fee, String imagePath) {
        VBox card = new VBox(5);
        card.setPadding(new Insets(15));
        card.setStyle(
                "-fx-background-color: white; -fx-background-radius: 10; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.07), 5, 0, 0, 3);");

        HBox top = new HBox(20);
        ImageView img = new ImageView(new Image(imagePath));
        img.setFitHeight(120);
        img.setFitWidth(120);

        VBox details = new VBox(5);
        Label nameLabel = new Label(name);
        nameLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        Label qual = new Label(degree);
        Label lang = new Label(languages);
        Label loc = new Label("Location: " + location);

        VBox hospitalBox = new VBox(
                new Label("🏥 " + hospital),
                new Label("⭐ " + reviews + " Reviews | " + recommend + "% Recommended"));

        HBox actions = new HBox(10,
                new Button("💬 Chat"),
                new Button("🔊 Audio Call"),
                new Button("📹 Video Call"));

        for (javafx.scene.Node b : actions.getChildren()) {
            if (b instanceof Button) {
                b.setStyle("-fx-background-color: #556EE6; -fx-text-fill: white; -fx-background-radius: 6;");
            }
        }

        VBox right = new VBox(5, new Label("Online Consultation Available"), hospitalBox, actions);
        right.setAlignment(Pos.TOP_LEFT);
        // right.setPadding(new Insets(10, 0, 0, 0));
        right.setPadding(new Insets(10, 0, 0, 30)); // Top, Right, Bottom, Left

        details.getChildren().addAll(nameLabel, qual, lang, loc);
        // top.getChildren().addAll(img, details, right);
        Separator verticalSeparator = new Separator();
        verticalSeparator.setOrientation(javafx.geometry.Orientation.VERTICAL);

        // Enforce 1px width
        verticalSeparator.setPrefWidth(1);
        verticalSeparator.setMinWidth(1);
        verticalSeparator.setMaxWidth(1);

        // Clean style: only one vertical border line, no extra background
        verticalSeparator.setStyle(
                "-fx-background-color: transparent;" + // fully transparent background
                        "-fx-border-color: #CCCCCC;" + // light gray line
                        "-fx-border-insets: 0;" + // no padding/margin around line
                        "-fx-border-width: 0 0 0 1;" // single line on the LEFT only
        );

        top.getChildren().addAll(img, details, verticalSeparator, right);

        HBox bottom = new HBox(30);
        bottom.setAlignment(Pos.CENTER_LEFT);
        // bottom.setPadding(new Insets(0, 0, 0, 0));

        bottom.getChildren().addAll(
                createBottomIcon("📅", "9 appointments today"),
                createBottomIcon("📆", "18 years in practice"),
                createBottomIcon("💵", fee + " consulting fee"));

        Button bookButton = new Button("Book Appointment");
        bookButton.setStyle("-fx-background-color: #556EE6; -fx-text-fill: white; -fx-background-radius: 6;");
        HBox buttonBox = new HBox(bookButton);
        buttonBox.setTranslateY(-35);
        // buttonBox.setPadding(new Insets(0, 0, 40, 0));
        buttonBox.setAlignment(Pos.TOP_RIGHT);

        card.getChildren().addAll(top, new Separator(), bottom, buttonBox);
        return card;
    }

    private VBox createBottomIcon(String emoji, String text) {
        Label icon = new Label(emoji);
        icon.setStyle("-fx-font-size: 24px;");
        Label label = new Label(text);
        VBox vb = new VBox(icon, label);
        vb.setAlignment(Pos.CENTER);
        return vb;
    }
}
