package week03_methods_arrays_strings.day14;

public class Stringimmutability {
    public static void main(String[] args){

        String string = "word";
        string.toUpperCase(); //Creates 'WORD' but nothing saved it

        string = string.toUpperCase(); //now saves it
        System.out.println(string); //WORD
    }
}
