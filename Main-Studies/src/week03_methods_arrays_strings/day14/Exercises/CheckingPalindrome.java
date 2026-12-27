package week03_methods_arrays_strings.day14.Exercises;
import java.util.Scanner;

//Verify if a word is a palindrome

public class CheckingPalindrome {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Write a word");
        String word = sc.nextLine();

        StringBuilder sb = new StringBuilder();
        sb.append(word);
        sb.reverse();

        if(word.equalsIgnoreCase(sb.toString())) {
            System.out.println("It is a palindrome");
        } else {
            System.out.println("It is not a palindrome");
        }
    }
}
