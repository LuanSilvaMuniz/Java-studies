package week03_methods_arrays_strings.day12;

public class Arrays {

    static void declaration() {

        //Declaration

        //Declarate + create with size
        int[] numbers = new int[10];

        //declarate + create with values
        int[] numbers2 = {1, 2, 3, 4, 5};

        //Equivalent form
        String[] names = new String[] {"name1", "name2", "name3"};

        //Declarate first create later
        double[] prices;
        prices = new double[10];
    }

    public static void main(String[] args){

        int[] v = {10, 20, 30, 40, 50};

        //  index:  0   1   2   3   4
        //  valor:  10  20  30  40  50

        System.out.println(v[0]);  // 10 (first)
        System.out.println(v[4]);  // 50 (last)
        System.out.printf("%n%n");

        v[2] = 99;                 // change only the third index: {10, 20, 99, 40, 50}

        // System.out.println(v[5]);  ArrayIndexOutOfBoundsException
        // System.out.println(v[-1]); ArrayIndexOutOfBoundsException


        //lenght is an attribute that guards the array lenght

        int[] array = {1, 2, 3, 5, 7, 11, 13};
        System.out.println(array.length);

        System.out.printf("%n%n");
        for(int i = 0; i < array.length; i++){
            System.out.println(array[i]);
        }

        System.out.printf("%n%n");
        for(int x : array){
            System.out.println(x);
        }


    }
}