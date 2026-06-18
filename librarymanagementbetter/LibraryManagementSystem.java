import java.util.*;

// =======================
// Entity: Book
// =======================
class Book {

    private String id;
    private String title;
    private boolean borrowed;

    public Book(String id, String title) {
        this.id = id;
        this.title = title;
        this.borrowed = false;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public boolean isBorrowed() {
        return borrowed;
    }

    public void borrow() {
        borrowed = true;
    }

    public void giveBack() {
        borrowed = false;
    }

    @Override
    public String toString() {
        return id + " - " + title;
    }
}

// =======================
// Entity: User
// =======================
class User {

    private String id;
    private String name;
    private List<Book> borrowedBooks;

    public User(String id, String name) {
        this.id = id;
        this.name = name;
        borrowedBooks = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void borrowBook(Book book) {
        borrowedBooks.add(book);
    }

    public void returnBook(Book book) {
        borrowedBooks.remove(book);
    }

    public void showBorrowedBooks() {

        System.out.println("\nBooks borrowed by " + name);

        if(borrowedBooks.isEmpty()) {
            System.out.println("No books borrowed");
            return;
        }

        for(Book book : borrowedBooks) {
            System.out.println(book);
        }
    }
}

// =======================
// Abstractions (DIP)
// =======================
interface IBookRepository {

    void addBook(Book book);

    Book findBook(String id);
}

interface IUserRepository {

    void addUser(User user);

    User findUser(String id);
}

// =======================
// Concrete Repositories
// =======================
class BookRepository implements IBookRepository {

    private List<Book> books = new ArrayList<>();

    @Override
    public void addBook(Book book) {
        books.add(book);
    }

    @Override
    public Book findBook(String id) {

        for(Book book : books) {

            if(book.getId().equals(id)) {
                return book;
            }
        }

        return null;
    }
}

class UserRepository implements IUserRepository {

    private List<User> users = new ArrayList<>();

    @Override
    public void addUser(User user) {
        users.add(user);
    }

    @Override
    public User findUser(String id) {

        for(User user : users) {

            if(user.getId().equals(id)) {
                return user;
            }
        }

        return null;
    }
}

// =======================
// Service Layer
// =======================
class BorrowService {

    private IBookRepository bookRepository;
    private IUserRepository userRepository;

    public BorrowService(
            IBookRepository bookRepository,
            IUserRepository userRepository) {

        this.bookRepository = bookRepository;
        this.userRepository = userRepository;
    }

    public void borrowBook(
            String userId,
            String bookId) {

        User user =
                userRepository.findUser(userId);

        Book book =
                bookRepository.findBook(bookId);

        if(user == null) {
            System.out.println("User not found");
            return;
        }

        if(book == null) {
            System.out.println("Book not found");
            return;
        }

        if(book.isBorrowed()) {
            System.out.println(
                    "Book already borrowed");
            return;
        }

        book.borrow();

        user.borrowBook(book);

        System.out.println(
                user.getName()
                + " borrowed "
                + book.getTitle());
    }

    public void returnBook(
            String userId,
            String bookId) {

        User user =
                userRepository.findUser(userId);

        Book book =
                bookRepository.findBook(bookId);

        if(user == null || book == null) {
            System.out.println("Invalid request");
            return;
        }

        book.giveBack();

        user.returnBook(book);

        System.out.println(
                user.getName()
                + " returned "
                + book.getTitle());
    }
}

// =======================
// Main
// =======================
public class LibraryManagementSystem {

    public static void main(String[] args) {

        IBookRepository bookRepo =
                new BookRepository();

        IUserRepository userRepo =
                new UserRepository();

        BorrowService service =
                new BorrowService(
                        bookRepo,
                        userRepo);

        // Books
        Book b1 =
                new Book("B101",
                        "Clean Code");

        Book b2 =
                new Book("B102",
                        "Design Patterns");

        bookRepo.addBook(b1);
        bookRepo.addBook(b2);

        // Users
        User u1 =
                new User("U101",
                        "Alice");

        User u2 =
                new User("U102",
                        "Bob");

        userRepo.addUser(u1);
        userRepo.addUser(u2);

        // Borrow
        service.borrowBook(
                "U101",
                "B101");

        service.borrowBook(
                "U102",
                "B101");

        // Return
        service.returnBook(
                "U101",
                "B101");

        // Borrow again
        service.borrowBook(
                "U102",
                "B101");

        u1.showBorrowedBooks();
        u2.showBorrowedBooks();
    }
}