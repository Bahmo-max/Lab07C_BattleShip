import java.awt.Point;
import java.util.ArrayList;
import java.util.List;

public class GameBoard {
    private final int rows;
    private final int cols;
    private final Cell[][] cells;
    private final List<Ship> ships;

    public GameBoard(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        cells = new Cell[rows][cols];
        ships = new ArrayList<>();

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                cells[r][c] = new Cell(r, c);
            }
        }
    }

    public Cell getCell(int r, int c) {
        return cells[r][c];
    }

    public void addShip(Ship ship) {
        ships.add(ship);
        for (Point p : ship.getCoordinates())
            cells[p.x][p.y].placeShip(ship);
    }

    public boolean allShipsSunk() {
        for (Ship s : ships)
            if (!s.isSunk()) return false;
        return true;
    }

    public int getRows() { return rows; }
    public int getCols() { return cols; }

    public boolean canPlaceHorizontal(int r, int startCol, int len) {
        if (startCol + len > cols) return false;
        for (int c = startCol; c < startCol + len; c++)
            if (cells[r][c].hasShip()) return false;
        return true;
    }

    public boolean canPlaceVertical(int startRow, int c, int len) {
        if (startRow + len > rows) return false;
        for (int r = startRow; r < startRow + len; r++)
            if (cells[r][c].hasShip()) return false;
        return true;
    }
}

