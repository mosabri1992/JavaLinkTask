package chapter4;

import java.sql.SQLOutput;
import java.util.Scanner;

public class ForLoop {
    public static void main(String[] args) {
       /* int numberOfItems=0;
        int total=0;
        int price=0;

        Scanner scanner=new Scanner(System.in);
        System.out.println("How many items did you buy?");
        numberOfItems=scanner.nextInt();
        for (int i=0 ; i< numberOfItems ; i++){
            System.out.println("Enter price of item Number : "+(i+1));
            price=scanner.nextInt();
            total+=price;
            System.out.println("Total price is: "+total);
        }*/
        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter some text");
        String text=scanner.nextLine();
        scanner.close();
        boolean letterFound=false;
        int index=0;

        for(int i=0 ; i<text.length() ; i++){
            char currentLetter=text.charAt(i);
            if (currentLetter=='A' || currentLetter=='a')
            {
                letterFound=true;
                break;
            }
            index++;


        }
        if (letterFound){
            System.out.println("letter found at character:" +(index+1));
        }
        else {
            System.out.println("letter not found");
        }
    }

}
