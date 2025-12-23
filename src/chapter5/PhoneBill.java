package chapter5;

import java.util.Scanner;

public class PhoneBill {

    static int planFee=10;
    static int planMinutes=100;
    static double overageFees=0.25;
    static double tax=0.15;
    static Scanner scanner=new Scanner(System.in);
    public static void main(String[] args) {

        double overFees=overageFees();
        double tax=calculateTax(overFees);
        System.out.println("Total is: " +finaleTotal(overFees,tax) );
    }

    public  static double overageFees(){
        System.out.println("Enter number of minutes used: ");
        int minutes=scanner.nextInt();
        if (minutes > planMinutes){
            return (minutes - planMinutes)* overageFees;
        }
        else return 0;
    }
    public static double calculateTax(double overFees){
        return tax *(overFees+planFee);
    }

    public static double finaleTotal(double overFees,double tax){
        return overFees+planFee+tax ;
    }

}
