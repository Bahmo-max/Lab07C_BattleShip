public class Cell {
    public enum State { BLANK, SHIP, HIT, MISS }

    private final int row, col;
    private State state;
    private Ship ship;
    private boolean revealed;

    public Cell(int row, int col) {
        this.row = row;
        this.col = col;
        this.state = State.BLANK;
        this.ship = null;
        this.revealed = false;
    }

    public boolean hasShip() { return ship != null; }

    public void placeShip(Ship ship) {
        this.ship = ship;
        this.state = State.SHIP;
    }

    public Ship getShip() { return ship; }

    public boolean isRevealed() { return revealed; }

    public void reveal() { revealed = true; }

    public void markHit() { state = State.HIT; }

    public void markMiss() { state = State.MISS; }

    public State getState() { return state; }
}

