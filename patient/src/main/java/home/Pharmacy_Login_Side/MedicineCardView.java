package home.Pharmacy_Login_Side;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class MedicineCardView {

    private final String[][] medicineData = {
        { "Paracetamol", "Used to relieve fever and mild to moderate pain.", "💊", "100mg",
                "carenexus_1\\patient\\src\\main\\resources\\Assets\\medicineImages\\paracetamol-removebg-preview.png" },
        { "Amoxicillin", "Antibiotic for various bacterial infections.", "🧫", "250mg",
                "carenexus_1\\patient\\src\\main\\resources\\Assets\\medicineImages\\amoxilin-removebg-preview.png" },
        { "Ibuprofen", "Anti-inflammatory pain reliever.", "🤒", "200mg",
                "carenexus_1\\patient\\src\\main\\resources\\Assets\\medicineImages\\ibuprofen-removebg-preview.png" },
        { "Cetirizine", "Treats allergies and hay fever symptoms.", "🌼", "10mg",
                "carenexus_1\\patient\\src\\main\\resources\\Assets\\medicineImages\\ceitrizine-removebg-preview.png" },
        { "Metformin", "Used for type 2 diabetes.", "💉", "500mg",
                "carenexus_1\\patient\\src\\main\\resources\\Assets\\medicineImages\\metformin-removebg-preview.png" },
        { "Aspirin", "Pain relief and anti-inflammatory.", "💊", "81mg",
                "carenexus_1\\patient\\src\\main\\resources\\Assets\\medicineImages\\aspirin-removebg-preview.png" },
        { "Azithromycin", "Fights bacterial infections.", "🦠", "500mg",
                "carenexus_1\\patient\\src\\main\\resources\\Assets\\medicineImages\\Azithromycin-removebg-preview.png" },
        { "Omeprazole", "Treats acid reflux and ulcers.", "🔥", "20mg",
                "carenexus_1\\patient\\src\\main\\resources\\Assets\\medicineImages\\Omeprazole-removebg-preview.png" },
        { "Loratadine", "Relieves allergy symptoms.", "🌸", "10mg",
                "carenexus_1\\patient\\src\\main\\resources\\Assets\\medicineImages\\Loratadine-removebg-preview.png" },
        { "Prednisone", "Steroid to reduce inflammation.", "🛡️", "10mg",
                "carenexus_1\\patient\\src\\main\\resources\\Assets\\medicineImages\\Prednisone-removebg-preview.png" },
        { "Simvastatin", "Controls high cholesterol.", "❤️", "20mg",
                "carenexus_1\\patient\\src\\main\\resources\\Assets\\medicineImages\\simvastatin-removebg-preview.png" },
        { "Levothyroxine", "Thyroid hormone treatment.", "🧬", "50mcg",
                "carenexus_1\\patient\\src\\main\\resources\\Assets\\medicineImages\\Levothyroxine-removebg-preview.png" }
};


    // @Override
    // public void start(Stage primaryStage) {
    // Scene scene = new Scene(getView(), 1400, 800);
    // primaryStage.setScene(scene);
    // primaryStage.setTitle("Medicine Cards");
    // primaryStage.show();
    // }

    public Parent getView() {
        VBox root = new VBox(30);
        root.setPadding(new Insets(40));
        root.setStyle("-fx-background-color: linear-gradient(to right, #f0f4f7, #e6eef3);");

        int cardsPerRow = 3;
        for (int i = 0; i < medicineData.length; i += cardsPerRow) {
            HBox row = new HBox(30);
            row.setAlignment(Pos.CENTER);

            for (int j = i; j < i + cardsPerRow && j < medicineData.length; j++) {
                String[] med = medicineData[j];
                row.getChildren().add(createMedicineCard(med[0], med[1], med[2], med[3], med[4]));
            }

            root.getChildren().add(row);
        }

        // Wrap the root VBox inside a ScrollPane
        ScrollPane scrollPane = new ScrollPane(root);
        scrollPane.setFitToWidth(true);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.ALWAYS);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

        return scrollPane;
    }

  private VBox createMedicineCard(String name, String description, String categoryIcon, String dosage, String imagePath) {
    VBox cardContainer = new VBox();
    cardContainer.setAlignment(Pos.TOP_CENTER);
    cardContainer.setPrefSize(300, Region.USE_COMPUTED_SIZE);
    cardContainer.setPadding(new Insets(15));
    cardContainer.setSpacing(8); // Slightly tighter spacing
    cardContainer.setStyle(
            "-fx-background-color: white; -fx-background-radius: 20; " +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 10, 0.3, 0, 4);");

    // Hover effect
    cardContainer.setOnMouseEntered(e -> cardContainer.setStyle(
            "-fx-background-color: white; -fx-background-radius: 20; " +
            "-fx-effect: dropshadow(gaussian, #2196f3, 15, 0.4, 0, 6);"));
    cardContainer.setOnMouseExited(e -> cardContainer.setStyle(
            "-fx-background-color: white; -fx-background-radius: 20; " +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 10, 0.3, 0, 4);"));

    // Image
    ImageView imageView;
    try {
        Image image = new Image("file:" + imagePath);
        imageView = new ImageView(image);
        imageView.setFitWidth(240);
        imageView.setFitHeight(150);
        imageView.setPreserveRatio(true);
        imageView.setSmooth(true);
    } catch (Exception e) {
        imageView = new ImageView();
        imageView.setFitWidth(240);
        imageView.setFitHeight(150);
        imageView.setStyle("-fx-border-color: gray;");
    }

    // Tag
    Label categoryLabel = new Label(" " + categoryIcon + " Top Medicine");
    categoryLabel.setStyle("-fx-background-color: #e0f2f1; -fx-background-radius: 15;");
    categoryLabel.setPadding(new Insets(4, 12, 4, 12));
    categoryLabel.setFont(Font.font("Arial", FontWeight.BOLD, 12));
    categoryLabel.setTextFill(Color.DARKGREEN);

    // Title
    Label title = new Label(name);
    title.setFont(Font.font("Arial", FontWeight.BOLD, 18));
    title.setTextFill(Color.web("#222"));
    title.setWrapText(true);
    title.setMaxWidth(260);

    // Description
    Label desc = new Label(description);
    desc.setFont(Font.font("Arial", 13));
    desc.setTextFill(Color.web("#555"));
    desc.setWrapText(true);
    desc.setMaxWidth(260);

    // Stats
    HBox stats = new HBox(20);
    stats.setAlignment(Pos.CENTER);
    Label dose = new Label("💧 " + dosage);
    Label stock = new Label("📦 189");
    dose.setTextFill(Color.web("#555"));
    stock.setTextFill(Color.web("#555"));
    stats.getChildren().addAll(dose, stock);

    // Button
    Button moreInfoBtn = new Button("More Info");
    moreInfoBtn.setStyle("-fx-background-color: #2196f3; -fx-text-fill: white; -fx-background-radius: 15;");
    moreInfoBtn.setFont(Font.font("Arial", FontWeight.BOLD, 13));
    moreInfoBtn.setPrefWidth(100);
    moreInfoBtn.setPadding(new Insets(6, 10, 6, 10));
    moreInfoBtn.setOnAction(e -> showMedicineDetail(name, description, dosage, categoryIcon));

    VBox.setMargin(imageView, new Insets(0, 0, 0, 0));
    VBox.setMargin(categoryLabel, new Insets(4, 0, 0, 0));
    VBox.setMargin(title, new Insets(0, 0, 0, 0));
    VBox.setMargin(desc, new Insets(0, 0, 0, 0));
    VBox.setMargin(stats, new Insets(0, 0, 0, 0));
    VBox.setMargin(moreInfoBtn, new Insets(4, 0, 0, 0));

    cardContainer.getChildren().addAll(imageView, categoryLabel, title, desc, stats, moreInfoBtn);
    return cardContainer;
}


    private void showMedicineDetail(String name, String description, String dosage, String categoryIcon) {
        Stage popup = new Stage();
        popup.initModality(Modality.APPLICATION_MODAL);
        popup.setTitle("Medicine Details");

        VBox box = new VBox(15);
        box.setPadding(new Insets(30));
        box.setStyle("-fx-background-color: #ffffff;");
        box.setAlignment(Pos.CENTER_LEFT);

        Label title = new Label(categoryIcon + " " + name);
        title.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        Label desc = new Label(description);
        desc.setWrapText(true);
        desc.setFont(Font.font("Arial", 16));
        Label dose = new Label("Dosage: " + dosage);
        dose.setFont(Font.font("Arial", FontWeight.SEMI_BOLD, 16));

        box.getChildren().addAll(title, desc, dose);

        Scene scene = new Scene(box, 400, 250);
        popup.setScene(scene);
        popup.showAndWait();
    }

}
