package home.Ambulance_Login_Side;

import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.*;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.util.HashMap;
import java.util.Map;

import home.modal.Ambulance.ModalAmbulanceProfilePage;

public class AmbulanceProfilePage {

    Map<String, String> myMap;
    String url;
    public static ImageView driverPhoto = new ImageView("Assets/icons/default emoji.jpg");;
    ModalAmbulanceProfilePage modalAmbulanceProfilePage = new ModalAmbulanceProfilePage();

    private static final Map<String, String> vehicleInfo = new HashMap<>() {
        {
            put("Make, Model, Year", "Force Traveller, 2022");
            put("Registration Number", "MH14 XY 4567");
            put("Equipment List", "Defibrillator, Oxygen Tank, IV Kit, First Aid Box");
            put("Vehicle Specifications",
                    "Height: 6ft | Wheelbase: 144in | Ground Clearance: 8in | Turning Radius: 5.5m");
            put("License Plate Number", "MH14 XY 4567");
            put("Chassis Number", "CHS987654321");
            put("Type of Ambulance", "Advanced Life Support (ALS)");
            put("Dimensions", "Length: 5.8m, Height: 2.5m, Wheelbase: 3.35m");
        }
    };

    public ScrollPane getView(Map<String, String> myMap, String userEmail) {

        this.myMap = myMap;
        VBox content = new VBox(35);
        content.setPadding(new Insets(30));
        content.setStyle("-fx-background-color: #f2f2f2;");


        VBox vehicleSection = createVehicleCardWithImage();

        VBox serviceSection = createCard("Service Information", "#27AE60", 400, new String[][] {
                { "Contact Details:", myMap.get("Contact") },
                { "Service Area:", "Pune City & Surroundings" },
                { "Availability:", myMap.get("Availability") },
                { "Response Time:", "Average 10 minutes" },
                { "Specialized Services:", "VIP Transport, Event Medical S(upport" },
                { "Location Tracking:", "Real-Time GPS Available" }
        });

        VBox otherSection = createCard("Additional Information", "#8E44AD", 400, new String[][] {
                { "Accreditation:", "NABH Certified Emergency Provider" },
                { "Insurance Info:", "Covered under Mediclaim & Emergency Health Policies" },
                { "Privacy Policy:", "All patient data encrypted & confidential" },
                { "Patient Charter:", "Prompt, Safe, Respectful Transport" }
        });

        HBox horizontalCards = new HBox(30, serviceSection, otherSection);
        horizontalCards.setAlignment(Pos.CENTER);
        horizontalCards.setPrefHeight(400);

        // New Bottom Cards
        VBox driverCard = createCard("Driver Information", "#E67E22", 300, new String[][] {
                { "Driver Name:", myMap.get("Name") },
                { "License Number:", myMap.get("ID") },
                { "Contact Number:", myMap.get("Contact") },
                { "Vehical Number:", myMap.get("vehicalNumber") },
                { "Hospital Name:", myMap.get("HospitalName") }

        });

        
        String str = myMap.get("imageUrl");
        if (str != null && !str.isEmpty()) {
            driverPhoto.setImage(new Image(str));
            AmbulanceHomePage.profilePic.setImage(new Image(str));
        }
        driverPhoto.setFitWidth(80);
        driverPhoto.setFitHeight(80);
        driverPhoto.setClip(new Circle(40, 40, 40));
        VBox photoBox = new VBox(driverPhoto);
        photoBox.setAlignment(Pos.TOP_CENTER);
        photoBox.setPadding(new Insets(0, 0, 10, 0));
        driverCard.getChildren().add(1, photoBox);

        VBox equipmentCard = createCard("Medical Equipment", "#1ABC9C", 300, new String[][] {
                { "Type:", modalAmbulanceProfilePage.getType() },
                { "Oxygen Level:", "75%" },
                { "ECG Machine:", "Operational" },
                { "First-Aid Kit:", "Stocked" },
                { "Suction Device:", "Working" },
                { "Syringe Pump:", "2 Units" },
                { "Ventilator:", "Ready" }
        });

        VBox historyCard = createCard("Service History", "#C0392B", 300, new String[][] {
                { "Trip 1:", "Patient A - 12km - 9 mins" },
                { "Trip 2:", "Patient B - 8km - 7 mins" },
                { "Trip 3:", "Patient C - 15km - 11 mins" },
                { "Trip 4:", "Patient D - 5km - 6 mins" },
                { "Trip 5:", "Patient E - 18km - 13 mins" },
                { "Last Rating:", "4.8 ★" }
        });

        HBox bottomCards = new HBox(30, driverCard, equipmentCard, historyCard);
        bottomCards.setAlignment(Pos.CENTER);
        bottomCards.setPadding(new Insets(10, 0, 0, 0));

        content.getChildren().addAll(vehicleSection, horizontalCards, bottomCards);

        ScrollPane scrollPane = new ScrollPane(content);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background: #f2f2f2;");
        return scrollPane;
    }

