public class Lab07C_BattleShip {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            BattleshipGame game = new BattleshipGame();
            BattleshipGUI gui = new BattleshipGUI(game);
            game.setGUI(gui);
            gui.show();
        });
    }
}

