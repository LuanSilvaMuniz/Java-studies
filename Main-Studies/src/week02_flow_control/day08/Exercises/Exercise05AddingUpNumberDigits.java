package week02_flow_control.day08.Exercises;
import java.util.Scanner;

public class Exercise05AddingUpNumberDigits {
    public static void main(String[] args){

        //Sum the digits of an integer using while, /, and %
        Scanner sc = new Scanner(System.in);

        int sum = 0;

        System.out.println("Type a number");
        int number = Math.abs(sc.nextInt());

        while (number != 0) {
            int digit = number % 10;
            sum += digit;
            number /= 10;
        }

        System.out.printf("Sum of digits: %d%n", sum);
    }
}