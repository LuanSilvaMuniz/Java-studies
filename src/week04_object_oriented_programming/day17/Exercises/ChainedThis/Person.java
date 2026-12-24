package week04_object_oriented_programming.day17.Exercises.ChainedThis;

public class Person {
    private String name;
    private String profession;
    private int age;

    public Person(){
        this("No name registered");
    }

    public Person(String name){
        this(name, 0);
    }

    public Person(String name, int age){
        this(name, age, "No profession registered");
    }

    public Person(String name, int age, String profession){
        this.name = name;
        this.age = age;
        this.profession = profession;
    }

    void showData(){
        System.out.println("Name: " + name);
        if(age == 0) System.out.println("Age: No age registered");
        else System.out.println("Age: " + age);
        System.out.println("Profession: " + profession);
        System.out.println();
    }
}
