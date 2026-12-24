package task203;

public class Employee {

    String name;
    double salary;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    static void raiseSalaries(Employee first, Employee second) {
        first.salary += 100;
        second.salary += 250;
    }

    public static void main(String[] args) {
        Employee e1 = new Employee("Ahmed", 5000);
        Employee e2 = new Employee("Mona", 6000);

        raiseSalaries(e1, e2);

        System.out.println(e1.name + ": " + e1.salary);
        System.out.println(e2.name + ": " + e2.salary);
    }
}
