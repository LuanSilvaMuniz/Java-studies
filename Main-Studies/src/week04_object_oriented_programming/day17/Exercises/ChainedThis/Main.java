package week04_object_oriented_programming.day17.Exercises.ChainedThis;

public class Main {
    public static void main(String[] args){
        Person p0 = new Person();
        Person p1 = new Person("Mary");
        Person p2 = new Person("Steve", 22);
        Person p3 = new Person("Robert", 42, "Medic");

        p0.showData();
        p1.showData();
        p2.showData();
        p3.showData();
    }
}
