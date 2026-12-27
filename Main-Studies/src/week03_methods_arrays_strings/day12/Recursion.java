package week03_methods_arrays_strings.day12;

public class Recursion {

    //Recursion is when the function solves a problem calling itselfs to solve a smaller version of it
    //Base case: The stop condition, when the problem becomes so simple that the function quem solve it directly
    //Recursive case: The function call itself with a smaller problem which gets close to the base case

    //Exemple

    static int factorial(int number) {
        if (number == 0) {
            return 1;
        }
        return number * factorial(number - 1);
    }

    /*the function call itself until number
    becomes 0 and start returning */

    //Each case stays at the call stack until the below return the result
}
