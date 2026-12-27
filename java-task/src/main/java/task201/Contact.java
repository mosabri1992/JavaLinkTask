package task201;

import java.util.Scanner;

public class Contact {

    int id;
    String firstName;
    String middleName;
    String lastName;
    String address;
    String phoneNumber;
    String mobileNumber;

    static Contact[] allContacts = new Contact[100];
    static int total = 0;

    Contact(int id, String firstName, String middleName, String lastName,
            String address, String phoneNumber, String mobileNumber) {
        this.id = id;
        this.firstName = firstName;
        this.middleName = middleName;
        this.lastName = lastName;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.mobileNumber = mobileNumber;

        allContacts[total] = this;
        total++;
    }

    // returns the contact details as one line
    String getContact() {
        return "ID: " + id + ", First name: " + firstName + ", Middle name: " + middleName
                + ", Last name: " + lastName + ", Address: " + address
                + ", Phone: " + phoneNumber + ", Mobile: " + mobileNumber;
    }

    // prints all the contacts
    static void printAllContacts() {
        for (int i = 0; i < total; i++) {
            System.out.println(allContacts[i].getContact());
        }
    }

    // returns how many contacts we have
    static int getTotalNumberOfContacts() {
        return total;
    }

    // asks the user for the contact details and creates the contact
    static Contact readContact(Scanner input) {
        System.out.print("Id: ");
        int id = Integer.parseInt(input.nextLine());
        System.out.print("First name: ");
        String firstName = input.nextLine();
        System.out.print("Middle name: ");
        String middleName = input.nextLine();
        System.out.print("Last name: ");
        String lastName = input.nextLine();
        System.out.print("Address: ");
        String address = input.nextLine();
        System.out.print("Phone number: ");
        String phoneNumber = input.nextLine();
        System.out.print("Mobile number: ");
        String mobileNumber = input.nextLine();

        return new Contact(id, firstName, middleName, lastName, address, phoneNumber, mobileNumber);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter the first contact (C1)");
        Contact c1 = readContact(input);

        System.out.print("How many more contacts? ");
        int more = Integer.parseInt(input.nextLine());
        for (int i = 0; i < more; i++) {
            System.out.println("Next contact");
            readContact(input);
        }

        System.out.println("All contacts:");
        printAllContacts();

        System.out.println("C1:");
        System.out.println(c1.getContact());

        System.out.println("Total: " + getTotalNumberOfContacts());
    }
}
