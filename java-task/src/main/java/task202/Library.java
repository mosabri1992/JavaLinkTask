package task202;

public class Library {

    Book[] books = new Book[50];
    int count = 0;

    void addBook(Book book) {
        if (count < 50) {
            books[count] = book;
            count++;
        } else {
            System.out.println("Library is full");
        }
    }

    Book searchByTitle(String title) {
        for (int i = 0; i < count; i++) {
            if (books[i].title.equals(title)) {
                return books[i];
            }
        }
        return null;
    }

    public static void main(String[] args) {
        Library library = new Library();

        library.addBook(new Book(1, "Clean Code", "Robert Martin", "Science"));
        library.addBook(new Book(2, "The Hobbit", "Tolkien", "Fiction"));
        library.addBook(new Book(3, "Sapiens", "Harari", "History"));

        Book result = library.searchByTitle("The Hobbit");
        if (result != null) {
            System.out.print("Found: ");
            result.print();
        } else {
            System.out.println("Not found");
        }
    }
}
