// package home.Doctors_Login_Side;

// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.Parent;
// import javafx.scene.chart.*;
// import javafx.scene.control.*;
// import javafx.scene.layout.*;
// import javafx.scene.text.Font;
// import javafx.scene.text.FontWeight;

// public class HealthStatsDashboard {

//     private XYChart.Series<String, Number> pulseSeries;
//     private XYChart.Series<String, Number> heightSeries;
//     private XYChart.Series<String, Number> weightSeries;

//     public Parent getView() {
//         BorderPane root = new BorderPane();
//         root.setStyle("-fx-background-color: #F3F8FE;");

//         // ==== CENTER CHART PANEL ====
//         VBox centerContent = new VBox(25);
//         centerContent.setPadding(new Insets(30));

//         Label heading = new Label("Health Statistics");
//         heading.setFont(Font.font("Segoe UI", FontWeight.BOLD, 22));

//         LineChart<String, Number> lineChart = getLineChart();
//         BarChart<String, Number> barChart = getBarChart();

//         HBox charts = new HBox(20, lineChart, barChart);
//         centerContent.getChildren().addAll(heading, charts);

//         // ==== LINE CHART UPDATE CONTROLS ====
//         HBox lineUpdateBox = new HBox(10);
//         lineUpdateBox.setAlignment(Pos.CENTER_LEFT);
//         Label monthLabel = new Label("Month:");
//         ComboBox<String> monthInput = new ComboBox<>();
//         monthInput.getItems().addAll("Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul");
//         monthInput.setValue("Jan");

//         Label valueLabel = new Label("Pulse:");
//         TextField valueInput = new TextField();
//         valueInput.setPromptText("e.g., 80");

//         Button updatePulse = new Button("Update Pulse");

//         lineUpdateBox.getChildren().addAll(monthLabel, monthInput, valueLabel, valueInput, updatePulse);

//         updatePulse.setOnAction(e -> {
//             String month = monthInput.getValue();
//             try {
//                 int newValue = Integer.parseInt(valueInput.getText());
//                 for (XYChart.Data<String, Number> data : pulseSeries.getData()) {
//                     if (data.getXValue().equals(month)) {
//                         data.setYValue(newValue);
//                         break;
//                     }
//                 }
//             } catch (NumberFormatException ex) {
//                 System.out.println("Invalid pulse input.");
//             }
//         });

//         // ==== BAR CHART UPDATE CONTROLS ====
//         HBox barUpdateBox = new HBox(10);
//         barUpdateBox.setAlignment(Pos.CENTER_LEFT);
//         Label dayLabel = new Label("Day:");
//         ComboBox<String> dayInput = new ComboBox<>();
//         dayInput.getItems().addAll("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun");
//         dayInput.setValue("Mon");

//         Label heightLabel = new Label("Height (cm):");
//         TextField heightInput = new TextField();
//         heightInput.setPromptText("e.g., 170");

//         Label weightLabel = new Label("Weight (kg):");
//         TextField weightInput = new TextField();
//         weightInput.setPromptText("e.g., 65");

//         Button updateBar = new Button("Update Stats");

//         barUpdateBox.getChildren().addAll(dayLabel, dayInput, heightLabel, heightInput, weightLabel, weightInput,
//                 updateBar);

//         updateBar.setOnAction(e -> {
//             String day = dayInput.getValue();
//             try {
//                 int heightVal = Integer.parseInt(heightInput.getText());
//                 int weightVal = Integer.parseInt(weightInput.getText());

//                 for (XYChart.Data<String, Number> data : heightSeries.getData()) {
//                     if (data.getXValue().equals(day)) {
//                         data.setYValue(heightVal);
//                         break;
//                     }
//                 }
//                 for (XYChart.Data<String, Number> data : weightSeries.getData()) {
//                     if (data.getXValue().equals(day)) {
//                         data.setYValue(weightVal);
//                         break;
//                     }
//                 }
//             } catch (NumberFormatException ex) {
//                 System.out.println("Invalid bar chart input.");
//             }
//         });

//         centerContent.getChildren().addAll(lineUpdateBox, barUpdateBox);
//         root.setCenter(centerContent);

//         return root;
//     }

