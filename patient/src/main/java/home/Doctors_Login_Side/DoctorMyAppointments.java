/*package home.Doctors_Login_Side;

import javafx.animation.TranslateTransition;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.*;
import javafx.scene.Parent;

import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.*;

//import java.time.Duration;
import javafx.util.Duration;

import java.util.List;

import home.Home.CareNexusWalkthrough;
import home.dao.DummChat;
import home.dao.FirebasePatient;
import home.modal.patient.PatientModal;

public class DoctorMyAppointments {

    private static StackPane rootStackPane;
    private VBox dataRows;
    private Button upcomingBtn, cancelledBtn, completedBtn;
    private List<ColumnConstraints> columnConstraints;

    public Parent getView() {

        Button btn = new Button("Back");
        btn.setOnAction(e -> {
            ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
        });
        rootStackPane = new StackPane(); // For popup support

        VBox root = new VBox(20);
        root.setStyle("-fx-background-color: #FFFFFF;");
        root.setPadding(new Insets(10));

        // Filter Buttons
        HBox filterButtons = new HBox(15);
        filterButtons.setAlignment(Pos.CENTER_LEFT);
        filterButtons.setPadding(new Insets(10));

        upcomingBtn = createFilterButton("Upcoming", "9", "#E8EBFF", "#3B5BDB", "#FFFFFF");
        cancelledBtn = createFilterButton("Cancelled", "2", "#FFE7EB", "#FF3B62", "#FFFFFF");
        completedBtn = createFilterButton("Completed", "21", "#FFF4DC", "#FFB100", "#FFFFFF");

        filterButtons.getChildren().addAll(upcomingBtn, cancelledBtn, completedBtn);

        upcomingBtn.setOnAction(e -> {
            highlightSelected(upcomingBtn);
            loadAppointments("upcoming");
        });
        cancelledBtn.setOnAction(e -> {
            highlightSelected(cancelledBtn);
            loadAppointments("cancelled");
        });
        completedBtn.setOnAction(e -> {
            highlightSelected(completedBtn);
            loadAppointments("completed");
        });

        // Header
        GridPane header = createHeader();
        dataRows = new VBox(10);
        dataRows.setPadding(new Insets(10, 20, 20, 20));

        highlightSelected(upcomingBtn); // Load initial
        loadAppointments("upcoming");

        VBox content = new VBox(10);
        content.getChildren().addAll(filterButtons, header, dataRows);

        ScrollPane scroll = new ScrollPane(content);
        scroll.setFitToWidth(true);
        scroll.setPadding(new Insets(30));
        scroll.setStyle("-fx-background:transparent; -fx-background-color:transparent;");

        rootStackPane.getChildren().add(scroll); // Add main UI
        return rootStackPane;
    }

    private GridPane createHeader() {
        GridPane header = new GridPane();
        header.setHgap(0);
        header.setVgap(0);
        header.setStyle("-fx-background-color: #5A5AD0;");
        header.setPadding(new Insets(25));
        // header.setPadding(new Insets(20, 30, 10, 30));
        // header.setPrefWidth(1040);
        HBox headerWrapper = new HBox(header);
        headerWrapper.setAlignment(Pos.CENTER_LEFT);
        headerWrapper.setPadding(new Insets(20, 30, 10, 20));
        header.setMaxWidth(1020); // Now this will work

        String[] headers = { "          Profile", "      Name", "      Age", "         Email", "    BloodGroup",
                "          Gender", "      Contact", "Payment ", "Prescription" };

        columnConstraints = List.of(
                new ColumnConstraints(90), new ColumnConstraints(130), new ColumnConstraints(160),
                new ColumnConstraints(160), new ColumnConstraints(110), new ColumnConstraints(230),
                new ColumnConstraints(200), new ColumnConstraints(130), new ColumnConstraints(150));

        header.getColumnConstraints().addAll(columnConstraints);

        for (int i = 0; i < headers.length; i++) {
            Text text = new Text(headers[i]);
            text.setFill(Color.WHITE);
            text.setFont(Font.font("Arial", FontWeight.BOLD, 14));
            StackPane cell = new StackPane(text);
            cell.setAlignment(Pos.CENTER_LEFT);
            cell.setPadding(new Insets(5, 10, 5, 10));
            header.add(cell, i, 0);
        }
        return header;
    }

    private void highlightSelected(Button selected) {
        upcomingBtn.setStyle("-fx-background-color: #E8EBFF; -fx-background-radius: 8;");
        cancelledBtn.setStyle("-fx-background-color: #FFE7EB; -fx-background-radius: 8;");
        completedBtn.setStyle("-fx-background-color: #FFF4DC; -fx-background-radius: 8;");
        selected.setStyle(selected.getStyle() + "-fx-border-color: #444; -fx-border-width: 1;");
    }

    private void loadAppointments(String type) {
        dataRows.getChildren().clear();

        List<PatientModal> patients = switch (type) {
            case "upcoming" -> new FirebasePatient().getUpcomingPatients();
            // List.of(
            // new Patient("Aarav Patel", "#APT101", "Video Consultation", "09:00AM",
            // "aarav.patel@mail.com",
            // "9876543000", "Paid", "/Assets/images/patient1.png"),
            // new Patient("Diya Sharma", "#APT102", "Direct Visit", "09:30AM",
            // "diya.sharma@mail.com",
            // "9876543001", "Paid", "/Assets/images/patient2.png"),
            // new Patient("Kabir Mehra", "#APT103", "Video Consultation", "10:00AM",
            // "kabir.mehra@mail.com",
            // "9876543002", "Paid", "/Assets/images/patient3.png"),
            // new Patient("Aanya Singh", "#APT104", "Direct Visit", "10:30AM",
            // "aanya.singh@mail.com",
            // "9876543003", "Paid", "/Assets/images/patient4.png"),
            // new Patient("Vivaan Rao", "#APT105", "Video Consultation", "11:00AM",
            // "vivaan.rao@mail.com",
            // "9876543004", "Paid", "/Assets/images/patient5.png"),
            // new Patient("Meera Joshi", "#APT106", "Direct Visit", "11:30AM",
            // "meera.joshi@mail.com",
            // "9876543005", "Paid", "/Assets/images/patient6.png"),
            // new Patient("Arjun Nair", "#APT107", "Video Consultation", "12:00PM",
            // "arjun.nair@mail.com",
            // "9876543006", "Paid", "/Assets/images/patient7.png"),
            // new Patient("Riya Kapoor", "#APT108", "Direct Visit", "12:30PM",
            // "riya.kapoor@mail.com",
            // "9876543007", "Paid", "/Assets/images/patient8.png"),
            // new Patient("Ishaan Das", "#APT109", "Video Consultation", "01:00PM",
            // "ishaan.das@mail.com",
            // "9876543008", "Paid", "/Assets/images/patient9.png"));
            // case "cancelled" -> List.of(
            // new Patient("Rohan Yendhe", "#APT201", "Video Consultation", "02:00PM",
            // "rohan.yendhe@mail.com",
            // "9876543010", "Unpaid", "/Assets/images/patient10.png"),
            // new Patient("Nikhil Suryanw", "#APT202", "Direct Visit", "02:30PM",
            // "nikhil.suryanw@mail.com",
            // "9876543011", "Unpaid", "/Assets/images/patient11.png"));
            // case "completed" -> List.of(
            // new Patient("Pranav Amale", "#APT301", "Video Consultation", "03:00PM",
            // "pranav.amale@mail.com",
            // "9876543020", "Paid", "/Assets/images/patient12.png"),
            // new Patient("Dhananjay Shelke", "#APT302", "Direct Visit", "03:30PM",
            // "dhananjay.shelke@mail.com",
            // "9876543021", "Paid", "/Assets/images/patient13.png"),
            // new Patient("Tanmay Gore", "#APT303", "Video Consultation", "04:00PM",
            // "tanmay.gore@mail.com",
            // "9876543022", "Paid", "/Assets/images/patient14.png"));
            default -> List.of();
        };

        for (PatientModal p : patients) {
            dataRows.getChildren().add(createDataRow(p));
        }
    }

    private HBox createDataRow(PatientModal p) {
        HBox row = new HBox(50);
        row.setSpacing(20);
        row.setAlignment(Pos.CENTER_LEFT);
        row.setPadding(new Insets(10));
        row.setStyle("-fx-background-color: #F5F6FA; -fx-border-color: #DDDDDD; -fx-border-width: 0 0 1 0;");
        row.setPrefWidth(1000);
        row.setMaxWidth(Region.USE_COMPUTED_SIZE);

        // === Patient Image ===
        if (p.imageUrl != null && !p.imageUrl.isEmpty()) {
            try {
                Image image = new Image(p.imageUrl, 50, 50, true, true);
                ImageView imgView = new ImageView(image);
                imgView.setFitWidth(50);
                imgView.setFitHeight(50);
                imgView.setClip(new Circle(25, 25, 25));
                StackPane imageContainer = new StackPane(imgView);
                imageContainer.setPadding(new Insets(5));
                row.getChildren().add(imageContainer);
            } catch (Exception e) {
                System.out.println("❌ Failed to load image from: " + p.imageUrl);
            }
        }

        // === Patient Info Cells ===
        row.getChildren().addAll(
                createCell(p.name),
                createCell(p.age),
                createCell(p.email),
                createCell(p.blood),
                createCell(p.gender),
                createCell("📞 " + p.contact),
                createCell(p.address));

        // === Buttons: Prescription & Chat ===
        Button addBtn = new Button("Add Prescription");
        addBtn.setStyle("-fx-background-color: #3B5BDB; -fx-text-fill: white; -fx-background-radius: 6;");

        Button chatBtn = new Button("Chat");
        chatBtn.setStyle("-fx-background-color: #3B5BDB; -fx-text-fill: white; -fx-background-radius: 6;");
        chatBtn.setOnAction(e -> {
            DummChat dc = new DummChat();
            try {
                dc.getChatViewInDialog(p.email);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        addBtn.setOnAction(e -> {
            DoctorSidePrescription pt = new DoctorSidePrescription();
            VBox popup = pt.getPrescriptionForm(p.name, rootStackPane);
            popup.setMaxWidth(300);
            popup.setPrefHeight(300);
            rootStackPane.getChildren().add(popup);
            StackPane.setAlignment(popup, Pos.CENTER_RIGHT);
            popup.setTranslateX(200);
            TranslateTransition slideIn = new TranslateTransition(Duration.millis(300), popup);
            slideIn.setFromX(200);
            slideIn.setToX(0);
            slideIn.play();
        });

        VBox buttonBox = new VBox(10, addBtn, chatBtn);
        buttonBox.setAlignment(Pos.CENTER);
        StackPane buttonPane = new StackPane(buttonBox);
        buttonPane.setPadding(new Insets(5));
        row.getChildren().add(buttonPane);

        return row;
    }

    // private GridPane createDataRow(PatientModal p) {
    // GridPane row = new GridPane();
    // row.setHgap(0);
    // row.setVgap(0);
    // row.setPadding(new Insets(10, 20, 10, 0));
    // row.setStyle("-fx-background-color: #F5F6FA; -fx-border-color: #DDDDDD;
    // -fx-border-width: 0 0 1 0;");
    // row.setMaxWidth(1000);
    // row.getColumnConstraints().addAll(columnConstraints);
    // // Image imageObj;
    // // try {
    // // imageObj = new Image(getClass().getResource(p.imageUrl).toExternalForm(),
    // 50,
    // // 50, true, true);
    // // } catch (Exception e) {
    // // System.err.println("❌ Failed to load image: " + p.imageUrl);
    // // imageObj = new Image("https://via.placeholder.com/50", 50, 50, true,
    // true);
    // // // fallback
    // // }

    // // ImageView image = new ImageView(imageObj);
    // // image.setClip(new Circle(25, 25, 25));
    // // StackPane imgPane = new StackPane(image);
    // // imgPane.setPadding(new Insets(5));
    // // row.add(imgPane, 0, 0);
    // if (p.imageUrl != null) {
    // ImageView img = new ImageView(p.imageUrl);
    // img.setClip(new Circle(25,25,25));
    // StackPane imgPane = new StackPane(img);
    // imgPane.setPadding(new Insets(5));
    // row.add(imgPane, 0, 0);
    // }
    // row.add(createCell(p.name), 1, 0);
    // row.add(createCell(p.age), 2, 0);
    // row.add(createCell(p.email), 3, 0);
    // row.add(createCell(p.blood), 4, 0);
    // row.add(createCell(p.gender), 5, 0);
    // row.add(createCell("📞 " + p.contact), 6, 0);
    // row.add(createCell(p.address), 7, 0);
    // // row.add(createCell(p.payment), 7, 0);

    // // row.add(createCell(p.payment), 7, 0);

    // // Add Prescription button for all patients
    // Button addBtn = new Button("Add Prescription");
    // addBtn.setStyle("-fx-background-color: #3B5BDB; -fx-text-fill: white;
    // -fx-background-radius: 6;");

    // Button chatBtn = new Button("Chat");
    // chatBtn.setStyle("-fx-background-color: #3B5BDB; -fx-text-fill: white;
    // -fx-background-radius: 6;");
    // chatBtn.setOnAction(new EventHandler<ActionEvent>() {

    // @Override
    // public void handle(ActionEvent arg0) {
    // DummChat dc = new DummChat();
    // try {
    // dc.getChatViewInDialog(p.email);
    // } catch (Exception e) {
    // e.printStackTrace();
    // }
    // }

    // });

    // VBox hb = new VBox(10, addBtn, chatBtn);

    // addBtn.setOnAction(e -> {

    // DoctorSidePrescription pt = new DoctorSidePrescription();
    // VBox popup = pt.getPrescriptionForm(p.name, rootStackPane); // 👈 Pass
    // StackPane directly
    // rootStackPane.getChildren().add(popup); // 👈 This shows the popup

    // popup.setMaxWidth(300);
    // popup.setPrefHeight(300);

    // StackPane.setAlignment(popup, Pos.CENTER_RIGHT);
    // popup.setTranslateX(200); // Slide in effect start

    // rootStackPane.getChildren().add(popup);

    // // Animate it in
    // TranslateTransition slideIn = new TranslateTransition(Duration.millis(300),
    // popup);
    // slideIn.setFromX(200);
    // slideIn.setToX(0);
    // slideIn.play();
    // });

    // StackPane prescripPane = new StackPane(hb);
    // prescripPane.setAlignment(Pos.CENTER_LEFT);
    // prescripPane.setPadding(new Insets(5, 15, 5, 15));
    // row.add(prescripPane, 8, 1);

    // return row;
    // }

    // private HBox createDataRow(PatientModal p) {
    // HBox row = new HBox(20);
    // row.setAlignment(Pos.CENTER_LEFT);
    // row.setPadding(new Insets(10));
    // row.setStyle("-fx-background-color: #F5F6FA; -fx-border-color: #DDDDDD;
    // -fx-border-width: 0 0 1 0;");
    // row.setPrefWidth(1000);
    // row.setMaxWidth(Region.USE_COMPUTED_SIZE);

    // // === Patient Image ===
    // if (p.imageUrl != null && !p.imageUrl.isEmpty()) {
    // try {
    // Image image = new Image(p.imageUrl, 50, 50, true, true);
    // ImageView imgView = new ImageView(image);
    // imgView.setFitWidth(50);
    // imgView.setFitHeight(50);
    // imgView.setClip(new Circle(25, 25, 25));
    // StackPane imageContainer = new StackPane(imgView);
    // imageContainer.setPadding(new Insets(5));
    // row.getChildren().add(imageContainer);
    // } catch (Exception e) {
    // System.out.println("❌ Failed to load image from: " + p.imageUrl);
    // }
    // }

    // // === Patient Info Cells ===
    // row.getChildren().addAll(
    // createCell(p.name),
    // createCell(p.age),
    // createCell(p.email),
    // createCell(p.blood),
    // createCell(p.gender),
    // createCell("📞 " + p.contact),
    // createCell(p.address)
    // );

    // // === Buttons: Prescription & Chat ===
    // Button addBtn = new Button("Add Prescription");
    // addBtn.setStyle("-fx-background-color: #3B5BDB; -fx-text-fill: white;
    // -fx-background-radius: 6;");

    // Button chatBtn = new Button("Chat");
    // chatBtn.setStyle("-fx-background-color: #3B5BDB; -fx-text-fill: white;
    // -fx-background-radius: 6;");
    // chatBtn.setOnAction(e -> {
    // DummChat dc = new DummChat();
    // try {
    // dc.getChatViewInDialog(p.email);
    // } catch (Exception ex) {
    // ex.printStackTrace();
    // }
    // });

    // addBtn.setOnAction(e -> {
    // DoctorSidePrescription pt = new DoctorSidePrescription();
    // VBox popup = pt.getPrescriptionForm(p.name, rootStackPane);
    // popup.setMaxWidth(300);
    // popup.setPrefHeight(300);
    // rootStackPane.getChildren().add(popup);
    // StackPane.setAlignment(popup, Pos.CENTER_RIGHT);
    // popup.setTranslateX(200);
    // TranslateTransition slideIn = new TranslateTransition(Duration.millis(300),
    // popup);
    // slideIn.setFromX(200);
    // slideIn.setToX(0);
    // slideIn.play();
    // });

    // VBox buttonBox = new VBox(10, addBtn, chatBtn);
    // buttonBox.setAlignment(Pos.CENTER);
    // StackPane buttonPane = new StackPane(buttonBox);
    // buttonPane.setPadding(new Insets(5));
    // row.getChildren().add(buttonPane);

    // return row;
    // }

    private StackPane createCell(String content) {
        Text text = new Text(content);
        text.setFont(Font.font("Arial", 13));
        StackPane pane = new StackPane(text);
        pane.setAlignment(Pos.CENTER_LEFT);
        pane.setPadding(new Insets(5, 5, 5, 5));
        return pane;
    }

    private Button createFilterButton(String title, String count, String bgColor, String badgeColor,
            String badgeTextColor) {
        Text label = new Text(title + " ");
        label.setFont(Font.font("Arial", FontWeight.NORMAL, 14));
        label.setFill(Color.web("#333"));

        Text badge = new Text(count);
        badge.setFont(Font.font("Arial", FontWeight.BOLD, 12));
        badge.setFill(Color.web(badgeTextColor));
        StackPane badgeCircle = new StackPane(badge);
        badgeCircle.setStyle("-fx-background-color: " + badgeColor + "; -fx-background-radius: 8;");
        badgeCircle.setPadding(new Insets(3, 8, 3, 8));

        HBox box = new HBox(label, badgeCircle);
        box.setAlignment(Pos.CENTER);
        box.setSpacing(5);

        Button button = new Button();
        button.setGraphic(box);
        button.setStyle("-fx-background-color: " + bgColor + "; -fx-background-radius: 8; -fx-cursor: hand;");
        return button;
    }

}*/
package home.Doctors_Login_Side;

