package week02_flow_control.day09;

public class CommonPatterns {
    public static void main(String[] args){

        //Here is some of really common patterns we are going to see with for

        int[] grades = {7, 4, 9, 6, 10, 3}; //I am going to study arrays on future, but I already know how to use from C

        System.out.print("Grades: ");
        for (int i = 0; i < grades.length; i++) {
            System.out.printf("%d ", grades[i]);
        }
        System.out.println();

        //Acumulate

        int sum = 0;
        for (int i = 0; i < grades.length; i++){
            sum += grades[i];
        }

        double average = (double) sum / grades.length;

        System.out.println("The class average is " + average);

        // Count

        int approved = 0;
        for (int i = 0; i < grades.length; i++){
            if (grades[i] >= 6) {
                approved++; //adds up 1 to approved
            }
        }

        System.out.println(approved + " students were approved!");


        //Search

        int position = -1; //needs to be -1 because 0 is already a value in the array
        boolean found = false;
        for (int i = 0; i < grades.length; i++){
            if (grades[i] == 10){
                position = i; //saves the position where it found a number 10
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("No students got perfect grade.");
        } else {
            System.out.printf("The student number %d, got %d%n", position + 1, grades[position]);
        }

        //Max and Min

        int max = grades[0]; //zero is the first number of the array
        for (int i  = 1; i < grades.length; i++){ //i starts in 1 because grades[0] already tested 0
            if (grades[i] > max){
                max = grades[i];
            }
        }
        System.out.println("The highest grade is " + max);

        int min = grades[0];
        for (int i  = 1; i < grades.length; i++){ //i starts in 1 because grades[0] already tested 0
            if (grades[i] < min){
                min = grades[i];
            }
        }
        System.out.println("The smallest grade is " + min);
    }
}