//     private LineChart<String, Number> getLineChart() {
//         CategoryAxis xAxis = new CategoryAxis();
//         xAxis.setLabel("Month");

//         NumberAxis yAxis = new NumberAxis();
//         yAxis.setLabel("Pulse");

//         LineChart<String, Number> chart = new LineChart<>(xAxis, yAxis);
//         chart.setPrefWidth(500);
//         chart.setTitle("Pulse Rate Over Months");

//         pulseSeries = new XYChart.Series<>();
//         pulseSeries.setName("Pulse");
//         pulseSeries.getData().add(new XYChart.Data<>("Jan", 78));
//         pulseSeries.getData().add(new XYChart.Data<>("Feb", 81));
//         pulseSeries.getData().add(new XYChart.Data<>("Mar", 74));
//         pulseSeries.getData().add(new XYChart.Data<>("Apr", 85));
//         pulseSeries.getData().add(new XYChart.Data<>("May", 79));
//         pulseSeries.getData().add(new XYChart.Data<>("Jun", 68));
//         pulseSeries.getData().add(new XYChart.Data<>("Jul", 72));

//         chart.getData().add(pulseSeries);
//         return chart;
//     }

//     private BarChart<String, Number> getBarChart() {
//         CategoryAxis xAxis = new CategoryAxis();
//         xAxis.setLabel("Week");

//         NumberAxis yAxis = new NumberAxis();
//         yAxis.setLabel("Measurement");

//         BarChart<String, Number> chart = new BarChart<>(xAxis, yAxis);
//         chart.setPrefWidth(500);
//         chart.setTitle("Height vs Weight Comparison");

//         heightSeries = new XYChart.Series<>();
//         heightSeries.setName("Height (cm)");
//         weightSeries = new XYChart.Series<>();
//         weightSeries.setName("Weight (kg)");

//         String[] days = { "Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun" };
//         int[] heightData = { 170, 172, 168, 171, 169, 173, 170 };
//         int[] weightData = { 65, 66, 64, 67, 65, 68, 66 };

//         for (int i = 0; i < days.length; i++) {
//             heightSeries.getData().add(new XYChart.Data<>(days[i], heightData[i]));
//             weightSeries.getData().add(new XYChart.Data<>(days[i], weightData[i]));
//         }

//         chart.getData().addAll(heightSeries, weightSeries);
//         return chart;
//     }
// }

