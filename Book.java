public class Book {
    private int bookId;
    private String bookTitle;
    private String authorName;
    private boolean isAvailable=true;

    public Book(int bookId,String bookTitle,String authorName){
        this.bookId = bookId;
        this.bookTitle = bookTitle;
        this.authorName = authorName;
    }
    public int getBookId(){
        return bookId;
    }
    public String getBookTitle(){
        return bookTitle;
    }
    public String getAuthorName(){
        return authorName;
    }
    public boolean isAvailable(){
        return isAvailable;
    }

    public void borrowBook(){
        if(isAvailable){
            isAvailable = false;
            System.out.println("You have borrowed: " + bookTitle);
        } else {
            System.out.println("Sorry, this book is currently not available.");

        }
    }
    public void returnBook(){
        isAvailable = true;
        //System.out.println("You have returned: " + bookTitle);
    }

    public String toString() {
        return bookId + ". " + bookTitle + " by " + authorName + (isAvailable ? "Available" : " Borrowed");
    }
}
