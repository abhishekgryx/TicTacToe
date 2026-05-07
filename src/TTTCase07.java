import java.util.Random;

public class TTTCase07 {
    static int[] slotToIndex(int slot) {
        int a = slot - 1;
        return new int[] {a / 3, a % 3};
    }

    static boolean valid(char[][] b, int r, int c, char e) {
        return r >= 0 && r < 3 && c >= 0 && c < 3 && b[r][c] == e;
    }

    static int playRandom(char[][] b, char sym, char e) {
        Random random = new Random();
        while (true) {
            int slot = random.nextInt(9) + 1;
            int[] rc = slotToIndex(slot);
            if (valid(b, rc[0], rc[1], e)) {
                b[rc[0]][rc[1]] = sym;
                return slot;
            }
        }
    }

    public static void main(String[] args) {
        char e = '-';
        char[][] board = {{'X', e, 'O'}, {e, 'X', e}, {e, e, e}};
        System.out.println("AI slot: " + playRandom(board, 'O', e));
    }
}
