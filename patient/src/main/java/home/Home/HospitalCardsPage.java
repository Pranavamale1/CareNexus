package home.Home;



import javafx.geometry.*;
import javafx.scene.control.*;
import javafx.scene.image.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.*;


public class HospitalCardsPage {
    BorderPane borderPane;

    // Button back = new Button("Back");
    // back.setOnAction(e->{
    //     HospitalCardsPage
    //     borderPane.setCenter(HospitalCategoriesView.get));
    // });

    public ScrollPane getView(BorderPane borderPane) {
        this.borderPane=borderPane;
    VBox content = new VBox(30);
    content.setPadding(new Insets(30));
    content.setAlignment(Pos.TOP_CENTER);

    GridPane cardGrid = new GridPane();
    cardGrid.setHgap(25);
    cardGrid.setVgap(25);
    cardGrid.setAlignment(Pos.CENTER);

    // List of hospital data
    String[][] hospitals = {
    {"City Care Hospital", "Multi-speciality", "15 Years", "₹1500", "4.8", "/Assets/DoctorCategoriesImages/hospital12.png"},
    {"Green Life Clinic", "Multi-speciality", "10 Years", "₹1200", "4.6", "/Assets/DoctorCategoriesImages/hospital17.png"},
    {"Hopewell Hospital", "Multi-speciality", "18 Years", "₹2000", "4.9", "/Assets/DoctorCategoriesImages/hospital12.png"},
    {"Sunrise Medical Center", "Multi-speciality", "12 Years", "₹1000", "4.7", "/Assets/DoctorCategoriesImages/hospital14.png"},
    {"LifePoint Hospital", "Multi-speciality", "20 Years", "₹1800", "4.5", "/Assets/DoctorCategoriesImages/hospital15.jpg"},
    {"NovaCare Hospital", "Multi-speciality", "7 Years", "₹900", "4.4", "/Assets/DoctorCategoriesImages/hospital16.png"},
    {"VitalAid Clinic", "Multi-speciality", "9 Years", "₹1100", "4.3", "/Assets/DoctorCategoriesImages/hospital17.png"},
    {"Metro Health", "Multi-speciality", "13 Years", "₹950", "4.6", "/Assets/DoctorCategoriesImages/hospital12.png"},
    {"CureWell Hospital", "Multi-speciality", "16 Years", "₹2100", "4.8", "/Assets/DoctorCategoriesImages/hospital17.png"},
    {"PrimeCare Hospital", "Multi-speciality", "11 Years", "₹1300", "4.5", "/Assets/DoctorCategoriesImages/hospital12.png"},
    {"Healing Touch Clinic", "Multi-speciality", "8 Years", "₹1250", "4.7", "/Assets/DoctorCategoriesImages/hospital14.png"},
    {"Evergreen Medical Hub", "Multi-speciality", "14 Years", "₹1400", "4.9", "/Assets/DoctorCategoriesImages/hospital15.jpg"}
};


    // Add cards to GridPane (4 per row)
    int columns = 4;
    for (int i = 0; i < hospitals.length; i++) {
        String[] data = hospitals[i];
        VBox card = createHospitalCard(data[0], data[1], data[2], data[3], data[4], data[5]);

        cardGrid.add(card, i % columns, i / columns);  // col, row
    }

    content.getChildren().add(cardGrid);

    ScrollPane scrollPane = new ScrollPane(content);
    scrollPane.setFitToWidth(true);
    scrollPane.setStyle("-fx-background-color: #f5f5f5;");
    scrollPane.setPadding(new Insets(10));

    return scrollPane;
}

    private  VBox createHospitalCard(String name, String specialty, String serviceYears, String fee, String rating, String imagePath) {
        VBox card = new VBox(10);
        card.setAlignment(Pos.TOP_CENTER);
        card.setPadding(new Insets(10));
        card.setPrefWidth(230);
        card.setStyle("-fx-background-color: white; -fx-background-radius: 12; -fx-border-radius: 12; -fx-border-color: #dcdcdc; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 8, 0, 0, 4);");

        ImageView imageView = new ImageView(new Image(HospitalCardsPage.class.getResourceAsStream(imagePath)));
        imageView.setFitWidth(220);
        imageView.setFitHeight(130);
        Rectangle clip = new Rectangle(220, 130);
        clip.setArcWidth(12);
        clip.setArcHeight(12);
        imageView.setClip(clip);

        Label priceLabel = new Label(fee);
        priceLabel.setStyle("-fx-background-color: #3f51b5; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8;");
        priceLabel.setPadding(new Insets(4, 10, 4, 10));
        StackPane priceTag = new StackPane(priceLabel);
        priceTag.setAlignment(Pos.TOP_RIGHT);
        priceTag.setPadding(new Insets(5, 5, 0, 0));
        StackPane imageWrapper = new StackPane(imageView, priceTag);

        Text hospitalName = new Text(name);
        hospitalName.setFont(Font.font("Arial", FontWeight.BOLD, 16));

        Text dept = new Text(specialty);
        dept.setFont(Font.font("Arial", FontWeight.NORMAL, 14));
        dept.setFill(Color.GRAY);

        Text years = new Text(serviceYears + " of Service");
        years.setFont(Font.font("Arial", 13));
        years.setFill(Color.DARKGRAY);

        Label ratingLabel = new Label("★ " + rating);
        ratingLabel.setStyle("-fx-background-color: #ede7f6; -fx-text-fill: #3f51b5; -fx-font-weight: bold; -fx-background-radius: 12;");
        ratingLabel.setPadding(new Insets(3, 10, 3, 10));

        Button viewBtn = new Button("View Profile");
viewBtn.setStyle("-fx-background-color: #3f51b5; -fx-text-fill: white; -fx-font-size: 13; -fx-font-weight: bold;");
viewBtn.setPrefWidth(160);
viewBtn.setCursor(javafx.scene.Cursor.HAND);

// ✅ Set on-click action



    viewBtn.setOnAction(e -> {
    HospitalProfilePage obj = new HospitalProfilePage();
    borderPane.setCenter(
   obj.showProfile(
        borderPane,
        name, specialty, serviceYears, rating, imagePath,
        "123, Main Road, City Center", // address
        "0123-456789 / contact@hospital.com", // contact
        "City Center, Metropolis", // location
        "Emergency, OPD, ICU", // services
        "Cardiology, Neurology, Pediatrics", // specialties
        "Pharmacy, Diagnostics, Surgery", // facilities
        150, 45, 10, 200, 2500 // employees, doctors, icuRooms, beds, price
    ));
});






        card.getChildren().addAll(imageWrapper, hospitalName, dept, years, ratingLabel, viewBtn);
        return card;
    }
}