package home.Doctors_Login_Side;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.chart.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class HealthStatsDashboard {

    private XYChart.Series<String, Number> pulseSeries;
    private XYChart.Series<String, Number> heightSeries;
    private XYChart.Series<String, Number> weightSeries;

    public Parent getView() {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #F3F8FE;");

        // ==== CENTER CHART PANEL ====
        VBox centerContent = new VBox(25);
        centerContent.setPadding(new Insets(30));

        Label heading = new Label("Health Statistics");
        heading.setFont(Font.font("Segoe UI", FontWeight.BOLD, 22));

        LineChart<String, Number> lineChart = getLineChart();
        BarChart<String, Number> barChart = getBarChart();

        HBox charts = new HBox(20, lineChart, barChart);
        centerContent.getChildren().addAll(heading, charts);

        // ==== LINE CHART UPDATE CONTROLS ====
        HBox lineUpdateBox = new HBox(10);
        lineUpdateBox.setAlignment(Pos.CENTER_LEFT);
        Label monthLabel = new Label("Month:");
        ComboBox<String> monthInput = new ComboBox<>();
        monthInput.getItems().addAll("Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul");
        monthInput.setValue("Jan");

        Label valueLabel = new Label("Pulse:");
        TextField valueInput = new TextField();
        valueInput.setPromptText("e.g., 80");

        Button updatePulse = new Button("Update Pulse");

        lineUpdateBox.getChildren().addAll(monthLabel, monthInput, valueLabel, valueInput, updatePulse);

        updatePulse.setOnAction(e -> {
            String month = monthInput.getValue();
            try {
                int newValue = Integer.parseInt(valueInput.getText());
                for (XYChart.Data<String, Number> data : pulseSeries.getData()) {
                    if (data.getXValue().equals(month)) {
                        data.setYValue(newValue);
                        break;
                    }
                }
            } catch (NumberFormatException ex) {
                System.out.println("Invalid pulse input.");
            }
        });

        // ==== BAR CHART UPDATE CONTROLS ====
        HBox barUpdateBox = new HBox(10);
        barUpdateBox.setAlignment(Pos.CENTER_LEFT);
        Label monthLabel2 = new Label("Month:");
        ComboBox<String> monthInput2 = new ComboBox<>();
        monthInput2.getItems().addAll("Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul");
        monthInput2.setValue("Jan");

        Label heightLabel = new Label("Height (cm):");
        TextField heightInput = new TextField();
        heightInput.setPromptText("e.g., 170");

        Label weightLabel = new Label("Weight (kg):");
        TextField weightInput = new TextField();
        weightInput.setPromptText("e.g., 65");

        Button updateBar = new Button("Update Stats");

        barUpdateBox.getChildren().addAll(monthLabel2, monthInput2, heightLabel, heightInput, weightLabel, weightInput,
                updateBar);

        updateBar.setOnAction(e -> {
            String month = monthInput2.getValue();
            try {
                int heightVal = Integer.parseInt(heightInput.getText());
                int weightVal = Integer.parseInt(weightInput.getText());

                for (XYChart.Data<String, Number> data : heightSeries.getData()) {
                    if (data.getXValue().equals(month)) {
                        data.setYValue(heightVal);
                        break;
                    }
                }
                for (XYChart.Data<String, Number> data : weightSeries.getData()) {
                    if (data.getXValue().equals(month)) {
                        data.setYValue(weightVal);
                        break;
                    }
                }
            } catch (NumberFormatException ex) {
                System.out.println("Invalid bar chart input.");
            }
        });

        centerContent.getChildren().addAll(lineUpdateBox, barUpdateBox);
        root.setCenter(centerContent);

        return root;
    }

    private LineChart<String, Number> getLineChart() {
        CategoryAxis xAxis = new CategoryAxis();
        xAxis.setLabel("Month");

        NumberAxis yAxis = new NumberAxis();
        yAxis.setLabel("Pulse");

        LineChart<String, Number> chart = new LineChart<>(xAxis, yAxis);
        chart.setPrefWidth(500);
        chart.setTitle("Pulse Rate Over Months");

        pulseSeries = new XYChart.Series<>();
        pulseSeries.setName("Pulse");
        pulseSeries.getData().add(new XYChart.Data<>("Jan", 78));
        pulseSeries.getData().add(new XYChart.Data<>("Feb", 81));
        pulseSeries.getData().add(new XYChart.Data<>("Mar", 74));
        pulseSeries.getData().add(new XYChart.Data<>("Apr", 85));
        pulseSeries.getData().add(new XYChart.Data<>("May", 79));
        pulseSeries.getData().add(new XYChart.Data<>("Jun", 68));
        pulseSeries.getData().add(new XYChart.Data<>("Jul", 72));

        chart.getData().add(pulseSeries);
        return chart;
    }

    private BarChart<String, Number> getBarChart() {
        CategoryAxis xAxis = new CategoryAxis();
        xAxis.setLabel("Month");

        NumberAxis yAxis = new NumberAxis();
        yAxis.setLabel("Measurement");

        BarChart<String, Number> chart = new BarChart<>(xAxis, yAxis);
        chart.setPrefWidth(500);
        chart.setTitle("Height vs Weight Over Months");

        heightSeries = new XYChart.Series<>();
        heightSeries.setName("Height (cm)");
        weightSeries = new XYChart.Series<>();
        weightSeries.setName("Weight (kg)");

        String[] months = { "Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul" };
        int[] heightData = { 170, 172, 168, 171, 169, 173, 170 };
        int[] weightData = { 65, 66, 64, 67, 65, 68, 66 };

        for (int i = 0; i < months.length; i++) {
            heightSeries.getData().add(new XYChart.Data<>(months[i], heightData[i]));
            weightSeries.getData().add(new XYChart.Data<>(months[i], weightData[i]));
        }

        chart.getData().addAll(heightSeries, weightSeries);
        chart.setPrefHeight(900);
        return chart;
    }
}
