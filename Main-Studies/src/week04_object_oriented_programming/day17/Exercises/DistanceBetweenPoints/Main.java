package week04_object_oriented_programming.day17.Exercises.DistanceBetweenPoints;

public class Main {
    public static void main(String[] args){

        Point pointA = new Point(5, 10);
        Point pointB = new Point(10, 5);

        double distance = pointA.calculateDistance(pointA, pointB);
        System.out.println(distance);
    }
}
