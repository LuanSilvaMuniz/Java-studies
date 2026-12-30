/*
import model.*;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.InputStream;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException { // start here; if reading fails, pass the error up

        ObjectMapper mapper = new ObjectMapper();      // call the translator

        InputStream input = Main.class.getResourceAsStream("/books.json"); // find the paper with the data and open it

        Books bookJson = mapper.readValue(input, Books.class); // translator reads the paper and builds a book
        Books bookConstructor = new Books("Titulo legal", "Author ruim", 199);

        bookJson.showBookData();
        System.out.println();
        bookConstructor.showBookData();
    }
}

made it a commentary cause it was crashing the code somehow */