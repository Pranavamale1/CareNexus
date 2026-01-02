package home.Home;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.scene.effect.DropShadow;

import java.util.LinkedHashMap;
import java.util.Map;

public class DoctorCategoriesView {

    private BorderPane borderPane;
    String userEmail;

    public Parent getView(BorderPane borderPane,String userEmail) {
        this.userEmail = userEmail;

        this.borderPane = borderPane;
        // === Map of 20 categories and their editable image paths ===
        Map<String, String> categoryData = new LinkedHashMap<>();
        categoryData.put("Gynecologist", "/Assets/DOCTORCATEGORIES/GynocologistDoctor.png");
        categoryData.put("Cardiologist", "/Assets/DOCTORCATEGORIES/cardiologist.png");
        categoryData.put("Dentist", "/Assets/DOCTORCATEGORIES/dentalCare.jpg");
        categoryData.put("Pediatrician", "/Assets/DOCTORCATEGORIES/pediatric.jpg");
        categoryData.put("Neurologist", "/Assets/DOCTORCATEGORIES/neuro.jpg");
        categoryData.put("Ophthalmologist", "/Assets/DOCTORCATEGORIES/eye-care.jpg");
        categoryData.put("Psychiatrist", "/Assets/DOCTORCATEGORIES/psychiatrist.png");
        categoryData.put("Gastroenterologist", "/Assets/DOCTORCATEGORIES/gastro.jpg");
        categoryData.put("General Physician", "/Assets/DOCTORCATEGORIES/general-physician.png");
        categoryData.put("Dermatologist", "/Assets/DOCTORCATEGORIES/dermatology.png");
        categoryData.put("Orthopedic", "/Assets/DOCTORCATEGORIES/orthopedic.png");
        categoryData.put("ENT Specialist", "/Assets/DOCTORCATEGORIES/ENT.png");
        categoryData.put("Urologist", "/Assets/DOCTORCATEGORIES/urology.png");
        categoryData.put("Nephrologist", "/Assets/DOCTORCATEGORIES/nephrology.png");
        categoryData.put("Hematologist", "/Assets/DOCTORCATEGORIES/hematologist.png");
        categoryData.put("Oncologist", "/Assets/DOCTORCATEGORIES/oncologist.png");
        categoryData.put("Radiologist", "/Assets/DOCTORCATEGORIES/radiology.jpg");
        categoryData.put("Endocrinologist", "/Assets/DOCTORCATEGORIES/endocronologist.jpg");
        categoryData.put("Rheumatologist", "/Assets/DOCTORCATEGORIES/rheumatologist.jpg");
        categoryData.put("Pulmonologist", "/Assets/DOCTORCATEGORIES/pulmonologist.png");

        GridPane grid = new GridPane();
        grid.setHgap(20);
        grid.setVgap(20);
        grid.setPadding(new Insets(30));
        grid.setAlignment(Pos.CENTER);
        grid.setStyle("-fx-background-color: #f5f7fb;");// background gray color

        int col = 0;
        int row = 0;
        for (Map.Entry<String, String> entry : categoryData.entrySet()) {
            VBox card = createCard(entry.getKey(), entry.getValue());
            grid.add(card, col, row);

            col++;
            if (col == 5) {
                col = 0;
                row++;
            }
        }

        // === Center the grid and make it scrollable ===
        VBox wrapper = new VBox(grid);
        wrapper.setAlignment(Pos.CENTER);
        wrapper.setStyle("-fx-background-color: #f5f7fb;");// Gray color

        ScrollPane scrollPane = new ScrollPane(wrapper);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background: white;");
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);

        return scrollPane;
    }

    private VBox createCard(String title, String imagePath) {
        // === Load image ===
        ImageView imageView = new ImageView();
        try {
            Image image = new Image(getClass().getResourceAsStream(imagePath));
            imageView.setImage(image);
        } catch (Exception e) {
            System.out.println("Image not found: " + imagePath);
        }
        imageView.setFitHeight(100);
        imageView.setFitWidth(100);

        // === Title Text ===
        Text text = new Text(title);
        text.setFont(Font.font("Arial", 16));
        text.setFill(Color.web("#333"));

        // === Card UI ===
        VBox card = new VBox(10, imageView, text);
        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(20));
        card.setPrefSize(180, 180);
        card.setStyle("-fx-background-color: white; -fx-background-radius: 15; -fx-cursor: hand;");
        card.setEffect(new DropShadow(5, Color.rgb(200, 200, 200)));

        // === Hover effect ===
        card.setOnMouseEntered(e -> {
            card.setScaleX(1.05);
            card.setScaleY(1.05);
            card.setEffect(new DropShadow(15, Color.LIGHTBLUE));
        });
        card.setOnMouseExited(e -> {
            card.setScaleX(1.0);
            card.setScaleY(1.0);
            card.setEffect(new DropShadow(5, Color.rgb(200, 200, 200)));
        });

        // === Click action ===
        card.setOnMouseClicked((MouseEvent e) -> handleCategoryClick(title));

        return card;
    }

    private void handleCategoryClick(String categoryName) {
        System.out.println("Clicked category: " + categoryName);

        MainView view = new MainView();
        ScrollPane sc = new ScrollPane(view.getView(borderPane,userEmail));
        sc.setFitToHeight(true);
        sc.setFitToWidth(true);
        sc.setStyle("-fx-background-color: transparent;");

        borderPane.setCenter(sc);
    }
}