package week03_methods_arrays_strings.day11.exercises;
import java.util.Scanner;

public class Exercise03MultiplicationTable2 {

    //Create a method that prints the multiplication table of a number received as a parameter.

    static void multiplicationTable(int number){

        System.out.println("=== NUMBER " + number + " MULTIPLICATION TABLE ===");
        for(int i = 1; i <= 10; i++){
            System.out.print(i + ": ");
            System.out.println(number * i);
        }
    }

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Type a number:");
        int number = sc.nextInt();
        multiplicationTable(number);
    }
}
