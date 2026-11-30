package week02_flow_control.day08.Exercises;
import java.util.Scanner;

public class Exercise03MenuDoWhile {
    public static void main(String[] args){

        //Create a menu that repeats until the user selects 'Exit' (use a do-while loop).

        Scanner sc = new Scanner(System.in);
        int option;
        do {
            System.out.println("==== MENU ====");
            System.out.println("1 - Do some stuff");
            System.out.println("2 - Exit");

            option = sc.nextInt();

            if (option > 2 || option < 1) {
                System.out.println("Invalid option");
                continue;
            } else if (option == 1) {
                System.out.println("Doing some stuff......");
            } else if (option == 2){
                System.out.println("Leaving......");
            }

        } while (option != 2);
    }
}
