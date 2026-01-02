package home.Doctors_Login_Side;

import java.util.HashMap;
import java.util.Map;

import home.dao.FirebaseDoctor;
import home.keys.prescriptionKeys;
import javafx.animation.FadeTransition;
import javafx.animation.TranslateTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import javafx.util.Duration;

public class DoctorSidePrescription {

    public VBox getPrescriptionForm(String patientName, StackPane rootStackPane,String imageurl) {
        System.out.println("method called");

        VBox popupPane = new VBox(12);
        popupPane.setPadding(new Insets(22));
        popupPane.setStyle(
                "-fx-background-color: #FFFFFF;" +
                        "-fx-border-color: #D0D0D0;" +
                        "-fx-border-width: 1.5;" +
                        "-fx-border-radius: 16;" +
                        "-fx-background-radius: 16;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.08), 15, 0.1, 0, 4);");
        popupPane.setPrefWidth(400);
        popupPane.setMaxHeight(600);
        popupPane.setAlignment(Pos.TOP_LEFT);

        // 📝 Title & ❌ Close button
        Label titleLabel = new Label("📝 Add Prescription");
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        titleLabel.setTextFill(Color.web("#2C3E50"));

        Button closeBtn = new Button("❌");
        closeBtn.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        closeBtn.setStyle("-fx-background-color: transparent; -fx-text-fill: #888888; -fx-cursor: hand;");
        closeBtn.setTooltip(new Tooltip("Close"));

        closeBtn.setOnAction(e -> {
            rootStackPane.getChildren().remove(popupPane);
        });

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        HBox titleBar = new HBox(titleLabel, spacer, closeBtn);
        titleBar.setAlignment(Pos.CENTER_LEFT);
        titleBar.setSpacing(10);

        // 📋 Fields (all using TextField now)
        TextField nameField = createTextField("Enter patient name...", true);
         TextField ageField = createTextField("Enter your age...", true);
          TextField genderField = createTextField("Enter gender...", true);
        TextField diseaseField = createTextField("e.g. Diabetes, Hypertension...", true);
        TextField symptomsField = createTextField("Describe patient's symptoms...", true);
        TextField diagnosisField = createTextField("Doctor's diagnosis here...", true);
        TextField medsField = createTextField("List of prescribed medicines...", true);
        TextField testField = createTextField("Optional: Suggested lab tests", true);
        TextField nextVisitField = createTextField("Optional: Next visit date", true);

        VBox labels = new VBox(6,
                createLabel("Patient Name:"), nameField,
                createLabel("age:"), ageField,
                createLabel("gender:"), genderField,
               
                createLabel("Disease:"), diseaseField,
                createLabel("Symptoms:"), symptomsField,
                createLabel("Diagnosis:"), diagnosisField,
                createLabel("Medicines:"), medsField,
                createLabel("Recommended Tests:"), testField,
                createLabel("Next Visit Date:"), nextVisitField);

           

        // ✅ Status Message
        Label statusMsg = new Label("");
        statusMsg.setFont(Font.font("Arial", FontWeight.BOLD, 13));
        statusMsg.setTextFill(Color.web("#28A745"));

        // 💾 Save & Send buttons
        Button save = new Button("💾 Save");
        Button send = new Button("Send to Pharmacy");

        save.setStyle("-fx-background-color: #28A745; -fx-text-fill: white; -fx-background-radius: 8;");
        send.setStyle("-fx-background-color: #5d8fee; -fx-text-fill: white; -fx-background-radius: 8;");

        HBox buttonBox = new HBox(10, save, send);
        buttonBox.setAlignment(Pos.CENTER_RIGHT);
        buttonBox.setPadding(new Insets(10, 0, 0, 0));

        popupPane.getChildren().addAll(titleBar, labels, buttonBox, statusMsg);

        // ✅ Save Action
        save.setOnAction(e -> {
            showToast("✅ Prescription saved!", rootStackPane);
            rootStackPane.getChildren().remove(popupPane);
        });

        // 📤 Send to Pharmacy Action
        send.setOnAction(e -> {
            Map<String,String>myMap=new HashMap<>();
            myMap.put(prescriptionKeys.patientName,nameField.getText().trim());
            myMap.put(prescriptionKeys.age,ageField.getText().trim());
            myMap.put(prescriptionKeys.gender,genderField.getText().trim());
             myMap.put(prescriptionKeys.Disease,diseaseField.getText().trim());
              myMap.put(prescriptionKeys.Symptoms,symptomsField.getText().trim());
               myMap.put(prescriptionKeys.Diagnosis,diagnosisField.getText().trim());
                myMap.put(prescriptionKeys.Medicines,medsField.getText().trim());
                 myMap.put(prescriptionKeys.RecommendedTests,testField.getText().trim());
                  myMap.put(prescriptionKeys.nextVisitDate,nextVisitField.getText().trim());
                 myMap.put(prescriptionKeys.imageUrl,imageurl);

                  System.out.println(myMap);
            FirebaseDoctor fd = new FirebaseDoctor();
            fd.addPrescriptionData(myMap, patientName);
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Pharmacy");
            alert.setHeaderText(null);
            alert.setContentText("Prescription sent to pharmacy! 🏥");
            alert.showAndWait();
            rootStackPane.getChildren().remove(popupPane);
            
            // FirebaseDoctor fd = new FirebaseDoctor();
            // fd.addPrescriptionData(myMap, patientName);
        });

        popupPane.setTranslateX(400);
        TranslateTransition slideIn = new TranslateTransition(Duration.millis(250), popupPane);
        slideIn.setToX(0);
        slideIn.play();

        return popupPane;
    }


    private Label createLabel(String text) {
        Label lbl = new Label(text);
        lbl.setFont(Font.font("Arial", FontWeight.BOLD, 13));
        lbl.setTextFill(Color.web("#2C3E50"));
        return lbl;
    }

    private TextField createTextField(String prompt, boolean editable) {
        TextField tf = new TextField();
        tf.setPromptText(prompt);
        tf.setEditable(editable);
        tf.setStyle("-fx-background-color: #F9F9F9; -fx-border-color: #DDDDDD; -fx-background-radius: 6;");
        return tf;
    }

    // ✅ Toast on Save
    private void showToast(String message, StackPane rootStack) {
        Label toast = new Label(message);
        toast.setStyle(
                "-fx-background-color: #323232; -fx-text-fill: white; -fx-padding: 10px 20px; -fx-background-radius: 20;");
        toast.setOpacity(0);
        StackPane.setAlignment(toast, Pos.BOTTOM_CENTER);
        rootStack.getChildren().add(toast);

        FadeTransition ft = new FadeTransition(Duration.seconds(2), toast);
        ft.setFromValue(0);
        ft.setToValue(1);
        ft.setCycleCount(2);
        ft.setAutoReverse(true);
        ft.play();

        ft.setOnFinished(e -> rootStack.getChildren().remove(toast));
    }
}