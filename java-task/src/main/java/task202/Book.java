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

    void print() {
        System.out.println(bookId + " " + title + " " + author + " " + category);
    }
}
