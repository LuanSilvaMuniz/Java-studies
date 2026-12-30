import model.*;
import java.util.List;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;
import java.io.IOException;
import java.io.InputStream;

public class Main {
    public static void main(String[] args) throws IOException {

        ObjectMapper mapper = new ObjectMapper();

        InputStream input = Main.class.getResourceAsStream("/people.json");

        Person p1 = mapper.readValue(input, Person.class);

        p1.showData();

    }
}
