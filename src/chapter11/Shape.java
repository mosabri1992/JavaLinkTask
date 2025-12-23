package chapter11;

public abstract class Shape {
    abstract double area();

    public void print(){
        System.out.println("Area of shape is "+area());
    }
}
