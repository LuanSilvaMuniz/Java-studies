package model;

public class Person {
    private String name;
    private int age;
    private Address address;

    public Person(){

    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public Address getAdress() { return address; }

    public int getAge() { return age; }

    public String getName() { return name; }

    public void showData(){
        System.out.println(name);
        System.out.println(age);
        address.showData();
    }
}
