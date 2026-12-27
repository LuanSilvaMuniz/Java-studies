package week03_methods_arrays_strings.day14;

import java.util.Locale;

public class StringMethods {

    /*
     * String methods cheat sheet
     *
     * length()               Returns the number of characters
     *                        "Java".length()                  -> 4
     *
     * charAt(i)              Returns the character at position i (starts at 0)
     *                        "Java".charAt(1)                 -> 'a'
     *
     * substring(start, end)  Returns a portion of the string (end is not included)
     *                        "Java".substring(1, 3)           -> "av"
     *
     * indexOf(x)             Returns the position of the first occurrence, or -1 if not found
     *                        "Java".indexOf("v")              -> 2
     *
     * contains(x)            Checks whether the string contains the given part (boolean)
     *                        "Java".contains("av")            -> true
     *
     * replace(a, b)          Replaces all occurrences of a with b
     *                        "Java".replace("a", "o")         -> "Jovo"
     *
     * split(sep)             Splits the string into an array
     *                        "a,b,c".split(",")               -> ["a", "b", "c"]
     *
     * trim()                 Removes spaces from the beginning and the end
     *                        "  hi  ".trim()                  -> "hi"
     *
     * toUpperCase()          Converts the string to uppercase
     *                        "java".toUpperCase()             -> "JAVA"
     */

    public static void main(String[] args){

        String string = " Learning java ";

        System.out.println(string.length());
        System.out.println(string.charAt(10));
        System.out.println(string.substring(0, 10));
        System.out.println(string.indexOf("a"));
        System.out.println(string.contains("k"));
        System.out.println(string.replace("a", "n"));
        System.out.println(string.trim());
        System.out.println(string.toUpperCase());

        String[] split = string.split("a");
        for(String c : split){
            System.out.println(c);
        }
    }
}
