package week04_object_oriented_programming.day16.instance;

public class Main {
    public static void main(String[] args){

        Dog dog1 = new Dog(); //creates an object
        dog1.name = "Asteroid destroyer";
        dog1.energy = 100;

        Dog dog2 = new Dog();
        dog2.name = "Mind blower";
        dog2.energy = 90;

        dog1.bark();
        dog2.bark();

        dog1.play();
        dog2.play();

        System.out.println(dog1.energy); //90
        System.out.println(dog2.energy); //80

    }
}
