package task201;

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

    String getContact() {
        return id + " " + firstName + " " + middleName + " " + lastName + " "
                + address + " " + phoneNumber + " " + mobileNumber;
    }

    static void printAllContacts() {
        for (int i = 0; i < total; i++) {
            System.out.println(allContacts[i].getContact());
        }
    }

    static int getTotalNumberOfContacts() {
        return total;
    }

    public static void main(String[] args) {
        Contact c1 = new Contact(1, "Mohamed", "Ahmed", "Sabry", "Riyadh", "0112345678", "0501234567");
        Contact c2 = new Contact(2, "Sara", "Ali", "Hassan", "Cairo", "0223456789", "0109876543");

        System.out.println("All contacts:");
        printAllContacts();

        System.out.println("C1:");
        System.out.println(c1.getContact());

        System.out.println("Total: " + getTotalNumberOfContacts());
    }
}
