package task202;

public class Book {

    int bookId;
    String title;
    String author;
    String category;

    Book(int bookId, String title, String author, String category) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.category = category;
    }

    // prints the book details
    void print() {
        System.out.println("ID: " + bookId + ", Title: " + title
                + ", Author: " + author + ", Category: " + category);
    }
}
