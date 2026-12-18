package week03_methods_arrays_strings.day13;

import java.util.Arrays;

public class Parameters {

    static void print(int[] numbers){  //just need to usa [] in the parameter
        for (int n : numbers){
            System.out.print(n + " ");
        }
        System.out.println();
    }

    static void nDouble(int[] numbers){
        for(int i = 0; i < numbers.length; i++){
            numbers[i] = numbers[i] * 2; //the method sees the same arrays so it can change the original array
        }
    }

    public static void main(String[] args){
        int[] grades = {10, 3, 4, 9, 8};
        print(grades);

        nDouble(grades);
        System.out.println(Arrays.toString(grades));
    }
}
