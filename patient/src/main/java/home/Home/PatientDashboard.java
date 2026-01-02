// package home.Home;

// import java.util.Map;

// import home.modal.patient.ModalPatientProfilePage;
// import javafx.geometry.*;
// import javafx.scene.Node;
// import javafx.scene.Parent;
// import javafx.scene.control.*;
// import javafx.scene.image.*;
// import javafx.scene.layout.*;
// import javafx.scene.paint.Color;
// import javafx.scene.shape.Circle;
// import javafx.scene.text.*;
// import javafx.stage.Stage;

// public class PatientDashboard {

//         Map<String, String> myMap;

//         ModalPatientProfilePage obj = new ModalPatientProfilePage();

//         public Parent getView(Map<String, String> myMap, String userEmail) {

//                 this.myMap = myMap;

//                 VBox rootContent = new VBox(30);
//                 rootContent.setStyle("-fx-background-color: #f4f6fa;");
//                 rootContent.setPadding(new Insets(40, 40, 40, 40));

//                 // First card: Patient Info
//                 VBox firstCard = createPatientCard("/Assets/DoctorDashboard/patient3.png", myMap.get("name"),
//                                 myMap.get("gender"),
//                                 myMap.get("age"), myMap.get("blood"),
//                                 "Dr. Elina",
//                                 "28/08/2024", "08/09/2024");

//                 // Second card: Visit Info
//                 VBox visitCard = createVisitDetailsCard();

//                 // Third card: Health Metrics
//                 VBox healthMetrics = createHealthMetricsCard();

//                 rootContent.getChildren().addAll(firstCard, visitCard, healthMetrics);

//                 ScrollPane scrollPane = new ScrollPane(rootContent);
//                 scrollPane.setFitToWidth(true);
//                 scrollPane.setStyle("-fx-background: #f4f6fa; -fx-border-color: transparent;");

//                 return scrollPane;
//         }

//         private VBox createPatientCard(String imagePath, String name, String gender, String age, String blood,
//                         String doctor, String recent, String next) {
//                 VBox card = new VBox();
//                 card.setPadding(new Insets(30, 50, 30, 50));
//                 card.setSpacing(20);
//                 card.setStyle(
//                                 "-fx-background-color: white;" +
//                                                 "-fx-border-color: #4356e6ff;" +
//                                                 "-fx-border-width: 2;" +
//                                                 "-fx-border-radius: 15;" +
//                                                 "-fx-background-radius: 15;" +
//                                                 "-fx-effect: dropshadow(three-pass-box, rgba(23, 64, 201, 0.08), 10, 0, 0, 5);");
//                 card.setMaxWidth(Double.MAX_VALUE);

//                 HBox contentRow = new HBox(50);
//                 contentRow.setAlignment(Pos.CENTER_LEFT);

//                 VBox infoColumn = new VBox(25);
//                 infoColumn.setAlignment(Pos.CENTER_LEFT);

//                 HBox infoRow = new HBox(60);
//                 infoRow.setAlignment(Pos.CENTER_LEFT);
//                 infoRow.setPadding(new Insets(10, 0, 0, 50));
//                 infoRow.getChildren().addAll(
//                                 createInfo("👤", name, "Name"),
//                                 createInfo("♀", gender, "Gender"),
//                                 createInfo("🎂", "    " + age, "    Age"),
//                                 createInfo("💉", "    " + blood, "    Blood"));

//                 HBox visitRow = new HBox(50);
//                 visitRow.setAlignment(Pos.CENTER_LEFT);
//                 visitRow.setPadding(new Insets(5, 0, 0, 40));
//                 visitRow.getChildren().addAll(
//                                 createVisit("🩺", "Family Doctor:", doctor),
//                                 createVisit("📅", "Recent:", recent),
//                                 createVisit("🕐", "Next:", next));

//                 infoColumn.getChildren().addAll(infoRow, visitRow);

//                 Image image = new Image(imagePath);
//                 Circle borderCircle = new Circle(80);
//                 borderCircle.setStroke(Color.BLACK);
//                 borderCircle.setStrokeWidth(2);
//                 borderCircle.setFill(Color.TRANSPARENT);

//                 ImageView imageView = new ImageView(image);
//                 imageView.setFitWidth(160);
//                 imageView.setFitHeight(160);

//                 Circle clip = new Circle(80, 80, 80);
//                 imageView.setClip(clip);

//                 StackPane imageContainer = new StackPane(borderCircle, imageView);
//                 imageContainer.setAlignment(Pos.CENTER_RIGHT);
//                 imageContainer.setPadding(new Insets(0, 20, 0, 0));
//                 imageContainer.setPrefSize(160, 160);

//                 contentRow.getChildren().addAll(infoColumn, imageContainer);
//                 HBox.setHgrow(infoColumn, Priority.ALWAYS);

