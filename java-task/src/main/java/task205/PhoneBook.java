package task205;

public class PhoneBook {

    PhoneRecord[] records = new PhoneRecord[20];
    int count = 0;

    void addRecord(PhoneRecord record) {
        if (count < 20) {
            records[count] = record;
            count++;
        } else {
            System.out.println("Phone book is full");
        }
    }

    void printAll() {
        for (int i = 0; i < count; i++) {
            records[i].print();
        }
    }

    public static void main(String[] args) {
        PhoneBook book = new PhoneBook();

        book.addRecord(new PhoneRecord(1, "Ali", "0501111111", "Friends"));
        book.addRecord(new PhoneRecord(2, "Mom", "0502222222", "Family"));
        book.addRecord(new PhoneRecord(3, "Youssef", "0503333333", "Friends"));

        book.printAll();
    }
}
