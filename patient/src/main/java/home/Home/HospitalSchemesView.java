// // package home.Home;

// // import javafx.geometry.Insets;
// // import javafx.geometry.Pos;
// // import javafx.scene.control.*;
// // import javafx.scene.image.Image;
// // import javafx.scene.image.ImageView;
// // import javafx.scene.layout.*;
// // import javafx.scene.text.Font;
// // import javafx.scene.text.FontWeight;

// // import java.util.ArrayList;
// // import java.util.Arrays;
// // import java.util.List;

// // public class HospitalSchemesView {

// //     public static class Hospital {
// //         private String name;
// //         private String location;
// //         private List<String> supportedSchemes;
// //         private String imagePath;

// //         public Hospital(String name, String location, List<String> supportedSchemes, String imagePath) {
// //             this.name = name;
// //             this.location = location;
// //             this.supportedSchemes = supportedSchemes;
// //             this.imagePath = imagePath;
// //         }

// //         public String getName() { return name; }
// //         public String getLocation() { return location; }
// //         public List<String> getSupportedSchemes() { return supportedSchemes; }
// //         public String getImagePath() { return imagePath; }
// //     }

// //     public VBox getView() {
// //         VBox main = new VBox(15);
// //         main.setPadding(new Insets(20));

// //         Label title = new Label("Government Scheme Supporting Hospitals in Pune");
// //         title.setFont(Font.font("Arial", FontWeight.BOLD, 22));
// //         main.getChildren().add(title);

// //         List<Hospital> hospitals = getTopHospitals();

// //         for (Hospital hospital : hospitals) {
// //             main.getChildren().add(createHospitalCard(hospital));
// //         }

// //         return main;
// //     }

// //     private VBox createHospitalCard(Hospital hospital) {
// //         VBox card = new VBox(10);
// //         card.setPadding(new Insets(15));
// //         card.setStyle("-fx-background-color: #f4f4f4; -fx-background-radius: 12; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 8, 0, 0, 4);");

// //         Label name = new Label(hospital.getName());
// //         name.setFont(Font.font("System", FontWeight.BOLD, 18));

// //         Label location = new Label("📍 " + hospital.getLocation());

// //         ImageView imageView = new ImageView();
// //         try {
// //             imageView.setImage(new Image(getClass().getResourceAsStream(hospital.getImagePath())));
// //         } catch (Exception e) {
// //             System.out.println("Image not found for: " + hospital.getImagePath());
// //         }
// //         imageView.setFitWidth(120);
// //         imageView.setFitHeight(80);

// //         VBox schemeBox = new VBox(3);
// //         schemeBox.getChildren().add(new Label("Supported Schemes:"));
// //         for (String scheme : hospital.getSupportedSchemes()) {
// //             schemeBox.getChildren().add(new Label("✔ " + scheme));
// //         }

// //         HBox buttons = new HBox(10);
// //         buttons.setAlignment(Pos.CENTER_LEFT);

// //         Button viewBtn = new Button("View Details");
// //         Button applyBtn = new Button("Apply Now");
// //         Button learnBtn = new Button("Learn More");

// //         viewBtn.setOnAction(e -> showHospitalDetails(hospital));
// //         applyBtn.setOnAction(e -> showSchemeApplication(hospital));
// //         learnBtn.setOnAction(e -> showSchemeLearning(hospital));

// //         buttons.getChildren().addAll(viewBtn, applyBtn, learnBtn);

// //         HBox top = new HBox(10, imageView, new VBox(name, location));
// //         card.getChildren().addAll(top, schemeBox, buttons);

// //         return card;
// //     }

// //     private void showHospitalDetails(Hospital hospital) {
// //         Alert alert = new Alert(Alert.AlertType.INFORMATION);
// //         alert.setTitle("Hospital Details");
// //         alert.setHeaderText(hospital.getName());
// //         alert.setContentText("Location: " + hospital.getLocation() + "\nSupported Schemes: \n" + String.join("\n", hospital.getSupportedSchemes()));
// //         alert.showAndWait();
// //     }

