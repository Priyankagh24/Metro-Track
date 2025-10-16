package metro.model;

/**
 * Represents an edge between two metro stations.
 * Includes travel time, distance, and the line it belongs to.
 */
public class Edge {
    private final int destination;
    private final int travelTime;
    private final double distance;
    private final String line; // Metro line name

    public Edge(int destination, int travelTime, double distance, String line) {
        this.destination = destination;
        this.travelTime = travelTime;
        this.distance = distance;
        this.line = line;
    }

    public int getDestination() { return destination; }
    public int getTravelTime() { return travelTime; }
    public double getDistance() { return distance; }
    public String getLine() { return line; }
}