import javafx.animation.TranslateTransition;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.*;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.*;
import javafx.util.Duration;
import java.util.List;
import home.Home.CareNexusWalkthrough;
import home.dao.DummChat;
import home.dao.FirebasePatient;
import home.modal.patient.PatientModal;

public class DoctorMyAppointments {

    BorderPane borderPane;
    private GridPane header;
    private GridPane row;
    private VBox container;
    private ScrollPane scrollPane;
    private StackPane rootStackPane;
    private List<PatientModal> patients;
    private ColumnConstraints[] columnConstraints;

    public DoctorMyAppointments() {
        columnConstraints = createColumnConstraints();
    }

    public Parent getView(StackPane root, BorderPane borderPane) {
        this.rootStackPane = root;
        this.borderPane = borderPane;

        header = createHeaderRow();

        List<PatientModal> patients = new FirebasePatient().getUpcomingPatients();

        VBox allRows = new VBox(0);
        allRows.getChildren().add(header);

        for (PatientModal p : patients) {
            allRows.getChildren().add(createDataRow(p));
        }

        scrollPane = new ScrollPane(allRows);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: transparent;");

        Label title = new Label("My Appointments");
        title.setFont(Font.font("Segoe UI", 20));
        title.setTextFill(Color.web("#3B5BDB"));
        title.setPadding(new Insets(10, 0, 10, 10));

        VBox view = new VBox(10, title, scrollPane);
        view.setPadding(new Insets(10));
        view.setStyle("-fx-background-color: white; -fx-border-color: #E0E0E0; -fx-border-width: 1;");
        view.setPrefWidth(1050);

        // return view;
        rootStackPane.getChildren().add(view);
        return rootStackPane;

    }

