package task202;

import java.util.Scanner;

public class Library {

    Book[] books = new Book[50];
    int count = 0;

    // adds a book if there is space
    void addBook(Book book) {
        if (count < 50) {
            books[count] = book;
            count++;
        } else {
            System.out.println("Library is full");
        }
    }

    // finds a book by its title, returns null if it is not there
    Book searchByTitle(String title) {
        for (int i = 0; i < count; i++) {
            if (books[i].title.equalsIgnoreCase(title)) {
                return books[i];
            }
        }
        return null;
    }

    // asks the user for the book details and creates the book
    static Book readBook(Scanner input) {
        System.out.print("Id: ");
        int id = Integer.parseInt(input.nextLine());
        System.out.print("Title: ");
        String title = input.nextLine();
        System.out.print("Author: ");
        String author = input.nextLine();
        System.out.print("Category: ");
        String category = input.nextLine();

        return new Book(id, title, author, category);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Library library = new Library();
        String choice = "";

        while (!choice.equals("3")) {
            System.out.println("1. Add books");
            System.out.println("2. Search for a book");
            System.out.println("3. Exit");
            System.out.print("Your choice: ");
            choice = input.nextLine();

            if (choice.equals("1")) {
                System.out.print("How many books? ");
                int number = Integer.parseInt(input.nextLine());
                for (int i = 0; i < number; i++) {
                    System.out.println("Book " + (i + 1));
                    library.addBook(readBook(input));
                }
            } else if (choice.equals("2")) {
                System.out.print("Enter a title to search: ");
                Book result = library.searchByTitle(input.nextLine());
                if (result != null) {
                    System.out.print("Found: ");
                    result.print();
                } else {
                    System.out.println("Not found");
                }
            } else if (!choice.equals("3")) {
                System.out.println("Please choose 1, 2 or 3");
            }
        }
    }
}
