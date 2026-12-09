package week03_methods_arrays_strings.day11;

public class Declaration02 {

    //A method is a code block with a name

    public static int sum(int a, int b) {
        return a + b;
    }

    /*
     * Part         In the example   What it is
     *
     * Modifier     public static    Who can access the method and how it belongs to the class
     *
     * Return type  int              The type of the value the method returns
     *
     * Name         sum              In camelCase, preferably a verb (calculateAverage, printMenu)
     *
     * Parameters   int a, int b     The data the method receives, each with a type and a name
     *
     * Body         { ... }          What the method does
     */

    // void means a method which execute an action but do not return anything

    public static void printMenu() {
        System.out.println("==== MENU ====");
        System.out.println("1 - option one");
        System.out.println("2 - option two");
    }

    //the method calculates something and gives back with 'return'

    public static double average(double a, double b) {
        return (a + b / 2);
    }

    // 'return' ends the method  instantly, so all the path needs to return something


    /* Error: if number <= 0  it does not return anything

    public static String sign(int number) {
        if (number > 0) {
            return "postive";
        }
    }

     */

    public static String sign(int number) {
        if (number > 0) return "Positive";
        if (number == 0) return "Null";
        return "Not positive";
    } //creating a return for every possible case is necessary

    public static void main(String[] args){

        int result = sum(1, 2);
        System.out.println(result);

        printMenu();

        double avg = average(30, 24);
        System.out.println(avg);

        String numberSign = sign(23);
        System.out.println(numberSign);
    }
}
