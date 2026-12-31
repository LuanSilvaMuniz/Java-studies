package model;

public class Weapon {
    private int id;
    private String name;
    private int price;

    public Weapon(){

    }

    public Weapon(int id, String name, int price){
        setId(id);
        setName(name);
        setPrice(price);
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public int getPrice() {
        return price;
    }

    public void showData(){
        System.out.println(id);
        System.out.println(name);
        System.out.println(price);
        System.out.println();
    }
}
