
import java.util.Scanner;

public class GuessGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int score = 0;
        String play = "yes";

        while (play.equalsIgnoreCase("yes")) {

            int number = (int)(Math.random() * 10) + 1;
            int attempts = 3;
            boolean guessed = false;

            System.out.println("\nGuess a number between 1 and 10");

            for (int i = 1; i <= attempts; i++) {

                System.out.print("Enter your guess: ");
                int guess = sc.nextInt();

                if (guess == number) {
                    System.out.println("Correct Guess!");
                    score++;
                    guessed = true;
                    break;
                }
                else if (guess > number) {
                    System.out.println("Too High!");
                }
                else {
                    System.out.println("Too Low!");
                }
            }

            if (!guessed) {
                System.out.println("Game Over! Number was: " + number);
            }

            System.out.println("Your Score: " + score);

            System.out.print("Play again? (yes/no): ");
            play = sc.next();
        }

        System.out.println("Final Score: " + score);
        System.out.println("Thanks for playing!");

        sc.close();
    }
}
