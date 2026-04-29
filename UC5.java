public class UC5 {

    private char[][] board = {
        {' ', ' ', ' '},
        {' ', ' ', ' '},
        {' ', ' ', ' '}
    };

    public boolean makeMove(int row, int col, char playerSymbol) {
        if (!isWithinBounds(row, col)) {
            return false;
        }

        if (!isCellEmpty(row, col)) {
            return false;
        }

        board[row][col] = playerSymbol;
        return true;
    }

    private boolean isWithinBounds(int row, int col) {
        return row >= 0 && row < 3 && col >= 0 && col < 3;
    }

    private boolean isCellEmpty(int row, int col) {
        return board[row][col] == ' ';
    }
}