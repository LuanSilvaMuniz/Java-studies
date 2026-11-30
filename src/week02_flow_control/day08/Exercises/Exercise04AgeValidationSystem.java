package week02_flow_control.day08.Exercises;
import java.util.Scanner;

public class Exercise04AgeValidationSystem {
    public static void main(String[] args) {

        //Validate an age input (0 to 120) by repeating the question until it is valid.

        Scanner sc = new Scanner(System.in);

        int age;
        boolean valid;

        do {
            System.out.println("How old are you?");
            age = sc.nextInt();

            valid = age >= 0 && age <= 120;

            if (!valid) {
                System.out.println("Invalid age! Try again.");
            }

        } while (!valid);

        System.out.printf("Age registered: %d%n", age);
    }
}
