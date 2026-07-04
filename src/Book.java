public class Book {
    private final String isbn;
    private String title;
    private String author;
    private int pages;
    public static final int PAGES_PER_HOUR = 30;

    public Book(String isbn, String title, String author, int pages ) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.pages = pages;
    }
public void printInfo() {
            System.out.println(isbn + ": " + title + ", " + author + ", " + "pages: " + pages);
    }

public int getPages () {
    return pages;
}
public double getReadingHours() {
            return (double) pages / PAGES_PER_HOUR;
    }
}