//                 card.getChildren().add(contentRow);
//                 return card;
//         }

//         private VBox createVisitDetailsCard() {
//                 VBox card = new VBox(15);
//                 card.setPadding(new Insets(20));
//                 card.setStyle(
//                                 "-fx-background-color: white;" +
//                                                 "-fx-border-color: #4356e6ff;" +
//                                                 "-fx-border-width: 2;" +
//                                                 "-fx-background-radius: 10;" +
//                                                 "-fx-border-radius: 10;" +
//                                                 "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.04), 6, 0, 0, 3);");

//                 Label title = new Label("Visits");
//                 title.setFont(Font.font("System", FontWeight.BOLD, 18));
//                 VBox.setMargin(title, new Insets(0, 0, 5, 5));
//                 card.getChildren().add(title);

//                 HBox header = new HBox();
//                 header.setStyle("-fx-background-color: #5c6bc0;");
//                 header.setPadding(new Insets(12, 20, 12, 20));
//                 header.setSpacing(20);

//                 String[] headers = { "Consulting Doctor", "Visit Date", "Department", "Fee Paid", "Lab Reports" };
//                 for (String h : headers) {
//                         Label label = new Label(h);
//                         label.setTextFill(Color.WHITE);
//                         label.setFont(Font.font("System", FontWeight.BOLD, 17));
//                         HBox box = new HBox(label);
//                         box.setAlignment(Pos.CENTER_LEFT);
//                         box.setPadding(new Insets(0, 0, 0, 20));
//                         HBox.setHgrow(box, Priority.ALWAYS);
//                         header.getChildren().add(box);
//                 }

//                 HBox dataRow = new HBox();
//                 dataRow.setAlignment(Pos.CENTER_LEFT);
//                 dataRow.setPadding(new Insets(12, 20, 12, 20));
//                 dataRow.setSpacing(20);

//                 ImageView doctorImg = new ImageView(new Image("/Assets/DoctorDashboard/patient5.png"));
//                 doctorImg.setFitWidth(40);
//                 doctorImg.setFitHeight(40);
//                 doctorImg.setClip(new Circle(20, 20, 20));

//                 Label doctorName = new Label("Dr. Kaveri");
//                 doctorName.setFont(Font.font("System", FontWeight.NORMAL, 14));
//                 VBox docBox = new VBox(doctorImg, doctorName);
//                 docBox.setAlignment(Pos.CENTER_LEFT);
//                 docBox.setSpacing(5);
//                 HBox docWrap = new HBox(docBox);
//                 docWrap.setPadding(new Insets(0, 0, 0, 20));
//                 docWrap.setAlignment(Pos.CENTER_LEFT);
//                 HBox.setHgrow(docWrap, Priority.ALWAYS);

//                 Label visitDate = new Label("     20/05/2024");
//                 visitDate.setFont(Font.font(16));
//                 HBox visitDateWrap = new HBox(visitDate);
//                 visitDateWrap.setPadding(new Insets(0, 0, 0, 70));
//                 visitDateWrap.setAlignment(Pos.CENTER_LEFT);
//                 HBox.setHgrow(visitDateWrap, Priority.ALWAYS);

//                 Label dept = new Label("       Orthopaedics");
//                 dept.setFont(Font.font(16));
//                 HBox deptWrap = new HBox(dept);
//                 deptWrap.setPadding(new Insets(0, 0, 0, 40));
//                 deptWrap.setAlignment(Pos.CENTER_LEFT);
//                 HBox.setHgrow(deptWrap, Priority.ALWAYS);

//                 Label fee = new Label("        Rs.1500");
//                 fee.setFont(Font.font(16));
//                 HBox feeWrap = new HBox(fee);
//                 feeWrap.setPadding(new Insets(0, 0, 0, 40));
//                 feeWrap.setAlignment(Pos.CENTER_LEFT);
//                 HBox.setHgrow(feeWrap, Priority.ALWAYS);

//                 Button viewBtn = new Button("View Reports");

//                 DashboardViewReportPopup up = new DashboardViewReportPopup();
//                 viewBtn.setOnAction(e -> up.showReportPopup((Stage) viewBtn.getScene().getWindow()));

//                 viewBtn.setStyle(
//                                 "-fx-background-color: #5c6bc0;" +
//                                                 "-fx-text-fill: white;" +
//                                                 "-fx-font-weight: bold;" +
//                                                 "-fx-font-size: 13px;" +
//                                                 "-fx-padding: 8 16 8 16;" +
//                                                 "-fx-background-radius: 6;");
//                 viewBtn.setPrefHeight(36);

