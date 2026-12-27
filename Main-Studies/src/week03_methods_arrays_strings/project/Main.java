package week03_methods_arrays_strings.project;
import java.util.Scanner;

/*
 * Mini project 3: Grade report
 *
 * - Read N students and their grades using parallel arrays
 * - Calculate each student's average, the highest grade, and the class average
 * - Menu with options to list, search by name, and show approved students
 *
 * Exercises:
 * 1. Implement the grade report with separate methods for input, calculation, and display.
 * 2. Show the student with the highest average and the one with the lowest.
 * 3. Extra: sort the students by average without losing the match with their names.
 */

public class Main {

    static Scanner sc = new Scanner(System.in);

    static String[] students = new String[100];
    static double[] studentsGrade1 = new double[100];
    static double[] studentsGrade2 = new double[100];
    static int totalStudents = 0;

    static void program(){
        int option;

        do {

            printMenu();

            if (sc.hasNextInt()){
                option = sc.nextInt();
            } else {
                option = -1;
            }

            sc.nextLine();

            switch (option) {
                case 1 -> addStudent();
                case 2 -> listStudents();
                case 3 -> searchStudent();
                case 4 -> showApprovedStudents();
                case 5 -> showClassAvarage();
                case 6 -> System.out.println("Leaving.....");
                default -> System.out.println("Invalid option! Try again");
            }

        }while (option != 6);
    }

    static void printMenu(){
        System.out.println("=========== MENU ===========");
        System.out.println("1 - Add student");
        System.out.println("2 - List students");
        System.out.println("3 - Search student");
        System.out.println("4 - Show approved students");
        System.out.println("5 - Show class average");
        System.out.println("6 - Exit");
    }

    static boolean onlyLetters(String name){

        if(name.trim().isEmpty()){
            return false;
        }

        String[] splitName = name.split(" ");

        for(String splitedName : splitName){
            for(char c : splitedName.toCharArray()){
                if(!Character.isLetter(c)){
                    return false;
                }
            }
        }

        return true;
    }

    static double readGrade(){

        double grade;

        do {
            System.out.println("Type the student's grade:");
            if(sc.hasNextDouble()){
                grade = sc.nextDouble();
                sc.nextLine();
                return grade;
            }
            else System.out.println("Invalid grade! Try again");
            sc.nextLine();
        } while(true);
    }

    static void addStudent(){

        String name;

        do {
            System.out.println("Type the student's name:");
            name = sc.nextLine();
            if (onlyLetters(name)) break;
            else System.out.println("Invalid name! Try again");
        } while(true);

        students[totalStudents] = name;

        studentsGrade1[totalStudents] = readGrade();;
        studentsGrade2[totalStudents] = readGrade();;
        totalStudents++;
    }

    static void showStudent(int studentIndex){
        System.out.printf("Name: %s%n", students[studentIndex]);
        System.out.printf("Grade 1: %.1f%n", studentsGrade1[studentIndex]);
        System.out.printf("Grade 2: %.1f%n", studentsGrade2[studentIndex]);
        System.out.printf("Average: %.1f%n", (studentsGrade1[studentIndex] + studentsGrade2[studentIndex]) / 2);
        System.out.println();
    }

    static void listStudents(){

        if(totalStudents == 0){
            System.out.println("No student registered!");
            return;
        }

        for(int i = 0; i < totalStudents; i++){
            showStudent(i);
        }
    }

    static void showApprovedStudents(){

        if(totalStudents == 0){
            System.out.println("No student registered!");
            return;
        }

        double avg;

        for(int i = 0; i < totalStudents; i++){
            avg = (studentsGrade1[i] + studentsGrade2[i]) / 2;
            if(avg > 7) showStudent(i);
        }
    }

    static void searchStudent(){

        if(totalStudents == 0){
            System.out.println("No student registered!");
            return;
        }

        String name;
        sc.nextLine();

        do {
            System.out.println("Type the student name:");
            name = sc.nextLine();
            if (onlyLetters(name)) break;
            else System.out.println("Invalid name! Try again");
        } while (true);

        for(int i = 0; i < totalStudents; i++){
            if (name.equalsIgnoreCase(students[i])) {
                showStudent(i);
                break;
            } else if(i == totalStudents - 1){
                System.out.println("Student not found.");
            }
        }
    }

    static void showClassAvarage(){

        if(totalStudents == 0){
            System.out.println("No student registered!");
            return;
        }

        double highestStudentGrade = 0;
        int highestStudentGradeIndex = 0;
        double lowestStudentGrade = (studentsGrade1[0] + studentsGrade2[0]) / 2;
        int lowestStudentGradeIndex = 0;

        double classAvgSum = 0;
        for (int i = 0; i < totalStudents; i++){

            classAvgSum += (studentsGrade1[i] + studentsGrade2[i]) / 2;

            if((studentsGrade1[i] + studentsGrade2[i]) / 2 > highestStudentGrade){
                highestStudentGrade = (studentsGrade1[i] + studentsGrade2[i]) / 2;
                highestStudentGradeIndex = i;
            }

            if((studentsGrade1[i] + studentsGrade2[i]) / 2 < lowestStudentGrade){
                lowestStudentGrade = (studentsGrade1[i] + studentsGrade2[i]) / 2;
                lowestStudentGradeIndex = i;
            }
        }

        double classAvg = classAvgSum / totalStudents;

        System.out.printf("The class average was: %.2f%n%n", classAvg);
        System.out.println("Highest avarage:");
        showStudent(highestStudentGradeIndex);
        System.out.println();
        System.out.println("Lowest avarage:");
        showStudent(lowestStudentGradeIndex);

    }

    public static void main(String[] args){
        program();
    }
}