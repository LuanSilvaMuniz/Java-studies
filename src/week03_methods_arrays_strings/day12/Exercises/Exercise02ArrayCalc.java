package week03_methods_arrays_strings.day12.Exercises;
import java.util.Scanner;
public class Exercise02ArrayCalc {

    //Read 10 numbers into an array and calculate the sum and average

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        int quantity = 10;
        int[] array = new int[quantity];

        for(int i = 0; i < quantity; i++){
            System.out.println("Type a number to the " + (i + 1) + " array position");
            array[i] = sc.nextInt();
        }

        int sum = 0;
        for(int i = 0; i < array.length; i++){
            System.out.print(array[i] + " ");
            sum += array[i];
        }

        double avrg = sum / (double) quantity;

        System.out.println();
        System.out.println("The sum is: " + sum);
        System.out.println("The average is: " + avrg);
    }
}
