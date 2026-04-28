import java.util.Random;
import java.util.HashMap;

public class UC2 {

    public static void main(String[] args) {

        // Players
        String player1 = "Player 1";
        String player2 = "Player 2";

        // Game state variables
        String currentPlayer;
        HashMap<String, Character> symbols = new HashMap<>();

        // Step 1: Toss (Randomly decide who starts)
        Random rand = new Random();
        boolean toss = rand.nextBoolean(); // true or false

        String starter = toss ? player1 : player2;

        // Step 2: Assign symbols based on toss
        if (starter.equals(player1)) {
            symbols.put(player1, 'X');
            symbols.put(player2, 'O');
            currentPlayer = player1;
        } else {
            symbols.put(player1, 'O');
            symbols.put(player2, 'X');
            currentPlayer = player2;
        }

        // Step 3: Display results
        System.out.println("🎲 Toss Result: " + starter + " will start first!");
        System.out.println("🔤 Symbol Assignment:");
        System.out.println(player1 + " → " + symbols.get(player1));
        System.out.println(player2 + " → " + symbols.get(player2));
        System.out.println("👉 Current Player: " + currentPlayer);
    }
}