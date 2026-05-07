import java.util.Scanner;

public class TTTCase08 {
    static boolean won(char[][] b, char s) {
        for (int i = 0; i < 3; i++) {
            if (b[i][0] == s && b[i][1] == s && b[i][2] == s) return true;
            if (b[0][i] == s && b[1][i] == s && b[2][i] == s) return true;
        }
        return (b[0][0] == s && b[1][1] == s && b[2][2] == s) || (b[0][2] == s && b[1][1] == s && b[2][0] == s);
    }

    static boolean draw(char[][] b, char e) {
        for (int r = 0; r < 3; r++) for (int c = 0; c < 3; c++) if (b[r][c] == e) return false;
        return true;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        char e = '-';
        char[][] b = {{e, e, e}, {e, e, e}, {e, e, e}};
        char turn = 'X';
        boolean over = false;
        while (!over) {
            int r = input.nextInt();
            int c = input.nextInt();
            if (r < 0 || r > 2 || c < 0 || c > 2 || b[r][c] != e) continue;
            b[r][c] = turn;
            if (won(b, turn) || draw(b, e)) over = true; else turn = turn == 'X' ? 'O' : 'X';
        }
        input.close();
    }
}
