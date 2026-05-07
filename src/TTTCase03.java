import java.util.Scanner;

public class TTTCase03 {
    static int readSlot(Scanner input) {
        System.out.print("Enter slot (1-9): ");
        return input.nextInt();
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int slot = readSlot(input);
        System.out.println("Slot selected: " + slot);
        input.close();
    }
}
