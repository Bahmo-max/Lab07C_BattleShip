public class BattleshipGame {
    private GameBoard board;
    private BattleshipGUI gui;
    private int missCounter;
    private int strikeCounter;
    private int totalMissCounter;
    private int totalHitCounter;
    private boolean gameOver;

    public BattleshipGame() {
        resetGame();
    }

    public void setGUI(BattleshipGUI gui) {
        this.gui = gui;
    }

    public void resetGame() {
        board = new GameBoard(10, 10);
        ShipPlacer.placeShipsRandomly(board, new int[]{5, 4, 3, 3, 2});
        missCounter = 0;
        strikeCounter = 0;
        totalMissCounter = 0;
        totalHitCounter = 0;
        gameOver = false;
        if (gui != null) gui.updateCounters(missCounter, strikeCounter, totalMissCounter, totalHitCounter);
    }

    public GameBoard getBoard() {
        return board;
    }

    public void handleShot(int row, int col, BoardButton button) {
        if (gameOver) return;

        Cell cell = board.getCell(row, col);
        if (cell.isRevealed()) return;

        cell.reveal();

        if (cell.hasShip()) {
            cell.markHit();
            totalHitCounter++;
            missCounter = 0;
            gui.updateCellButton(row, col, cell);
            gui.updateCounters(missCounter, strikeCounter, totalMissCounter, totalHitCounter);

            Ship ship = cell.getShip();
            ship.registerHitAt(row, col);

            if (ship.isSunk()) {
                javax.swing.JOptionPane.showMessageDialog(gui.getFrame(),
                        "You sank a ship of size " + ship.getSize() + "!",
                        "Ship Sunk", javax.swing.JOptionPane.INFORMATION_MESSAGE);
            }

            if (board.allShipsSunk()) {
                gameOver = true;
                int choice = javax.swing.JOptionPane.showConfirmDialog(gui.getFrame(),
                        "You win! Play again?",
                        "Victory", javax.swing.JOptionPane.YES_NO_OPTION);
                if (choice == javax.swing.JOptionPane.YES_OPTION) {
                    restart();
                }
            }

        } else {
            cell.markMiss();
            missCounter++;
            totalMissCounter++;
            gui.updateCellButton(row, col, cell);

            if (missCounter >= 5) {
                missCounter = 0;
                strikeCounter++;
                javax.swing.JOptionPane.showMessageDialog(gui.getFrame(),
                        "Five misses in a row! Strike " + strikeCounter + " awarded.",
                        "Strike", javax.swing.JOptionPane.WARNING_MESSAGE);
            }

            gui.updateCounters(missCounter, strikeCounter, totalMissCounter, totalHitCounter);

            if (strikeCounter >= 3) {
                gameOver = true;
                int choice = javax.swing.JOptionPane.showConfirmDialog(gui.getFrame(),
                        "You lost! Play again?",
                        "Game Over", javax.swing.JOptionPane.YES_NO_OPTION);
                if (choice == javax.swing.JOptionPane.YES_OPTION) {
                    restart();
                }
            }
        }

        button.setEnabled(false);
    }

    public void restart() {
        resetGame();
        gui.resetBoard();
    }

    public void quitRequested() {
        int choice = javax.swing.JOptionPane.showConfirmDialog(gui.getFrame(),
                "Quit the game?",
                "Quit", javax.swing.JOptionPane.YES_NO_OPTION);
        if (choice == javax.swing.JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }
}

