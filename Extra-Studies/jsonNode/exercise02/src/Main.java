import model.Map;
import model.Map.*;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.io.InputStream;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {

        Scanner sc = new Scanner(System.in);
        ObjectMapper mapper = new ObjectMapper();
        InputStream input = Main.class.getResourceAsStream("maps.json");

        JsonNode reader = mapper.readTree(input); //already reading maps.json

        int soughtSites = 3;
        JsonNode foundSite = null;
        Map site = new Map();
        int counter = 0;

        for(JsonNode item : reader.path("maps")) {
            if (item.path("sites").asInt() == soughtSites) {
                site = mapper.treeToValue(item, Map.class);
                site.showData();
                counter++;
            }
        }

        if(counter == 0) {
            System.out.println("No 3 sites map found.");
        }

        System.out.println("Type the map ID:");
        int soughtId = sc.nextInt();

        Map map = new Map();
        boolean found = false;

        for(JsonNode item : reader.path("maps")){
            if(item.path("id").asInt() == soughtId){
                map = mapper.treeToValue(item, Map.class);
                map.showData();
                found = true;
            }
        }

        if(!found){
            System.out.println("Id not found.");
        }

    }
}
