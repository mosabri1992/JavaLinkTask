package task205;

public class PhoneRecord {

    int id;
    String name;
    String telephone;
    String group;

    PhoneRecord(int id, String name, String telephone, String group) {
        this.id = id;
        this.name = name;
        this.telephone = telephone;
        this.group = group;
    }

    // prints the record details
    void print() {
        System.out.println("ID: " + id + ", Name: " + name
                + ", Telephone: " + telephone + ", Group: " + group);
    }
}
