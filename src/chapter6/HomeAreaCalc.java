package chapter6;

public class HomeAreaCalc {
    public static void main(String[] args) {
        Rectangle room1= new Rectangle(5,6);

        double area=room1.calculateArea();
        double perimeter=room1.calculatePerimeter();

        System.out.println("Area : "+ area + " Perimeter: "+ perimeter);

    }
}
