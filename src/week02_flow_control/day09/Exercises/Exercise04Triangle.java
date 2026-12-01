package week02_flow_control.day09.Exercises;
import java.util.Scanner;

public class Exercise04Triangle {
    public static void main(String[] args){

        //Draw a N high triangle with nasted for

        Scanner sc = new Scanner(System.in);

        System.out.println("=== TRIANGLETRON 2000 ===");
        boolean valid = false;
        int high = 0;

        do {
            System.out.println("Type the high fo you triangle:");

            if (sc.hasNextInt()){
                high = sc.nextInt();
                valid = true;
            } else {
                sc.next();
                valid = false;
            }

            if (!valid) {
                System.out.println("Invalid value! Try again.");
            }

        } while (!valid);

        System.out.println();

        for (int i = 1; i <= high; i++) {
            for (int j = 0; j < i; j++){
                System.out.print("# ");
            }
            System.out.println();
        }
    }
}
