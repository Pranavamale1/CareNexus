// package home.Home;

// import javafx.geometry.*;
// import javafx.scene.Parent;
// import javafx.scene.control.*;
// import javafx.scene.layout.*;
// import javafx.scene.paint.Color;
// import javafx.scene.text.*;
// import javafx.stage.Modality;
// import javafx.stage.Stage;

// import java.awt.Desktop;
// import java.io.File;
// import java.io.IOException;

// public class DashboardViewReportPopup {

//     BorderPane borderPane;

//     public Parent showReportPopup(Stage ownerStage) {
//         Stage popupStage = new Stage();
//         popupStage.initOwner(ownerStage);
//         popupStage.initModality(Modality.APPLICATION_MODAL);
//         popupStage.setTitle("View Reports");

//         VBox root = new VBox(20);
//         root.setPadding(new Insets(20));
//         root.setStyle("-fx-background-color: white; -fx-border-color: #ccc; -fx-border-radius: 10; -fx-background-radius: 10;");

//         // Back Button
//         HBox topBar = new HBox();
//         Button backBtn = new Button("Back");
//         backBtn.setStyle(
//             "-fx-background-color: #d1e8ff;" +
//             "-fx-text-fill: #003366;" +
//             "-fx-font-size: 14px;" +
//             "-fx-font-weight: bold;" +
//             "-fx-padding: 6 14 6 14;" +
//             "-fx-background-radius: 8;"
//         );
//         backBtn.setOnAction(e -> popupStage.close());
//         topBar.getChildren().add(backBtn);
//         topBar.setAlignment(Pos.TOP_LEFT);

//         // Title
//         Label title = new Label("View Reports");
//         title.setFont(Font.font("Arial", FontWeight.BOLD, 24));
//         title.setPadding(new Insets(10, 0, 10, 0));

//         // Reports Grid
//         GridPane grid = new GridPane();
//         grid.setHgap(25);
//         grid.setVgap(25);
//         grid.setAlignment(Pos.CENTER);

//         String[][] reports = {
//             {"Clinical Report", "10/05/2024"},
//             {"Dentist Report", "20/06/2024"},
//             {"Glucose Report", "30/06/2024"},
//             {"X-ray Report", "26/08/2024"},
//             {"Ultrasound Report", "21/08/2024"},
//             {"Hypothermia Report", "15/04/2024"},
//             {"Discharge Report", "22/07/2024"},
//             {"Diabetes Report", "17/05/2024"}
//         };

//         for (int i = 0; i < reports.length; i++) {
//             VBox card = createReportCard(reports[i][0], reports[i][1]);
//             grid.add(card, i % 4, i / 4);
//         }

//         root.getChildren().addAll(topBar, title, grid);

//         // Scene scene = new Scene(root, 1100, 600);
//         // popupStage.setScene(scene);
//         // popupStage.showAndWait();
//         return root;
//     }

//     private VBox createReportCard(String reportName, String reportDate) {
//         VBox card = new VBox(10);
//         card.setAlignment(Pos.CENTER);
//         card.setPadding(new Insets(15));
//         card.setPrefSize(200, 200);
//         card.setStyle("-fx-background-color: #f2f3fc; -fx-border-radius: 10; -fx-background-radius: 10;");

//         Label icon = new Label("📄 PDF");
//         icon.setFont(Font.font("Arial", FontWeight.BOLD, 20));

//         Label name = new Label(reportName);
//         name.setFont(Font.font("Arial", FontWeight.BOLD, 14));

//         Label date = new Label(reportDate);
//         date.setFont(Font.font("Arial", FontWeight.NORMAL, 12));
//         date.setTextFill(Color.GRAY);

//         card.getChildren().addAll(icon, name, date);

//         // Open PDF on click
//         card.setOnMouseClicked(event -> {
//             try {
//                 String fileName = reportName.replace(" ", "_").toLowerCase() + ".pdf";
//                 File pdfFile = new File("src\\main\\resources\\" + fileName); // Adjust path if needed

//                 if (pdfFile.exists()) {
//                     Desktop.getDesktop().open(pdfFile);
//                 } else {
//                     Alert alert = new Alert(Alert.AlertType.ERROR, "PDF not found:\n" + pdfFile.getAbsolutePath(), ButtonType.OK);
//                     alert.showAndWait();
//                 }
//             } catch (IOException e) {
//                 e.printStackTrace();
//             }
//         });

//         return card;
//     }
// }

