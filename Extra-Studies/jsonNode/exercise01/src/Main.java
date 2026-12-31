import model.*;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.io.InputStream;
import com.fasterxml.jackson.databind.JsonNode;

public class Main {
    public static void main(String[] args) throws IOException {

        ObjectMapper mapper = new ObjectMapper();
        InputStream input = Main.class.getResourceAsStream("weapons.json");
        JsonNode reader = mapper.readTree(input);

        int soughtID = 2;
        JsonNode found = null;

        for (JsonNode item : reader.path("weapons")){
            if(item.path("id").asInt() == soughtID ){
                found = item;
            }
        }

        Weapon weapon = new Weapon();

        if(found != null){
            weapon = mapper.treeToValue(found, Weapon.class);
        } else {
            System.out.println("ID not found!");
        }

        weapon.showData();
    }
}
