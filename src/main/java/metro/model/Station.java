package metro.model;

import java.util.List;
import java.util.ArrayList;

public class Station {
    private final int id;
    private final String name;
    private final List<String> lines;
    private final double x;
    private final double y;

    public Station(int id, String name, List<String> lines, double x, double y) {
        this.id = id;
        this.name = name;
        this.lines = new ArrayList<>(lines);
        this.x = x;
        this.y = y;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public List<String> getLines() { return new ArrayList<>(lines); }
    public double getX() { return x; }
    public double getY() { return y; }

    @Override
    public String toString() {
        return id + ": " + name;
    }
}
