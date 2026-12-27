package week02_flow_control.day09.Exercises;
import java.util.Scanner;

public class Exercise01MultiplicationTable {
    public static void main(String[] args) {

        //Print the multiplication table for any number from 1 to 10.

        Scanner sc = new Scanner(System.in);
        int number = 0;
        boolean valid = false;

        System.out.println("=== MULTIPLICATiON TABLE ===");

        do {
            System.out.println("What number do you want?");

            if (sc.hasNextInt()) {
                number = sc.nextInt();
                valid = number > 0 && number <= 10;
            } else {
                sc.next();
                valid = false;
            }

            if (!valid) {
                System.out.println("Incorrect value! Try again.");
            }

        } while (!valid);

        for (int i = 1; i <= 10; i++){
            System.out.printf("%d * %d = %d%n", number, i, number * i);
        }
    }
}
