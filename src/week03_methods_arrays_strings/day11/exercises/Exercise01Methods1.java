package week03_methods_arrays_strings.day11.exercises;
import java.util.Scanner;

public class Exercise01Methods1 {

    //Create the methods sum(a, b), isEven(n) and largest(a, b, c) and call them all in the main method.

    static int sum(int a, int b){
        return a + b;
    }

    static boolean isEven(int number){
        return number % 2 == 0;
    }

    static int largest(int a, int b, int c){
        if (a >= b && a >= c) return a;
        else if (b >= a && b >= c) return b;
        else return c;
    }

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Type two numbers");
        int sum1 = sc.nextInt();
        int sum2 = sc.nextInt();

        int result = sum(sum1, sum2);
        System.out.println(result);

        System.out.println("Type a number to check (odd/even):");
        int number = sc.nextInt();

        if (isEven(number)) {
            System.out.printf("The number %d is even%n", number);
        } else {
            System.out.printf("The number %d is odd%n", number);
        }

        System.out.println("Type three numbers:");
        int larg1 = sc.nextInt();
        int larg2 = sc.nextInt();
        int larg3 = sc.nextInt();

        int largest =  largest(larg1, larg2, larg3);
        System.out.println(largest);
    }
}
