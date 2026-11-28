import java.util.Locale;
import java.util.Random;
import java.util.Scanner;

public class Code18{
    public static void main(){

        // ROCK PAPER SCISSORS GAME

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        String[] choices = {"rock","paper","scissors"};
        String playerChoices;
        String computerChoice;
        String playAgain = "yes";

        do {

            System.out.print("Enter your move (rock,paper,scissor): ");
            playerChoices = scanner.nextLine().toLowerCase();

            if (!playerChoices.equals("rock") &&
                    !playerChoices.equals("paper") &&
                    !playerChoices.equals("scissors")) {
                System.out.println("INVALID CHOICE");
                continue;
            }
            computerChoice = choices[random.nextInt(3)];
            System.out.println("Computer choice: " + computerChoice);

            if (playerChoices.equals(computerChoice)) {
                System.out.println("It is a tie!");
            } else if ((playerChoices.equals("rock") && computerChoice.equals("scissors")) ||
                    (playerChoices.equals("paper") && computerChoice.equals("rock")) ||
                    (playerChoices.equals("scissors") && computerChoice.equals("paper"))) {
                System.out.println("You win!");
            } else {
                System.out.println("You lose!");
            }

            System.out.print("Play Again (yes/no): ");
            playAgain = scanner.nextLine().toLowerCase();

        }while(playAgain.equals("yes"));

        System.out.println("Thanks for playing!");

    }
}