// //     private void showSchemeApplication(Hospital hospital) {
// //         Alert alert = new Alert(Alert.AlertType.INFORMATION);
// //         alert.setTitle("Apply for Scheme");
// //         alert.setHeaderText("Apply under schemes at " + hospital.getName());
// //         alert.setContentText("Application process will depend on the hospital's offline/online system.");
// //         alert.showAndWait();
// //     }

// //     private void showSchemeLearning(Hospital hospital) {
// //         Alert alert = new Alert(Alert.AlertType.INFORMATION);
// //         alert.setTitle("Learn About Schemes");
// //         alert.setHeaderText("Schemes available in " + hospital.getName());
// //         alert.setContentText(String.join("\n", hospital.getSupportedSchemes()));
// //         alert.showAndWait();
// //     }

// //     private List<Hospital> getTopHospitals() {
// //         return Arrays.asList(
// //                 new Hospital("Ruby Hall Clinic", "Pune", Arrays.asList("Mahatma Jyotiba Phule Jan Arogya Yojana", "Ayushman Bharat", "Jeevan Jyoti Bima Yojana"), "/assets/images/ruby.png"),
// //                 new Hospital("Sancheti Hospital", "Pune", Arrays.asList("MJPJAY", "Ayushman Bharat"), "/assets/images/sancheti.png"),
// //                 new Hospital("Deenanath Mangeshkar Hospital", "Pune", Arrays.asList("Ayushman Bharat", "MJPJAY"), "/assets/images/deenanath.png"),
// //                 new Hospital("Jehangir Hospital", "Pune", Arrays.asList("Mahatma Phule Yojana"), "/assets/images/jehangir.png"),
// //                 new Hospital("KEM Hospital", "Pune", Arrays.asList("Ayushman Bharat", "State Health Scheme"), "/assets/images/kem.png"),
// //                 new Hospital("Aditya Birla Hospital", "Pune", Arrays.asList("Ayushman Bharat"), "/assets/images/aditya.png"),
// //                 new Hospital("Noble Hospital", "Pune", Arrays.asList("MJPJAY", "Ayushman Bharat"), "/assets/images/noble.png"),
// //                 new Hospital("Bharati Hospital", "Pune", Arrays.asList("Ayushman Bharat"), "/assets/images/bharati.png"),
// //                 new Hospital("Sassoon General Hospital", "Pune", Arrays.asList("Ayushman Bharat", "MJPJAY"), "/assets/images/sassoon.png"),
// //                 new Hospital("Lokmanya Hospital", "Pune", Arrays.asList("Ayushman Bharat"), "/assets/images/lokmanya.png")
// //         );
// //     }
// // }

// package home.Home;

// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.Scene;
// import javafx.scene.control.*;
// import javafx.scene.image.ImageView;
// import javafx.scene.layout.*;
// import javafx.scene.text.Font;
// import javafx.scene.text.FontPosture;
// import javafx.scene.text.FontWeight;
// import javafx.scene.text.Text;
// import javafx.scene.paint.Color;
// import javafx.scene.image.Image;
// import javafx.scene.Node;

// import java.util.*;

// public class HospitalSchemesView {

//     public static class Scheme {
//         String name;
//         String description;
//         String disease;

//         public Scheme(String name, String description, String disease) {
//             this.name = name;
//             this.description = description;
//             this.disease = disease;
//         }
//     }

//     public static class Hospital {
//         String name;
//         String location;
//         List<Scheme> schemes;

//         public Hospital(String name, String location, List<Scheme> schemes) {
//             this.name = name;
//             this.location = location;
//             this.schemes = schemes;
//         }
//     }

//     public VBox getView() {
//         VBox root = new VBox(20);
//         root.setPadding(new Insets(20));
//         root.setStyle("-fx-background-color: #f9f9f9;");

//         Text heading = new Text("🏥 Government Schemes in Pune Hospitals");
//         heading.setFont(Font.font("Arial", FontWeight.BOLD, 24));
//         heading.setFill(Color.DARKBLUE);

//         VBox hospitalsList = new VBox(15);

