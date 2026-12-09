package week03_methods_arrays_strings.day11.exercises;

public class Exercise05ParameterChangeTest {

    static void tryChange(int number) {
        number = 10;
        System.out.println("Inside: " + number);
    }

    public static void main(String[] args){

        int number = 11;
        tryChange(number);

        System.out.println("On main: " + number);  //keeps the same number
    }
}
