package week03_methods_arrays_strings.day11.exercises;

public class Exercise04OverloadingPractice {

    //Overload the area method for square, triangle

    static int area(int side){
        return side * side;
    }

    static int area(int height, int base){
        return (base * height) / 2;
    }

    public static void main(String[] args){
        int squareArea = area(10);
        System.out.println(squareArea);

        int triangleArea = area(10, 20);
        System.out.println(triangleArea);
    }
}