//         // Dummy Schemes
//         List<Scheme> heartSchemes = Arrays.asList(
//                 new Scheme("Mahatma Jyotiba Phule Jan Arogya Yojana", "Covers heart surgeries and treatments.", "Heart Disease"),
//                 new Scheme("Ayushman Bharat Yojana", "National health protection covering major heart procedures.", "Heart Disease")
//         );
//         List<Scheme> kidneySchemes = Arrays.asList(
//                 new Scheme("MJPJAY Kidney Scheme", "Free dialysis for kidney patients.", "Kidney Disease"),
//                 new Scheme("State Renal Health Program", "Financial help for transplant.", "Kidney Disease")
//         );

//         List<Hospital> hospitals = Arrays.asList(
//                 new Hospital("Ruby Hall Clinic", "Pune", heartSchemes),
//                 new Hospital("Sancheti Hospital", "Pune", kidneySchemes),
//                 new Hospital("Jehangir Hospital", "Pune", heartSchemes),
//                 new Hospital("Deenanath Mangeshkar Hospital", "Pune", kidneySchemes),
//                 new Hospital("Noble Hospital", "Pune", heartSchemes),
//                 new Hospital("Columbia Asia Hospital", "Pune", kidneySchemes),
//                 new Hospital("Inamdar Multispeciality", "Pune", heartSchemes),
//                 new Hospital("Aditya Birla Memorial Hospital", "Pune", kidneySchemes),
//                 new Hospital("Sahyadri Hospital", "Pune", heartSchemes),
//                 new Hospital("Poona Hospital", "Pune", kidneySchemes)
//         );

//         for (Hospital hospital : hospitals) {
//             VBox card = new VBox(10);
//             card.setPadding(new Insets(15));
//             card.setStyle("-fx-background-color: white; -fx-background-radius: 12; -fx-border-color: #dddddd; -fx-border-radius: 12;");
//             card.setPrefWidth(300);

//             Text hospitalName = new Text(hospital.name);
//             hospitalName.setFont(Font.font("Arial", FontWeight.BOLD, 18));

//             Text location = new Text("📍 " + hospital.location);
//             location.setFont(Font.font("Arial", 14));
//             location.setFill(Color.GRAY);

//             VBox schemeList = new VBox(5);
//             for (Scheme scheme : hospital.schemes) {
//                 VBox schemeBox = new VBox(3);
//                 schemeBox.setStyle("-fx-background-color: #f1f6ff; -fx-background-radius: 6; -fx-padding: 6;");

//                 Text schemeName = new Text("🩺 " + scheme.name);
//                 schemeName.setFont(Font.font("Arial", FontWeight.SEMI_BOLD, 14));

//                 Text schemeDescription = new Text(scheme.description);
//                 schemeDescription.setFont(Font.font("Arial", 12));
//                 schemeDescription.setWrappingWidth(250);

//                 Text schemeDisease = new Text("Disease: " + scheme.disease);
//                 schemeDisease.setFont(Font.font("Arial", FontPosture.ITALIC, 11));
//                 schemeDisease.setFill(Color.DARKSLATEBLUE);

//                 schemeBox.getChildren().addAll(schemeName, schemeDescription, schemeDisease);
//                 schemeList.getChildren().add(schemeBox);
//             }

//             HBox actionButtons = new HBox(10);
//             actionButtons.setAlignment(Pos.CENTER_LEFT);
//             Button viewBtn = new Button("View Details");
//             Button applyBtn = new Button("Apply");
//             Button learnBtn = new Button("Learn More");
//             viewBtn.setStyle("-fx-background-color: #0078D4; -fx-text-fill: white;");
//             applyBtn.setStyle("-fx-background-color: #28a745; -fx-text-fill: white;");
//             learnBtn.setStyle("-fx-background-color: #ffc107; -fx-text-fill: black;");

//             actionButtons.getChildren().addAll(viewBtn, applyBtn, learnBtn);

//             card.getChildren().addAll(hospitalName, location, schemeList, actionButtons);
//             hospitalsList.getChildren().add(card);
//         }

