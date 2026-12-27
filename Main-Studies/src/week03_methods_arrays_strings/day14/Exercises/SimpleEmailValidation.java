package week03_methods_arrays_strings.day14.Exercises;
import java.util.Scanner;

public class SimpleEmailValidation {

    static boolean validate(String email){
        int at = email.indexOf("@");
        int dot = email.lastIndexOf(".");

        return at > 0
                && at == email.lastIndexOf("@")
                && at < dot - 1
                && dot < email.length() - 1;
    }

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Type your email:");
        String email = sc.nextLine();

        if(validate(email)){
            System.out.println("Valid email");
        } else {
            System.out.println("Invalid email");
        }
    }
}
