import java.util.Random;
import java.util.Scanner;

/**
 * Plays a game pf rock paper scissors.
 *
 * @author Matthew Timmerman <mtimmerm@mtu.edu>
 * @author Howie Schorer <haschore@mtu.edu>
 * @date 11/11/2026
 */
public class RockPaperScissors {

    /**
     * Selects random choice for computer
     * Takes input from terminal (rock, paper, or scissors),
     * converts input to lower case, compares to computer choice.
     * If input is unrecognized or is a tie, tries again.
     *
     * @return whether the player won or lost.
     */
    public boolean rockPaperScissors() {

        // set up options, random, or scanner
        String options[] = {
            "rock",
            "paper",
            "scissors"
        };
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        // repeats until return
        while(true) {

            // computer makes choice
            String comChoice = options[random.nextInt(3)];

            // asks player for input
            System.out.print("Rock, Paper, or Scissors: ");
            String word = scanner.next();
            
            // compares player to computer choice and returns win or loss
            if (word.toLowerCase().equals("rock")) {
                if (comChoice.equals("scissors")) {
                    scanner.close();
                    return true;
                } 
                else if (comChoice.equals("paper")) {
                    scanner.close();
                    return false;
                }
                else {
                    System.out.println("Tie! Try again.");
                }
            }
            else if (word.toLowerCase().equals("scissors")) {
                if (comChoice.equals("paper")) {
                    scanner.close();
                    return true;
                } 
                else if (comChoice.equals("rock")) {
                    scanner.close();
                    return false;
                }
                else {
                    System.out.println("Tie! Try again.");
                }
            }
            else if (word.toLowerCase().equals("paper")) {
                if (comChoice.equals("rock")) {
                    scanner.close();
                    return true;
                } 
                else if (comChoice.equals("scissors")) {
                    scanner.close();
                    return false;
                }
                else {
                    System.out.println("Tie! Try again.");
                }
            }

            // if input is unrecognized, prompts to try again
            else {
                System.out.println("Are you trying to cheat? That's not a valid play. Try again.");
            }
        }
    }
    
    /**
     * Runs the RockPaperScissors method
     *
     * @param args 
     */
    public static void main(String[] args) {
        RockPaperScissors runner = new RockPaperScissors();
        if (runner.rockPaperScissors()) {
            System.out.println("You win!");
        }
        else {
            System.out.println("You lost.");
        }
    }
}
