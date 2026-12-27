package task206;

import java.util.Scanner;

public class GradeCalculator {

    // prints the average grade for each student
    static void printAverages(int[][] grades) {
        for (int i = 0; i < grades.length; i++) {
            int sum = 0;
            for (int j = 0; j < 5; j++) {
                sum += grades[i][j];
            }
            double average = sum / 5.0;
            System.out.println("Student " + (i + 1) + " average: " + average);
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("How many students? ");
        int students = Integer.parseInt(input.nextLine());
        int[][] grades = new int[students][5];

        for (int i = 0; i < students; i++) {
            System.out.println("Student " + (i + 1));
            for (int j = 0; j < 5; j++) {
                System.out.print("Exam " + (j + 1) + " grade: ");
                grades[i][j] = Integer.parseInt(input.nextLine());
            }
        }

        printAverages(grades);
    }
}
