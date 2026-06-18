import java.util.ArrayList;
import java.util.List;
class Book {
    public String title;
    private String author;
    private String isbn;

    public Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }
}

class library {
    private List<Book> books;

    public library() {
        this.books= new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void removeBook(Book book) {
        books.remove(book);
    }

    public List<Book> getBooks() {
        return books;
    }

    public void borrowBook (String title) {

        for( Book b : books) {

            if(b.title.equals(title)) {
                System.out.println("Borrowed" + title);
                return;
            }
        }
    }
}

public class lm