//                 Button iconBtn = new Button("📄");
//                 iconBtn.setStyle("-fx-background-color: transparent; -fx-font-size: 16px;");
//                 HBox reportBtns = new HBox(10, viewBtn, iconBtn);
//                 reportBtns.setAlignment(Pos.CENTER_LEFT);
//                 reportBtns.setPadding(new Insets(0, 0, 0, 70));
//                 HBox.setHgrow(reportBtns, Priority.ALWAYS);

//                 dataRow.getChildren().addAll(docWrap, visitDateWrap, deptWrap, feeWrap, reportBtns);
//                 dataRow.setPadding(new Insets(0, 0, 0, 50));

//                 Separator sep1 = new Separator();

//                 VBox prescriptionBox = new VBox();
//                 prescriptionBox.setSpacing(5);
//                 Label prescriptionContent = new Label(
//                                 "Ergotamine 1 mg at onset of attack & repeat every 30 min if necessary Do not take more than 6 mg in one day or more than 12mg in one week.");
//                 prescriptionContent.setFont(Font.font("System", FontWeight.NORMAL, 14));
//                 prescriptionBox.getChildren().add(prescriptionContent);

//                 Separator sep2 = new Separator();

//                 HBox reports = new HBox(30);
//                 Label r1 = new Label("Weight: 48lbs");
//                 Label r2 = new Label("Blood Pressure: 120");
//                 Label r3 = new Label("Sugar Levels Before: 90");
//                 Label r4 = new Label("Sugar Levels After: 180");

//                 for (Label label : new Label[] { r1, r2, r3, r4 }) {
//                         label.setFont(Font.font("System", FontWeight.NORMAL, 14));
//                 }
//                 reports.getChildren().addAll(r1, r2, r3, r4);

//                 Separator sep3 = new Separator();

//                 VBox medicineBox = new VBox(10);
//                 medicineBox.getChildren().add(new Label("For 10 Days"));
//                 HBox medicineRow = new HBox(40);
//                 medicineRow.getChildren().addAll(
//                                 createMedicine("Aricep Tablet", 1, 0, 1),
//                                 createMedicine("Cresemba Capsule", 0, 1, 1),
//                                 createMedicine("Justoza Tablet", 1, 1, 0));
//                 medicineBox.getChildren().add(medicineRow);

//                 card.getChildren().addAll(
//                                 header,
//                                 dataRow,
//                                 createSection("Prescription", prescriptionBox),
//                                 sep1,
//                                 createSection("Reports", reports),
//                                 sep2,
//                                 createSection("Medicines", medicineBox),
//                                 sep3);

//                 return card;
//         }

//         private VBox createHealthMetricsCard() {
//                 VBox card = new VBox(20);
//                 card.setPadding(new Insets(20));
//                 card.setStyle(
//                                 "-fx-background-color: white;" +
//                                                 "-fx-border-color: #ccc;" +
//                                                 "-fx-border-width: 1;" +
//                                                 "-fx-background-radius: 10;" +
//                                                 "-fx-border-radius: 10;" +
//                                                 "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.04), 6, 0, 0, 3);");

//                 Label title = new Label("Health Metrics");
//                 title.setFont(Font.font("System", FontWeight.BOLD, 18));
//                 VBox.setMargin(title, new Insets(0, 0, 10, 5));

//                 HBox metricsRow = new HBox(20);
//                 metricsRow.setAlignment(Pos.CENTER);

//                 metricsRow.getChildren().addAll(
//                                 createMetricCard("💊", "BP Levels",
//                                                 new String[][] { { "24/04/2024", "140" }, { "16/04/2024", "190" },
//                                                                 { "10/04/2024", "230" } }),
//                                 createMetricCard("💧", "Sugar Levels",
//                                                 new String[][] { { "24/04/2024", "140" }, { "16/04/2024", "190" },
//                                                                 { "10/04/2024", "230" } }),
//                                 createMetricCard("❤", "Heart Rate",
//                                                 new String[][] { { "24/04/2024", "110" }, { "16/04/2024", "120" },
//                                                                 { "10/04/2024", "100" } }),
//                                 createMetricCard("🧪", "Cholesterol",
//                                                 new String[][] { { "24/04/2024", "180" }, { "16/04/2024", "220" },
//                                                                 { "10/04/2024", "230" } }));

//                 card.getChildren().addAll(title, metricsRow);

//                 card.setStyle(
//                                 "-fx-border-color: #6a6aff;" +
//                                                 "-fx-border-width: 1.5;" +
//                                                 "-fx-border-radius: 12;" + // 👈 Rounded corners
//                                                 "-fx-background-radius: 12;" + // 👈 Match background too if needed
//                                                 "-fx-background-color: white;" // 👈 Optional background color
//                 );

//                 return card;
//         }

//         private VBox createMetricCard(String icon, String title, String[][] visits) {
//                 VBox card = new VBox(10);
//                 card.setPadding(new Insets(15));
//                 card.setAlignment(Pos.TOP_CENTER);
//                 card.setAlignment(Pos.CENTER);

