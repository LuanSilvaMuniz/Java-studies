package week03_methods_arrays_strings.day13;
import java.util.Arrays;

public class ReturningArrays {

    static int[] createSequence(int listSize){
        int[] sequenceResult = new int[listSize];
        for (int i = 0; i < sequenceResult.length; i++){
            sequenceResult[i] = i + 1;
        }
        return sequenceResult; //the method have to be and array to return an array
    }

    public static void main(String[] args){
        int[] sequence = createSequence(5);
        System.out.println(Arrays.toString(sequence));
    }
}
