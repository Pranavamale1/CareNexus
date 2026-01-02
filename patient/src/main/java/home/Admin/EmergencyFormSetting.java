package home.Admin;

import javafx.geometry.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

public class EmergencyFormSetting implements BasePopup {

    private boolean isEditMode = false;

    @Override
    public Pane getPopup(StackPane rootStack) {
        VBox rootVBox = new VBox();
        rootVBox.setStyle("-fx-background-color: #f0f9ff;"); // Soft light-blue background
        rootVBox.setPadding(new Insets(20));
        rootVBox.setSpacing(10);

        // === Top Bar ===
        HBox topBar = new HBox(10);
        Button backBtn = new Button("Back");
        Button editBtn = new Button("Edit");

        styleButton(backBtn, "#1976D2"); // Blue button
        styleButton(editBtn, "#424242"); // Gray button

        backBtn.setOnAction(e -> rootStack.getChildren().remove(rootStack.getChildren().size() - 1));

        topBar.getChildren().addAll(backBtn, editBtn);
        topBar.setAlignment(Pos.TOP_LEFT);

        // === Bordered Form Container ===
        VBox borderedWrapper = new VBox();
        borderedWrapper.setPrefWidth(540);
        borderedWrapper.setPrefHeight(760);
        borderedWrapper.setAlignment(Pos.TOP_LEFT);
        borderedWrapper.setStyle(
                "-fx-border-color: #1976D2; " +
                "-fx-border-width: 2px; " +
                "-fx-border-radius: 14px; " +
                "-fx-background-radius: 14px; " +
                "-fx-background-color: white;"
        );

        // === Scrollable Form ===
        VBox scrollableContent = new VBox(18);
        scrollableContent.setPadding(new Insets(24));
        scrollableContent.setStyle("-fx-background-color: white; -fx-background-radius: 12px;");

        // === Title ===
        Label title = new Label("\u26A1 Emergency Alert Form");
        title.setTextFill(Color.web("#D32F2F")); // Strong red
        title.setFont(new Font("Arial", 24));

        TextField titleField = new TextField(title.getText());
        titleField.setVisible(false);
        styleTextField(titleField);

        ComboBox<String> incidentType = new ComboBox<>();
        incidentType.getItems().addAll("Road Accident", "Fainted", "Seizure", "Bleeding", "Burn", "Fall", "Other");
        incidentType.setPromptText("Select Incident Type");
        styleComboBox(incidentType);

        TextField locationField = createTextField("Incident Location");
        TextField timeField = createTextField("Time of Incident (e.g., 5:30 PM)");

        Label ageLbl = createSectionLabel("Patient Age Range:");
        ToggleGroup ageGroup = new ToggleGroup();
        HBox ageBox = new HBox(12,
                createRadio("Child", ageGroup),
                createRadio("Teen", ageGroup),
                createRadio("Adult", ageGroup),
                createRadio("Senior", ageGroup)
        );

        Label genderLbl = createSectionLabel("Gender:");
        ToggleGroup genderGroup = new ToggleGroup();
        HBox genderBox = new HBox(12,
                createRadio("Male", genderGroup),
                createRadio("Female", genderGroup),
                createRadio("Unknown", genderGroup)
        );

        TextField clothingDesc = createTextField("Clothing Description");
        TextField fillerName = createTextField("Your Name (Optional)");
        TextField fillerPhone = createTextField("Your Phone (Optional)");

        ComboBox<String> relationBox = new ComboBox<>();
        relationBox.getItems().addAll("Stranger", "Friend", "Relative", "Nearby Helper");
        relationBox.setPromptText("Relation to Patient");
        styleComboBox(relationBox);

        TextField hospitalField = createTextField("Target Hospital");

        TextArea hospitalNote = new TextArea();
        hospitalNote.setPromptText("Note to Hospital (e.g., unconscious & bleeding)");
        hospitalNote.setWrapText(true);
        hospitalNote.setPrefRowCount(3);
        hospitalNote.setStyle("-fx-control-inner-background: white; -fx-text-fill: black; -fx-prompt-text-fill: gray; -fx-border-color: #bbb; -fx-border-radius: 6px;");

        Button sendBtn = new Button("Send Alert");
        styleButton(sendBtn, "#D32F2F");

        TextField sendBtnLabelField = new TextField("Send Alert");
        sendBtnLabelField.setVisible(false);

        sendBtn.setOnAction(e -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION, "🚨 Emergency Alert Sent!");
            alert.showAndWait();
        });

        scrollableContent.getChildren().addAll(
                title, titleField, incidentType,
                locationField, timeField,
                ageLbl, ageBox,
                genderLbl, genderBox,
                clothingDesc, fillerName, fillerPhone,
                relationBox, hospitalField,
                hospitalNote, sendBtn, sendBtnLabelField
        );

        ScrollPane scrollPane = new ScrollPane(scrollableContent);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: transparent;");
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);

        borderedWrapper.getChildren().add(scrollPane);

        HBox centerHBox = new HBox(borderedWrapper);
        centerHBox.setAlignment(Pos.CENTER);
        centerHBox.setStyle("-fx-background-color:#f0f9ff;");

        rootVBox.getChildren().addAll(topBar, centerHBox);

        // === Toggle Edit Mode ===
        editBtn.setOnAction(e -> {
            isEditMode = !isEditMode;
            title.setVisible(!isEditMode);
            titleField.setVisible(isEditMode);
            sendBtn.setVisible(!isEditMode);
            sendBtnLabelField.setVisible(isEditMode);

            if (isEditMode) {
                titleField.setText(title.getText());
                sendBtnLabelField.setText(sendBtn.getText());
                editBtn.setText("Save");
            } else {
                title.setText(titleField.getText());
                sendBtn.setText(sendBtnLabelField.getText());
                editBtn.setText("Edit");
            }
        });

        return rootVBox;
    }

    private TextField createTextField(String prompt) {
        TextField tf = new TextField();
        tf.setPromptText(prompt);
        styleTextField(tf);
        return tf;
    }

    private void styleTextField(TextField tf) {
        tf.setStyle("-fx-background-color: white; -fx-text-fill: black; -fx-prompt-text-fill: gray; -fx-border-color: #bbb; -fx-border-radius: 6px;");
    }

    private void styleComboBox(ComboBox<String> cb) {
        cb.setStyle("-fx-background-color: white; -fx-border-color: #bbb; -fx-prompt-text-fill: gray; -fx-text-fill: black; -fx-border-radius: 6px;");
    }

    private RadioButton createRadio(String label, ToggleGroup group) {
        RadioButton rb = new RadioButton(label);
        rb.setToggleGroup(group);
        rb.setTextFill(Color.BLACK);
        rb.setFont(Font.font("Arial", 14));
        return rb;
    }

    private Label createSectionLabel(String text) {
        Label lbl = new Label(text);
        lbl.setTextFill(Color.web("#1565C0")); // Blue label
        lbl.setFont(Font.font("Arial", Font.getDefault().getSize() + 1));
        return lbl;
    }

    private void styleButton(Button btn, String bgColor) {
        btn.setStyle(
            "-fx-background-color: " + bgColor + ";" +
            "-fx-text-fill: white;" +
            "-fx-font-size: 14px;" +
            "-fx-font-weight: bold;" +
            "-fx-background-radius: 10px;"
        );
        btn.setOnMouseEntered(e ->
            btn.setStyle("-fx-background-color: derive(" + bgColor + ", 20%); -fx-text-fill: white; -fx-font-size: 14px; -fx-font-weight: bold; -fx-background-radius: 10px;")
        );
        btn.setOnMouseExited(e ->
            btn.setStyle("-fx-background-color: " + bgColor + "; -fx-text-fill: white; -fx-font-size: 14px; -fx-font-weight: bold; -fx-background-radius: 10px;")
        );
    }
}