//                 card.setStyle(
//                                 "-fx-background-color: white;" +
//                                                 "-fx-border-color: #e0e0e0;" +
//                                                 "-fx-border-width: 1;" +
//                                                 "-fx-border-radius: 12;" +
//                                                 "-fx-background-radius: 12;" +
//                                                 "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.04), 6, 0, 0, 3);");
//                 card.setPrefWidth(250);
//                 card.setPadding(new Insets(30, 20, 30, 20));
//                 card.setStyle(
//                                 "-fx-border-color: #6a6aff;" +
//                                                 "-fx-border-width: 2;" +
//                                                 "-fx-border-radius: 12;" + // 👈 Rounded corners
//                                                 "-fx-background-radius: 12;" + // 👈 Match background too if needed
//                                                 "-fx-background-color: white;" // 👈 Optional background color
//                 );

//                 Label iconLabel = new Label(icon);
//                 iconLabel.setStyle("-fx-font-size: 24px; -fx-text-fill: #6a6aff;");
//                 StackPane iconCircle = new StackPane(new Circle(30, Color.web("#eef1ff")), iconLabel);

//                 Label titleLabel = new Label(title);
//                 titleLabel.setFont(Font.font("System", FontWeight.BOLD, 16));

//                 Button tag = new Button("Recent five visits");
//                 tag.setStyle(
//                                 "-fx-background-color: #6a6aff; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 12px; -fx-background-radius: 6;");

//                 // Region graph = new Region();
//                 // graph.setPrefHeight(60);
//                 // graph.setStyle("-fx-background-color: linear-gradient(to top right, #cfd9ff,
//                 // transparent); -fx-border-color: #6a6aff; -fx-border-radius: 5;
//                 // -fx-background-radius: 5;");

//                 VBox visitList = new VBox(5);
//                 visitList.setPadding(new Insets(10));
//                 visitList.setStyle(
//                                 "-fx-background-color: #f9f9f9; -fx-border-color: #ddd; -fx-border-radius: 6; -fx-background-radius: 6;");
//                 for (String[] entry : visits) {
//                         HBox row = new HBox();
//                         row.setSpacing(10);
//                         row.setAlignment(Pos.CENTER_LEFT);
//                         Label date = new Label(entry[0]);
//                         Label value = new Label(entry[1]);
//                         HBox.setHgrow(value, Priority.ALWAYS);
//                         row.getChildren().addAll(date, new Region(), value);
//                         visitList.getChildren().add(row);
//                 }

//                 card.getChildren().addAll(iconCircle, titleLabel, tag, visitList);
//                 return card;
//         }

//         private VBox createInfo(String icon, String value, String label) {
//                 VBox box = new VBox(4);
//                 box.setAlignment(Pos.CENTER_LEFT);
//                 Label iconLabel = new Label(icon);
//                 iconLabel.setStyle("-fx-font-size: 30px; -fx-text-fill: #6a6aff;");
//                 StackPane iconCircle = new StackPane(new Circle(30, Color.web("#eef1ff")), iconLabel);
//                 Label valueLabel = new Label(value);
//                 valueLabel.setFont(Font.font("System", FontWeight.BOLD, 18));
//                 Label labelText = new Label(label);
//                 labelText.setFont(Font.font(13));
//                 labelText.setTextFill(Color.GRAY);
//                 box.getChildren().addAll(iconCircle, valueLabel, labelText);
//                 return box;
//         }

//         private VBox createVisit(String icon, String label, String value) {
//                 VBox box = new VBox(4);
//                 box.setAlignment(Pos.CENTER_LEFT);
//                 Label iconLabel = new Label(icon);
//                 iconLabel.setStyle("-fx-font-size: 28px; -fx-text-fill: #6a6aff;");
//                 StackPane iconCircle = new StackPane(new Circle(26, Color.web("#eef1ff")), iconLabel);
//                 HBox textRow = new HBox(5);
//                 textRow.setAlignment(Pos.CENTER_LEFT);
//                 Label prefixLabel = new Label(label);
//                 prefixLabel.setFont(Font.font("System", FontWeight.NORMAL, 14));
//                 Label valueLabel = new Label(value);
//                 valueLabel.setFont(Font.font("System", FontWeight.BOLD, 14));
//                 valueLabel.setTextFill(Color.web("#6a6aff"));
//                 textRow.getChildren().addAll(prefixLabel, valueLabel);
//                 box.getChildren().addAll(iconCircle, textRow);
//                 return box;
//         }

//         private VBox createSection(String titleText, Node content) {
//                 VBox section = new VBox(8);
//                 Label title = new Label(titleText);
//                 title.setFont(Font.font("System", FontWeight.BOLD, 17));
//                 section.getChildren().addAll(title, content);
//                 return section;
//         }

