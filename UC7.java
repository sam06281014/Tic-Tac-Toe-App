import java.util.Random;

public class UC7 {

    private char[][] board = {
        {' ', ' ', ' '},
        {' ', ' ', ' '},
        {' ', ' ', ' '}
    };

    public void makeRandomMove(char symbol) {
        Random random = new Random();
        int row, col;

        do {
            int slot = random.nextInt(9) + 1;
            row = (slot - 1) / 3;
            col = (slot - 1) % 3;
        } while (board[row][col] != ' ');

        board[row][col] = symbol;
    }

    public char[][] getBoard() {
        return board;
    }
}