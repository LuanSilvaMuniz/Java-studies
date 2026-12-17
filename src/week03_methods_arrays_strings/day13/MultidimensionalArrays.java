package week03_methods_arrays_strings.day13;

public class MultidimensionalArrays {
    public static void main(String[] args){


        int[][] matrix = new int[3][5]; //this matrix has 3 rows and 3 columns

        int[][] grades = {
                {1, 2, 3},
                {4, 5, 6},   //with the values
                {7, 8, 9},
            };

        System.out.println(grades[1][2]); //row 2 column 3, 6

        System.out.println(grades.length); //number of rows
        System.out.println(grades[0].length); //number of rows on the colum 8

        System.out.println();

        //how to print or access the matrix
        for(int i = 0; i < grades.length; i++){
            for(int j = 0; j < grades[i].length; j++){
                System.out.print(grades[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println();

        //for each

        for(int[] row : grades){
            for (int value : row) {
                System.out.print(value + " ");
            }
            System.out.println();
        }

        System.out.println();

        //In java each row of the matrix can have different lengths, because it is basically an array of arrays

        int[][] irregular = new int[3][];
        irregular[0] = new int[3];
        irregular[1] = new int[4];
        irregular[2] = new int[5];

        for(int i = 0; i < irregular.length; i++){
            for(int j = 0; j < irregular[i].length; j++){
                System.out.print(irregular[i][j] + " ");
            }
            System.out.println();
        }
    }
}
