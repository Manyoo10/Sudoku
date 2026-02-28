import java.awt.*;
import javax.swing.*;

public class Sudoku {
class Cell extends JButton {
    int row;
    int col;

    public Cell(int row, int col) {
        this.row = row;
        this.col = col;
        setFont(new Font("Arial", Font.BOLD, 20));
        setPreferredSize(new Dimension(60, 60));
    }
}

    int boardWidth = 600;
    int boardHeight = 650;

    String[] puzzle = {
        "--7491-5",
        "2---6-3-9",
        "-----7-1-",
        "-586----4-",
        "--3----9-",
        "--63--187",
        "9-4-7---2",
        "67-83----",
        "81--45---"
    };

    String[] solution = {
        "38749165",
        "241568379",
        "569327418",
        "758619234",
        "123784596",
        "496253187",
        "934176852",
        "675832941",
        "812945763"
    };

    JFrame frame = new JFrame("Sudoku");
    JLabel textLabel= new JLabel();
    JPanel textPanel = new JPanel();

    JPanel boardPanel = new JPanel();

    public Sudoku() {
        frame.setVisible(true);
        frame.setSize(boardWidth, boardHeight);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());

        textLabel.setText("Sudoku: 0");
        textLabel.setFont(new Font("Arial", Font.BOLD, 30));
        textLabel.setHorizontalAlignment(JLabel.CENTER);

        textPanel.add(textLabel);
        frame.add(textPanel, BorderLayout.NORTH);

        boardPanel.setLayout(new GridLayout(9, 9));
        boardPanel.setVisible(true);
        setupCells();
        frame.add(boardPanel, BorderLayout.CENTER);
    }
    
final void setupCells() {
    for (int row = 0; row < 9; row++) {
        for (int col = 0; col < 9; col++) {
            Cell cell = new Cell(row, col);
            char value = puzzle[row].charAt(col);

                cell.setText(String.valueOf(value));
                boardPanel.add(cell);          
        }
    }   

}
}
