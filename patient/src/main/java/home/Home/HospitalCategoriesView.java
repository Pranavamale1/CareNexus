// package home.Home;

// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.Parent;
// import javafx.scene.control.ScrollPane;
// import javafx.scene.image.Image;
// import javafx.scene.image.ImageView;
// import javafx.scene.input.MouseEvent;
// import javafx.scene.layout.*;
// import javafx.scene.paint.Color;
// import javafx.scene.text.Font;
// import javafx.scene.text.Text;
// import javafx.scene.effect.DropShadow;

// import java.util.LinkedHashMap;
// import java.util.Map;

// public class HospitalCategoriesView {

//     public Parent getView() {
//         // === Define Hospital Categories and Image Paths ===
//         Map<String, String> hospitalCategories = new LinkedHashMap<>();
//         hospitalCategories.put("🏥 Multispecialty Hospitals", "/images/hospital_multispecialty.png");
//         hospitalCategories.put("🫀 Cardiology Centers", "/images/hospital_cardiology.png");
//         hospitalCategories.put("🧠 Neurology Clinics", "/images/hospital_neuro.png");
//         hospitalCategories.put("🧒 Pediatric Hospitals", "/images/hospital_pediatric.png");
//         hospitalCategories.put("🦴 Orthopedic Hospitals", "/images/hospital_ortho.png");
//         hospitalCategories.put("👁 Eye Care Centers", "/images/hospital_eye.png");
//         hospitalCategories.put("🦷 Dental Clinics", "/images/hospital_dental.png");
//         hospitalCategories.put("💊 General Hospitals", "/images/hospital_general.png");
//         hospitalCategories.put("🚨 Accident Hospitals", "/images/hospital_general.png");

//         // === GridPane with 3 cards per row ===
//         GridPane grid = new GridPane();
//         grid.setHgap(30);
//         grid.setVgap(30);
//         grid.setAlignment(Pos.TOP_CENTER);
//         grid.setPadding(new Insets(30, 0, 30, 0));

//         int col = 0;
//         int row = 0;
//         for (Map.Entry<String, String> entry : hospitalCategories.entrySet()) {
//             VBox card = createCard(entry.getKey(), entry.getValue());
//             grid.add(card, col, row);
//             col++;
//             if (col == 3) { // 3 cards per row
//                 col = 0;
//                 row++;
//             }
//         }

//         // === Wrapper with 80% width of the page ===
//         HBox wrapper = new HBox(grid);
//         wrapper.setAlignment(Pos.CENTER);
//         wrapper.setPadding(new Insets(0, 50, 0, 50)); // 80% center layout
//         wrapper.setStyle("-fx-background-color: #f5f7fb;");

//         // === Scrollable container ===
//         ScrollPane scrollPane = new ScrollPane(wrapper);
//         scrollPane.setFitToWidth(true);
//         scrollPane.setStyle("-fx-background: white;");
//         scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
//         scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);

//         return scrollPane;
//     }

//     private VBox createCard(String title, String imagePath) {
//         ImageView imageView = new ImageView();
//         try {
//             Image image = new Image(getClass().getResourceAsStream(imagePath));
//             imageView.setImage(image);
//         } catch (Exception e) {
//             System.out.println("Image not found: " + imagePath);
//         }
//         imageView.setFitHeight(100);
//         imageView.setFitWidth(100);

//         Text text = new Text(title);
//         text.setFont(Font.font("Arial", 16));
//         text.setFill(Color.web("#333"));

//         VBox card = new VBox(10, imageView, text);
//         card.setAlignment(Pos.CENTER);
//         card.setPadding(new Insets(20));
//         card.setPrefSize(250, 200); // Fixed card size
//         card.setStyle("-fx-background-color: white; -fx-background-radius: 15; -fx-cursor: hand;");
//         card.setEffect(new DropShadow(5, Color.rgb(200, 200, 200)));

//         card.setOnMouseEntered(e -> {
//             card.setScaleX(1.05);
//             card.setScaleY(1.05);
//             card.setEffect(new DropShadow(15, Color.LIGHTBLUE));
//         });
//         card.setOnMouseExited(e -> {
//             card.setScaleX(1.0);
//             card.setScaleY(1.0);
//             card.setEffect(new DropShadow(5, Color.rgb(200, 200, 200)));
//         });

//         card.setOnMouseClicked((MouseEvent e) -> handleCategoryClick(title));

//         return card;
//     }

//     private void handleCategoryClick(String categoryName) {
//         System.out.println("Clicked hospital category: " + categoryName);
//         // TODO: Load hospitals of selected category

//     }
// }

package home.Home;

import javafx.geometry.*;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;

import java.util.LinkedHashMap;
import java.util.Map;

public class HospitalCategoriesView {

    BorderPane borderPane;

