import java.util.Scanner;

public class UC3 {

    public static int getPlayerMove() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a slot number (1-9): ");
        int slot = sc.nextInt();
        return slot;
    }

    public static void main(String[] args) {
        int move = getPlayerMove();
        System.out.println("You selected slot: " + move);
    }
}