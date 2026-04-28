public class UC1 {
    static char[][] board = new char[3][3];

    public static void main(String[] args) {
        initializeboard();
        printboard();
    }

    static void initializeboard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '-';
            }
        }
    } 

    static void printboard() {
        System.out.println("_________________");
        for (int row = 0; row < 3; row++) {
            System.out.print("| ");
            for (int col = 0; col < 3; col++) {
                System.out.print(board[row][col] + " | ");
            }
            System.out.println();
            System.out.println("_________________");
        }
    }
}