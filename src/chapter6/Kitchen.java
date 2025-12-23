package chapter6;

import java.util.Scanner;

public class Kitchen {

    Scanner scanner=new Scanner(System.in);
    public static void main(String[] args) {
        Kitchen calculator= new Kitchen();
        Rectangle kitchen= calculator.getroom();
        Rectangle bathroom= calculator.getroom();
        double totalArea=calculator.calculateArea(kitchen,bathroom);
        System.out.println("Total Area of the Kitchen is: "+totalArea);
        calculator.scanner.close();
    }

    public Rectangle getroom(){

        System.out.println("Enter Length of the Room: ");
        double length=scanner.nextDouble();
        System.out.println("Enter Width of the Room: ");
        double width=scanner.nextDouble();


        return new Rectangle(length,width);
    }

    public double calculateArea(Rectangle room1, Rectangle room2){
        return room1.calculateArea()+room2.calculateArea();
    }
}
