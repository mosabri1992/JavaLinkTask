package chapter10;

public class Banana extends Fruit{

    public Banana(){
        calories=15;
    }
    @Override
    public void makeJuice(){
        System.out.println("Banana juice made");
    }

    public void peel(){
        System.out.println("peeling");
    }


}
