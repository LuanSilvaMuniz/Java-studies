import model.*;
import java.util.List;
import java.io.IOException;
import java.io.InputStream;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;

public class Main {
    public static void main(String[] args) throws IOException{

        ObjectMapper mapper = new ObjectMapper();

        InputStream input = Main.class.getResourceAsStream("/students.json");

        List<Student> students = mapper.readValue(input, new TypeReference<List<Student>>() {});

        for(Student student : students){
            student.showData();
            System.out.println();
        }
    }
}
