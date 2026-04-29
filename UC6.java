public class UC6 {

    private char[][] board = {
        {' ', ' ', ' '},
        {' ', ' ', ' '},
        {' ', ' ', ' '}
    };

    public void updateBoard(int row, int col, char symbol) {
        board[row][col] = symbol;
    }

    public char[][] getBoard() {
        return board;
    }
}