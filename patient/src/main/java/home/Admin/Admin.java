
package home.Admin;

import home.dao.FirebaseAdmin;
import javafx.beans.property.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.chart.PieChart;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

import javafx.stage.Stage;

public class Admin {
    public String roleSelected = null;
    public String roleEmail = null;

    public VBox getUserManagementDashboard() {
        VBox root = new VBox();
        root.setStyle("-fx-background-color: #FFFFFF; -fx-padding: 30;");
        root.setSpacing(20);

        // ===== TOP BAR =====
        HBox topBar = new HBox(15);
        topBar.setAlignment(Pos.CENTER_LEFT);

        TextField search = new TextField();
        search.setPromptText("Search users...");
        search.setPrefWidth(250);
        search.setStyle(
                "-fx-background-color: #EEEEEE; -fx-text-fill: black; -fx-prompt-text-fill: #888; -fx-background-radius: 8;");

        Button filterButton = new Button("Filter");
        filterButton.setStyle("-fx-background-color: #00E5FF; -fx-text-fill: black; -fx-background-radius: 8;");

        Label title = new Label("User Management");
        title.setTextFill(Color.DARKVIOLET);
        title.setFont(Font.font("Arial", FontWeight.BOLD, 20));

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        topBar.getChildren().addAll(title, spacer, search, filterButton);

        // ===== METRICS =====
        int doctorCount = User.getDoctorCount();
        int pharmacyCount = User.getPharmacyCount();
        int ambulanceCount = User.getAmbulanceCount();
        int patientCount = User.getPatientCount();

        IntegerProperty totalUsers = new SimpleIntegerProperty(
                doctorCount + pharmacyCount + ambulanceCount + patientCount);
        IntegerProperty activeUsers = new SimpleIntegerProperty(User.getActiveUsers());
        IntegerProperty deactivatedUsers = new SimpleIntegerProperty(User.getDeactivatedUsers());

        VBox totalCard = createCard("Total Users", totalUsers, "#00C853"); // Neon Green
        VBox activeCard = createCard("Active Users", activeUsers, "#0091EA"); // Neon Blue
        VBox deactiveCard = createCard("Deactivated Users", deactivatedUsers, "#D50000"); // Neon Red

        totalCard.setPrefSize(200, 80);
        activeCard.setPrefSize(200, 80);
        deactiveCard.setPrefSize(200, 80);

        HBox topMetrics = new HBox(20, totalCard, activeCard, deactiveCard);
        topMetrics.setAlignment(Pos.TOP_LEFT);

        VBox docBox = createLoginMetric("Doctors", doctorCount);
        VBox patBox = createLoginMetric("Patients", patientCount);
        VBox phaBox = createLoginMetric("Pharmacy", pharmacyCount);
        VBox ambBox = createLoginMetric("Ambulance", ambulanceCount);

        docBox.setPrefSize(150, 200);
        patBox.setPrefSize(150, 200);
        phaBox.setPrefSize(150, 200);
        ambBox.setPrefSize(150, 200);

        HBox loginMetrics = new HBox(15, docBox, patBox, phaBox, ambBox);
        loginMetrics.setAlignment(Pos.TOP_LEFT);

        VBox leftSection = new VBox(20, topMetrics, loginMetrics);
        leftSection.setPrefWidth(650);

        // ===== PIE CHART =====
        VBox pieCard = new VBox(10);
        pieCard.setPadding(new Insets(10));
        pieCard.setStyle(
                "-fx-background-color: #FAFAFA; -fx-background-radius: 12; -fx-border-color: #00BCD4; -fx-border-radius: 12;");
        pieCard.setPrefWidth(300);
        pieCard.setAlignment(Pos.TOP_CENTER);

        Label pieLabel = new Label("Login Role Distribution");
        pieLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        pieLabel.setTextFill(Color.DEEPPINK);

        PieChart pieChart = new PieChart(FXCollections.observableArrayList(
                new PieChart.Data("Doctors", doctorCount),
                new PieChart.Data("Pharmacy", pharmacyCount),
                new PieChart.Data("Ambulance", ambulanceCount),
                new PieChart.Data("Patients", patientCount)));
        pieChart.setLabelsVisible(false);
        pieChart.setLegendVisible(true);
        pieChart.setStartAngle(90);
        pieChart.setClockwise(true);
        pieChart.setPrefHeight(330);

        pieCard.getChildren().addAll(pieLabel, pieChart);

        VBox actionsBox = new VBox(15);
        actionsBox.setAlignment(Pos.TOP_CENTER);
        actionsBox.setPadding(new Insets(10));
        actionsBox.setPrefWidth(120);

        Button deleteBtn = new Button("❌ Delete User");
        Button banBtn = new Button("🚫 Ban User");
        Button addBtn = new Button("➕ Add User");

        for (Button btn : new Button[] { deleteBtn, banBtn, addBtn }) {
            btn.setPrefWidth(100);
            btn.setStyle(
                    "-fx-background-color: #F5F5F5; -fx-border-color: #00BCD4; -fx-text-fill: black; -fx-border-radius: 8; -fx-background-radius: 8;");
        }

        actionsBox.getChildren().addAll(deleteBtn, banBtn, addBtn);

        HBox rightSection = new HBox(20, pieCard, actionsBox);
        rightSection.setAlignment(Pos.TOP_LEFT);

        HBox dashboardTop = new HBox(30, leftSection, rightSection);
        dashboardTop.setAlignment(Pos.TOP_LEFT);

        // ===== CATEGORY BUTTONS =====
        HBox categoryButtons = new HBox(15);
        categoryButtons.setAlignment(Pos.CENTER);
        categoryButtons.setPadding(new Insets(10, 0, 0, 0));

        String[] roles = { "Doctor", "Pharmacy", "Ambulance", "Patient" };
        ObservableList<UserTable> masterData = FXCollections.observableArrayList(User.getAllCommonUsers());
        TableView<UserTable> table = createUserTable(masterData);
        table.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                roleSelected = newSelection.getRole();
                roleEmail = newSelection.getEmail();
                System.out.println("Selected Role: " + roleSelected + ", Email: " + roleEmail);
                if (roleSelected.equals("Patient"))
                    roleSelected = "patientRegistrationDetails";
                else if (roleSelected.equals("Ambulance"))
                    roleSelected = "AmbulanceRegistrationDetails";
                else if (roleSelected.equals("Doctor")) {
                    roleSelected = "DoctorRegistrationDetails";
                    VBox documentView = new VBox(20);
                    documentView.setAlignment(Pos.CENTER);
                    documentView.setPadding(new Insets(20));

                    // Image paths (replace with your resource loading logic if needed)
                    String nmcPath = roleEmail.equals("reshma1234@gmail.com") ? "/Assets/Document/rnmc.png"
                            : "/Assets/Document/nmc.png";
                    String mbbsPath = roleEmail.equals("reshma1234@gmail.com") ? "/Assets/Document/rmbbs.png"
                            : "/Assets/Document/mbbs.png";
                    String smcrPath = roleEmail.equals("reshma1234@gmail.com") ? "/Assets/Document/rsmcr.png"
                            : "/Assets/Document/smcr.png";

                    HBox imageRow = new HBox(30);
                    imageRow.setAlignment(Pos.CENTER);

                    imageRow.getChildren().addAll(
                            createImageCard("MBBS Certificate", mbbsPath),
                            createImageCard("NMC", nmcPath),
                            createImageCard("SMCR", smcrPath));

                    documentView.getChildren().add(imageRow);
                    Scene scene = new Scene(documentView, 900, 400);
                    Stage st = new Stage();
                    st.setScene(scene);
                    st.show();
                } else
                    roleSelected = "pharmacyRegistrationDetails";
                
            }

        });
        deleteBtn.setOnAction(e -> {
            new Thread(() -> {
                masterData.removeIf(user -> user.getId().equals(roleEmail));
            }).start();
            FirebaseAdmin.deleteDocument(roleSelected, roleEmail);

        });
        search.textProperty().addListener((obs, oldText, newText) -> {
            ObservableList<UserTable> filtered = masterData
                    .filtered(user -> user.getId().toLowerCase().contains(newText.toLowerCase()) ||
                            user.getName().toLowerCase().contains(newText.toLowerCase()) ||
                            user.getEmail().toLowerCase().contains(newText.toLowerCase()) ||
                            user.getRole().toLowerCase().contains(newText.toLowerCase()) ||
                            user.getStatus().toLowerCase().contains(newText.toLowerCase()));
            table.setItems(filtered);
        });

        filterButton.setOnAction(e -> showFilterPopup(masterData, table));

        Button totalBtn = new Button("Total");
        totalBtn.setStyle("-fx-background-color: #00BCD4; -fx-text-fill: white; -fx-background-radius: 10;");
        totalBtn.setOnAction(e -> table.setItems(masterData));
        totalBtn.setPadding(new Insets(5, 10, 5, 10));
        categoryButtons.getChildren().add(totalBtn);

        for (String role : roles) {
            Button btn = new Button(role);
            btn.setStyle("-fx-background-color: #E040FB; -fx-text-fill: white; -fx-background-radius: 10;");
            btn.setOnAction(e -> {
                ObservableList<UserTable> filtered = FXCollections.observableArrayList(User.getUsersByRole(role));
                table.setItems(filtered);
            });
            categoryButtons.getChildren().add(btn);
        }

        root.getChildren().addAll(topBar, dashboardTop, categoryButtons, table);
        return root;
    }

    private VBox createCard(String title, IntegerProperty valueProperty, String colorHex) {
        VBox card = new VBox(5);
        card.setPadding(new Insets(15));
        card.setStyle(
                "-fx-background-color: #FAFAFA; -fx-background-radius: 12; -fx-border-color: #00BCD4; -fx-border-radius: 12;");
        Label titleLabel = new Label(title);
        titleLabel.setTextFill(Color.DARKGRAY);
        titleLabel.setFont(Font.font("Arial", FontWeight.SEMI_BOLD, 12));

        Label valueLabel = new Label();
        valueLabel.textProperty().bind(valueProperty.asString());
        valueLabel.setTextFill(Color.web(colorHex));
        valueLabel.setFont(Font.font("Arial", FontWeight.BOLD, 22));

        card.getChildren().addAll(titleLabel, valueLabel);
        return card;
    }

    private VBox createLoginMetric(String title, int total) {
        VBox box = new VBox(10);
        box.setPadding(new Insets(15));
        box.setStyle(
                "-fx-background-color: #F9F9F9; -fx-background-radius: 15; -fx-border-color: #00E5FF; -fx-border-radius: 15;");
        box.setAlignment(Pos.TOP_CENTER);

        Label titleLabel = new Label(title);
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        titleLabel.setTextFill(Color.MAGENTA);

        Label totalLabel = new Label("Total: " + total);
        totalLabel.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        totalLabel.setTextFill(Color.BLACK);

        int active = (int) (total * 0.8);
        int deactive = total - active;

        Label activeLabel = new Label("🟢 Active: " + active);
        activeLabel.setTextFill(Color.GREEN);

        Label deactiveLabel = new Label("🔴 Deactivated: " + deactive);
        deactiveLabel.setTextFill(Color.RED);

        Label viewAll = new Label("🔍 View All");
        viewAll.setTextFill(Color.DEEPPINK);
        viewAll.setFont(Font.font("Arial", FontWeight.BOLD, 12));
        viewAll.setStyle("-fx-background-color: #FFFFFF; -fx-background-radius: 8; -fx-padding: 5;");

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        box.getChildren().addAll(titleLabel, totalLabel, activeLabel, deactiveLabel, spacer, viewAll);
        return box;
    }

    private TableView<UserTable> createUserTable(ObservableList<UserTable> data) {
        TableView<UserTable> table = new TableView<>();
        table.setStyle(
                "-fx-background-color: #FFFFFF; -fx-control-inner-background: #FFFFFF; -fx-table-cell-border-color: #00BCD4; -fx-border-color: #00BCD4; -fx-border-radius: 12;");
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS);

        TableColumn<UserTable, String> col1 = new TableColumn<>("ID");
        TableColumn<UserTable, String> col2 = new TableColumn<>("Name");
        TableColumn<UserTable, String> col3 = new TableColumn<>("Email");
        TableColumn<UserTable, String> col4 = new TableColumn<>("Role");
        TableColumn<UserTable, String> col5 = new TableColumn<>("Status");

        col1.setCellValueFactory(new PropertyValueFactory<>("id"));
        col2.setCellValueFactory(new PropertyValueFactory<>("name"));
        col3.setCellValueFactory(new PropertyValueFactory<>("email"));
        col4.setCellValueFactory(new PropertyValueFactory<>("role"));
        col5.setCellValueFactory(new PropertyValueFactory<>("status"));

        table.getColumns().addAll(col1, col2, col3, col4, col5);
        table.setItems(data);
        return table;
    }

    public static class UserTable {
        private final SimpleStringProperty id, name, email, role, status;

        public UserTable(String id, String name, String email, String role, String status) {
            this.id = new SimpleStringProperty(id);
            this.name = new SimpleStringProperty(name);
            this.email = new SimpleStringProperty(email);
            this.role = new SimpleStringProperty(role);
            this.status = new SimpleStringProperty(status);
        }

        public String getId() {
            return id.get();
        }

        public String getName() {
            return name.get();
        }

        public String getEmail() {
            return email.get();
        }

        public String getRole() {
            return role.get();
        }

        public String getStatus() {
            return status.get();
        }

        public String toString() {
            return id.get() + " " + name + " " + email + " " + role + " " + status;
        }
    }

    private void showFilterPopup(ObservableList<UserTable> masterData, TableView<UserTable> table) {
        Dialog<Void> dialog = new Dialog<>();
        dialog.setTitle("Filter Users");

        DialogPane dialogPane = dialog.getDialogPane();
        dialogPane.setStyle(
                "-fx-background-color: #FFFFFF; -fx-border-color: #00BCD4; -fx-border-width: 2; -fx-border-radius: 10; -fx-background-radius: 10;");
        dialogPane.getButtonTypes().addAll(ButtonType.CLOSE);
        dialog.getDialogPane().setPrefSize(400, 300);

        VBox container = new VBox(15);
        container.setPadding(new Insets(20));
        container.setAlignment(Pos.CENTER_LEFT);

        Label title = new Label("Filter by:");
        title.setTextFill(Color.DEEPPINK);
        title.setFont(Font.font("Arial", FontWeight.BOLD, 14));

        TextField idField = new TextField();
        idField.setPromptText("User ID");
        idField.setStyle(
                "-fx-background-color: #EEEEEE; -fx-text-fill: black; -fx-prompt-text-fill: #888; -fx-background-radius: 8;");

        ComboBox<String> roleCombo = new ComboBox<>();
        roleCombo.getItems().addAll("Doctor", "Pharmacy", "Ambulance", "Patient");
        roleCombo.setPromptText("Role");

        ComboBox<String> statusCombo = new ComboBox<>();
        statusCombo.getItems().addAll("Active", "Deactivated");
        statusCombo.setPromptText("Status");

        Button applyBtn = new Button("Apply Filter");
        applyBtn.setStyle("-fx-background-color: #00BCD4; -fx-text-fill: white; -fx-background-radius: 8;");
        applyBtn.setOnAction(e -> {
            ObservableList<UserTable> filtered = masterData.filtered(user -> {
                boolean match = true;
                if (!idField.getText().isEmpty())
                    match &= user.getId().toLowerCase().contains(idField.getText().toLowerCase());
                if (roleCombo.getValue() != null)
                    match &= user.getRole().equalsIgnoreCase(roleCombo.getValue());
                if (statusCombo.getValue() != null)
                    match &= user.getStatus().equalsIgnoreCase(statusCombo.getValue());
                return match;
            });
            table.setItems(filtered);
            dialog.close();
        });

        container.getChildren().addAll(title, idField, roleCombo, statusCombo, applyBtn);
        dialogPane.setContent(container);
        dialog.showAndWait();
    }

    private VBox createImageCard(String title, String imagePath) {
        ImageView thumbnail = new ImageView(new Image(imagePath));
        thumbnail.setFitWidth(200);
        thumbnail.setPreserveRatio(true);
        thumbnail.setSmooth(true);
        thumbnail.setStyle("-fx-cursor: hand;");

        Label label = new Label(title);
        label.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        VBox box = new VBox(thumbnail, label);
        box.setAlignment(Pos.CENTER);
        box.setSpacing(10);
        return box;
    }
}