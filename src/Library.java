import java.util.ArrayList;

public class Library {

    private ArrayList<Book> books;
    private ArrayList<User> users;

    // Constructor
    public Library() {
        books = new ArrayList<>();
        users = new ArrayList<>();
    }

    // ---------------- BOOK METHODS ----------------

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added successfully!");
    }

    public Book searchBook(int bookId) {
        for (Book b : books) {
            if (b.getId() == bookId) {
                return b;
            }
        }
        return null;
    }

    public void removeBook(int bookId) {
        Book book = searchBook(bookId);
        if (book != null) {
            books.remove(book);
            System.out.println("Book removed successfully!");
        } else {
            System.out.println("Book not found!");
        }
    }

    public void displayAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
        } else {
            for (Book b : books) {
                b.displayBookDetails();
            }
        }
    }

    // ---------------- USER METHODS ----------------

    public void addUser(User user) {
        users.add(user);
        System.out.println("User added successfully!");
    }

    public User searchUser(int userId) {
        for (User u : users) {
            if (u.getUserId() == userId) {
                return u;
            }
        }
        return null;
    }

    public void displayAllUsers() {
        if (users.isEmpty()) {
            System.out.println("No users available.");
        } else {
            for (User u : users) {
                u.displayAll();
            }
        }
    }

    // ---------------- ISSUE & RETURN ----------------

    public void issueBook(int bookId, int userId) {
        Book book = searchBook(bookId);
        User user = searchUser(userId);

        if (book == null) {
            System.out.println("Book not found!");
            return;
        }

        if (user == null) {
            System.out.println("User not found!");
            return;
        }

        if (!book.isAvailable()) {
            System.out.println("Book is already issued!");
            return;
        }

        book.issueBook();
        System.out.println("Book issued to " + user.getName());
    }

    public void returnBook(int bookId) {
        Book book = searchBook(bookId);

        if (book == null) {
            System.out.println("Book not found!");
            return;
        }

        if (book.isAvailable()) {
            System.out.println("Book is already available!");
            return;
        }

        book.returnBook();
        System.out.println("Book returned successfully!");
    }
}
//If you want, I can now give you: