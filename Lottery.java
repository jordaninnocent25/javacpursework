package animals.lottery;
import java.util.Scanner;
public class Lottery {
    public static void main(String[] args) {
        // Generate a random two-digit lottery number
        int lottery = (int)(Math.random() * 90) + 10; // ensures 10-99
        Scanner input = new Scanner(System.in);

        // Ask user to enter a two-digit number
        System.out.print("Enter your lottery pick (two digits): ");
        int guess = input.nextInt();
        
        System.out.println("The lottery number is: " + lottery);
         // Get digits from lottery
         int lotteryDigit1 = lottery / 10;
         int lotteryDigit2 = lottery % 10;
         
          // Get digits from guess
          int guessDigit1 = guess / 10;
          int guessDigit2 = guess % 10;
        
         // Check conditions
        if (guess == lottery) {
            System.out.println("Exact match! You win $10,000");
          }
        else if (guessDigit1 == lotteryDigit2 && guessDigit2 == lotteryDigit1) {
            System.out.println("Match all digits but order! You win $3,000");
        }
        
        else if (guessDigit1 == lotteryDigit1 || guessDigit1 == lotteryDigit2
              || guessDigit2 == lotteryDigit1 || guessDigit2 == lotteryDigit2) {
            System.out.println("Match one digit! You win $1,000");
        }
         
         else {
            System.out.println("Sorry, no match.");
        }

        input.close();
    
    }
}
