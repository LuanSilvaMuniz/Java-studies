package week03_methods_arrays_strings.day13;
import java.util.Arrays;

public class JavaUtilArrays {
    public static void main(String[] args){

        int[] numbers = {54, 22, 3, 98, 10};

        //toString
        System.out.println(Arrays.toString(numbers)); //with toStrig
        System.out.println(numbers); //without toString

        System.out.println();

        //sort
        Arrays.sort(numbers, 0, 5);
        System.out.println(Arrays.toString(numbers)); //sorts the original array

        System.out.println();

        //copyOf

        int[] copy = Arrays.copyOf(numbers, 5);
        System.out.println("Copy: " + Arrays.toString(copy));

        System.out.println();

        //fill
        int[] nums = new int[5];
        Arrays.fill(nums, -1);
        System.out.println(Arrays.toString(nums));

        System.out.println();

        //equals
        int[] a = {1, 2, 3};
        int[] b = {1, 2, 3};
        System.out.println(Arrays.equals(a, b)); //true, this the correct way to campare two arrays
        //for multidimensional arrays use Arrays.deepEquals()

        System.out.println();

        //binary search
        int[] nums2 = {1, 3, 5, 7, 9};
        int pos = Arrays.binarySearch(nums2, 7);
        System.out.println(pos); // 3
    }

}
