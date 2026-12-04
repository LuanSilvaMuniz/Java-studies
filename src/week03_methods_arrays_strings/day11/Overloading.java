package week03_methods_arrays_strings.day11;

public class Overloading {

    public static void main(String[] args) {

        int result1 = sum(1, 2);
        System.out.println(result1);

        int result2 = sum(1, 2, 3);
        System.out.println(result2);

        double result3 = sum(3.4, 4.4);
        System.out.println(result3);

        System.out.println(format(1, "text"));

        System.out.println(format("text", 1));

    }

    /*  Overloading is when you define more than one method with the same name and the compiler
        decides wich one to execute based on which arguments you pass
     */

    public static int sum(int a, int b) {
        return a + b;
    }

    public static int sum (int a, int b, int c) {
        return a + b + c;
    }

    public static double sum (double a, double b) {
        return a + b;
    }

    public static String format (String text, int number) {
        return text + number;
    }

    public static String format (int number, String text) {
        return number + text;
    }
}
