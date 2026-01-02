
// package home.Home;

// import javafx.geometry.*;
// import javafx.scene.Parent;
// import javafx.scene.control.*;
// import javafx.scene.layout.*;
// import javafx.scene.control.Alert.AlertType;

// public class contactsupport {

//     public Parent getView() {
//         VBox mainLayout = new VBox(30);
//         mainLayout.setPadding(new Insets(40));
//         mainLayout.setStyle("-fx-background-color: white;");
//         mainLayout.setAlignment(Pos.TOP_CENTER);

//         Label title = new Label("📞 Need Help? Contact Us");
//         title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

//         VBox formBox = new VBox(25);
//         formBox.setPadding(new Insets(30));
//         formBox.setAlignment(Pos.CENTER);
//         formBox.setMaxWidth(600);
//         formBox.setStyle(
//             "-fx-background-color: white; -fx-background-radius: 15;" +
//             "-fx-border-color: #dce5f5; -fx-border-radius: 15; -fx-border-width: 2;"
//         );

//         // Dropdown for issue type
//         ComboBox<String> issueType = new ComboBox<>();
//         issueType.getItems().addAll("General Inquiry", "Technical Issue", "Account Problem", "Feedback");
//         issueType.setPromptText("Select Issue Type");
//         styleInput(issueType);

//         TextField emailField = new TextField();
//         emailField.setPromptText("Your Email");
//         styleInput(emailField);

//         TextArea messageField = new TextArea();
//         messageField.setPromptText("Write your message...");
//         messageField.setPrefHeight(120);
//         messageField.setWrapText(true);
//         messageField.setStyle(
//             "-fx-font-size: 14px; -fx-background-radius: 10; -fx-border-radius: 10;" +
//             "-fx-border-color: #dce5f5; -fx-padding: 8;"
//         );

//         Button sendBtn = new Button("🚀 Send Message");
//         sendBtn.setStyle(
//             "-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-size: 16px;" +
//             "-fx-font-weight: bold; -fx-background-radius: 10; -fx-padding: 10 28;"
//         );

//         sendBtn.setOnAction(e -> {
//             String email = emailField.getText().trim();
//             String msg = messageField.getText().trim();
//             String type = issueType.getValue();

//             if (email.isEmpty() || msg.isEmpty() || type == null) {
//                 showAlert(AlertType.ERROR, "Please fill in all fields and select issue type.");
//             } else if (!email.contains("@")) {
//                 showAlert(AlertType.WARNING, "Please enter a valid email address.");
//             } else {
//                 showAlert(AlertType.INFORMATION, "✅ Message sent successfully!\nOur team will get back to you soon.");
//                 emailField.clear();
//                 messageField.clear();
//                 issueType.setValue(null);
//             }
//         });

//         formBox.getChildren().addAll(issueType, emailField, messageField, sendBtn);
//         mainLayout.getChildren().addAll(title, formBox);
//         return mainLayout;
//     }

//     private void styleInput(Control field) {
//         field.setStyle(
//             "-fx-font-size: 14px; -fx-background-radius: 10; -fx-border-radius: 10;" +
//             "-fx-border-color: #dce5f5; -fx-padding: 8; -fx-pref-height: 42;"
//         );
//         if (field instanceof TextField) {
//             ((TextField) field).setPrefWidth(320);
//         }
//         if (field instanceof ComboBox) {
//             ((ComboBox<?>) field).setPrefWidth(320);
//         }
//     }

//     private void showAlert(AlertType type, String msg) {
//         Alert alert = new Alert(type);
//         alert.setTitle("Support");
//         alert.setHeaderText(null);
//         alert.setContentText(msg);
//         alert.showAndWait();
//     }
// }

package home.Home;

import java.util.HashMap;
import java.util.Map;

import home.dao.ContactSupport;

import home.keys.contactSupportkeys;
import javafx.geometry.*;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.control.Alert.AlertType;

public class contactsupport {

    // FirebasePatient fp = new FirebasePatient();
    String userEmail;

    public Parent getView(String userEmail) {

        this.userEmail = userEmail;

        Map<String, String> getPatientReiew = new HashMap<>();

        VBox mainLayout = new VBox(30);
        mainLayout.setPadding(new Insets(40));
        mainLayout.setStyle("-fx-background-color: white;");
        mainLayout.setAlignment(Pos.TOP_CENTER);

        Label title = new Label("📞 Need Help? Contact Us");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        VBox formBox = new VBox(25);
        formBox.setPadding(new Insets(30));
        formBox.setAlignment(Pos.CENTER);
        formBox.setMaxWidth(600);
        formBox.setStyle(
                "-fx-background-color: white; -fx-background-radius: 15;" +
                        "-fx-border-color: #dce5f5; -fx-border-radius: 15; -fx-border-width: 2;");

        // Dropdown for issue type
        ComboBox<String> issueType = new ComboBox<>();
        issueType.getItems().addAll("General Inquiry", "Technical Issue", "Account Problem", "Feedback");
        issueType.setPromptText("Select Issue Type");
        styleInput(issueType);

        TextField emailField = new TextField();
        emailField.setPromptText("Your Email");
        styleInput(emailField);

        TextArea messageField = new TextArea();
        messageField.setPromptText("Write your message...");
        messageField.setPrefHeight(120);
        messageField.setWrapText(true);
        messageField.setStyle(
                "-fx-font-size: 14px; -fx-background-radius: 10; -fx-border-radius: 10;" +
                        "-fx-border-color: #dce5f5; -fx-padding: 8;");

        Button sendBtn = new Button("🚀 Send Message");
        sendBtn.setStyle(
                "-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-size: 16px;" +
                        "-fx-font-weight: bold; -fx-background-radius: 10; -fx-padding: 10 28;");

        sendBtn.setOnAction(e -> {
            String email = emailField.getText().trim();
            String msg = messageField.getText().trim();
            String type = issueType.getValue();
            ContactSupport fp = new ContactSupport();
            getPatientReiew.put(contactSupportkeys.issue, issueType.getValue());
            getPatientReiew.put(contactSupportkeys.email, emailField.getText().trim());
            getPatientReiew.put(contactSupportkeys.message, messageField.getText().trim());

            fp.addcontactSupportData(getPatientReiew, userEmail);

            if (email.isEmpty() || msg.isEmpty() || type == null) {
                showAlert(AlertType.ERROR, "Please fill in all fields and select issue type.");
            } else if (!email.contains("@")) {
                showAlert(AlertType.WARNING, "Please enter a valid email address.");
            } else {
                showAlert(AlertType.INFORMATION, "✅ Message sent successfully!\nOur team will get back to you soon.");
                emailField.clear();
                messageField.clear();
                issueType.setValue(null);
            }

        });

        formBox.getChildren().addAll(issueType, emailField, messageField, sendBtn);
        mainLayout.getChildren().addAll(title, formBox);

        return mainLayout;
    }

    private void styleInput(Control field) {
        field.setStyle(
                "-fx-font-size: 14px; -fx-background-radius: 10; -fx-border-radius: 10;" +
                        "-fx-border-color: #dce5f5; -fx-padding: 8; -fx-pref-height: 42;");
        if (field instanceof TextField) {
            ((TextField) field).setPrefWidth(320);
        }
        if (field instanceof ComboBox) {
            ((ComboBox<?>) field).setPrefWidth(320);
        }
    }

    private void showAlert(AlertType type, String msg) {
        Alert alert = new Alert(type);
        alert.setTitle("Support");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}