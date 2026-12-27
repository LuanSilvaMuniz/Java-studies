package week03_methods_arrays_strings.day11;

public class StaticMethods {

    //a static method belongs to a class not to an object

    public static int sum(int a, int b) {
        return a + b;
    }

    public static void main(String[] args){

        //a static method belongs to a class not to an object

        int result = sum(2, 3);  //direct call without an object
        System.out.println(result);    //withot the static it would be an ERROR

        //"non-static method sum(int,int) cannot be referenced from a static context"
    }
}
