import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;

public class Task1Java {
    public static void main(String[] args) {
        int answer = ThreadLocalRandom.current().nextInt(1, 101);
        int attempts = 0;

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("I'm thinking of a number from 1 to 100.");

            while (true) {
                System.out.print("Your guess: ");

                if (!scanner.hasNextInt()) {
                    if (!scanner.hasNext()) {
                        System.out.println("\nNo more input. Game ended.");
                        return;
                    }
                    System.out.println("Please enter a whole number.");
                    scanner.next();
                    continue;
                }

                int guess = scanner.nextInt();
                if (guess < 1 || guess > 100) {
                    System.out.println("Enter a number from 1 to 100.");
                    continue;
                }

                attempts++;
                if (guess < answer) {
                    System.out.println("Too low!");
                } else if (guess > answer) {
                    System.out.println("Too high!");
                } else {
                    System.out.println("Correct! You got it in " + attempts + " "
                            + (attempts == 1 ? "attempt." : "attempts."));
                    break;
                }
            }
        }
    }
}
