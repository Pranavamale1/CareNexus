package home.Home;

import java.util.HashMap;
import java.util.Map;

import home.dao.FirebasePatient;
import home.keys.PatientAppointmentDetailsKeys;
// import home.keys.PatientRegistrationKeysPage;
import javafx.geometry.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;

//import javafx.stage.Stage;

public class BookAppointmentForm {
    BorderPane borderPane;
    String formattedDate = null;
    Map<String, String> PatientAppointmentBookingDetails = new HashMap<>();
    String userEmail;

    public VBox showForm(BorderPane borderPane, String userEmail) {
        // Stage dialog = new Stage();
        // dialog.initModality(Modality.APPLICATION_MODAL);
        // dialog.initOwner(owner);
        // dialog.setTitle("Book Appointment");

        // Back Button at Top-Left
        Button backButton = new Button("Back");
        backButton.setStyle(
                "-fx-background-color: #3B82F6;" + // Blue background
                        "-fx-text-fill: white;" + // White text
                        "-fx-font-size: 14px;" + // Font size
                        "-fx-font-weight: bold;" + // Bold text
                        "-fx-background-radius: 8px;" + // Rounded corners
                        "-fx-padding: 6px 12px;" + // Padding inside button
                        "-fx-cursor: hand;" // Pointer cursor on hover
        );

        backButton.setOnAction(e -> {
            // dialog.close()
            MainView view = new MainView();
            ScrollPane sc = new ScrollPane(view.getView(borderPane, userEmail));
            sc.setFitToHeight(true);
            sc.setFitToWidth(true);
            sc.setStyle("-fx-background-color: transparent;");

            borderPane.setCenter(sc);
        });

        HBox backContainer = new HBox(backButton);
        backContainer.setAlignment(Pos.CENTER_LEFT);
        backContainer.setPadding(new Insets(0, 0, 10, 0));

        // Form Fields
        TextField nameField = createTextField("Enter fullname");
        TextField emailField = createTextField("Enter email address");
        ComboBox<String> genderBox = createComboBox("Select", "Male", "Female", "Other");
        TextField ageField = createTextField("Enter age");

        TextField phoneField = createTextField("Enter phone number");
        DatePicker datePicker = new DatePicker();
        datePicker.setPromptText("dd-mm-yyyy");
        datePicker.setStyle("-fx-padding: 8; -fx-border-color: #ddd; -fx-border-radius: 6;");

        TextField timeField = createTextField("--:-- --");

        TextArea problemField = new TextArea();
        problemField.setPromptText("Enter Problem");
        problemField.setStyle("-fx-padding: 10; -fx-border-color: #ddd; -fx-border-radius: 6;");
        problemField.setPrefRowCount(3);

        // Grid Layout
        GridPane grid = new GridPane();
        grid.setHgap(20);
        grid.setVgap(15);
        grid.setPadding(new Insets(10));
        ColumnConstraints col = new ColumnConstraints();
        col.setPercentWidth(25);
        col.setHgrow(Priority.ALWAYS);
        grid.getColumnConstraints().addAll(col, col, col, col);

        grid.add(createLabel("Patient Name"), 0, 0);
        grid.add(nameField, 0, 1);
        grid.add(createLabel("Patient Email"), 1, 0);
        grid.add(emailField, 1, 1);
        grid.add(createLabel("Gender"), 2, 0);
        grid.add(genderBox, 2, 1);
        grid.add(createLabel("Age"), 3, 0);
        grid.add(ageField, 3, 1);

        grid.add(createLabel("Patient Phone"), 0, 2);
        grid.add(phoneField, 0, 3);
        grid.add(createLabel("Select Date"), 1, 2);
        grid.add(datePicker, 1, 3);
        grid.add(createLabel("Select Time"), 2, 2);
        grid.add(timeField, 2, 3);

        grid.add(createLabel("Problem"), 0, 4);
        grid.add(problemField, 0, 5, 4, 1);

        // Book Button
        Button bookBtn = new Button("Book Appointment");
        bookBtn.setStyle(
                "-fx-background-color: #3B82F6;" +
                        "-fx-text-fill: white;" +
                        "-fx-border-radius: 5;" +
                        "-fx-background-radius: 5;" +
                        "-fx-padding: 8 20;" +
                        "-fx-pref-width: 160;");

        bookBtn.setOnAction(e -> {

            if (nameField.getText().isEmpty()
                    || emailField.getText().isEmpty()
                    || genderBox.getValue() == null
                    || ageField.getText().isEmpty()
                    || phoneField.getText().isEmpty()
                    || datePicker.getValue() == null
                    || timeField.getText().isEmpty()
                    || problemField.getText().isEmpty()) {

                showAlert(Alert.AlertType.WARNING, "Please fill in all fields.");
                return;
            }
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Appointment Confirmed");
            alert.setHeaderText(null);
            alert.setContentText("Your appointment booking request sent successfully!");
            alert.showAndWait();

            FirebasePatient fp = new FirebasePatient();

            PatientAppointmentBookingDetails.put(PatientAppointmentDetailsKeys.name, nameField.getText().trim());
            PatientAppointmentBookingDetails.put(PatientAppointmentDetailsKeys.email, emailField.getText().trim());
            PatientAppointmentBookingDetails.put(PatientAppointmentDetailsKeys.age, ageField.getText().trim());
            PatientAppointmentBookingDetails.put(PatientAppointmentDetailsKeys.contact, phoneField.getText().trim());

            LocalDate selectedDate = datePicker.getValue();
            if (selectedDate != null) {
                String formattedDate = selectedDate.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
                // Now you can assign it to a String variable
                String selectTime = formattedDate;
                System.out.println("Selected Date: " + selectTime);
            } else {
                System.out.println("No date selected.");
            }

            if (selectedDate != null) {
                formattedDate = selectedDate.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
                PatientAppointmentBookingDetails.put(PatientAppointmentDetailsKeys.date, formattedDate);
            }

            PatientAppointmentBookingDetails.put(PatientAppointmentDetailsKeys.date, formattedDate);
            PatientAppointmentBookingDetails.put(PatientAppointmentDetailsKeys.problem, problemField.getText().trim());
            PatientAppointmentBookingDetails.put(PatientAppointmentDetailsKeys.time, timeField.getText().trim());
            PatientAppointmentBookingDetails.put(PatientAppointmentDetailsKeys.gender, genderBox.getValue());

            fp.addPatientAppointmentBookingDetails(PatientAppointmentBookingDetails, userEmail);

            nameField.clear();
            emailField.clear();
            genderBox.setValue(null);
            ageField.clear();
            phoneField.clear();
            datePicker.setValue(null);
            timeField.clear();
            problemField.clear();
        });

        HBox buttonBox = new HBox(bookBtn);
        buttonBox.setAlignment(Pos.CENTER_RIGHT);
        grid.add(buttonBox, 3, 6);

        // Card container styling
        VBox container = new VBox(10, backContainer, new Label("Book Appointment"), grid);
        container.setPadding(new Insets(20));
        container.setMaxWidth(1000);
        container.setStyle(
                "-fx-background-color: #f8f9fa;" +
                        "-fx-background-radius: 12;" +
                        "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 10, 0, 0, 5);");

        VBox root = new VBox(container);
        root.setPadding(new Insets(40));
        root.setAlignment(Pos.TOP_CENTER);
        root.setStyle("-fx-background-color: #ffffff;");

        // Scene scene = new Scene(root, 1100, 600);
        // dialog.setScene(scene);
        // dialog.showAndWait();
        return root;
    }

    private TextField createTextField(String prompt) {
        TextField tf = new TextField();
        tf.setPromptText(prompt);
        tf.setStyle(
                "-fx-padding: 8;" +
                        "-fx-border-color: #ccc;" +
                        "-fx-border-radius: 6;" +
                        "-fx-background-radius: 6;" +
                        "-fx-pref-width: 100%;");
        return tf;
    }

    private ComboBox<String> createComboBox(String prompt, String... items) {
        ComboBox<String> box = new ComboBox<>();
        box.getItems().addAll(items);
        box.setPromptText(prompt);
        box.setStyle(
                "-fx-padding: 6;" +
                        "-fx-border-color: #ccc;" +
                        "-fx-border-radius: 6;" +
                        "-fx-background-radius: 6;");
        return box;
    }

    private Label createLabel(String text) {
        Label label = new Label(text);
        label.setFont(Font.font("Arial", 14));
        return label;
    }

    private void showAlert(Alert.AlertType alertType, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle("Alert");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

}