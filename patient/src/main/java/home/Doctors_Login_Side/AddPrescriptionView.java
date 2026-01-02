package home.Doctors_Login_Side;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class AddPrescriptionView {

    public BorderPane getView() {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #f9f9f9;");

        Label titleLabel = new Label("Prescription");
        titleLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: white;");
        StackPane titlePane = new StackPane(titleLabel);
        titlePane.setPadding(new Insets(10));
        titlePane.setStyle("-fx-background-color: navy;");
        root.setTop(titlePane);

        Button addBtn = new Button("Add Prescription");
        addBtn.setStyle(
                "-fx-background-color: #3f51b5; -fx-text-fill: white; -fx-padding: 8 15 8 15; -fx-background-radius: 6;");
        addBtn.setOnAction(e -> openPrescriptionPopup());

        VBox buttonBox = new VBox(10, addBtn);
        buttonBox.setAlignment(Pos.TOP_LEFT);
        buttonBox.setPadding(new Insets(20, 0, 0, 20));

        root.setCenter(buttonBox);

        return root;
    }

    private void openPrescriptionPopup() {
        Stage popup = new Stage();
        popup.initModality(Modality.APPLICATION_MODAL);
        popup.setTitle("Add Medicine");

        VBox layout = new VBox(10);
        layout.setPadding(new Insets(20));
        layout.setAlignment(Pos.CENTER);

        ComboBox<String> medicineDropdown = new ComboBox<>();
        medicineDropdown.getItems().addAll("Paracetamol", "Ibuprofen", "Amoxicillin", "Metformin", "Aspirin");
        medicineDropdown.setPromptText("Select Medicine");

        Button submitBtn = new Button("Submit");
        submitBtn.setOnAction(event -> popup.close()); // Placeholder functionality

        layout.getChildren().addAll(new Label("Choose a medicine:"), medicineDropdown, submitBtn);

        Scene scene = new Scene(layout, 300, 200);
        popup.setScene(scene);
        popup.showAndWait();
    }
}
