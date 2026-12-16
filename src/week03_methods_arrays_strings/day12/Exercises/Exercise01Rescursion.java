package week03_methods_arrays_strings.day12.Exercises;

public class Exercise01Rescursion {

    //Implement factorial and Fibonacci recursively.

    static int factorial(int number){
        if (number == 0){
            return 1;
        }
        return number * factorial(number - 1);
    }

    static int fibonacci(int number) {
        if (number <= 1) return number;
        return fibonacci(number - 1) + fibonacci(number - 2);
    }

    public static void main(String[] args){
        System.out.println(factorial(4));

        int quantity = 10;
        int sequence[] = new int[quantity];

        for (int i = 0; i < sequence.length; i++){
            sequence[i] = fibonacci(i);
        }

        for (int value : sequence) {
            System.out.print(value + " ");
        }

    }


}
