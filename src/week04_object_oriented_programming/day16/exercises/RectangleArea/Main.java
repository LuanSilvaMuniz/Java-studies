package week04_object_oriented_programming.day16.exercises.RectangleArea;

public class Main {
    public static void main(String[] args){

        Rectangle r1 = new Rectangle();
        r1.base = 10;
        r1.height = 20;

        Rectangle r2 = new Rectangle();
        r2.base = 30;
        r2.height = 5;

        System.out.println(r1.calculateArea());
        System.out.println(r1.calculatePerimeter());

        System.out.println(r2.calculateArea());
        System.out.println(r2.calculatePerimeter());

    }
}
