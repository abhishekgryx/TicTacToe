import java.util.Random;

public class TTTCase02 {
    public static void main(String[] args) {
        String p1 = "Player 1";
        String p2 = "Player 2";
        int toss = new Random().nextInt(2);
        String current;
        char p1Symbol;
        char p2Symbol;
        if (toss == 0) {
            current = p1;
            p1Symbol = 'X';
            p2Symbol = 'O';
        } else {
            current = p2;
            p1Symbol = 'O';
            p2Symbol = 'X';
        }
        System.out.println(p1 + " -> " + p1Symbol);
        System.out.println(p2 + " -> " + p2Symbol);
        System.out.println("First turn: " + current);
    }
}
