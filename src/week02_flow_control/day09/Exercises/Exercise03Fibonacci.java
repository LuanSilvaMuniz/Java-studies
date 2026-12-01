package week02_flow_control.day09.Exercises;
import java.util.Scanner;

public class Exercise03Fibonacci {

    public static void main(String[] args) {

        //Print the N first terms from fibonacci sequence

        Scanner sc = new Scanner(System.in);

        System.out.println("=== FIBONACCI ===");
        boolean valid = false;
        int number = 0;

        do {
            System.out.println("How many terms do you want?");

            if (sc.hasNextInt()){
                number = sc.nextInt();
                valid = true;
            } else {
                sc.next();
                valid = false;
            }

            if (!valid) {
                System.out.println("Invalid value! Try again.");
            }

        } while (!valid);


        int pre1 = 0;
        int pre2 = 1;
        int fibonacci = 1;

        for (int i = 1; i < number; i++) {
            fibonacci = pre1 + pre2;
            pre1 = pre2;
            pre2 = fibonacci;
        }

        System.out.println("Fibonacci: " + fibonacci);
    }
}
