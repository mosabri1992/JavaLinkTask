package task204;

import java.util.Scanner;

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

    // prints the license details
    void print() {
        System.out.println("Number: " + number + ", Name: " + name + ", Address: " + address);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("First license (number only)");
        System.out.print("Number: ");
        License l1 = new License(input.nextLine());

        System.out.println("Second license (all details)");
        System.out.print("Number: ");
        String number = input.nextLine();
        System.out.print("Name: ");
        String name = input.nextLine();
        System.out.print("Address: ");
        String address = input.nextLine();
        License l2 = new License(number, name, address);

        System.out.println("Licenses:");
        l1.print();
        l2.print();
    }
}
