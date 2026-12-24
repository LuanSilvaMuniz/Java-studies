package week04_object_oriented_programming.day17.overloadConstructors;

public class This {
    private String name;
    private double price;
    private int stock;

    public This() {
        this("Sem name");
    }

    public This(String name) {
        this(name, 0.0);
    }

    public This(String name, double price) {
        this(name, price, 0);
    }

    public This(String name, double price, int stock) {
        this.name = name;
        this.price = price;
        this.stock = stock;
    } // we can use this for preventing some bugs and null values.

    @Override
    public String toString(){
        return "Name: " + name + " Price: " + price + " Stock: " + stock;
    }
}

