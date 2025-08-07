import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner sc = new Scanner(System.in);
        int bookIdCounter = 1, userIdCounter = 1;


        // Adding some books to the library
        library.addBook(new Book(1, "1984", "George Orwell"));
        library.addBook(new Book(2, "To Kill a Mockingbird", "Harper Lee"));
        library.addBook(new Book(3, "The Great Gatsby", "F. Scott Fitzgerald"));

        // Registering some users
        // User user1 = new User(1, "Alice", new ArrayList<>());
        // User user2 = new User(2, "Bob", new ArrayList<>());
        // library.registerUser(user1);
        // library.registerUser(user2);

        // Main menu loop
        while (true) {
            System.out.println("\n======Library Management System======");
            System.out.println("1. Add Book");
            System.out.println("2. Register New User");
            System.out.println("3. Show All Books");
            System.out.println("4. Show All Users");
            System.out.println("5. Borrow Book");
            System.out.println("6. Return Book");
            System.out.println("7. Search Book by Title");
            System.out.println("8. View Borrowed Books");
            System.out.println("9. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();
            sc.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter book title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter author: ");
                    String author = sc.nextLine();
                    library.addBook(new Book(bookIdCounter++, title, author));
                    System.out.println("Book added successfully!");
                    break;

                case 2:
                    System.out.print("Enter user name: ");
                    String name = sc.nextLine();
                    library.registerUser(new User(userIdCounter++, name, null));
                    System.out.println("User registered successfully!");
                    break;
                case 3:
                    //System.out.println("Books in Library:");
                    library.showAllBooks();
                    break;
                case 4:
                    System.out.println("Registered Users:");
                    library.showAllUsers();
                    break;
                case 5:
                    System.out.print("Enter user ID: ");
                    int userId = sc.nextInt();
                    System.out.print("Enter book ID: ");
                    int bookId = sc.nextInt();
                    User user = library.findUserById(userId);
                    Book book = library.findBookById(bookId);
                    if (user != null && book != null && book.isAvailable()) {
                        user.borrowBook(book);
                        book.borrowBook();
                        System.out.println("Book borrowed successfully!");
                    } else {
                        System.out.println("Invalid user/book or book is not available.");
                    }
                    break;
                case 6:
                    System.out.print("Enter user ID: ");
                    userId = sc.nextInt();
                    System.out.print("Enter book ID: ");
                    bookId = sc.nextInt();
                    user = library.findUserById(userId);
                    book = library.findBookById(bookId);
                    if (user != null && book != null) {
                        user.returnBook(book);
                        book.returnBook();
                        System.out.println("Book returned successfully!");
                    } else {
                        System.out.println("Invalid user/book.");
                    }
                    break;
                case 7:
                    System.out.print("Enter book title to search: ");
                    String searchTitle = sc.nextLine();
                    library.findBooksByTitle(searchTitle);
                    break;
                    case 8:
                    System.out.print("Enter user ID: ");
                    userId = sc.nextInt();
                    user = library.findUserById(userId);
                    if (user != null) {
                        user.viewBorrowedBooks();
                    } else {
                        System.out.println("User not found.");
                    }
                    break;

                case 9:
                    System.out.println("Exiting system. Goodbye!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}