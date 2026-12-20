package week03_methods_arrays_strings.day14;

public class StringComparison {
    public static void main(String[] args){

        //equals
        String a = "java";
        String b = "java";

        System.out.println(a.equals(b)); // true

        a = "JAVA";

        System.out.println(a.equals(b)); //false

        //equalsIgnoreCase

        System.out.println(a.equalsIgnoreCase(b)); //true

        //compareTo

        /*
         * compareTo()
         * Compares two Strings in alphabetical (lexicographical) order,
         * based on the Unicode values of their characters.
         * Returns an int, not a boolean.
         *
         * Return value | Meaning
         * 0            | The Strings are equal
         * < 0          | The first String comes BEFORE the second
         * > 0          | The first String comes AFTER the second
         */

        String string1 = "Monkey";
        String string2 = "Giraffe";

        System.out.println(string1.compareTo(string2)); // positive, string2 comes before string1

        string1 = string2;

        System.out.println(string1.compareTo(string2)); // 0


    }
}
