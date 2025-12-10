package chapter4;

import java.util.Scanner;

public class NestedLoop {
    public static void main(String[] args) {
        int numberOfStudents;
        int numberOfTests;
        double averageScore=0;
        Scanner scanner=new Scanner(System.in);
        System.out.println("How many students?");
        numberOfStudents=scanner.nextInt();
        System.out.println("How many tests?");
        numberOfTests=scanner.nextInt();
        for (int i=0 ; i<=numberOfStudents ; i++){
            int totalTestScore=0;
            for (int j=0 ; j<=numberOfTests ; j++){
                System.out.print("Student "+(i+1)+" Test "+(j+1)+" Score ");
                totalTestScore+=scanner.nextInt();
            }
            System.out.println("Total score for student "+(i+1)+" is: "+totalTestScore);
        }
    }
}
