package metro.data;

import metro.model.Station;
import metro.model.Edge;

import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

/**
 * Delhi Metro: Final 14 key stations, manually positioned for 800x450 canvas.
 * Includes line info for each edge.
 */
public class MetroData {

    public static void initializeMetroNetwork(List<Station> stations, List<List<Edge>> graph) {
        stations.clear();
        graph.clear();

        // Manually assigned x/y coordinates for canvas (800x450)
        stations.add(new Station(0, "New Delhi", Arrays.asList("Yellow","Blue"), 400, 50));
        stations.add(new Station(1, "Rajiv Chowk", Arrays.asList("Yellow","Blue"), 400, 100));
        stations.add(new Station(2, "Chandni Chowk", Arrays.asList("Yellow"), 400, 150));
        stations.add(new Station(3, "Chawri Bazar", Arrays.asList("Yellow"), 400, 200));
        stations.add(new Station(4, "Jama Masjid", Arrays.asList("Violet"), 420, 230));
        stations.add(new Station(5, "Delhi Gate", Arrays.asList("Violet"), 440, 260));
        stations.add(new Station(6, "Central Secretariat", Arrays.asList("Yellow","Violet"), 400, 300));
        stations.add(new Station(7, "Khan Market", Arrays.asList("Violet"), 450, 320));
        stations.add(new Station(8, "Lajpat Nagar", Arrays.asList("Violet"), 500, 360));
        stations.add(new Station(9, "Kailash Colony", Arrays.asList("Violet"), 540, 380));
        stations.add(new Station(10, "Greater Kailash", Arrays.asList("Magenta"), 580, 400));
        stations.add(new Station(11, "Malviya Nagar", Arrays.asList("Yellow"), 350, 360));
        stations.add(new Station(12, "Qutub Minar", Arrays.asList("Yellow"), 300, 400));
        stations.add(new Station(13, "Chhattarpur", Arrays.asList("Yellow"), 250, 420));

        // Initialize adjacency list
        for (int i = 0; i < stations.size(); i++) graph.add(new ArrayList<>());

        // Add edges with line info
        addEdge(graph, 0, 1, 2, 1.0, "Yellow");
        addEdge(graph, 1, 2, 3, 1.5, "Yellow");
        addEdge(graph, 2, 3, 1, 0.8, "Yellow");
        addEdge(graph, 3, 4, 2, 1.0, "Violet");
        addEdge(graph, 4, 5, 2, 1.2, "Violet");
        addEdge(graph, 5, 6, 3, 1.5, "Violet");
        addEdge(graph, 6, 7, 2, 1.0, "Violet");
        addEdge(graph, 7, 8, 4, 2.0, "Violet");
        addEdge(graph, 8, 9, 2, 1.2, "Violet");
        addEdge(graph, 9, 10, 3, 1.5, "Magenta");
        addEdge(graph, 6, 11, 4, 2.0, "Yellow");
        addEdge(graph, 11, 12, 3, 1.5, "Yellow");
        addEdge(graph, 12, 13, 3, 1.5, "Yellow");

        // Optional shortcuts for smoother display
        addEdge(graph, 1, 6, 3, 1.2, "Yellow"); // Rajiv Chowk → Central Secretariat
        addEdge(graph, 8, 11, 3, 1.5, "Yellow"); // Lajpat Nagar → Malviya Nagar
    }

    private static void addEdge(List<List<Edge>> graph, int a, int b, int travelTime, double distance, String line) {
        graph.get(a).add(new Edge(b, travelTime, distance, line));
        graph.get(b).add(new Edge(a, travelTime, distance, line));
    }
}