/*
package home.Home;

import javafx.geometry.*;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;

public class DashboardViewReportPopup {

    public Parent getView() {
        VBox root = new VBox(20);
        root.setPadding(new Insets(20));
        root.setStyle("-fx-background-color: white; -fx-border-color: #ccc; -fx-border-radius: 10; -fx-background-radius: 10;");

        // Back Button
        HBox topBar = new HBox();
        Button backBtn = new Button("Back");
        backBtn.setStyle(
            "-fx-background-color: #d1e8ff;" +
            "-fx-text-fill: #003366;" +
            "-fx-font-size: 14px;" +
            "-fx-font-weight: bold;" +
            "-fx-padding: 6 14 6 14;" +
            "-fx-background-radius: 8;"
        );
        backBtn.setOnAction(e -> {
            // 🔁 Replace with the actual previous view
            // Example: borderPane.setCenter(new Patient_home_page().getView());
        });
        topBar.getChildren().add(backBtn);
        topBar.setAlignment(Pos.TOP_LEFT);

        // Title
        Label title = new Label("View Reports");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        title.setPadding(new Insets(10, 0, 10, 0));

        // Reports Grid
        GridPane grid = new GridPane();
        grid.setHgap(25);
        grid.setVgap(25);
        grid.setAlignment(Pos.CENTER);

        String[][] reports = {
            {"Clinical Report", "10/05/2024"},
            {"Dentist Report", "20/06/2024"},
            {"Glucose Report", "30/06/2024"},
            {"X-ray Report", "26/08/2024"},
            {"Ultrasound Report", "21/08/2024"},
            {"Hypothermia Report", "15/04/2024"},
            {"Discharge Report", "22/07/2024"},
            {"Diabetes Report", "17/05/2024"}
        };

        for (int i = 0; i < reports.length; i++) {
            VBox card = createReportCard(reports[i][0], reports[i][1]);
            grid.add(card, i % 4, i / 4);
        }

        root.getChildren().addAll(topBar, title, grid);
        return root;
    }

    private VBox createReportCard(String reportName, String reportDate) {
        VBox card = new VBox(10);
        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(15));
        card.setPrefSize(200, 200);
        card.setStyle("-fx-background-color: #f2f3fc; -fx-border-radius: 10; -fx-background-radius: 10;");

        Label icon = new Label("📄 PDF");
        icon.setFont(Font.font("Arial", FontWeight.BOLD, 20));

        Label name = new Label(reportName);
        name.setFont(Font.font("Arial", FontWeight.BOLD, 14));

        Label date = new Label(reportDate);
        date.setFont(Font.font("Arial", FontWeight.NORMAL, 12));
        date.setTextFill(Color.GRAY);

        card.getChildren().addAll(icon, name, date);

        // Open PDF on click
        card.setOnMouseClicked(event -> {
            try {
                String fileName = reportName.replace(" ", "_").toLowerCase() + ".pdf";
                File pdfFile = new File("src" + File.separator + "main" + File.separator + "resources" + File.separator + fileName);

                if (pdfFile.exists()) {
                    Desktop.getDesktop().open(pdfFile);
                } else {
                    Alert alert = new Alert(Alert.AlertType.ERROR, "PDF not found:\n" + pdfFile.getAbsolutePath(), ButtonType.OK);
                    alert.showAndWait();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        });

        return card;
    }
}
*/

package home.Home;

import javafx.geometry.*;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import javafx.stage.*;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.util.Map;

public class DashboardViewReportPopup {

    BorderPane borderPane;
    Map<String, String> myMap;
    String userEmail;

    public Parent getView(Map<String, String> myMap, String userEmail, BorderPane borderPane) {
        this.borderPane = borderPane;
        this.userEmail = userEmail;
        this.myMap = myMap;
        VBox root = new VBox(20);
        root.setPadding(new Insets(20));
        root.setStyle(
                "-fx-background-color: white; -fx-border-color: #ccc; -fx-border-radius: 10; -fx-background-radius: 10;");

        // Top bar
        HBox topBar = new HBox();
        Button backBtn = new Button("Back");
        backBtn.setStyle(
                "-fx-background-color: #d1e8ff;" +
                        "-fx-text-fill: #003366;" +
                        "-fx-font-size: 14px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-padding: 6 14 6 14;" +
                        "-fx-background-radius: 8;");
        backBtn.setOnAction(e -> {
            PatientDashboard dashboard = new PatientDashboard();
            ScrollPane sc = new ScrollPane(dashboard.getView(myMap, userEmail, borderPane));
            sc.setFitToHeight(true);
            sc.setFitToWidth(true);
            sc.setStyle("-fx-background-color: transparent;");

            borderPane.setCenter(sc);
        });
        topBar.getChildren().add(backBtn);
        topBar.setAlignment(Pos.TOP_LEFT);

        Label title = new Label("View Reports");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        title.setPadding(new Insets(10, 0, 10, 0));

        // GridPane inside a ScrollPane
        GridPane grid = new GridPane();
        grid.setHgap(25);
        grid.setVgap(25);
        grid.setPadding(new Insets(10));
        grid.setAlignment(Pos.TOP_CENTER);

        // Paste your absolute file paths here
        String[][] reports = {
                { "Clinical Report", "10/05/2024", "C:/Users/hp/Desktop/Clinical_Report_Shruti_More (3).pdf" },
                { "Blood Report", "20/06/2024", "C:/Users/Pranav/Documents/blood_report.pdf" },
                { "Glucose Report", "30/06/2024", "C:/Users/Pranav/Documents/glucose_report.pdf" },
                { "X-ray Report", "26/08/2024", "C:/Users/Pranav/Documents/xray_report.pdf" },
                { "Ultrasound Report", "21/08/2024", "C:/Users/Pranav/Documents/ultrasound_report.pdf" },
                { "Hypothermia Report", "15/04/2024", "C:/Users/Pranav/Documents/hypothermia_report.pdf" },
                { "Discharge Report", "22/07/2024", "C:/Users/Pranav/Documents/discharge_report.pdf" },
                { "Diabetes Report", "17/05/2024", "C:/Users/Pranav/Documents/diabetes_report.pdf" }
        };

        for (int i = 0; i < reports.length; i++) {
            VBox card = createReportCard(reports[i][0], reports[i][1], reports[i][2]);
            grid.add(card, i % 3, i / 3); // 3 cards per row
        }

        ScrollPane scrollPane = new ScrollPane(grid);
        scrollPane.setFitToWidth(true);
        scrollPane.setPadding(new Insets(5));
        scrollPane.setStyle("-fx-background-color: transparent;");
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

        root.getChildren().addAll(topBar, title, scrollPane);
        return root;
    }

