import java.awt.Point;
import java.util.ArrayList;
import java.util.List;

public class Ship {
    private final int size;
    private final List<Point> coords;
    private final List<Point> hits;

    public Ship(int size, List<Point> coords) {
        this.size = size;
        this.coords = new ArrayList<>(coords);
        this.hits = new ArrayList<>();
    }

    public int getSize() { return size; }

    public List<Point> getCoordinates() { return coords; }

    public void registerHitAt(int r, int c) {
        hits.add(new Point(r, c));
    }

    public boolean isSunk() {
        return hits.size() >= size;
    }
}
