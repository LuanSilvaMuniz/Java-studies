package week02_flow_control.day09;

public class NestedFor {
    public static void main(String[] args) {

        //You can use for loops to create lines and columns

        for (int lines = 0; lines < 4; lines++) {
            for (int columns = 0; columns < 5; columns++) {
                System.out.print("# "); //Create the columns
            }
            System.out.println(); //Go to next line
        }

        System.out.println();

        //Triangle
        for (int i = 1; i <= 5; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print("# ");
            }
            System.out.println();
        }

        System.out.println();

        //Multiplication table
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                System.out.print(i * j + "\t");
            }
            System.out.println();

        }
    }
}