    private VBox createReportCard(String reportName, String reportDate, String filePath) {
        VBox card = new VBox(12);
        card.setAlignment(Pos.TOP_CENTER);
        card.setPadding(new Insets(15));
        card.setPrefSize(250, 300);
        card.setStyle(
                "-fx-background-color: linear-gradient(to bottom, #f9fcff, #eaf4ff);" +
                        "-fx-background-radius: 14;" +
                        "-fx-border-radius: 14;" +
                        "-fx-border-color: #b6d5f2;" +
                        "-fx-border-width: 1.5;" +
                        "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 6, 0, 0, 3);");

        // 🏥 Hospital Title Section
        Label hospitalName = new Label("🏥");
        hospitalName.setFont(Font.font("Segoe UI", FontWeight.BOLD, 13));
        hospitalName.setTextFill(Color.web("#004080"));
        hospitalName.setWrapText(true);

        Label dept = new Label("🗂 Medical Records Department");
        dept.setFont(Font.font("Segoe UI", FontPosture.ITALIC, 11));
        dept.setTextFill(Color.DARKGRAY);

        Separator sep1 = new Separator();

        // 📋 Report Title
        Label reportTitle = new Label(reportName);
        reportTitle.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        reportTitle.setTextFill(Color.DARKSLATEGRAY);
        reportTitle.setWrapText(true);

        // 📅 Date & 👨‍⚕ Doctor Info
        HBox infoRow = new HBox(10);
        infoRow.setAlignment(Pos.CENTER_LEFT);

        Label date = new Label("📅 " + reportDate);
        date.setFont(Font.font("Arial", FontWeight.NORMAL, 12));
        date.setTextFill(Color.DARKGREEN);

        Label doctor = new Label("👨‍⚕ Dr. Kaveri");
        doctor.setFont(Font.font("Arial", FontWeight.NORMAL, 12));
        doctor.setTextFill(Color.DARKCYAN);

        infoRow.getChildren().addAll(date, doctor);

        // 📁 File name
        Label fileLabel = new Label("🧾 " + new File(filePath).getName());
        fileLabel.setFont(Font.font("Courier New", FontPosture.REGULAR, 11));
        fileLabel.setTextFill(Color.GRAY);

        // 🔘 View Report Button
        Button viewBtn = new Button("📖 View Report");
        viewBtn.setStyle(
                "-fx-background-color: #0073e6;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-weight: bold;" +
                        "-fx-padding: 6 16;" +
                        "-fx-background-radius: 8;");
        viewBtn.setOnAction(event -> {
            try {
                File pdfFile = new File(filePath);
                if (pdfFile.exists()) {
                    Desktop.getDesktop().open(pdfFile);
                } else {
                    Alert alert = new Alert(Alert.AlertType.ERROR, "PDF not found:\n" + pdfFile.getAbsolutePath(),
                            ButtonType.OK);
                    alert.showAndWait();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        });

        // 🆔 Report Tag Section
        HBox tagBox = new HBox();
        tagBox.setAlignment(Pos.CENTER);
        tagBox.setStyle(
                "-fx-background-color: #ffffff;" +
                        "-fx-border-color: #cce6ff;" +
                        "-fx-border-radius: 8;" +
                        "-fx-padding: 4 10;" +
                        "-fx-font-size: 11px;" +
                        "-fx-text-fill: #0066cc;" +
                        "-fx-font-family: 'Segoe UI';");
        tagBox.setPadding(new Insets(5));
        tagBox.getChildren().add(new Label("📝 Patient Report File"));

        card.getChildren().addAll(hospitalName, dept, sep1, reportTitle, infoRow, fileLabel, viewBtn, tagBox);
        return card;
    }

    public void showReportPopup(Stage owner) {
        Scene scene = new Scene(getView(myMap, userEmail, borderPane), 850, 600);
        Stage popupStage = new Stage();
        popupStage.initOwner(owner);
        popupStage.initModality(Modality.WINDOW_MODAL);
        popupStage.setTitle("Patient Reports");
        popupStage.setScene(scene);
        popupStage.setResizable(false);
        popupStage.show();
    }
}