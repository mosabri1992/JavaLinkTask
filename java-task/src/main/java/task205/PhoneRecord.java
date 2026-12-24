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

    void print() {
        System.out.println(id + " " + name + " " + telephone + " " + group);
    }
}
