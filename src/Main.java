import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.print("How many dice do you want to roll!? ");
        int numDice = scanner.nextInt();

        System.out.print("How many sides should each die have? " );
        int numSides = scanner.nextInt();

        int[] rollResults = new int[numDice];

        for (int i = 0; i < numDice; i++) {
            rollResults[i] = random.nextInt(numSides) + 1;
        }

        System.out.println("\nYou rolled:");
        for (int i = 0; i < rollResults.length; i++) {
            System.out.println("Die " + (i + 1) + ": " + rollResults[i]);
        }

        scanner.close();
    }
}