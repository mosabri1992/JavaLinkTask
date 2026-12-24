package task206;

public class GradeCalculator {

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
        int[][] grades = {
                {80, 90, 70, 85, 95},
                {60, 75, 80, 70, 65},
                {100, 95, 98, 92, 90}
        };

        printAverages(grades);
    }
}
