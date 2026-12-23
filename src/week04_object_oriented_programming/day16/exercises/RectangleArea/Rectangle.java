package week04_object_oriented_programming.day16.exercises.RectangleArea;

public class Rectangle {
    int base;
    int height;

    int calculateArea() {
        return base * height;
    }

    int calculatePerimeter(){
        return (height + base) * 2;
    }
}
