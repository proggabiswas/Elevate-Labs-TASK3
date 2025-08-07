import java.util.ArrayList;

public class User {
    private int userId;
    private String userName;
    private ArrayList<Book> borrowedBooks = new ArrayList<>();

    public User(int userId,String userName, ArrayList<Book> borrowedBooks) {
        this.userId = userId;
        this.userName = userName;
        this.borrowedBooks = borrowedBooks;
    }

    public int getUserId() {
        return userId;
    }
    public String getUserName() {
        return userName;
    }
    public void borrowBook(Book book) {
        if (book.isAvailable()) {
            book.borrowBook();
            borrowedBooks.add(book);
        } else {
            System.out.println("Cannot borrow " + book.getBookTitle() + ", it is not available.");
        }
    }
    public void returnBook(Book book) {
        if (borrowedBooks.contains(book)) {
            book.returnBook();
            borrowedBooks.remove(book);
            System.out.println("You have returned: " + book.getBookTitle());
        } else {
            System.out.println("You cannot return a book you haven't borrowed.");
        }
    }
    public void viewBorrowedBooks() {
        if (borrowedBooks.isEmpty()) {
            System.out.println("You have no borrowed books.");
        } else {
            System.out.println("Borrowed Books:");
            for (Book book : borrowedBooks) {
                System.out.println(book);
            }
        }
    }

    public String toString() {
        return userId + ". " + userName;
    }
}
