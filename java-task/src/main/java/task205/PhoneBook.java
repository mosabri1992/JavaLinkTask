package task205;

import java.util.Scanner;

public class PhoneBook {

    PhoneRecord[] records = new PhoneRecord[20];
    int count = 0;

    // adds a record if there is space
    void addRecord(PhoneRecord record) {
        if (count < 20) {
            records[count] = record;
            count++;
        } else {
            System.out.println("Phone book is full");
        }
    }

    // finds a record by its name, returns null if it is not there
    PhoneRecord searchByName(String name) {
        for (int i = 0; i < count; i++) {
            if (records[i].name.equalsIgnoreCase(name)) {
                return records[i];
            }
        }
        return null;
    }

    // prints all the records
    void printAll() {
        for (int i = 0; i < count; i++) {
            records[i].print();
        }
    }

    // asks the user for the record details and creates the record
    static PhoneRecord readRecord(Scanner input) {
        System.out.print("Id: ");
        int id = Integer.parseInt(input.nextLine());
        System.out.print("Name: ");
        String name = input.nextLine();
        System.out.print("Telephone: ");
        String telephone = input.nextLine();
        System.out.print("Group (Friends, Family...): ");
        String group = input.nextLine();

        return new PhoneRecord(id, name, telephone, group);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        PhoneBook book = new PhoneBook();
        String choice = "";

        while (!choice.equals("4")) {
            System.out.println("1. Add records");
            System.out.println("2. Search for a record");
            System.out.println("3. Show all records");
            System.out.println("4. Exit");
            System.out.print("Your choice: ");
            choice = input.nextLine();

            if (choice.equals("1")) {
                System.out.print("How many records? ");
                int number = Integer.parseInt(input.nextLine());
                for (int i = 0; i < number; i++) {
                    System.out.println("Record " + (i + 1));
                    book.addRecord(readRecord(input));
                }
            } else if (choice.equals("2")) {
                System.out.print("Enter a name to search: ");
                PhoneRecord result = book.searchByName(input.nextLine());
                if (result != null) {
                    System.out.print("Found: ");
                    result.print();
                } else {
                    System.out.println("Not found");
                }
            } else if (choice.equals("3")) {
                book.printAll();
            } else if (!choice.equals("4")) {
                System.out.println("Please choose 1, 2, 3 or 4");
            }
        }
    }
}
