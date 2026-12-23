package week04_object_oriented_programming.day16.instance;

//Instances are actions from the object, do not take static, and can change the attributes from the object

public class Dog {
    //instance attributes
    String name;
    int energy;

    //instance methods
    void bark(){
        System.out.println(name + " says: Bark Bark!");
    }

    void play(){
        energy -= 10;
    }
}
