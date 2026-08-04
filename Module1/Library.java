package Module1;

public class Library {
    public static void main(String[] args) {
        Book book = new Book(1, "Programming with Java", "James Gausling", true);
        book.displayBook();
        book.issueBook();
        book.issueBook();
        book.returnBook();
        book.displayBook();
    }
}

class Book {
    private int bookId;
    private String title;
    private String author;
    private boolean isAvailable;

    Book(int bookId, String title, String author, boolean isAvailable) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.isAvailable = isAvailable;
    }

    public void issueBook() {
        if (isAvailable) {
            System.out.println("Book issued");
            this.isAvailable = false;
        } else {
            System.out.println("Book not available");
        }
    }

    public void returnBook() {
        if (this.isAvailable) {
            System.out.println("Book is already in library.");
            return;
        }
        isAvailable = true;
        System.out.println("Book returned successfully.");
    }

    public void displayBook() {
        System.out.println("Book Id: " + bookId);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Available: " + isAvailable);
    }
}