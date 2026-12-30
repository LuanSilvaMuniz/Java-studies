package week04_object_oriented_programming.day17.Exercises.DistanceBetweenPoints;

public class Point {
    private double pointX;
    private double pointY;

    public Point(int pointX, int pointY){
        this.pointX = pointX;
        this.pointY = pointY;
    }

    public double calculateDistance(Point pointA, Point pointB){

        double distanceX = Math.abs(pointA.pointX - pointB.pointX);
        double distanceY = Math.abs(pointA.pointY - pointB.pointY);

        return Math.sqrt(Math.pow(distanceX, 2) + Math.pow(distanceY, 2));

    }
}
