package week03_methods_arrays_strings.day14.Exercises;
import java.util.Scanner;

//Count the words in a sentence

public class CountingWords {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Write a phrase:");
        String phrase = sc.nextLine().trim();

        int wordCounter = 0;

        if (!phrase.isEmpty()) {
            String[] words = phrase.split("\\s+");
            wordCounter = words.length;
        }

        System.out.println(wordCounter + " words.");

    }
}
