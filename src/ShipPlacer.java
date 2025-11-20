import java.awt.Point;
import java.util.*;

public class ShipPlacer {
    private static final Random rand = new Random();

    public static void placeShipsRandomly(GameBoard board, int[] sizes) {
        int[] sorted = Arrays.stream(sizes).boxed()
                .sorted(Collections.reverseOrder())
                .mapToInt(Integer::intValue).toArray();

        for (int size : sorted) {
            boolean placed = false;

            while (!placed) {
                boolean horizontal = rand.nextBoolean();

                if (horizontal) {
                    int r = rand.nextInt(board.getRows());
                    int c = rand.nextInt(board.getCols());

                    if (board.canPlaceHorizontal(r, c, size)) {
                        List<Point> coords = new ArrayList<>();
                        for (int i = 0; i < size; i++)
                            coords.add(new Point(r, c + i));
                        board.addShip(new Ship(size, coords));
                        placed = true;
                    }

                } else {
                    int r = rand.nextInt(board.getRows());
                    int c = rand.nextInt(board.getCols());

                    if (board.canPlaceVertical(r, c, size)) {
                        List<Point> coords = new ArrayList<>();
                        for (int i = 0; i < size; i++)
                            coords.add(new Point(r + i, c));
                        board.addShip(new Ship(size, coords));
                        placed = true;
                    }
                }
            }
        }
    }
}