//         private VBox createMedicine(String name, int morning, int afternoon, int night) {
//                 VBox box = new VBox(5);
//                 Label title = new Label("• " + name);
//                 title.setFont(Font.font("System", FontWeight.BOLD, 16));
//                 HBox times = new HBox(10);
//                 times.getChildren().addAll(
//                                 new Label("Morning: " + morning),
//                                 new Label("Afternoon: " + afternoon),
//                                 new Label("Night: " + night));
//                 box.getChildren().addAll(title, times);
//                 return box;
//         }

// }

package home.Home;

import java.util.Map;

import home.modal.patient.ModalPatientProfilePage;
import javafx.geometry.*;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.image.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.*;
import javafx.stage.Stage;

public class PatientDashboard {

        BorderPane borderPane;

        public static ImageView imageView;
        public static String imagePath = "Assets/icons/default emoji.jpg";
        Map<String, String> myMap;
        String userEmail;
        ModalPatientProfilePage obj = new ModalPatientProfilePage();

        public Parent getView(Map<String, String> myMap, String userEmail, BorderPane borderPane) {

                this.myMap = myMap;
                this.borderPane = borderPane;
                this.userEmail = userEmail;

                imagePath = myMap.get("imageUrl");

                VBox rootContent = new VBox(30);
                rootContent.setStyle("-fx-background-color: #f4f6fa;");
                rootContent.setPadding(new Insets(40, 40, 40, 40));

                // First card: Patient Info
                VBox firstCard = createPatientCard("/Assets/DoctorDashboard/patient3.png", myMap.get("name"),
                                myMap.get("gender"),
                                myMap.get("age"), myMap.get("blood"),
                                "Dr. Elina",
                                "28/08/2024", "08/09/2024");

                // Second card: Visit Info
                VBox visitCard = createVisitDetailsCard();

                // Third card: Health Metrics
                VBox healthMetrics = createHealthMetricsCard();

                rootContent.getChildren().addAll(firstCard, visitCard, healthMetrics);

                ScrollPane scrollPane = new ScrollPane(rootContent);
                scrollPane.setFitToWidth(true);
                scrollPane.setStyle("-fx-background: #f4f6fa; -fx-border-color: transparent;");

                return scrollPane;
        }

        private VBox createPatientCard(String imagePath, String name, String gender, String age, String blood,
                        String doctor, String recent, String next) {
                VBox card = new VBox();
                card.setPadding(new Insets(30, 50, 30, 50));
                card.setSpacing(20);
                card.setStyle(
                                "-fx-background-color: white;" +
                                                "-fx-border-color: #4356e6ff;" +
                                                "-fx-border-width: 2;" +
                                                "-fx-border-radius: 15;" +
                                                "-fx-background-radius: 15;" +
                                                "-fx-effect: dropshadow(three-pass-box, rgba(23, 64, 201, 0.08), 10, 0, 0, 5);");
                card.setMaxWidth(Double.MAX_VALUE);

                HBox contentRow = new HBox(50);
                contentRow.setAlignment(Pos.CENTER_LEFT);

                VBox infoColumn = new VBox(25);
                infoColumn.setAlignment(Pos.CENTER_LEFT);

                HBox infoRow = new HBox(60);
                infoRow.setAlignment(Pos.CENTER_LEFT);
                infoRow.setPadding(new Insets(10, 0, 0, 50));
                infoRow.getChildren().addAll(
                                createInfo("👤", name, "Name"),
                                createInfo("♀", gender, "Gender"),
                                createInfo("🎂", "    " + age, "    Age"),
                                createInfo("💉", "    " + blood, "    Blood"));

                HBox visitRow = new HBox(50);
                visitRow.setAlignment(Pos.CENTER_LEFT);
                visitRow.setPadding(new Insets(5, 0, 0, 40));
                visitRow.getChildren().addAll(
                                createVisit("🩺", "Family Doctor:", doctor),
                                createVisit("📅", "Recent:", recent),
                                createVisit("🕐", "Next:", next));

                infoColumn.getChildren().addAll(infoRow, visitRow);

                Image image = new Image(this.imagePath);
                Circle borderCircle = new Circle(80);
                borderCircle.setStroke(Color.BLACK);
                borderCircle.setStrokeWidth(2);
                borderCircle.setFill(Color.TRANSPARENT);

                imageView = new ImageView(image);

                imageView.setFitWidth(160);
                imageView.setFitHeight(160);

                Circle clip = new Circle(80, 80, 80);
                imageView.setClip(clip);

                StackPane imageContainer = new StackPane(borderCircle, imageView);
                imageContainer.setAlignment(Pos.CENTER_RIGHT);
                imageContainer.setPadding(new Insets(0, 20, 0, 0));
                imageContainer.setPrefSize(160, 160);

                contentRow.getChildren().addAll(infoColumn, imageContainer);
                HBox.setHgrow(infoColumn, Priority.ALWAYS);

                card.getChildren().add(contentRow);
                return card;
        }

