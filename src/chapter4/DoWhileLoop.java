package chapter4;

import java.util.Scanner;

public class DoWhileLoop {
    public static void main(String[] args) {
        boolean again=false;
        Scanner scanner=new Scanner(System.in);
        do {
            System.out.println("Enter first number: ");
            int firstNumber=scanner.nextInt();
            System.out.println("Enter second number: ");
            int secondNumber=scanner.nextInt();
            double sum=firstNumber+secondNumber;
            System.out.println("sum is: "+sum);

            System.out.println("would you like to start over? (true/false)");
            again=scanner.nextBoolean();


        }while (again);
        scanner.close();
    }
}
