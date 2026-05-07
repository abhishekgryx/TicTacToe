public class TTTCase09 {
    static boolean hasWin(char[][] b, char s) {
        for (int i = 0; i < 3; i++) {
            if (b[i][0] == s && b[i][1] == s && b[i][2] == s) return true;
            if (b[0][i] == s && b[1][i] == s && b[2][i] == s) return true;
        }
        if (b[0][0] == s && b[1][1] == s && b[2][2] == s) return true;
        if (b[0][2] == s && b[1][1] == s && b[2][0] == s) return true;
        return false;
    }

    public static void main(String[] args) {
        char[][] board = {{'X', 'O', 'X'}, {'O', 'X', 'O'}, {'O', '-', 'X'}};
        System.out.println(hasWin(board, 'X'));
    }
}
