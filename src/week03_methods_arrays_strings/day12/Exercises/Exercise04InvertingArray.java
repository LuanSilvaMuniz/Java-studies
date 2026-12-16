package week03_methods_arrays_strings.day12.Exercises;
import java.util.Random;

public class Exercise04InvertingArray {

    //Inverts an array without creating a new one

    public static void main(String[] args){

        Random rand = new Random();

        int quantity = 10;
        int[] array = new int[quantity];

        System.out.println("Original array:");
        for(int i = 0; i < array.length; i++){
            array[i] = rand.nextInt(1000) + 1;
            System.out.print(array[i] + " ");
        }

        System.out.println();

        System.out.println("Inverted array:");
        for(int i = 0; i < array.length / 2; i++){
            for (int j = quantity - 1 - i; j > quantity - 2 -  i; j--){
                int last = array[j];
                array[j] = array[i];
                array[i] = last;
            }
        }

        for(int i = 0; i < array.length; i++){
            System.out.print(array[i] + " ");
        }
    }
}
