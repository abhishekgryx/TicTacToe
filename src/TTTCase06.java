public class TTTCase06 {
    static void applyMove(char[][] board, int row, int col, char symbol) {
        board[row][col] = symbol;
    }

    public static void main(String[] args) {
        char e = '-';
        char[][] board = {{e, e, e}, {e, e, e}, {e, e, e}};
        applyMove(board, 1, 1, 'X');
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                System.out.print(board[r][c] + " ");
            }
            System.out.println();
        }
    }
}
