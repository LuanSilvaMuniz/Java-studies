import model.*;
import java.io.IOException;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.InputStream;
import java.io.File;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {

        Scanner sc = new Scanner(System.in);
        ObjectMapper mapper = new ObjectMapper();
        InputStream input = Main.class.getResourceAsStream("products.json");

        Product changeProduct = mapper.readValue(input, Product.class);
        changeProduct.showData();

        System.out.printf("Change the product: %s value", changeProduct.getName());
        double newValue = sc.nextDouble();
        changeProduct.setValue(newValue);

        System.out.printf("change product: %s availability (true/false)", changeProduct.getName());
        boolean changeAvailability = sc.nextBoolean();
        changeProduct.setAvaible(changeAvailability);

        File file = new File("resources/changedProducts.json");
        mapper.writerWithDefaultPrettyPrinter().writeValue(file, changeProduct);
    }
}
