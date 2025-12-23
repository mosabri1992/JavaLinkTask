package chapter7;

import java.util.Scanner;

public class DayOfWeek {

    public static void main(String[] args) {
        String[] days ={
                "Monday",
                "Tuesday",
                "Wednesday",
                "Thursday",
                "Friday",
                "Saturday",
                "Sunday"
        };
        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter number from 1 to 7");
        int day=scanner.nextInt();
        if (day<1 || day>7) System.out.println("Invalid day");
        else System.out.println(days[day-1]);
    }
}
