package week03_methods_arrays_strings.day13;

import java.util.Arrays;

public class ReturningMultidimensionalArrays {

    static int[][] createMatrix(int row, int column){
        return new int[row][column];  // returning a multidimensional arrays is the same logic
    }

    static void insertMatrix(int[][] matrix){
        int counter = 0;
        for (int[] row : matrix){
            for(int i = 0; i < row.length; i++){
                row[i] = counter;
                counter++;
            }
        }
    }

    public static void printMatrix(int[][] matrix){
        for(int[] row : matrix){
            System.out.println(Arrays.toString(row));
        }
    }

    public static void main(String[] args){
        int[][] matrix = createMatrix(2, 3);
        insertMatrix(matrix);
        printMatrix(matrix);
    }
}
