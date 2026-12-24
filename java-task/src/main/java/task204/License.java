package task204;

public class License {

    String number;
    String name;
    String address;

    License(String number) {
        this.number = number;
    }

    License(String number, String name, String address) {
        this.number = number;
        this.name = name;
        this.address = address;
    }

    void print() {
        System.out.println(number + " " + name + " " + address);
    }

    public static void main(String[] args) {
        License l1 = new License("DL-1001");
        License l2 = new License("DL-2002", "Omar", "Jeddah");

        l1.print();
        l2.print();
    }
}
