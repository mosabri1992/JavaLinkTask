package chapter9;

public class Inheritance {
    public static void main(String[] args) {
        Employee employee=new Employee();

        employee.setName("Mohamed");
        employee.setSalary(1000);
        employee.setAge(33);
        employee.setId(1);
        employee.setPosition("Senior QA");
        employee.setGender("Male");

        System.out.println(employee.getName());
        System.out.println(employee.getAge());
        System.out.println(employee.getGender());
        System.out.println(employee.getId());
        System.out.println(employee.getPosition());
        System.out.println(employee.getSalary());


    }
}
