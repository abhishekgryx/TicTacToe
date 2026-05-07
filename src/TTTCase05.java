public class TTTCase05 {
    static boolean isValidMove(char[][] board, int row, int col, char empty) {
        if (row < 0 || row > 2 || col < 0 || col > 2) {
            return false;
        }
        return board[row][col] == empty;
    }

    public static void main(String[] args) {
        char e = '-';
        char[][] board = {{'X', e, 'O'}, {e, 'X', e}, {'O', e, e}};
        System.out.println(isValidMove(board, 1, 0, e));
    }
}
