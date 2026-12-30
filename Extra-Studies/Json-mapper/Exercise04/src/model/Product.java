package model;

public class Product {
    private String name;
    private double value;
    private boolean avaible;

    public Product(){
        this("No name");
    }

    public Product(String name){
        this(name, 0.0);
    }

    public Product(String name, double value){
        this(name, value, false);
    }

    public Product(String name, double value, boolean avaible){
        this.name = name;
        this.value = value;
        this.avaible = avaible;
    }

    public double getValue() { return value; }

    public String getName() { return name; }

    public boolean isAvaible() { return avaible; }

    public void setAvaible(boolean avaible) {
        this.avaible = avaible;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setValue(double value) {
        this.value = value;
    }

    public void showData(){
        System.out.println(name);
        System.out.println(value);

        if(avaible){
            System.out.println("Product avaible");
        } else {
            System.out.println("Product unavaible");
        }
        System.out.println();
    }
}
