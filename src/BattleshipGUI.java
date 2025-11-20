import javax.swing.*;
import java.awt.*;

public class BattleshipGUI {

    private final BattleshipGame game;
    private JFrame frame;
    private JPanel boardPanel;
    private JLabel missLabel, strikeLabel, totalMissLabel, totalHitLabel;
    private BoardButton[][] buttons;

    public BattleshipGUI(BattleshipGame game) {
        this.game = game;
        createUI();
    }

    public JFrame getFrame() { return frame; }

    public void show() {
        frame.setVisible(true);
    }

    private void createUI() {
        frame = new JFrame("Lab07C_BattleShip");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        JLabel title = new JLabel("Battleship", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 24));
        frame.add(title, BorderLayout.NORTH);

        boardPanel = new JPanel();
        boardPanel.setLayout(new GridLayout(10, 10));
        frame.add(boardPanel, BorderLayout.CENTER);

        JPanel side = new JPanel();
        side.setLayout(new BoxLayout(side, BoxLayout.Y_AXIS));

        missLabel = new JLabel("MISS: 0");
        strikeLabel = new JLabel("STRIKE: 0");
        totalMissLabel = new JLabel("TOTAL MISS: 0");
        totalHitLabel = new JLabel("TOTAL HIT: 0");

        side.add(missLabel);
        side.add(strikeLabel);
        side.add(totalMissLabel);
        side.add(totalHitLabel);

        JButton playAgain = new JButton("Play Again");
        playAgain.addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(frame,
                    "Start new game?", "Play Again",
                    JOptionPane.YES_NO_OPTION);
            if (choice == JOptionPane.YES_OPTION)
                game.restart();
        });

        JButton quit = new JButton("Quit");
        quit.addActionListener(e -> game.quitRequested());

        side.add(playAgain);
        side.add(quit);

        frame.add(side, BorderLayout.EAST);

        buildBoardButtons();
        frame.pack();
        frame.setLocationRelativeTo(null);
    }

    private void buildBoardButtons() {
        boardPanel.removeAll();
        buttons = new BoardButton[10][10];

        for (int r = 0; r < 10; r++) {
            for (int c = 0; c < 10; c++) {
                BoardButton b = new BoardButton(r, c);
                buttons[r][c] = b;
                final int rr = r, cc = c;

                b.addActionListener(e -> game.handleShot(rr, cc, b));

                boardPanel.add(b);
            }
        }
    }

    public void resetBoard() {
        buildBoardButtons();
        boardPanel.revalidate();
        boardPanel.repaint();
    }

    public void updateCounters(int miss, int strike, int totalMiss, int totalHit) {
        missLabel.setText("MISS: " + miss);
        strikeLabel.setText("STRIKE: " + strike);
        totalMissLabel.setText("TOTAL MISS: " + totalMiss);
        totalHitLabel.setText("TOTAL HIT: " + totalHit);
    }

    public void updateCellButton(int row, int col, Cell cell) {
        BoardButton b = buttons[row][col];

        switch (cell.getState()) {
            case HIT:
                b.setText("X");
                b.setBackground(Color.RED);
                break;
            case MISS:
                b.setText("M");
                b.setBackground(Color.YELLOW);
                break;
        }
    }
}
