package week03_methods_arrays_strings.day12;

public class ForEach {
    public static void main(String[] args){

        //traditional for

        int[] numbers = new int[] {10, 20, 30, 40, 50};

        for(int i = 0; i < numbers.length; i++){
            System.out.println("Position " + i + ": " + numbers[i]);
        }

        //for each
        //means for each copy at the array do something

        for(int x : numbers){
            System.out.println(x);
        }
    }
}
