package week03_methods_arrays_strings.day14;

import java.util.Locale;

public class StringFormat {
    public static void main(String[] args){
        //String format
        String name = "Mike";
        int age = 36;

        String testString = String.format("This is %s, he is %d years old.", name, age);
        System.out.println(testString); //This is Mike, he is 36 years old

        /*
         * Format specifiers (printf / String.format)
         *
         * %s  -> String (any object)           Example: "Java"
         * %d  -> Integer (int, long)           Example: 42
         * %f  -> Decimal (float, double)       Example: 3.140000
         * %c  -> Character (char)              Example: 'A'
         * %b  -> Boolean                       Example: true
         * %n  -> Line break (portable)
         * %%  -> The % symbol                  Example: %
         */

        double price = 29.987;
        System.out.println(String.format("Price: %.2f", price)); // Price: 29,99
        System.out.println(String.format("Price: %.0f", price)); // Price: 30
        System.out.println(String.format("Price: %f", price)); // Price: 28,987000 (Stardart is 6 decimal)

        System.out.println(String.format(Locale.US, "%.2f", 29.987));// 29.99
        System.out.println(String.format(new Locale("pt", "BR"), "%.2f", 29.987)); // 29,99

        //width and alignment
        System.out.println(String.format("[%10s]", "Java"));
        System.out.println(String.format("[%-10s]", "Java"));
        System.out.println(String.format("[%5d]", 42));

        String.format("%d", 3.5);   // IllegalFormatConversionException
        String.format("%s %s", "A"); // MissingFormatArgumentException
    }
}
