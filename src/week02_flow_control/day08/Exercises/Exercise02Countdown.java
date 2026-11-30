package week02_flow_control.day08.Exercises;
import java.util.Scanner;

public class Exercise02Countdown {
    public static void main(String[] args){

        //Create a countdown system

        Scanner sc = new Scanner(System.in);

        System.out.println("Type a number to start the countdown:");
        int countdown = sc.nextInt();

        while (countdown >= 0) {
            System.out.println(countdown);
            countdown--;
        }

        System.out.println("Finished!");
    }
}