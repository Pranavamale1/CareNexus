package home.Doctors_Login_Side;

import java.util.List;
import java.util.Map;

import home.dao.FirebasePatient;
import home.modal.patient.PatientOrganDonation;
import home.modal.patient.RequestOrganDonation;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class OrganDonatRequestUI {

        VBox listContainer = new VBox(15);
        boolean isRequestListActive = false;
        List<Map<String, String>> myList;

        public Parent getView() {
                Button requestButton = new Button("Request Organs");
                Button donateButton = new Button("Donate Organs");

                styleButton(requestButton);
                styleButton(donateButton);

                requestButton.setOnAction(e -> {
                        isRequestListActive = true;
                        showRequestList();
                });

                donateButton.setOnAction(e -> {
                        isRequestListActive = false;
                        showDonateList();
                });

                HBox buttonBox = new HBox(30, requestButton, donateButton);
                buttonBox.setAlignment(Pos.CENTER);
                buttonBox.setPadding(new Insets(20));

                listContainer.setAlignment(Pos.TOP_CENTER);
                listContainer.setPadding(new Insets(10));

                VBox root = new VBox(20, buttonBox, listContainer);
                root.setAlignment(Pos.TOP_CENTER);
                root.setPadding(new Insets(20));

                // Scene scene = new Scene(root, 700, 500);
                // stage.setTitle("Organ Requests");
                // stage.setScene(scene);
                // stage.show();
                root.setPrefHeight(1400);
                return root;
        }

        private void styleButton(Button button) {
                button.setStyle(
                                "-fx-background-color: #2c8be4ff;" +
                                                "-fx-text-fill: white;" +
                                                "-fx-font-size: 16px;" +
                                                "-fx-padding: 10 25;" +
                                                "-fx-background-radius: 10;" +
                                                "-fx-border-radius: 10;" +
                                                "-fx-border-color: white;" +
                                                "-fx-border-width: 2;" +
                                                "-fx-cursor: hand;");
                DropShadow shadow = new DropShadow();
                shadow.setOffsetX(2);
                shadow.setOffsetY(2);
                shadow.setColor(Color.rgb(0, 0, 0, 0.3));
                button.setEffect(shadow);
        }

        private void showRequestList() {
                listContainer.getChildren().clear();

                List<RequestOrganDonation> dataList = null;
                try {
                        dataList = new FirebasePatient().RequestOrganDataFetch();
                } catch (Exception e) {
                        // TODO Auto-generated catch block
                        e.printStackTrace();
                }

                for (RequestOrganDonation item : dataList) {
                        // Use a default image if you don't have actual image per user
                        HBox row = createRow(item.getName(), "Assets/AppointmentsView/patient1.png",
                                        item.getBloodGroup(), item.getOrgan(), true);
                        listContainer.getChildren().add(row);
                }
        }

        private void showDonateList() {
                listContainer.getChildren().clear();

                List<PatientOrganDonation> dataList = null;
                try {
                        dataList = new FirebasePatient().patientDonateOrganDataFetch();
                } catch (Exception e) {
                        // TODO Auto-generated catch block
                        e.printStackTrace();
                }

                for (PatientOrganDonation item : dataList) {
                        // Use a default image if you don't have actual image per user
                        HBox row = createRow(item.getName(), "Assets/AppointmentsView/patient1.png",
                                        item.getBloodGroup(), item.getOrgan(), false);
                        listContainer.getChildren().add(row);
                }
        }

        private HBox createRow(String name, String imageFile, String bloodGroup, String organ, boolean isRequestList) {

                HBox row = new HBox(20);
                row.setPadding(new Insets(12));
                row.setAlignment(Pos.CENTER);
                row.setMaxWidth(600);
                row.setStyle(
                                "-fx-background-color: #e4f3fa; -fx-background-radius: 10; -fx-border-radius: 10; -fx-border-color: #22b2f5ff; -fx-border-width: 1.5;");
                row.setEffect(new DropShadow(3, Color.rgb(0, 0, 0, 0.3)));

                row.setOnMouseEntered(e -> row.setStyle(
                                "-fx-background-color: #f0f8ff; -fx-background-radius: 10; -fx-border-radius: 10; -fx-border-color: #2c8be4; -fx-border-width: 1.5;"));
                row.setOnMouseExited(e -> row.setStyle(
                                "-fx-background-color: #e4f3fa; -fx-background-radius: 10; -fx-border-radius: 10; -fx-border-color: #22b2f5ff; -fx-border-width: 1.5;"));

                Image image = new Image(getClass().getResourceAsStream("/" + imageFile));
                ImageView imageView = new ImageView(image);
                imageView.setFitWidth(60);
                imageView.setFitHeight(60);
                imageView.setClip(new javafx.scene.shape.Circle(30, 30, 30));

                Text nameText = new Text(name);
                nameText.setFill(Color.BLACK);
                nameText.setFont(Font.font("Arial", FontWeight.NORMAL, 15));
                VBox nameBox = new VBox(nameText);
                nameBox.setAlignment(Pos.CENTER);
                nameBox.setPrefWidth(100);

                Text bloodText = new Text("Blood: " + bloodGroup);
                bloodText.setFill(Color.BLACK);
                bloodText.setFont(Font.font("Arial", FontWeight.NORMAL, 15)); // Increased font size
                VBox bloodBox = new VBox(bloodText);
                bloodBox.setAlignment(Pos.CENTER);
                bloodBox.setPrefWidth(100);

                Text organText = new Text("Organ: " + organ);
                organText.setFill(Color.BLACK);
                organText.setFont(Font.font("Arial", FontWeight.NORMAL, 15));
                VBox organBox = new VBox(organText);
                organBox.setAlignment(Pos.CENTER);
                organBox.setPrefWidth(100);

                Button viewBtn = new Button("View");
                viewBtn.setStyle("-fx-background-color: #1a73e8; -fx-text-fill: white; -fx-font-weight: bold;");
                viewBtn.setPrefWidth(70);
                VBox actionBox = new VBox(viewBtn);
                actionBox.setAlignment(Pos.CENTER);
                actionBox.setPrefWidth(80);

                viewBtn.setOnAction(e -> {
                        if (isRequestList) {
                                showPatientPopup(name, organ, bloodGroup); // not showRequestPopup
                        } else {
                                showDonatePopup(name, bloodGroup, "32", organ, "9876543210",
                                                "Donor wishes to help those in need.");
                        }
                });

                row.getChildren().addAll(imageView, nameBox, bloodBox, organBox, actionBox);
                return row;
        }

        private void showPatientPopup(String name, String organ, String bloodGroup) {
                Stage popup = new Stage();
                popup.initModality(Modality.APPLICATION_MODAL);
                popup.setTitle("Patient Information");

                // Back Button
                Button backButton = new Button("Back");
                backButton.setStyle(
                                "-fx-background-color: transparent; -fx-text-fill: #1a73e8; -fx-font-size: 14px; -fx-cursor: hand;");
                backButton.setOnAction(e -> popup.close());

                HBox backBox = new HBox(backButton);
                backBox.setAlignment(Pos.TOP_LEFT);
                backBox.setPadding(new Insets(0, 0, 10, 0));

                // Content Area
                VBox content = new VBox(12);
                content.setPadding(new Insets(10));
                content.setStyle("-fx-background-color: #ffffff; " +
                                "-fx-border-color: #1a73e8; " +
                                "-fx-border-radius: 12; " +
                                "-fx-background-radius: 12;");
                content.setAlignment(Pos.TOP_LEFT);

                content.getChildren().addAll(
                                createPopupText("👤 Name: " + name),
                                createPopupText("👨‍👦 Father Name: Ramesh " + name.split(" ")[1]),
                                createPopupText("🏠 Address: 123, Sample Street, Some Area"),
                                createPopupText("🫀 Organ Requested: " + organ),
                                createPopupText("🏙 City: Pune"),
                                createPopupText("🗺 State: Maharashtra"),
                                createPopupText("⚥ Gender: Male"),
                                createPopupText("🩸 Blood Group: " + bloodGroup),
                                createPopupText("📞 Emergency Contact Name: Ravi " + name.split(" ")[1]),
                                createPopupText("📱 Emergency Contact Number: 9876543210"),
                                createPopupText("🏥 Emergency Address: 45-B Emergency Lane, Same City"),
                                createPopupText("🆔 Identity Card: Aadhaar Card"),
                                createPopupText("🔢 Identity Card Number: 1234-5678-9012"));

                // Accept and Decline Buttons
                // Accept Button
                Button acceptBtn = new Button("Accept");
                acceptBtn.setStyle(
                                "-fx-background-color: #28a745; -fx-text-fill: white; -fx-font-size: 14px; -fx-padding: 6 20; -fx-background-radius: 8;");
                acceptBtn.setOnMouseEntered(e -> acceptBtn.setStyle(
                                "-fx-background-color: #218838; -fx-text-fill: white; -fx-font-size: 14px; -fx-padding: 6 20; -fx-background-radius: 8;"));
                acceptBtn.setOnMouseExited(e -> acceptBtn.setStyle(
                                "-fx-background-color: #28a745; -fx-text-fill: white; -fx-font-size: 14px; -fx-padding: 6 20; -fx-background-radius: 8;"));

                // Decline Button
                Button declineBtn = new Button("Decline");
                declineBtn.setStyle(
                                "-fx-background-color: #dc3545; -fx-text-fill: white; -fx-font-size: 14px; -fx-padding: 6 20; -fx-background-radius: 8;");
                declineBtn.setOnMouseEntered(e -> declineBtn.setStyle(
                                "-fx-background-color: #c82333; -fx-text-fill: white; -fx-font-size: 14px; -fx-padding: 6 20; -fx-background-radius: 8;"));
                declineBtn.setOnMouseExited(e -> declineBtn.setStyle(
                                "-fx-background-color: #dc3545; -fx-text-fill: white; -fx-font-size: 14px; -fx-padding: 6 20; -fx-background-radius: 8;"));

                acceptBtn.setStyle(
                                "-fx-background-color: #28a745; -fx-text-fill: white; -fx-font-size: 14px; -fx-padding: 6 20; -fx-background-radius: 8;");
                declineBtn.setStyle(
                                "-fx-background-color: #dc3545; -fx-text-fill: white; -fx-font-size: 14px; -fx-padding: 6 20; -fx-background-radius: 8;");

                acceptBtn.setOnAction(e -> {
                        // System.out.println("Request Accepted");
                        popup.close();
                });

                declineBtn.setOnAction(e -> {
                        // System.out.println("Request Declined");
                        popup.close();
                });

                HBox buttonBox = new HBox(15, acceptBtn, declineBtn);
                buttonBox.setAlignment(Pos.CENTER);
                buttonBox.setPadding(new Insets(20, 0, 0, 0));

                VBox fullContent = new VBox(10, backBox, content, buttonBox);
                fullContent.setPadding(new Insets(20));
                fullContent.setAlignment(Pos.TOP_LEFT);

                ScrollPane scrollPane = new ScrollPane(fullContent);
                scrollPane.setFitToWidth(true);
                scrollPane.setStyle("-fx-background: transparent;");

                Scene scene = new Scene(scrollPane, 520, 650); // Adjusted width/height
                popup.setScene(scene);
                popup.showAndWait();
        }

        private void showDonatePopup(String name, String bloodGroup, String age, String organ, String contact,
                        String note) {
                Stage popup = new Stage();
                popup.initModality(Modality.APPLICATION_MODAL);
                popup.setTitle("Donor Information");

                // Back button
                Button backButton = new Button("Back");
                backButton.setStyle(
                                "-fx-background-color: transparent; -fx-text-fill: #007bff; -fx-font-size: 14px; -fx-cursor: hand;");
                backButton.setOnAction(e -> popup.close());

                // Title
                Label titleLabel = new Label("Donor Details");
                titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 22));
                titleLabel.setTextFill(Color.web("#2c3e50"));

                // Info Labels
                Label nameLabel = new Label("👤 Full Name: " + name);
                Label bloodLabel = new Label("🩸 Blood Group: " + bloodGroup);
                Label ageLabel = new Label("🎂 Age: " + age);
                Label organLabel = new Label("🫁 Donating Organ: " + organ);
                Label contactLabel = new Label("📞 Contact Number: " + contact);
                Label noteLabel = new Label("📝 Note: " + note);

                for (Label label : new Label[] { nameLabel, bloodLabel, ageLabel, organLabel, contactLabel,
                                noteLabel }) {
                        label.setFont(Font.font("Arial", FontWeight.NORMAL, 16));
                        label.setTextFill(Color.BLACK);
                }

                // Accept button
                Button acceptBtn = new Button("Accept");
                acceptBtn.setStyle(
                                "-fx-background-color: #28a745; -fx-text-fill: white; -fx-font-size: 14px; -fx-padding: 6 20; -fx-background-radius: 10;");
                acceptBtn.setOnMouseEntered(e -> acceptBtn.setStyle(
                                "-fx-background-color: #218838; -fx-text-fill: white; -fx-font-size: 14px; -fx-padding: 6 20; -fx-background-radius: 10;"));
                acceptBtn.setOnMouseExited(e -> acceptBtn.setStyle(
                                "-fx-background-color: #28a745; -fx-text-fill: white; -fx-font-size: 14px; -fx-padding: 6 20; -fx-background-radius: 10;"));

                // Reject button
                Button rejectBtn = new Button("Reject");
                rejectBtn.setStyle(
                                "-fx-background-color: #dc3545; -fx-text-fill: white; -fx-font-size: 14px; -fx-padding: 6 20; -fx-background-radius: 10;");
                rejectBtn.setOnMouseEntered(e -> rejectBtn.setStyle(
                                "-fx-background-color: #c82333; -fx-text-fill: white; -fx-font-size: 14px; -fx-padding: 6 20; -fx-background-radius: 10;"));
                rejectBtn.setOnMouseExited(e -> rejectBtn.setStyle(
                                "-fx-background-color: #dc3545; -fx-text-fill: white; -fx-font-size: 14px; -fx-padding: 6 20; -fx-background-radius: 10;"));
                VBox contentBox = new VBox(15);
                contentBox.setPadding(new Insets(20));
                contentBox.setAlignment(Pos.TOP_LEFT);
                contentBox.setStyle(
                                "-fx-background-color: #ffffff; -fx-background-radius: 12; -fx-border-radius: 12; -fx-border-color: #e0e0e0; -fx-border-width: 1;");
                contentBox.getChildren().addAll(
                                titleLabel, nameLabel, bloodLabel, ageLabel, organLabel, contactLabel, noteLabel);

                HBox actionBox = new HBox(20, acceptBtn, rejectBtn);
                actionBox.setAlignment(Pos.CENTER);

                VBox fullBox = new VBox(20, backButton, contentBox, actionBox);
                fullBox.setPadding(new Insets(15));

                ScrollPane scrollPane = new ScrollPane(fullBox);
                scrollPane.setFitToWidth(true);
                scrollPane.setStyle("-fx-background-color: transparent;");

                Scene scene = new Scene(scrollPane, 500, 520);
                popup.setScene(scene);
                popup.showAndWait();
        }

        private Text createPopupText(String value) {
                Text text = new Text(value);
                text.setFont(Font.font("Arial", 16));
                text.setFill(Color.web("#333333"));
                return text;
        }
}