        private VBox createVisitDetailsCard() {
                VBox card = new VBox(15);
                card.setPadding(new Insets(20));
                card.setStyle(
                                "-fx-background-color: white;" +
                                                "-fx-border-color: #4356e6ff;" +
                                                "-fx-border-width: 2;" +
                                                "-fx-background-radius: 10;" +
                                                "-fx-border-radius: 10;" +
                                                "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.04), 6, 0, 0, 3);");

                Label title = new Label("Visits");
                title.setFont(Font.font("System", FontWeight.BOLD, 18));
                VBox.setMargin(title, new Insets(0, 0, 5, 5));
                card.getChildren().add(title);

                HBox header = new HBox();
                header.setStyle("-fx-background-color: #5c6bc0;");
                header.setPadding(new Insets(12, 20, 12, 20));
                header.setSpacing(20);

                String[] headers = { "Consulting Doctor", "Visit Date", "Department", "Fee Paid", "Lab Reports" };
                for (String h : headers) {
                        Label label = new Label(h);
                        label.setTextFill(Color.WHITE);
                        label.setFont(Font.font("System", FontWeight.BOLD, 17));
                        HBox box = new HBox(label);
                        box.setAlignment(Pos.CENTER_LEFT);
                        box.setPadding(new Insets(0, 0, 0, 20));
                        HBox.setHgrow(box, Priority.ALWAYS);
                        header.getChildren().add(box);
                }

                HBox dataRow = new HBox();
                dataRow.setAlignment(Pos.CENTER_LEFT);
                dataRow.setPadding(new Insets(12, 20, 12, 20));
                dataRow.setSpacing(20);

                ImageView doctorImg = new ImageView(new Image("/Assets/DoctorDashboard/patient5.png"));
                doctorImg.setFitWidth(40);
                doctorImg.setFitHeight(40);
                doctorImg.setClip(new Circle(20, 20, 20));

                Label doctorName = new Label("Dr. Kaveri");
                doctorName.setFont(Font.font("System", FontWeight.NORMAL, 14));
                VBox docBox = new VBox(doctorImg, doctorName);
                docBox.setAlignment(Pos.CENTER_LEFT);
                docBox.setSpacing(5);
                HBox docWrap = new HBox(docBox);
                docWrap.setPadding(new Insets(0, 0, 0, 20));
                docWrap.setAlignment(Pos.CENTER_LEFT);
                HBox.setHgrow(docWrap, Priority.ALWAYS);

                Label visitDate = new Label("     20/05/2024");
                visitDate.setFont(Font.font(16));
                HBox visitDateWrap = new HBox(visitDate);
                visitDateWrap.setPadding(new Insets(0, 0, 0, 70));
                visitDateWrap.setAlignment(Pos.CENTER_LEFT);
                HBox.setHgrow(visitDateWrap, Priority.ALWAYS);

                Label dept = new Label("       Orthopaedics");
                dept.setFont(Font.font(16));
                HBox deptWrap = new HBox(dept);
                deptWrap.setPadding(new Insets(0, 0, 0, 40));
                deptWrap.setAlignment(Pos.CENTER_LEFT);
                HBox.setHgrow(deptWrap, Priority.ALWAYS);

                Label fee = new Label("        Rs.1500");
                fee.setFont(Font.font(16));
                HBox feeWrap = new HBox(fee);
                feeWrap.setPadding(new Insets(0, 0, 0, 40));
                feeWrap.setAlignment(Pos.CENTER_LEFT);
                HBox.setHgrow(feeWrap, Priority.ALWAYS);

                Button viewBtn = new Button("View Reports");

                // DashboardViewReportPopup up = new DashboardViewReportPopup();
                // viewBtn.setOnAction(e -> up.showReportPopup((Stage)
                // viewBtn.getScene().getWindow()));
                viewBtn.setOnAction(e -> {

                        DashboardViewReportPopup up = new DashboardViewReportPopup();
                        ScrollPane sc = new ScrollPane(up.getView(myMap,userEmail,borderPane));
                        sc.setStyle("-fx-background-color: transparent;");
                        sc.setFitToHeight(true);
                        sc.setFitToWidth(true);

                        borderPane.setCenter(sc);
                });

                viewBtn.setStyle(
                                "-fx-background-color: #5c6bc0;" +
                                                "-fx-text-fill: white;" +
                                                "-fx-font-weight: bold;" +
                                                "-fx-font-size: 13px;" +
                                                "-fx-padding: 8 16 8 16;" +
                                                "-fx-background-radius: 6;");
                viewBtn.setPrefHeight(36);

                Button iconBtn = new Button("📄");
                iconBtn.setStyle("-fx-background-color: transparent; -fx-font-size: 16px;");
                HBox reportBtns = new HBox(10, viewBtn, iconBtn);
                reportBtns.setAlignment(Pos.CENTER_LEFT);
                reportBtns.setPadding(new Insets(0, 0, 0, 70));
                HBox.setHgrow(reportBtns, Priority.ALWAYS);

                dataRow.getChildren().addAll(docWrap, visitDateWrap, deptWrap, feeWrap, reportBtns);
                dataRow.setPadding(new Insets(0, 0, 0, 50));

                Separator sep1 = new Separator();

                VBox prescriptionBox = new VBox();
                prescriptionBox.setSpacing(5);
                Label prescriptionContent = new Label(
                                "Ergotamine 1 mg at onset of attack & repeat every 30 min if necessary Do not take more than 6 mg in one day or more than 12mg in one week.");
                prescriptionContent.setFont(Font.font("System", FontWeight.NORMAL, 14));
                prescriptionBox.getChildren().add(prescriptionContent);

                Separator sep2 = new Separator();

                HBox reports = new HBox(30);
                Label r1 = new Label("Weight: 48lbs");
                Label r2 = new Label("Blood Pressure: 120");
                Label r3 = new Label("Sugar Levels Before: 90");
                Label r4 = new Label("Sugar Levels After: 180");

                for (Label label : new Label[] { r1, r2, r3, r4 }) {
                        label.setFont(Font.font("System", FontWeight.NORMAL, 14));
                }
                reports.getChildren().addAll(r1, r2, r3, r4);

                Separator sep3 = new Separator();

                VBox medicineBox = new VBox(10);
                medicineBox.getChildren().add(new Label("For 10 Days"));
                HBox medicineRow = new HBox(40);
                medicineRow.getChildren().addAll(
                                createMedicine("Aricep Tablet", 1, 0, 1),
                                createMedicine("Cresemba Capsule", 0, 1, 1),
                                createMedicine("Justoza Tablet", 1, 1, 0));
                medicineBox.getChildren().add(medicineRow);

                card.getChildren().addAll(
                                header,
                                dataRow,
                                createSection("Prescription", prescriptionBox),
                                sep1,
                                createSection("Reports", reports),
                                sep2,
                                createSection("Medicines", medicineBox),
                                sep3);

                return card;
        }

