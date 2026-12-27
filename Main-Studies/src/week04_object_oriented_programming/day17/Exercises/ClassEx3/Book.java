package week04_object_oriented_programming.day17.Exercises.ClassEx3;

public class Book {
    private String title;
    private String author;
    private int pages;

    public Book(){
        this("No title registered");
    }

    public Book(String title){
        this(title, "No author registered");
    }

    public Book(String title, String author){
        this(title, author, 0);
    }

    public Book(String title, String author, int pages){
        this.title = title;
        this.author = author;
        this.pages = pages;
    }

    @Override
    public String toString(){
        return String.format("Title: %s%nAuthor: %s%nPages: %d%n", title, author, pages);
    }
}
