package loop;
import java.util.Random;
import java.util.Scanner;

public class DiceGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int output = 0;
        int diceValue;

        System.out.println("Your Starting score = " + output);

        for (int i = 1; i <= 10; i++) {

            System.out.println("Enter 10 to Roll the dice");
            int choice = sc.nextInt();

            if (choice != 10) {
                System.out.println("Invalid input. Game stopped.");
                break;
            }

            diceValue = random.nextInt(6) + 1;

            System.out.println("Dice value = " + diceValue);

            if (diceValue == 1) {
                System.out.println("You are out of the game");
                break;
            } 
            else {
                output = output + diceValue;
            }
        }

        System.out.println("Final score = " + output);

        sc.close();
    }
}

