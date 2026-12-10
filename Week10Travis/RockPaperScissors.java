import java.util.Random;
import java.util.Scanner;

/**
 * Class description.
 *
 * @author labmate1 <labmate1@mtu.edu>
 * @author labmate2 <labmate2@mtu.edu>
 * @date 11/11/2026
 */
public class RockPaperScissors {

    /**
     * Method description.
     *
     * @return returnvalue description.
     */
    public boolean rockPaperScissors() {
        String[] options = {"rock", "paper", "scissors"};
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        while (true) {
            System.out.println("rock, paper, scissors");
            String player = scanner.next();
            int computer = random.nextInt(3);

            System.out.println("The computer chose " + options [computer]);

            if (player.equals("rock") && computer == 0){
                System.out.println("You tied!"); 
            }
            else if (player.equals("paper") && computer == 1){
                System.out.println("You tied!"); 
            }
            else if (player.equals("scissors") && computer == 2){
                System.out.println("You tied!");
            }
            else if (player.equals("rock") && computer == 2){
                scanner.close(); 
                return true;
            }
            else if (player.equals("paper") && computer == 0){
                scanner.close(); 
                return true;
            }
            else if (player.equals("Scissors") && computer == 1){
                scanner.close(); 
                return true;
            }
            else {
                scanner.close();   
                return false;
            }
           
        }
    
    }
    
    /**
     * Method description.
     *
     * @param args parameter description.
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