//         ScrollPane scrollPane = new ScrollPane(hospitalsList);
//         scrollPane.setFitToWidth(true);
//         scrollPane.setStyle("-fx-background: transparent;");

//         root.getChildren().addAll(heading, scrollPane);
//         return root;
//     }
// }

package home.Home;

import javafx.animation.TranslateTransition;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.awt.Desktop;
import java.net.URI;
import java.util.*;

public class HospitalSchemesView {

    public static class Scheme {
        String name;
        String description;
        String disease;

        public Scheme(String name, String description, String disease) {
            this.name = name;
            this.description = description;
            this.disease = disease;
        }
    }

    public static class Hospital {
        String name;
        String location;
        List<Scheme> schemes;

        public Hospital(String name, String location, List<Scheme> schemes) {
            this.name = name;
            this.location = location;
            this.schemes = schemes;
        }
    }

    private final Map<String, String> applyLinks = new HashMap<>();
    private final Map<String, String> learnLinks = new HashMap<>();

    public HospitalSchemesView() {
        applyLinks.put("Mahatma Jyotiba Phule Jan Arogya Yojana",
                "https://www.jeevandayee.gov.in/MJPJAY/FrontServlet?requestType=CommonRH&actionVal=RightFrame&page=undefined%3E%3E%3Cb%3EMJPJAY%20Login%3C/b%3E&pageName=MJPJAY_Login&mainMenu=MJPJAY_Login&subMenu=MJPJAY_Login");
        applyLinks.put("Ayushman Bharat Yojana", "https://ump.pmjay.gov.in/signup");
        applyLinks.put("MJPJAY Kidney Scheme",
                "https://www.jeevandayee.gov.in/MJPJAY/FrontServlet?requestType=CommonRH&actionVal=RightFrame&page=undefined%3E%3E%3Cb%3EMJPJAY%20Login%3C/b%3E&pageName=MJPJAY_Login&mainMenu=MJPJAY_Login&subMenu=MJPJAY_Login");
        applyLinks.put("State Renal Health Program",
                "https://nhm.gov.in/index1.php?lang=1&level=3&sublinkid=1155&lid=391");

        learnLinks.put("Mahatma Jyotiba Phule Jan Arogya Yojana", "https://www.myscheme.gov.in/schemes/mjpjay");
        learnLinks.put("Ayushman Bharat Yojana", "https://pmjay.gov.in/about-pmjay");
        learnLinks.put("MJPJAY Kidney Scheme", "https://www.myscheme.gov.in/schemes/mjpjay");
        learnLinks.put("State Renal Health Program", "https://www.nhp.gov.in/disease/renal-health");
    }

