package home.Home;

import java.util.HashMap;
import java.util.Map;

import home.dao.FirebasePatient;
import home.keys.PatientDonateOrganKeys;
import javafx.geometry.*;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class DonateOrganView {

        Map<String, String> patientDonateRequestList = new HashMap<>();

        private Label nameValue, bloodGroupValue, ageValue, organValue, noteValue;
        String userEmail;
        public Parent getView(String userEmail) {

                this.userEmail = userEmail;

                VBox root = new VBox(30);
                root.setPadding(new Insets(30));
                root.setAlignment(Pos.TOP_CENTER);
                root.setStyle("-fx-background-color: #f2f0f2;");

                

                Label title = new Label("🫁 Organ Donation Registration");
                title.setFont(Font.font("Arial", FontWeight.BOLD, 24));
                title.setTextFill(Color.web("#2C3E50"));

                // Register button
                Button registerBtn = new Button("Register as Donor");
                registerBtn.setStyle("-fx-background-color: #2E8B57; -fx-text-fill: white; -fx-font-weight: bold;");
                registerBtn.setOnAction(e -> showRegistrationPopup());

                // Donor info display box
                VBox infoBox = new VBox(10);
                infoBox.setPadding(new Insets(10));
                infoBox.setStyle("-fx-border-color: gray; -fx-border-width: 1; -fx-background-color: #f8f8f8;");
                infoBox.setPrefWidth(400);

                nameValue = new Label("Not Registered");
                bloodGroupValue = new Label("-");
                ageValue = new Label("-");
                organValue = new Label("-");
                noteValue = new Label("-");

                infoBox.getChildren().addAll(
                                buildInfoRow("👤 Full Name:", nameValue),
                                buildInfoRow("🪜 Blood Group:", bloodGroupValue),
                                buildInfoRow("🦳 Age:", ageValue),
                                buildInfoRow("🏥 Donating Organ:", organValue),
                                buildInfoRow("📍 Note:", noteValue));

                // Awareness section title
                Label awarenessTitle = new Label("ORGAN AND TISSUE DONATION");
                awarenessTitle.setFont(Font.font("Arial", FontWeight.EXTRA_BOLD, 24));
                awarenessTitle.setTextAlignment(TextAlignment.CENTER);
                awarenessTitle.setTextFill(Color.web("#2C3E50"));

                // Awareness description
                Label awarenessDesc = new Label(
                                "Organ donation is a process to implant an organ from a living being or a cadaver to another living being to replace the lost function of one's organs.");
                awarenessDesc.setFont(Font.font("Arial", 14));
                awarenessDesc.setWrapText(true);
                awarenessDesc.setTextAlignment(TextAlignment.CENTER);
                awarenessDesc.setMaxWidth(700);
                awarenessDesc.setTextFill(Color.web("#444"));

                // Bottom cha Info card Section aheya re ha 
                HBox infoCards = new HBox(25);
                infoCards.setAlignment(Pos.CENTER);

                infoCards.getChildren().addAll(
                                createInfoCard("🫀", "WHAT IS ORGAN AND TISSUE DONATION?",
                                                "Organ donation means that a person during his life time pledges...",
                                                "#E74C3C"),
                                createInfoCard("🧬", "WHAT IS TRANSPLANTATION?",
                                                "Transplantation of human cells, tissues or organs saves lives...",
                                                "#2980B9"),
                                createInfoCard("👨‍👩‍👧‍👦", "WHO CAN DONATE?",
                                                "Any person not less than 18 years of age...", "#27AE60"));

                root.getChildren().addAll(
                                title, registerBtn, infoBox, new Separator(),
                                awarenessTitle, awarenessDesc, infoCards);

                ScrollPane scrollPane = new ScrollPane(root);
                scrollPane.setFitToWidth(true);
                scrollPane.setStyle("-fx-background: #f2f0f2;");
                scrollPane.setPrefHeight(900);
                return scrollPane;
        }

        private HBox buildInfoRow(String label, Label valueLabel) {
                Label lbl = new Label(label);
                lbl.setFont(Font.font("Arial", FontWeight.SEMI_BOLD, 14));
                valueLabel.setFont(Font.font("Arial", 14));
                HBox row = new HBox(10, lbl, valueLabel);
                row.setAlignment(Pos.CENTER_LEFT);
                return row;
        }

        
        private VBox createInfoCard(String emoji, String title, String body, String colorHex) {
                Label icon = new Label(emoji);
                icon.setFont(Font.font(42));

                Label titleLabel = new Label(title);
                titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
                titleLabel.setWrapText(true);
                titleLabel.setTextAlignment(TextAlignment.CENTER);

                Label descLabel = new Label(body);
                descLabel.setFont(Font.font("Arial", 12));
                descLabel.setWrapText(true);
                descLabel.setTextAlignment(TextAlignment.CENTER);
                descLabel.setTextFill(Color.web("#555"));

                VBox card = new VBox(10, icon, titleLabel, descLabel);
                card.setAlignment(Pos.TOP_CENTER);
                card.setPadding(new Insets(20));
                card.setPrefWidth(240);
                

                card.setStyle(
                                "-fx-background-color: white;" +
                                                "-fx-border-color: " + colorHex + ";" +
                                                "-fx-border-width: 1.5;" +
                                                "-fx-border-radius: 15;" +
                                                "-fx-background-radius: 15;" +
                                                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.08), 8, 0, 0, 3);");

                card.setOnMouseEntered(e -> card.setStyle("""
                                -fx-background-color: #ffffff;
                                -fx-border-color: #2E8B57;
                                -fx-border-width: 1.5;
                                -fx-border-radius: 15;
                                -fx-background-radius: 15;
                                -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 10, 0, 0, 4);
                                """));

                card.setOnMouseExited(e -> card.setStyle("""
                                -fx-background-color: white;
                                -fx-border-color: transparent;
                                -fx-border-radius: 15;
                                -fx-background-radius: 15;
                                -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.08), 8, 0, 0, 3);
                                """));

                return card;
        }

        private void showRegistrationPopup() {
                Stage popup = new Stage();
                popup.initModality(Modality.APPLICATION_MODAL);
                popup.setTitle("Donor Registration");

                VBox form = new VBox(15);
                form.setPadding(new Insets(20));
                form.setAlignment(Pos.CENTER);

                TextField nameField = new TextField();
                nameField.setPromptText("Full Name");

                TextField ageField = new TextField();
                ageField.setPromptText("Age");

                TextField bloodGroupField = new TextField();
                bloodGroupField.setPromptText("Blood Group");

                ComboBox<String> organBox = new ComboBox<>();
                organBox.getItems().addAll("Kidney", "Liver", "Heart", "Eyes", "Lungs", "Skin");
                organBox.setPromptText("Select Organ");

                TextArea noteField = new TextArea();
                noteField.setPromptText("Additional Note (optional)");
                noteField.setPrefRowCount(3);

                Button submit = new Button("Submit");
                Label msg = new Label();

                submit.setOnAction(e -> {
                        nameValue.setText(nameField.getText());
                        ageValue.setText(ageField.getText());
                        bloodGroupValue.setText(bloodGroupField.getText());
                        organValue.setText(organBox.getValue() != null ? organBox.getValue() : "-");
                        noteValue.setText(noteField.getText().isEmpty() ? "-" : noteField.getText());

                        FirebasePatient fp = new FirebasePatient();

                        patientDonateRequestList.put(PatientDonateOrganKeys.name, nameField.getText().trim());
                        patientDonateRequestList.put(PatientDonateOrganKeys.bloodGroup,
                                        bloodGroupField.getText().trim());
                        patientDonateRequestList.put(PatientDonateOrganKeys.age, ageField.getText().trim());
                        patientDonateRequestList.put(PatientDonateOrganKeys.organ, organValue.getText().trim());
                        patientDonateRequestList.put(PatientDonateOrganKeys.note, noteField.getText().trim());

                        fp.addDonateOrgan(patientDonateRequestList,userEmail);

                        popup.close();
                        showConfirmation("Thank you! You are now registered as a donor.");
                });

                form.getChildren().addAll(
                                new Label("Please fill the donor details:"),
                                nameField, ageField, bloodGroupField, organBox, noteField, submit, msg);

                Scene scene = new Scene(form, 350, 400);
                popup.setScene(scene);
                popup.showAndWait();
        }

        private void showConfirmation(String message) {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Donation Registered");
                alert.setHeaderText(null);
                alert.setContentText(message);
                alert.showAndWait();
        }
}
