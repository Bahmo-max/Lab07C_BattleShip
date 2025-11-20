import javax.swing.*;
import java.awt.*;

public class BoardButton extends JButton {
    private final int row, col;

    public BoardButton(int row, int col) {
        super("~");
        this.row = row;
        this.col = col;
        setPreferredSize(new Dimension(40, 40));
        setFont(new Font("Monospaced", Font.BOLD, 16));
        setBackground(new Color(173, 216, 230));
    }

    public int getRow() { return row; }
    public int getCol() { return col; }
}