        private VBox createHealthMetricsCard() {
                VBox card = new VBox(20);
                card.setPadding(new Insets(20));
                card.setStyle(
                                "-fx-background-color: white;" +
                                                "-fx-border-color: #ccc;" +
                                                "-fx-border-width: 1;" +
                                                "-fx-background-radius: 10;" +
                                                "-fx-border-radius: 10;" +
                                                "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.04), 6, 0, 0, 3);");

                Label title = new Label("Health Metrics");
                title.setFont(Font.font("System", FontWeight.BOLD, 18));
                VBox.setMargin(title, new Insets(0, 0, 10, 5));

                HBox metricsRow = new HBox(20);
                metricsRow.setAlignment(Pos.CENTER);

                metricsRow.getChildren().addAll(
                                createMetricCard("💊", "BP Levels",
                                                new String[][] { { "24/04/2024", "140" }, { "16/04/2024", "190" },
                                                                { "10/04/2024", "230" } }),
                                createMetricCard("💧", "Sugar Levels",
                                                new String[][] { { "24/04/2024", "140" }, { "16/04/2024", "190" },
                                                                { "10/04/2024", "230" } }),
                                createMetricCard("❤", "Heart Rate",
                                                new String[][] { { "24/04/2024", "110" }, { "16/04/2024", "120" },
                                                                { "10/04/2024", "100" } }),
                                createMetricCard("🧪", "Cholesterol",
                                                new String[][] { { "24/04/2024", "180" }, { "16/04/2024", "220" },
                                                                { "10/04/2024", "230" } }));

                card.getChildren().addAll(title, metricsRow);

                card.setStyle(
                                "-fx-border-color: #6a6aff;" +
                                                "-fx-border-width: 1.5;" +
                                                "-fx-border-radius: 12;" + // 👈 Rounded corners
                                                "-fx-background-radius: 12;" + // 👈 Match background too if needed
                                                "-fx-background-color: white;" // 👈 Optional background color
                );

                return card;
        }

