package week02_flow_control.day09;

public class ClassicFor {
    public static void main(String[] args){

            /*
            Classic for:
            for(inicialization, condition, step){
                *content*
            }
            */

        for (int i = 0; i < 5; i++ ) {
             System.out.println("Lap " + i);
        }

        System.out.println();

        //pratictical exemple
        int sum = 0;
        for (int i = 0; i <= 100; i++) {
            sum += i;
        }
        System.out.printf("Value %d%n", sum);
    }
}
