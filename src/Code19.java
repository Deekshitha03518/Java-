import java.util.Scanner;
import java.util.Random;
public class Code19 {
    public static void main() {
        //JAVA SLOT MACHINE

        Scanner scanner = new Scanner(System.in);
        int balance = 100;
        int bet;
        int Payout=0;
        String[] row;
        String playAgain;

        System.out.println("Welcome to Java Slots");
        //To get the emoji: press window and semicolon
        System.out.println("Symbols: 🍉 🔔 🍒 🌸 ⭐");

        while (balance > 0) {
            System.out.println("Current balance: $" + balance);
            System.out.print("Place your bet amount: ");
            bet = scanner.nextInt();
            scanner.nextLine();

            if (bet > balance) {
                System.out.println("INVALID FUNDS");
                continue;
            } else if (bet <= 0) {
                System.out.println("Bet must be greater than 0");
                continue;
            } else {
                balance -= bet;
            }

            System.out.println("Spinning....");
            row = spinRow();
            printRow(row);
            Payout = getPayout(row,bet);

            if(Payout > 0){
                System.out.println("You won $" + Payout);
                balance+=Payout;
            }
            else{
                System.out.println("Sorry you lost this round!");
            }

            System.out.print("DO YOU WANT TO PLAY AGAIN? (Y/N) :");
            playAgain = scanner.nextLine().toUpperCase();

            if(!playAgain.equals("Y")){
                break;
            }
        }

        System.out.println("GAME OVER! Your final balance is $" + balance);
    }

        static String[] spinRow(){

            String[] symbols = {"🍉" ,"🔔", "🍒" , "🌸" , "⭐"};
            String[] row = new String[3];
            Random random = new Random();

            for(int i=0;i<3;i++){
                row[i] = symbols[random.nextInt(symbols.length)];
            }

            return row;
        }
        static void printRow(String[] row){
            System.out.println(" " + String.join(" | ", row));
        }
        static int getPayout(String[] row,int bet){
            if(row[0].equals(row[1]) && row[1].equals(row[2]) ) {
                return switch (row[0]) {
                    case "🍒" -> bet * 3;
                    case "🍉" -> bet * 4;
                    case "🔔" -> bet * 5;
                    case "🌸" -> bet * 10;
                    case "⭐" -> bet * 20;
                    default -> 0;
                };
            }
            else if(row[0].equals(row[1])) {
                    return switch (row[0]) {
                        case "🍒" -> bet * 2;
                        case "🍉" -> bet * 3;
                        case "🔔" -> bet * 4;
                        case "🌸" -> bet * 5;
                        case "⭐" -> bet * 10;
                        default -> 0;
                    };
            }
            else if(row[1].equals(row[2])) {
                return switch (row[1]) {
                    case "🍒" -> bet * 2;
                    case "🍉" -> bet * 3;
                    case "🔔" -> bet * 4;
                    case "🌸" -> bet * 5;
                    case "⭐" -> bet * 10;
                    default -> 0;
                };
            }
            else if(row[0].equals(row[2])) {
                return switch (row[0]) {
                    case "🍒" -> bet * 2;
                    case "🍉" -> bet * 3;
                    case "🔔" -> bet * 4;
                    case "🌸" -> bet * 5;
                    case "⭐" -> bet * 10;
                    default -> 0;
                };
            }
        return 0;
        }

}