package chapter5;

import java.util.Scanner;

public class Variables {

    static int requiredSalary=7000;
    static double requiredCreditScore=25000;
    static Scanner scanner=new Scanner(System.in);

    public static void main(String[] args) {

        int salary=getSalary();
        double score=getCreditScore();

        boolean qualify=isUserQualified(salary,score);
        notifyUser(qualify);
    }
    public  static int getSalary(){
        System.out.println("Enter your salary: ");
        int salary=scanner.nextInt();
        return salary;
    }
    public static double getCreditScore(){
        System.out.println("Enter your credit score: ");
        double creditScore=scanner.nextDouble();
        return creditScore;
    }
    public static boolean isUserQualified(int salary, double creditScore){
        if(salary >= requiredSalary && creditScore >= requiredCreditScore){
            return true;
        }
        return false;
    }

    public static void notifyUser(boolean qualify){
        if(qualify){
            System.out.println("You are qualified");
        }
        else {
            System.out.println("You are not qualified");
        }
    }

}
