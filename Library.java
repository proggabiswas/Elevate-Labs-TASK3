import java.util.ArrayList;
public class Library {
    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<User> users = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Added book: " + book.getBookTitle());
    }
    public void registerUser(User user) {
        users.add(user);
        System.out.println("Added user: " + user.getUserName());
    }
    public void showAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available in the library.");
        } else {
            System.out.println("Available Books:");
            for (Book book : books) {
                System.out.println(book);
            }
        }
    }
    public void showAllUsers() {
        if (users.isEmpty()) {
            System.out.println("No users registered in the library.");
        } else {
            System.out.println("Registered Users:");
            for (User user : users) {
                System.out.println(user);
            }
        }
    }
    public User findUserById(int userId) {
        for (User user : users) {
            if (user.getUserId() == userId) {
                //System.out.println("Found User: " + user);
                return user;
            }
        }
        System.out.println("No user found with ID: " + userId);
        return null;
    }

    public Book findBookById(int bookId) {
        for (Book book : books) {
            if (book.getBookId() == bookId) {
                //System.out.println("Found Book: " + book);
                return book;
            }
        }
        System.out.println("No book found with ID: " + bookId);
        return null;
    }
    public void findBooksByAuthor(String authorName) {
        boolean found = false;
        for (Book book : books) {
            if (book.getAuthorName().equalsIgnoreCase(authorName)) {
                System.out.println("Found Book by " + authorName + ": " + book);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No books found by author: " + authorName);
        }
    }
    public void findBooksByTitle(String bookTitle) {
        boolean found = false;
        for (Book book : books) {
            if (book.getBookTitle().equalsIgnoreCase(bookTitle)) {
                System.out.println("Found Book with title '" + bookTitle + "': " + book);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No books found with title: " + bookTitle);
        }
    }
}
