package week03_methods_arrays_strings.day14.Exercises;

//Capitalize the first letter of each word.

import java.util.Locale;
import java.util.Scanner;

public class CapitalizeFirstLetter {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Write a phrase:");
        String phrase = sc.nextLine().trim();


        String[] words = phrase.split(" ");
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < words.length; i++){

            String word = words[i];

            if(!word.isEmpty()){
                result.append(word.substring(0, 1).toUpperCase());
                result.append(word.substring(1) .toLowerCase());
            }

            if (i < words.length){
                result.append(" ");
            }

        }

        System.out.println(result);
    }
}
