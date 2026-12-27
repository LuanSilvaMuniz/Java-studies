package week03_methods_arrays_strings.day11.exercises;
import java.util.Scanner;

public class Exercise02Methods2 {

    //Create ehPrimo(n) and fatorial(n) and reuse them in a program that uses both.

    static boolean isPrime(int number){
        int counter = 0;

        for(int i = 1; i <= number; i++){
            if(number % i == 0) counter++;
        }

        if(counter <= 2) return true;
        else return false;
    }

    static int factorial(int number){

        int factorial = 1;
        for(int i = number; i > 0; i--){
            factorial *= i;
        }

        return factorial;
    }

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Type a number:");
        int primeCheck = sc.nextInt();

        if (isPrime(primeCheck)) {
            System.out.printf("The number %d is a prime number%n", primeCheck);
        } else {
            System.out.printf("The number %d is not a prime number%n", primeCheck);
        }

        System.out.println("Type another number:");
        int number = sc.nextInt();

        int factorialResult = factorial(number);
        System.out.println("The factorial is " + factorialResult);

    }
}
