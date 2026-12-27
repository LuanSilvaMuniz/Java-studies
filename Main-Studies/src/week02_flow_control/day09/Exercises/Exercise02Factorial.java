package week02_flow_control.day09.Exercises;
import java.util.Scanner;

public class Exercise02Factorial {
    public static void main(String[] args){

        //Calculate the factorial of a given number

        Scanner sc = new Scanner(System.in);

        int number = 0;
        boolean valid = false;

        System.out.println("==== FACTORIAL CALCULATOR ====");

        do {
            System.out.println("Choose a number:");

            if (sc.hasNextInt()) {
                number = sc.nextInt();
                valid = true;
            } else {
                sc.next();
                valid = false;
            }

            if (!valid) {
                System.out.println("Wrong value! Try again.");
            }

        } while (!valid);

        long factorial = 1;

        for (int i = number; i > 0; i--) {
            factorial *= i;
        }

        System.out.printf("%d! = %d", number, factorial);
    }
}
