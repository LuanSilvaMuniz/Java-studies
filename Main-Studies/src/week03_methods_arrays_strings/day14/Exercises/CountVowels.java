package week03_methods_arrays_strings.day14.Exercises;
import java.util.Scanner;

public class CountVowels {
    public static void main(String[] args){

        //Count the vowels in a sentence

        Scanner sc = new Scanner(System.in);

        System.out.println("Write a phrase:");
        String phrase = sc.nextLine().toLowerCase();

        int counter = 0;

        for(int i = 0; i < phrase.length(); i++){
            char c = phrase.charAt(i);

            if(c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u'){
                counter++;
            }
        }

        System.out.println(String.format("The phrase has %d vowels", counter));
    }
}
