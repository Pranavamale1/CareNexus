package home.Ambulance_Login_Side;

import java.util.HashMap;
import java.util.Map;

import home.dao.FirebaseAmbulance;
import home.keys.AmbulanceEmergencyAlertKeys;
import javafx.geometry.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

public class EmergencyForm {

    String userEmail;

    public Pane getEmergencyForm(String userEmail) {

        Map<String, String> ambulanceEmergencyFormDetails = new HashMap<>();

        VBox rootVBox = new VBox();
        rootVBox.setPadding(new Insets(20));
        rootVBox.setSpacing(10);
        rootVBox.setStyle("-fx-background-color: white;");

       
        VBox formWrapper = new VBox();
        formWrapper.setPrefWidth(500);
        formWrapper.setPrefHeight(650);
        formWrapper.setStyle(
                "-fx-background-color: white; -fx-border-color: #7f9df8ff; -fx-border-width: 3px; -fx-background-radius: 12px; -fx-border-radius: 12px;");
        formWrapper.setPadding(new Insets(20));
        formWrapper.setAlignment(Pos.TOP_LEFT);

        VBox formContent = new VBox(15);
        formContent.setPadding(new Insets(10));
        formContent.setStyle("-fx-background-color: #e4ebf7ff;");

        Label title = new Label("\u26A1 Emergency Alert Form");
        title.setTextFill(Color.RED);
        title.setFont(new Font("Arial", 24));

        ComboBox<String> incidentType = new ComboBox<>();
        incidentType.getItems().addAll("Road Accident", "Fainted", "Seizure", "Bleeding", "Burn", "Fall", "Other");
        incidentType.setPromptText("Select Incident Type");

   
        CheckBox bleeding = new CheckBox("Bleeding");
        CheckBox unconscious = new CheckBox("Unconscious");
        CheckBox seizure = new CheckBox("Seizure");
        CheckBox cantBreathe = new CheckBox("Can’t Breathe");
        CheckBox broken = new CheckBox("Broken Bones");
        CheckBox burns = new CheckBox("Burns");
        for (CheckBox cb : new CheckBox[] { bleeding, unconscious, seizure, cantBreathe, broken, burns }) {
            cb.setTextFill(Color.BLACK);
        }
       

        TextField locationField = createTextField("Incident Location");
        TextField timeField = createTextField("Time of Incident (e.g., 5:30 PM)");

        Label ageLbl = new Label("Patient Age Range:");
        ageLbl.setTextFill(Color.BLACK);
        ToggleGroup ageGroup = new ToggleGroup();
        HBox ageBox = new HBox(10,
                createRadio("Child", ageGroup),
                createRadio("Teen", ageGroup),
                createRadio("Adult", ageGroup),
                createRadio("Senior", ageGroup));

        Label genderLbl = new Label("Gender:");
        genderLbl.setTextFill(Color.BLACK);
        ToggleGroup genderGroup = new ToggleGroup();
        RadioButton selectedGender = (RadioButton) genderGroup.getSelectedToggle();
        HBox genderBox = new HBox(10,
                createRadio("Male", genderGroup),
                createRadio("Female", genderGroup),
                createRadio("Unknown", genderGroup));

       
        TextField fillerName = createTextField("Your Name (Optional)");
        TextField fillerPhone = createTextField("Your Phone (Optional)");


        TextField hospitalField = createTextField("Target Hospital");

        TextArea hospitalNote = new TextArea();
        hospitalNote.setPromptText("Note to Hospital (e.g., unconscious & bleeding)");
        hospitalNote.setWrapText(true);
        hospitalNote.setPrefRowCount(3);

        Button sendBtn = new Button("Send Alert");
        sendBtn.setStyle(
                "-fx-background-color: #3747cfff; -fx-text-fill: white; -fx-font-size: 14px; -fx-font-weight: bold;");
        sendBtn.setOnAction(e -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Emergency Sent");
            alert.setHeaderText(null);
            alert.setContentText("🚑 Emergency Alert Sent!");
            alert.showAndWait();

            FirebaseAmbulance fp = new FirebaseAmbulance();
            ambulanceEmergencyFormDetails.put(AmbulanceEmergencyAlertKeys.incidentType, incidentType.getValue());
            ambulanceEmergencyFormDetails.put(AmbulanceEmergencyAlertKeys.incidentTime, timeField.getText().trim());
            ambulanceEmergencyFormDetails.put(AmbulanceEmergencyAlertKeys.age, ageLbl.getText().trim());
           
            Toggle selectedAgeToggle = ageGroup.getSelectedToggle();
            if (selectedAgeToggle != null && selectedAgeToggle instanceof RadioButton) {
                RadioButton selectedAge = (RadioButton) selectedAgeToggle;
                ambulanceEmergencyFormDetails.put(AmbulanceEmergencyAlertKeys.age, selectedAge.getText().trim());
            } else {
                ambulanceEmergencyFormDetails.put(AmbulanceEmergencyAlertKeys.age, "Not specified");
            }

            ambulanceEmergencyFormDetails.put(AmbulanceEmergencyAlertKeys.location, locationField.getText().trim());
            ambulanceEmergencyFormDetails.put(AmbulanceEmergencyAlertKeys.phone, fillerPhone.getText().trim());
            ambulanceEmergencyFormDetails.put(AmbulanceEmergencyAlertKeys.targetHospital,
                    hospitalField.getText().trim());
            ambulanceEmergencyFormDetails.put(AmbulanceEmergencyAlertKeys.note, hospitalNote.getText().trim());
            ambulanceEmergencyFormDetails.put(AmbulanceEmergencyAlertKeys.name, fillerName.getText().trim());

            fp.addAmbulanceEmergencyForm(ambulanceEmergencyFormDetails, userEmail);

        });

        formContent.getChildren().addAll(
                title, incidentType,
                locationField, timeField,
                ageLbl, ageBox, genderLbl, genderBox,
                fillerName, fillerPhone,
                hospitalField, hospitalNote, sendBtn);

        ScrollPane scrollPane = new ScrollPane(formContent);
        scrollPane.setFitToWidth(true);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

        VBox.setVgrow(scrollPane, Priority.ALWAYS);
        formWrapper.getChildren().add(scrollPane);

        HBox centerHBox = new HBox(formWrapper);
        centerHBox.setAlignment(Pos.CENTER);
        centerHBox.setPadding(new Insets(10));

        rootVBox.getChildren().addAll(centerHBox);
        return rootVBox;
    }

    private static TextField createTextField(String prompt) {
        TextField tf = new TextField();
        tf.setPromptText(prompt);
        return tf;
    }

    private static RadioButton createRadio(String label, ToggleGroup group) {
        RadioButton rb = new RadioButton(label);
        rb.setToggleGroup(group);
        rb.setTextFill(Color.BLACK);
        return rb;
    }
}