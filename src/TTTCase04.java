import java.util.Scanner;

public class TTTCase04 {
    static int[] slotToRowCol(int slot) {
        int adjusted = slot - 1;
        return new int[] { adjusted / 3, adjusted % 3 };
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter slot (1-9): ");
        int slot = input.nextInt();
        int[] rc = slotToRowCol(slot);
        System.out.println("Row=" + rc[0] + ", Col=" + rc[1]);
        input.close();
    }
}
