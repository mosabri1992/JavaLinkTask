package chapter10;

public class Apple extends Fruit{

    public Apple(){
        calories=20;
    }

    @Override
    public void makeJuice(){
        System.out.println("Apple juice made");
    }
    public void removeSeeds(){
        System.out.println("seeds removed");
    }

}
