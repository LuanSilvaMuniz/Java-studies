package week03_methods_arrays_strings.day12.Exercises;
import java.util.Random;

public class Exercise03LargerNumber {

    //find the largest number in an array

    public static void main(String[] args){

        Random rand = new Random();

        int quantity = 20;
        int[] array = new int[quantity];

        for(int i = 0; i < array.length; i++){
            array[i] = rand.nextInt(1000) + 1;
            System.out.print(array[i] + " ");
        }

        int larger = 0;
        int smaller = 1000;
        for(int i = 0; i < array.length; i++){
            if (array[i] > larger) {
                larger = array[i];
            } else if (array[i] < smaller) {
                smaller = array[i];
            }
        }

        System.out.println();
        System.out.println("Largest number: " + larger);
        System.out.println("Smallest number: " + smaller);
    }
}
