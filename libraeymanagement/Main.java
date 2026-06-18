import java.util.ArrayList;
import java.util.List;
class Book {
    public String title;
    private String author;
    private String isbn;
    public boolean isBorrowed;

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

    public void borrow(){
        isBorrowed= true;
    }
    public void giveBack(){
        isBorrowed = false;
    }
}



class User {

    private String id;
    private String name;
    private List<Book> borrowedBooks =new ArrayList<>();

    public User(String id, String name){
        this.id = id;
        this.name =name;
    }

    public void borrowbook(Book book){
        borrowedBooks.add(book);
        
    }
    public String getID(){
        return this.id;
    }
    public void returnBook(Book book){
        borrowedBooks.remove(book);
    }

      public void showBorrowedBooks() {

        System.out.println(name + " borrowed:");

        for(Book b : borrowedBooks) {
            System.out.println("- " + b.getTitle());
        }
    }
}
class library {
    private List<Book> books;
    private List<User> users;


    public library() {
        this.books= new ArrayList<>();
        this.users= new ArrayList<>();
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

    private Book findBook (String isbn) {

        for( Book b : books) {

            if(b.getIsbn().equals(isbn)) {
                
                return b;
            }
        }
        return null;
    }
    
    private User findUser(String userId) {

        for(User u : users) {
            if(u.getID().equals(userId))
                return u;
        }
        return null;
    }public void addUser(User user) {
        users.add(user);
    }
    
      public void returnBook(String userId, String bookId) {

        User user = findUser(userId);
        Book book = findBook(bookId);

        if(user == null || book == null) {
            System.out.println("Invalid user or book");
            return;
        }

        book.giveBack();
        user.returnBook(book);

        System.out.println(userId + " returned " + book.getTitle());
    }

    public void borrowBook( String userID ,String bookId) {

        User user= findUser(userID);
        Book b = findBook(bookId);

        if(user == null || b == null){
            return;
        }

        b.borrow();
        user.borrowbook(b);
    }


    }

    public class Main {

    public static void main(String[] args) {

        library library = new library();

        // Books
        Book b1 = new Book("B1", "Clean Code","1234");
        Book b2 = new Book("B2", "Design Patterns","5678");

        library.addBook(b1);    
        library.addBook(b2);

        // Users
        User u1 = new User("U1", "Alice");
        User u2 = new User("U2", "Bob");

        library.addUser(u1);
        library.addUser(u2);

        // Actions
        library.borrowBook("U1", "1234");
        library.borrowBook("U2", "1234"); // already borrowed

        library.returnBook("U1", "5678");

        library.borrowBook("U2", "5678");

        u1.showBorrowedBooks();
        u2.showBorrowedBooks();
    }
}