    private VBox createVehicleCardWithImage() {
        VBox card = new VBox(20);
        card.setPadding(new Insets(25));
        card.setPrefHeight(400);
        card.setStyle(
                "-fx-background-color: #e8f0f6ff; -fx-border-color: #2980B9; -fx-border-radius: 15; -fx-background-radius: 15; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 10, 0.5, 10, 4);");

        HBox titleBar = new HBox();
        titleBar.setAlignment(Pos.CENTER_LEFT);
        titleBar.setSpacing(10);
        titleBar.setPadding(new Insets(0, 0, 10, 0));

        Text title = new Text("Vehicle Information");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        title.setFill(Color.web("#2980B9"));

        Button editButton = new Button("Edit Profile");
        editButton.setStyle(
                "-fx-background-color: #2980B9; -fx-text-fill: white; -fx-font-size: 14px; -fx-background-radius: 8; -fx-pref-width: 130px; -fx-pref-height: 38px;");
        HBox.setHgrow(titleBar, Priority.ALWAYS);
        titleBar.getChildren().addAll(title, new Region(), editButton);
        HBox.setHgrow(titleBar.getChildren().get(1), Priority.ALWAYS);
        ;
        VBox infoBox = new VBox(12);
        infoBox.setAlignment(Pos.TOP_LEFT);
        updateVehicleInfoUI(infoBox);
        ImageView ambulanceImage;

       
        ambulanceImage = new ImageView("Assets/DoctorCategoriesImages/ambulance.png");

        ambulanceImage.setFitWidth(320);
        ambulanceImage.setFitHeight(220);
        ambulanceImage.setPreserveRatio(true);

        VBox imageBox = new VBox(ambulanceImage);

        imageBox.setAlignment(Pos.TOP_LEFT);
        imageBox.setPadding(new Insets(0, 70, 0, 20));

        HBox hbox = new HBox(0);
        hbox.setAlignment(Pos.TOP_LEFT);
        hbox.getChildren().addAll(imageBox, infoBox);

        editButton.setOnAction(e -> showEditForm(infoBox));

        card.getChildren().addAll(titleBar, hbox);
        return card;
    }

    private static void showEditForm(VBox infoBox) {
        Stage dialog = new Stage();
        dialog.initModality(Modality.APPLICATION_MODAL);
        dialog.setTitle("Edit Vehicle Information");

        VBox form = new VBox(15);
        form.setPadding(new Insets(20));
        Map<String, TextField> fields = new HashMap<>();

        for (String key : vehicleInfo.keySet()) {
            Label label = new Label(key);
            TextField field = new TextField(vehicleInfo.get(key));
            fields.put(key, field);
            form.getChildren().addAll(label, field);
        }

        Button submit = new Button("Submit");
        submit.setStyle(
                "-fx-background-color: #27ae60; -fx-text-fill: white; -fx-font-size: 14px; -fx-padding: 8px 16px;");
        submit.setOnAction(e -> {
            for (Map.Entry<String, TextField> entry : fields.entrySet()) {
                vehicleInfo.put(entry.getKey(), entry.getValue().getText());
            }
            updateVehicleInfoUI(infoBox);
            dialog.close();
        });

        form.getChildren().add(submit);
        Scene scene = new Scene(form);
        dialog.setScene(scene);
        dialog.setWidth(450);
        dialog.show();
    }

    private static void updateVehicleInfoUI(VBox infoBox) {
        infoBox.getChildren().clear();
        for (Map.Entry<String, String> entry : vehicleInfo.entrySet()) {
            infoBox.getChildren().add(makeSingleLine(entry.getKey() + "  : ", entry.getValue()));
        }
    }

    private static HBox makeSingleLine(String label, String value) {
        Label title = new Label(label);
        title.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        title.setTextFill(Color.GRAY);

        Label data = new Label(value);
        data.setFont(Font.font("Arial", FontWeight.NORMAL, 17));
        data.setTextFill(Color.BLACK);

        HBox line = new HBox(10, title, data);
        line.setAlignment(Pos.CENTER_LEFT);
        return line;
    }

    private static Label makeLabel(String text) {
        Label label = new Label(text);
        label.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        label.setTextFill(Color.GRAY);
        return label;
    }

    private static Label makeValue(String text) {
        Label label = new Label(text);
        label.setFont(Font.font("Arial", FontWeight.NORMAL, 17));
        label.setTextFill(Color.BLACK);
        label.setWrapText(true);
        label.setMaxWidth(280);
        return label;
    }

    private static VBox createCard(String header, String color, double height, String[][] info) {
        VBox card = new VBox(15);
        card.setPadding(new Insets(25));
        card.setPrefWidth(520);
        card.setPrefHeight(height);
        card.setStyle("-fx-background-color: #ffffffff; -fx-border-color: " + color
                + "; -fx-border-radius: 15; -fx-background-radius: 15; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 10, 0.5, 0, 4);");

        Text title = new Text(header);
        title.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        title.setFill(Color.web(color));

        GridPane grid = new GridPane();
        grid.setHgap(40);
        grid.setVgap(15);
        grid.setPadding(new Insets(10));

        for (int i = 0; i < info.length; i++) {
            grid.add(makeLabel(info[i][0]), 0, i);
            grid.add(makeValue(info[i][1]), 1, i);
        }

        card.getChildren().addAll(title, grid);
        return card;
    }
}