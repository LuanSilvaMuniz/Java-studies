package model;

public class Books {
    private String title;
    private String author;
    private int pages;

    public Books(){
        //Jackson needs it to create an object
    }

    public Books(String title, String Author, int pages){
        setAuthor(Author);
        setTitle(title);
        setPages(pages);
    }

    public String getTitle() { return title; }

    public int getPages() { return pages; }

    public String getAuthor() { return author; }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setPages(int pages) {
        this.pages = pages;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void showBookData(){
        System.out.println(title);
        System.out.println(author);
        System.out.println(pages);
    }
}
