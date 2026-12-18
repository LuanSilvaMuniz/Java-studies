package week03_methods_arrays_strings.day13.Exercises;

import java.util.Arrays;

public class AddingMatrices {

    //add two 3x3 matrices

    static int[][] sum(int[][] matrixA, int[][] matrixB){
        int[][] result = new int[3][3];

        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 3; j++){
                result[i][j] = matrixA[i][j] + matrixB[i][j];
            }
        }

        return result;
    }

    static void printMatrix(int[][] matrix){
        for(int[] rows : matrix){
            System.out.println(Arrays.toString(rows));
        }
    }

    public static void main(String[] args){

        int[][] a = {
                {12, 13, 14},
                {15, 16, 17},
                {18, 19, 20},
        };

        int[][] b = {
                {22, 23, 24},
                {25, 26, 27},
                {28, 29, 30},
        };

        int[][] matrix = sum(a, b);
        printMatrix(matrix);

    }
}
