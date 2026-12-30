import model.*;
import java.io.IOException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.util.List;
import java.util.ArrayList;


public class Main {
    public static void main(String[] args) throws IOException {

        ObjectMapper mapper = new ObjectMapper();

        Product p1 = new Product("Tooth paste", 9.99, true);
        Product p2 = new Product("dental floss", 4.59, true);
        Product p3 = new Product("Chainsaw", 299.99, false);

        List<Product> products = new ArrayList<>();
        File file = new File("resources/products.json");

        if(file.exists()){
            products = mapper.readValue(file,  new TypeReference<List<Product>>() {});
        }

        products.add(p1);
        products.add(p2);
        products.add(p3);

        mapper.writerWithDefaultPrettyPrinter().writeValue(file, products);

        System.out.println("Products:");

        for(Product product : products){
            product.showData();
        }

    }

}