        private VBox createMetricCard(String icon, String title, String[][] visits) {
                VBox card = new VBox(10);
                card.setPadding(new Insets(15));
                card.setAlignment(Pos.TOP_CENTER);
                card.setAlignment(Pos.CENTER);

                card.setStyle(
                                "-fx-background-color: white;" +
                                                "-fx-border-color: #e0e0e0;" +
                                                "-fx-border-width: 1;" +
                                                "-fx-border-radius: 12;" +
                                                "-fx-background-radius: 12;" +
                                                "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.04), 6, 0, 0, 3);");
                card.setPrefWidth(250);
                card.setPadding(new Insets(30, 20, 30, 20));
                card.setStyle(
                                "-fx-border-color: #6a6aff;" +
                                                "-fx-border-width: 2;" +
                                                "-fx-border-radius: 12;" + // 👈 Rounded corners
                                                "-fx-background-radius: 12;" + // 👈 Match background too if needed
                                                "-fx-background-color: white;" // 👈 Optional background color
                );

                Label iconLabel = new Label(icon);
                iconLabel.setStyle("-fx-font-size: 24px; -fx-text-fill: #6a6aff;");
                StackPane iconCircle = new StackPane(new Circle(30, Color.web("#eef1ff")), iconLabel);

                Label titleLabel = new Label(title);
                titleLabel.setFont(Font.font("System", FontWeight.BOLD, 16));

                Button tag = new Button("Recent five visits");
                tag.setStyle(
                                "-fx-background-color: #6a6aff; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 12px; -fx-background-radius: 6;");

                // Region graph = new Region();
                // graph.setPrefHeight(60);
                // graph.setStyle("-fx-background-color: linear-gradient(to top right, #cfd9ff,
                // transparent); -fx-border-color: #6a6aff; -fx-border-radius: 5;
                // -fx-background-radius: 5;");

                VBox visitList = new VBox(5);
                visitList.setPadding(new Insets(10));
                visitList.setStyle(
                                "-fx-background-color: #f9f9f9; -fx-border-color: #ddd; -fx-border-radius: 6; -fx-background-radius: 6;");
                for (String[] entry : visits) {
                        HBox row = new HBox();
                        row.setSpacing(10);
                        row.setAlignment(Pos.CENTER_LEFT);
                        Label date = new Label(entry[0]);
                        Label value = new Label(entry[1]);
                        HBox.setHgrow(value, Priority.ALWAYS);
                        row.getChildren().addAll(date, new Region(), value);
                        visitList.getChildren().add(row);
                }

                card.getChildren().addAll(iconCircle, titleLabel, tag, visitList);
                return card;
        }

        private VBox createInfo(String icon, String value, String label) {
                VBox box = new VBox(4);
                box.setAlignment(Pos.CENTER_LEFT);
                Label iconLabel = new Label(icon);
                iconLabel.setStyle("-fx-font-size: 30px; -fx-text-fill: #6a6aff;");
                StackPane iconCircle = new StackPane(new Circle(30, Color.web("#eef1ff")), iconLabel);
                Label valueLabel = new Label(value);
                valueLabel.setFont(Font.font("System", FontWeight.BOLD, 18));
                Label labelText = new Label(label);
                labelText.setFont(Font.font(13));
                labelText.setTextFill(Color.GRAY);
                box.getChildren().addAll(iconCircle, valueLabel, labelText);
                return box;
        }

        private VBox createVisit(String icon, String label, String value) {
                VBox box = new VBox(4);
                box.setAlignment(Pos.CENTER_LEFT);
                Label iconLabel = new Label(icon);
                iconLabel.setStyle("-fx-font-size: 28px; -fx-text-fill: #6a6aff;");
                StackPane iconCircle = new StackPane(new Circle(26, Color.web("#eef1ff")), iconLabel);
                HBox textRow = new HBox(5);
                textRow.setAlignment(Pos.CENTER_LEFT);
                Label prefixLabel = new Label(label);
                prefixLabel.setFont(Font.font("System", FontWeight.NORMAL, 14));
                Label valueLabel = new Label(value);
                valueLabel.setFont(Font.font("System", FontWeight.BOLD, 14));
                valueLabel.setTextFill(Color.web("#6a6aff"));
                textRow.getChildren().addAll(prefixLabel, valueLabel);
                box.getChildren().addAll(iconCircle, textRow);
                return box;
        }

        private VBox createSection(String titleText, Node content) {
                VBox section = new VBox(8);
                Label title = new Label(titleText);
                title.setFont(Font.font("System", FontWeight.BOLD, 17));
                section.getChildren().addAll(title, content);
                return section;
        }

        private VBox createMedicine(String name, int morning, int afternoon, int night) {
                VBox box = new VBox(5);
                Label title = new Label("• " + name);
                title.setFont(Font.font("System", FontWeight.BOLD, 16));
                HBox times = new HBox(10);
                times.getChildren().addAll(
                                new Label("Morning: " + morning),
                                new Label("Afternoon: " + afternoon),
                                new Label("Night: " + night));
                box.getChildren().addAll(title, times);
                return box;
        }

}