    public Parent getView(BorderPane borderPane) {

        this.borderPane = borderPane;

        Map<String, String> categories = new LinkedHashMap<>();

        categories.put(" Multispecialty ", "/hospitals/multispeciality.jpg");
        categories.put(" General", "/hospitals/General Physician.png");
        categories.put(" Eye Care", "/DOCTORCATEGORIES/eye-care.jpg");
        categories.put(" Ayurveda Centers", "/hospitals/medicine.jpg");
        categories.put(" psychiatrist", "/hospitals/psychiatrist.png");
        categories.put(" CancerCare-center", "/DOCTORCATEGORIES/oncologist.png");
        categories.put(" Accident", "/DOCTORCATEGORIES/accident.png");
        categories.put(" Cardiology ", "/hospitals/Cardiologist.png");
        categories.put(" Neurology ", "hospitals/neuro.jpg");
        categories.put(" Pediatric ", "/hospitals/Pediatric.jpg");
        categories.put(" Orthopedic ", "/hospitals/Orthopedic.png");
        categories.put(" Dental", "/hospitals/Dentist.png");
        categories.put(" Pathology Labs", "/hospitals/patho.jpg");
        categories.put(" Surgeon", "/hospitals/Surgeon.png");
        categories.put(" ENT Specialists", "/hospitals/ENT specialist.png");
        categories.put(" Pulmonology ", "/DOCTORCATEGORIES/pulmonologist.png");
        categories.put(" Audiology Clinics", "/DoctorCategoriesImages/audiology.jpg");
        categories.put(" Wellness Centers", "/hospitals/well.jpg");
        categories.put(" Gynaecology ", "/hospitals/Gynecologist.jpg");
        categories.put(" Skin Specialists", "/DOCTORCATEGORIES/skin.jpg");

        GridPane grid = new GridPane();
        grid.setHgap(40);
        grid.setVgap(40);
        grid.setAlignment(Pos.TOP_CENTER);
        grid.setPadding(new Insets(10));

        int col = 0, row = 0;
        for (Map.Entry<String, String> entry : categories.entrySet()) {
            VBox card = createCardWithFixedSize(entry.getKey(), entry.getValue());
            grid.add(card, col, row);
            col++;
            if (col == 4) {
                col = 0;
                row++;
            }
        }

        VBox wrapper = new VBox(grid);
        wrapper.setAlignment(Pos.CENTER);
        wrapper.setStyle("-fx-background-color: white;");

        // ScrollPane scrollPane = new ScrollPane(wrapper);
        // scrollPane.setFitToWidth(true);
        // scrollPane.setStyle("-fx-background: white;");
        // scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        // scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);

        // return scrollPane;
        return wrapper;
    }

    private VBox createCardWithFixedSize(String title, String imageFile) {
        ImageView imageView = new ImageView();
        try {
            Image image = new Image("/Assets/" + imageFile);
            imageView.setImage(image);
        } catch (Exception e) {
            System.out.println("Image not found: " + imageFile);
        }

        // D:\superx_java\doctor\doctor\src\main\resources\Assets\images\heart.png

        imageView.setFitWidth(190);
        imageView.setFitHeight(190);
        imageView.setPreserveRatio(true);

        VBox cardBox = new VBox(imageView);
        cardBox.setAlignment(Pos.CENTER);
        cardBox.setPadding(new Insets(20));
        cardBox.setPrefSize(280, 280);
        cardBox.setMaxSize(280, 280);
        cardBox.setStyle("-fx-background-color: white; -fx-background-radius: 14; -fx-cursor: hand; "
                + "-fx-border-color: #d2e3f8; -fx-border-radius: 14;");
        cardBox.setEffect(new DropShadow(6, Color.rgb(210, 210, 210)));

        cardBox.setOnMouseEntered(e -> {
            DropShadow hoverShadow = new DropShadow();
            hoverShadow.setRadius(20);
            hoverShadow.setOffsetX(0);
            hoverShadow.setOffsetY(6);
            hoverShadow.setColor(Color.rgb(10, 120, 250, 0.3)); // bluish soft glow
            cardBox.setScaleX(1.05);
            cardBox.setScaleY(1.05);
            cardBox.setEffect(hoverShadow);
        });

        cardBox.setOnMouseExited(e -> {
            DropShadow baseShadow = new DropShadow();
            baseShadow.setRadius(12);
            baseShadow.setOffsetX(0);
            baseShadow.setOffsetY(4);
            baseShadow.setColor(Color.rgb(0, 0, 0, 0.15)); // default subtle shadow
            cardBox.setScaleX(1.0);
            cardBox.setScaleY(1.0);
            cardBox.setEffect(baseShadow);
        });

        cardBox.setOnMouseClicked(event -> {
            System.out.println("Clicked: " + title);

            HospitalCardsPage cards = new HospitalCardsPage();
            ScrollPane sc = new ScrollPane(cards.getView(borderPane));
            sc.setFitToHeight(true);
            sc.setFitToWidth(true);
            sc.setStyle("-fx-background-color: transparent;");

            borderPane.setCenter(sc);

        });

        Text categoryText = new Text(title);
        categoryText.setFont(Font.font("Arial", 28));
        categoryText.setFill(Color.web("#0A57D6"));
        categoryText.setStyle("-fx-font-weight: bold;");
        categoryText.setWrappingWidth(280); // 🔧 match card width
        categoryText.setTextAlignment(javafx.scene.text.TextAlignment.CENTER);

        categoryText.setOnMouseEntered(e -> {
            categoryText.setUnderline(true);
            categoryText.setScaleX(1.08);
            categoryText.setScaleY(1.08);
        });

        categoryText.setOnMouseExited(e -> {
            categoryText.setUnderline(false);
            categoryText.setScaleX(1.0);
            categoryText.setScaleY(1.0);
        });

        VBox wrapper = new VBox(10, cardBox, categoryText);
        wrapper.setAlignment(Pos.CENTER);
        wrapper.setPrefWidth(280); // 🔧 match card width
        return wrapper;
    }

}