    private GridPane createHeaderRow() {
        GridPane header = new GridPane();
        header.setHgap(0);
        header.setVgap(0);
        header.setPadding(new Insets(5));
        header.setStyle("-fx-background-color: navy; -fx-border-color: transparent; -fx-text-fill: white;");
        header.setPrefHeight(60);
        header.setMaxWidth(1020);
        header.getColumnConstraints().addAll(columnConstraints);

        String[] headers = { "Profile", "Name", "Age", "Email", "Blood", "Gender", "Contact", "Prescription" };

        for (int i = 0; i < headers.length; i++) {
            Label label = new Label(headers[i]);
            label.setTextFill(Color.WHITE);
            label.setFont(Font.font("Segoe UI", 14));
            GridPane.setHalignment(label, HPos.CENTER);
            header.add(label, i, 0);
        }

        return header;
    }

    private GridPane createDataRow(PatientModal p) {
        GridPane row = new GridPane();
        row.setHgap(0);
        row.setVgap(0);
        row.setPadding(new Insets(10));
        row.setStyle("-fx-background-color: #F5F6FA; -fx-border-color: #DDDDDD; -fx-border-width: 0 0 1 0;");
        row.setMaxWidth(1020);
        row.setMinHeight(70);

        row.getColumnConstraints().addAll(columnConstraints);

        int colIndex = 0;

        // === Patient Image ===
        StackPane imageContainer = new StackPane();
        imageContainer.setPadding(new Insets(5));
        if (p.imageUrl != null && !p.imageUrl.isEmpty()) {
            try {
                Image image = new Image(p.imageUrl, 50, 50, true, true);
                ImageView imgView = new ImageView(image);
                imgView.setFitWidth(50);
                imgView.setFitHeight(50);
                imgView.setClip(new Circle(25, 25, 25));
                imageContainer.getChildren().add(imgView);
            } catch (Exception e) {
                System.out.println("❌ Failed to load image from: " + p.imageUrl);
            }
        }
        row.add(imageContainer, colIndex++, 0);

        row.add(createCell(p.name), colIndex++, 0);
        row.add(createCell(p.age), colIndex++, 0);
        row.add(createCell(p.email), colIndex++, 0);
        row.add(createCell(p.blood), colIndex++, 0);
        row.add(createCell(p.gender), colIndex++, 0);
        row.add(createCell("📞 " + p.contact), colIndex++, 0);
        // row.add(createCell(p.address), colIndex++, 0);

        // === Buttons: Prescription & Chat ===
        Button addBtn = new Button("Add Prescription");
        addBtn.setStyle("-fx-background-color: #3B5BDB; -fx-text-fill: white; -fx-background-radius: 6;");
        // addBtn.setOnAction(e -> {
        // System.out.println("--------------*********************");
        // AddPrescriptionView add = new AddPrescriptionView();
        // borderPane.setCenter(add.getView());
        // });

        Button chatBtn = new Button("Chat");
        chatBtn.setStyle("-fx-background-color: #3B5BDB; -fx-text-fill: white; -fx-background-radius: 6;");
        chatBtn.setOnAction(e -> {
            DummChat dc = new DummChat();
            try {
                dc.getChatViewInDialog(p.email);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        addBtn.setOnAction(e -> {
            System.out.println("Button clicked add precription ");
            DoctorSidePrescription pt = new DoctorSidePrescription();
            VBox popup = pt.getPrescriptionForm(p.name, rootStackPane,p.imageUrl);
            popup.setMaxWidth(300);
            popup.setPrefHeight(300);
            rootStackPane.getChildren().add(popup);
            StackPane.setAlignment(popup, Pos.CENTER_RIGHT);
            popup.setTranslateX(200);
            TranslateTransition slideIn = new TranslateTransition(Duration.millis(300), popup);
            slideIn.setFromX(200);
            slideIn.setToX(0);
            slideIn.play();
        });

        VBox buttonBox = new VBox(10, addBtn, chatBtn);
        buttonBox.setAlignment(Pos.CENTER_RIGHT);
        StackPane buttonPane = new StackPane(buttonBox);
        buttonPane.setPadding(new Insets(5));
        // VBox buttonBox = new VBox(10, addBtn, chatBtn);
        // buttonBox.setAlignment(Pos.TOP_LEFT); // Aligns both buttons to the top-left
        // corner

        // StackPane buttonPane = new StackPane(buttonBox);
        // buttonPane.setPadding(new Insets(20));
        // GridPane.setHalignment(buttonPane, HPos.RIGHT); // Still aligns the entire
        // buttonPane to the right within the
        // grid cell

        row.add(buttonPane, colIndex++, 0);

        return row;
    }

    private Node createCell(String content) {
        Label label = new Label(content);
        label.setFont(Font.font("Segoe UI", 13));
        label.setTextFill(Color.web("#333333"));
        label.setPadding(new Insets(5));
        label.setWrapText(true);
        return label;
    }

    private ColumnConstraints[] createColumnConstraints() {
        ColumnConstraints[] constraints = new ColumnConstraints[8];

        // constraints[0] = new ColumnConstraints(100); // Profile image
        // constraints[1] = new ColumnConstraints(140); // Name
        // constraints[2] = new ColumnConstraints(80); // Age
        // constraints[3] = new ColumnConstraints(220); // Email
        // constraints[4] = new ColumnConstraints(100); // Blood
        // constraints[5] = new ColumnConstraints(100); // Gender
        // constraints[6] = new ColumnConstraints(150); // Contact
        // constraints[7] = new ColumnConstraints(160); // Address
        // constraints[8] = new ColumnConstraints(230); // Payment buttons

        constraints[0] = new ColumnConstraints(100); // Profile
        constraints[1] = new ColumnConstraints(150); // Name
        constraints[2] = new ColumnConstraints(80); // Age
        constraints[3] = new ColumnConstraints(240); // Email
        constraints[4] = new ColumnConstraints(100); // Blood
        constraints[5] = new ColumnConstraints(100); // Gender
        constraints[6] = new ColumnConstraints(160); // Contact
        constraints[7] = new ColumnConstraints(250); // Payment buttons

        for (ColumnConstraints c : constraints) {
            c.setHalignment(HPos.CENTER);
        }

        return constraints;
    }
}
