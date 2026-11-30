package week02_flow_control.day08.Exercises;
import java.util.Scanner;

public class Exercise01SumUntilZero {
    public static void main(String[] args){

        //Adds up the typed numbers while the user do not type zero

        Scanner sc = new Scanner(System.in);
        int number = 0;
        int sum = 0;
        int counter = 0;

        do {
            System.out.println("Type a number to sum : (0 stops)");
            number = sc.nextInt();
            if (number != 0) {
                sum += number;
                counter++;
            }
        } while (number != 0);

        System.out.printf("Final value: %d%n", sum);
        System.out.printf("Times added: %d%n", counter);
    }
}
