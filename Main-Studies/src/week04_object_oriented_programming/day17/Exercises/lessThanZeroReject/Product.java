package week04_object_oriented_programming.day17.Exercises.lessThanZeroReject;

//Create a Product class whose constructor rejects a price less than or equal to zero (for now, by printing an error).

public class Product {
    private String name;
    private double value;
    private String description;

    public Product(String name, double value, String description){
        this.name = name;
        if(value <= 0){
            System.out.println("Invalid value!");
        } else {
            this.value = value;
        }
        this.description = description;
    }

    public void showData(){
        System.out.println(name);
        System.out.println(value);
        System.out.println(description);
        System.out.println();
    }
}
