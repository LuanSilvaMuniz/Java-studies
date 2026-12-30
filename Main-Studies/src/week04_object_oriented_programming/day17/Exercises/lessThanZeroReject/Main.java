package week04_object_oriented_programming.day17.Exercises.lessThanZeroReject;

//Create a Product class whose constructor rejects a price less than or equal to zero (for now, by printing an error).

public class Main {
    public static void main(String[] args){

        Product product = new Product("Something", -1, "Something really cool");

        product.showData();

    }
}
