package metro.alg;

import metro.model.Edge;

import java.util.List;
import java.util.ArrayList;
import java.util.PriorityQueue;
import java.util.Arrays;
import java.util.Comparator;

/**
 * RouteCalculator: Dijkstra algorithm with multiple optimization criteria.
 */
public class RouteCalculator {

    public enum OptimizationMode {
        TIME, DISTANCE // Future: LEAST_TRANSFERS
    }

    /**
     * Dijkstra algorithm
     * @param start starting station id
     * @param graph adjacency list
     * @param distances output array of min distances or times
     * @param previous output array to reconstruct path
     * @param mode optimization mode: TIME or DISTANCE
     */
    public static void dijkstra(int start, List<List<Edge>> graph, int[] distances, int[] previous, OptimizationMode mode) {
        int n = graph.size();
        Arrays.fill(distances, Integer.MAX_VALUE);
        Arrays.fill(previous, -1);
        distances[start] = 0;

        PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.comparingInt(i -> distances[i]));
        pq.add(start);

        boolean[] visited = new boolean[n];
        while (!pq.isEmpty()) {
            int u = pq.poll();
            if (visited[u]) continue;
            visited[u] = true;

            for (Edge e : graph.get(u)) {
                int v = e.getDestination();
                if (visited[v]) continue;

                int weight = mode == OptimizationMode.TIME ? e.getTravelTime() : (int)(e.getDistance() * 10); // scale distance
                int alt = distances[u] + weight;

                if (alt < distances[v]) {
                    distances[v] = alt;
                    previous[v] = u;
                    pq.add(v);
                }
            }
        }
    }

    /**
     * Build path from previous array
     */
    public static List<Integer> buildPath(int target, int[] previous) {
        List<Integer> path = new ArrayList<>();
        for (int at = target; at != -1; at = previous[at]) path.add(0, at);
        return path;
    }

    /**
     * Calculate total distance (km) along path
     */
    public static double calculatePathDistance(List<Integer> path, List<List<Edge>> graph) {
        double total = 0.0;
        for (int i = 0; i + 1 < path.size(); i++) {
            int a = path.get(i);
            int b = path.get(i + 1);
            boolean found = false;
            for (Edge e : graph.get(a)) {
                if (e.getDestination() == b) {
                    total += e.getDistance();
                    found = true;
                    break;
                }
            }
            if (!found) throw new IllegalArgumentException("Edge not found between " + a + " and " + b);
        }
        return total;
    }

    /**
     * Calculate fare based on distance and peak/holiday
     * @param distance in km
     * @param isHoliday true if holiday, false otherwise
     */
    public static int calculateFare(double distance, boolean isHoliday) {
        int fare;
        if (distance <= 2.0) fare = 10;
        else if (distance <= 5.0) fare = 20;
        else if (distance <= 12.0) fare = 30;
        else fare = 40;

        if (isHoliday) fare = Math.max(5, fare - 5); // discount on holidays
        return fare;
    }

    /**
     * Convenience overload: default mode TIME
     */
    public static void dijkstra(int start, List<List<Edge>> graph, int[] distances, int[] previous) {
        dijkstra(start, graph, distances, previous, OptimizationMode.TIME);
    }
}
