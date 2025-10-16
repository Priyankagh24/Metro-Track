package metro.ui;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.geometry.Insets;
import javafx.scene.input.MouseEvent;

import metro.data.MetroData;
import metro.model.Station;
import metro.model.Edge;
import metro.alg.RouteCalculator;

import java.util.List;
import java.util.ArrayList;

/**
 * JavaFX GUI to visualize Delhi Metro stations and compute optimal route.
 */
public class MainApp extends Application {

    private List<Station> stations = new ArrayList<>();
    private List<List<Edge>> graph = new ArrayList<>();

    private Canvas canvas;
    private ComboBox<Station> startBox;
    private ComboBox<Station> targetBox;
    private TextArea outputArea;
    private Label tooltip;

    @Override
    public void start(Stage stage) {
        MetroData.initializeMetroNetwork(stations, graph);

        BorderPane root = new BorderPane();
        root.setPadding(new Insets(10));

        canvas = new Canvas(800, 450);
        drawNetwork(null);

        // Tooltip for station hover
        tooltip = new Label();
        tooltip.setStyle("-fx-background-color: white; -fx-border-color: black; -fx-padding: 4px;");
        tooltip.setVisible(false);
        Pane canvasPane = new Pane(canvas, tooltip);

        // Handle mouse movement for tooltip
        canvas.setOnMouseMoved(this::handleMouseMoved);

        VBox left = new VBox(10);
        left.setPrefWidth(260);
        left.setPadding(new Insets(10));
        left.setStyle("-fx-background-color: #f4f4f4; -fx-border-color: #ddd;");

        startBox = new ComboBox<>();
        targetBox = new ComboBox<>();
        for (Station s : stations) {
            startBox.getItems().add(s);
            targetBox.getItems().add(s);
        }
        startBox.getSelectionModel().select(0); // default start
        targetBox.getSelectionModel().select(stations.size()-1); // default target

        Button computeBtn = new Button("Compute Optimal Route");
        computeBtn.setOnAction(e -> computeRoute());

        outputArea = new TextArea();
        outputArea.setPrefRowCount(10);
        outputArea.setWrapText(true);

        left.getChildren().addAll(
                new Label("Start Station:"), startBox,
                new Label("Target Station:"), targetBox,
                computeBtn,
                new Label("Output:"), outputArea
        );

        root.setLeft(left);
        root.setCenter(canvasPane);

        Scene scene = new Scene(root, 1100, 480);
        stage.setTitle("Delhi Metro Route Optimizer");
        stage.setScene(scene);
        stage.show();
    }

    // Compute the route using Dijkstra's algorithm
    private void computeRoute() {
        Station start = startBox.getSelectionModel().getSelectedItem();
        Station target = targetBox.getSelectionModel().getSelectedItem();
        if (start == null || target == null) return;

        int n = graph.size();
        int[] dist = new int[n];
        int[] prev = new int[n];

        RouteCalculator.dijkstra(start.getId(), graph, dist, prev);
        List<Integer> path = RouteCalculator.buildPath(target.getId(), prev);

        double km = RouteCalculator.calculatePathDistance(path, graph);
        int fare = RouteCalculator.calculateFare(km, false);

        StringBuilder sb = new StringBuilder();
        sb.append("Path: \n");
        for (int idx : path) {
            sb.append("  - ").append(stations.get(idx).getName())
              .append(" (").append(stations.get(idx).getLines()).append(")\n");
        }
        sb.append(String.format("Total distance: %.2f km\n", km));
        sb.append("Estimated fare: INR ").append(fare).append("\n");
        outputArea.setText(sb.toString());

        drawNetwork(path);
    }

    // Draw the entire network, highlight a path if provided
    private void drawNetwork(List<Integer> highlightPath) {
        GraphicsContext g = canvas.getGraphicsContext2D();
        g.setFill(Color.WHITE);
        g.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());

        // Draw all edges
        g.setLineWidth(2);
        g.setStroke(Color.LIGHTGRAY);
        for (int u = 0; u < graph.size(); u++) {
            Station su = stations.get(u);
            for (Edge e : graph.get(u)) {
                int v = e.getDestination();
                if (v <= u) continue; // draw each edge once
                Station sv = stations.get(v);
                g.strokeLine(su.getX(), su.getY(), sv.getX(), sv.getY());
            }
        }

        // Highlight path if given
        if (highlightPath != null && highlightPath.size() >= 2) {
            g.setStroke(Color.ORANGE);
            g.setLineWidth(4);
            for (int i = 0; i + 1 < highlightPath.size(); i++) {
                Station a = stations.get(highlightPath.get(i));
                Station b = stations.get(highlightPath.get(i+1));
                g.strokeLine(a.getX(), a.getY(), b.getX(), b.getY());
            }
        }

        // Draw stations
        for (Station s : stations) {
            g.setFill(s.getLines().size() > 1 ? Color.RED : Color.BLUE); // interchange stations in red
            g.fillOval(s.getX() - 6, s.getY() - 6, 12, 12);
            g.setFill(Color.BLACK);
            g.fillText(s.getName(), s.getX() + 8, s.getY() + 4);
        }
    }

    // Display tooltip on hover
    private void handleMouseMoved(MouseEvent e) {
        double mx = e.getX();
        double my = e.getY();
        boolean found = false;
        for (Station s : stations) {
            double dx = s.getX() - mx;
            double dy = s.getY() - my;
            if (Math.sqrt(dx*dx + dy*dy) <= 6) {
                tooltip.setText(s.getName() + " " + s.getLines());
                tooltip.setLayoutX(mx + 10);
                tooltip.setLayoutY(my + 10);
                tooltip.setVisible(true);
                found = true;
                break;
            }
        }
        if (!found) tooltip.setVisible(false);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
