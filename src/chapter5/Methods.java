package chapter5;

import java.util.Scanner;

public class Methods {
    public static void main(String[] args) {

        System.out.println("Enter your name:");
        Scanner scanner=new Scanner(System.in);
        String name=scanner.nextLine();
        greet(name);
    }
    public static void greet(String name){
        System.out.println("Hello "+name);
    }



}