    public VBox getView() {
        VBox root = new VBox(10);
        root.setPadding(new Insets(10));
        root.setStyle("-fx-background-color: #f9f9f9;");

        // Disclaimer banner (floating style with scrolling text)
        Label disclaimer = new Label(
                "⚠ Disclaimer: Don’t ignore your health. Explore the schemes. Get help on time. Every life deserves a second chance...!");
        disclaimer.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        disclaimer.setTextFill(Color.RED);
        disclaimer.setPadding(new Insets(5));

        // Put Label in HBox so we can scroll it
        HBox labelBox = new HBox(disclaimer);
        labelBox.setAlignment(Pos.CENTER_LEFT);
        // labelBox.setStyle(
        // "-fx-background-color: #fbeec3ff;" +
        // "-fx-border-color: black;" +
        // "-fx-border-radius: 10;" +
        // "-fx-background-radius: 10;"
        // );

        // Create ScrollPane to clip text
        ScrollPane scrollPane1 = new ScrollPane(labelBox);
        scrollPane1.setPrefSize(800, 35);
        scrollPane1.setMaxSize(800, 35);
        scrollPane1.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane1.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane1.setStyle(
                "-fx-background-color: #fbeec3ff;" +
                        "-fx-border-color: black;" +
                        "-fx-border-radius: 10;" +
                        "-fx-background-radius: 10;");

        // Animate Label movement
        TranslateTransition scroll = new TranslateTransition(Duration.seconds(15), labelBox);
        scroll.setFromX(scrollPane1.getPrefWidth());
        scroll.setToX(-disclaimer.getText().length() * 7); // approx width
        scroll.setCycleCount(TranslateTransition.INDEFINITE);
        scroll.setInterpolator(javafx.animation.Interpolator.LINEAR);
        // scroll.setStyle("-fx-background-color: #f90000ff; -fx-border-color:
        // transparent;");
        scroll.play();

        HBox disclaimerBox = new HBox(scrollPane1);
        disclaimerBox.setAlignment(Pos.CENTER);
        // disclaimerBox.setStyle("-fx-background-color: #f90000ff; -fx-border-color:
        // transparent;");
        // disclaimerBox.setPadding(new Insets(5));

        Text heading = new Text("🏥 Government Schemes in Pune Hospitals");
        heading.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        heading.setFill(Color.DARKBLUE);

        VBox hospitalsList = new VBox(15);

        List<Scheme> heartSchemes = Arrays.asList(
                new Scheme("Mahatma Jyotiba Phule Jan Arogya Yojana", "Covers heart surgeries and treatments.",
                        "Heart Disease"),
                new Scheme("Ayushman Bharat Yojana", "National health protection covering major heart procedures.",
                        "Heart Disease"));
        List<Scheme> kidneySchemes = Arrays.asList(
                new Scheme("MJPJAY Kidney Scheme", "Free dialysis for kidney patients.", "Kidney Disease"),
                new Scheme("State Renal Health Program", "Financial help for transplant.", "Kidney Disease"));

        List<Hospital> hospitals = Arrays.asList(
                new Hospital("Ruby Hall Clinic", "40, Sassoon Rd, Sangamvadi, Pune, Maharashtra 411001", heartSchemes),
                new Hospital("Sancheti Hospital", "16, Shivaji Nagar, University Road, Pune, Maharashtra 411005",
                        kidneySchemes),
                new Hospital("Jehangir Hospital", "32, Sassoon Rd, opposite Railway Station, Pune, Maharashtra 411001",
                        heartSchemes),
                new Hospital("Deenanath Mangeshkar Hospital", "Erandwane, Karve Road, Pune, Maharashtra 411004",
                        kidneySchemes),
                new Hospital("Noble Hospital", "153, Magarpatta City Road, Hadapsar, Pune, Maharashtra 411013",
                        heartSchemes),
                new Hospital("Columbia Asia Hospital", "22, 2A, Kharadi Bypass, Mundhwa, Pune, Maharashtra 411014",
                        kidneySchemes),
                new Hospital("Inamdar Multispeciality Hospital", "Sasane Nagar, Fatima Nagar, Pune, Maharashtra 411040",
                        heartSchemes),
                new Hospital("Aditya Birla Memorial Hospital", "Aditya Birla Marg, Chinchwad, Pune, Maharashtra 411033",
                        kidneySchemes),
                new Hospital("Sahyadri Hospital", "Plot No. 30-C, Karve Rd, Erandwane, Pune, Maharashtra 411004",
                        heartSchemes),
                new Hospital("Poona Hospital and Research Centre", "27, Sadashiv Peth, Pune, Maharashtra 411030",
                        kidneySchemes));

        for (Hospital hospital : hospitals) {
            VBox card = new VBox(10);
            card.setPadding(new Insets(15));
            card.setStyle(
                    "-fx-background-color: white; -fx-background-radius: 12; -fx-border-color: #dddddd; -fx-border-radius: 12;");
            card.setPrefWidth(300);

            Text hospitalName = new Text(hospital.name);
            hospitalName.setFont(Font.font("Arial", FontWeight.BOLD, 18));

            Text location = new Text("📍 " + hospital.location);
            location.setFont(Font.font("Arial", 14));
            location.setFill(Color.GRAY);

            VBox schemeList = new VBox(8);

            for (Scheme scheme : hospital.schemes) {
                HBox schemeBox = new HBox(10);
                schemeBox.setStyle("-fx-background-color: #f1f6ff; -fx-background-radius: 6; -fx-padding: 10;");
                schemeBox.setAlignment(Pos.CENTER_LEFT);

                VBox textBox = new VBox(3);
                Text schemeName = new Text("🩺 " + scheme.name);
                schemeName.setFont(Font.font("Arial", FontWeight.SEMI_BOLD, 14));

                Text schemeDescription = new Text(scheme.description);
                schemeDescription.setFont(Font.font("Arial", 12));
                schemeDescription.setWrappingWidth(180);

                Text schemeDisease = new Text("Disease: " + scheme.disease);
                schemeDisease.setFont(Font.font("Arial", FontPosture.ITALIC, 11));
                schemeDisease.setFill(Color.DARKSLATEBLUE);

                textBox.getChildren().addAll(schemeName, schemeDescription, schemeDisease);

                Region spacer = new Region();
                HBox.setHgrow(spacer, Priority.ALWAYS);

                HBox buttonBox = new HBox(5);
                buttonBox.setAlignment(Pos.CENTER_RIGHT);

                Button viewBtn = new Button("View details");
                viewBtn.setStyle("-fx-background-color: #0078D4; -fx-text-fill: white;");

                Button applyBtn = new Button("Apply");
                applyBtn.setStyle("-fx-background-color: #28a745; -fx-text-fill: white;");
                applyBtn.setOnAction(
                        e -> openWebpage(applyLinks.getOrDefault(scheme.name, "https://www.india.gov.in/")));

                Button learnBtn = new Button("Learn More");
                learnBtn.setStyle("-fx-background-color: #ffc107; -fx-text-fill: black;");
                viewBtn.setOnAction(
                        e -> openWebpage(learnLinks.getOrDefault(scheme.name, "https://www.india.gov.in/")));

                buttonBox.getChildren().addAll(viewBtn, applyBtn, learnBtn);
                schemeBox.getChildren().addAll(textBox, spacer, buttonBox);
                schemeList.getChildren().add(schemeBox);
            }

            ScrollPane innerScrollPane = new ScrollPane(schemeList);
            innerScrollPane.setPrefHeight(170);
            innerScrollPane.setFitToWidth(true);
            innerScrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
            innerScrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
            innerScrollPane.setStyle("-fx-background-color: transparent; -fx-background-insets: 0; -fx-padding: 0;");

            Platform.runLater(() -> {
                ScrollBar vBar = (ScrollBar) innerScrollPane.lookup(".scroll-bar:vertical");
                if (vBar != null) {
                    vBar.setOpacity(0);
                    vBar.setDisable(true);
                    vBar.setPrefWidth(0);
                }
            });

            card.getChildren().addAll(hospitalName, location, innerScrollPane);
            hospitalsList.getChildren().add(card);
        }

        ScrollPane scrollPane = new ScrollPane(hospitalsList);
        scrollPane.setFitToWidth(true);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setStyle("-fx-background-color: transparent; -fx-border-color: transparent;");

        root.getChildren().addAll(disclaimerBox, heading, scrollPane);
        return root;
    }

    private void showSingleSchemePopup(Scheme scheme) {
        VBox content = new VBox(10);
        content.setPadding(new Insets(20));
        content.setStyle("-fx-background-color: white; -fx-background-radius: 10;");

        Label name = new Label("🩺 " + scheme.name);
        name.setFont(Font.font("Arial", FontWeight.BOLD, 16));

        Label desc = new Label(scheme.description);
        desc.setWrapText(true);
        desc.setFont(Font.font("Arial", 13));

        Label disease = new Label("Applicable for: " + scheme.disease);
        disease.setFont(Font.font("Arial", FontPosture.ITALIC, 12));
        disease.setTextFill(Color.DARKSLATEBLUE);

        content.getChildren().addAll(name, desc, disease);

        Dialog<Void> dialog = new Dialog<>();
        dialog.getDialogPane().setContent(content);
        dialog.getDialogPane().getButtonTypes().add(ButtonType.CLOSE);
        dialog.getDialogPane().setPrefWidth(350);
        dialog.showAndWait();
    }

    private void openWebpage(String url) {
        try {
            Desktop.getDesktop().browse(new URI(url));
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}