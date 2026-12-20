package week03_methods_arrays_strings.day14;

public class StringBuilders {
    public static void main(String[] args){

        StringBuilder sb = new StringBuilder();

        //.append()
        sb.append("Hello").append("world");
        System.out.println(sb); //adds at the end of the string

        //.insert()
        sb.insert(5, " to the ");
        System.out.println(sb); //inserts in any position of the string

        sb.reverse();
        System.out.println(sb); //inverts the string
    }
}
