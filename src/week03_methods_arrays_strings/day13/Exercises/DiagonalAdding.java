package week03_methods_arrays_strings.day13.Exercises;

import java.util.Arrays;

public class DiagonalAdding {

    static int diagonalSum(int[][] matrix){

        int lines = matrix.length;
        int columns = matrix[0].length;

        int sum = 0;
        for(int i = 0; i < columns; i++){
            sum += matrix[i][i];
        }

        return sum;
    }

    static void diogonalPrint(int[][] matrix){

        int lines = matrix.length;
        int pos = matrix[0].length;

        int[] result = new int[pos];

        for (int i = 0; i < pos; i++){
            result[i] = matrix[i][i];
        }

        System.out.println(Arrays.toString(result));
    }

    public static void main(String[] args){

        int[][] matrix = {
                {10, 2, 3, 4},
                {1, 10, 3, 4},
                {1, 2, 10, 4},
                {1, 2, 3, 10},
        };

        System.out.println(diagonalSum(matrix));
        diogonalPrint(matrix);

    }
}
