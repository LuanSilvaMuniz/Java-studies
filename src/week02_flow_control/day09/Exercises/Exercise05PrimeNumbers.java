package week02_flow_control.day09.Exercises;
import java.util.Scanner;

public class Exercise05PrimeNumbers {
    public static void main(String[] args) {

        //Count and print all the prime number from 1 to 100

        int counter;
        int number = 100;
        System.out.println("=== PRIME NUMBERS ===");
        for (int i = 1; i <= number; i++) {

            counter = 0;

            for (int j = 1; j <= number; j++){
                if (i % j == 0) {
                    counter++;
                }
            }

            if (counter <= 2) {
                System.out.println(i);
            }
        }
    }
}
