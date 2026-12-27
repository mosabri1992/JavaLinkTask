package task203;

import java.util.Scanner;

public class Employee {

    String name;
    double salary;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    // prints the employee details
    void print() {
        System.out.println("Name: " + name + ", Salary: " + salary);
    }

    // adds 100 to the first salary and 250 to the second
    static void raiseSalaries(Employee first, Employee second) {
        first.salary += 100;
        second.salary += 250;
    }

    // asks the user for the name and salary and creates the employee
    static Employee readEmployee(Scanner input) {
        System.out.print("Name: ");
        String name = input.nextLine();
        System.out.print("Salary: ");
        double salary = Double.parseDouble(input.nextLine());

        return new Employee(name, salary);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("First employee");
        Employee e1 = readEmployee(input);
        System.out.println("Second employee");
        Employee e2 = readEmployee(input);

        raiseSalaries(e1, e2);

        System.out.println("New salaries:");
        e1.print();
        e2.print();
    }
}
