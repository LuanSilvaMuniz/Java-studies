package week04_object_oriented_programming.day16.exercises.ClassEx1;

public class Main {
    public static void main(String[] args){
        Person p1 = new Person();
        p1.name = "Mikael";
        p1.age = 40;

        Person p2 = new Person();
        p2.name = "Olivia";
        p2.age = 18;

        p1.greet();
        p2.greet();

    }
}
